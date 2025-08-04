import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Booking, BookingRequest } from '../models/booking.model';
import { BookingHistoryComponent } from '../components/booking-history/booking-history.component';

@Injectable({
  providedIn: 'root'
})

export class BookingService {
  private apiUrl = 'http://localhost:8085/api/bookings';

  constructor(private http: HttpClient) {}

  // POST /create
  createBooking(bookingRequest: BookingRequest): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/create`, bookingRequest);
  }

  // GET /all
  getAllBookings(): Observable<Booking[]> {
    return this.http.get<Booking[]>(`${this.apiUrl}/all`);
  }
  
  getBookingsByUser(userId: String): Observable<Booking[]> {
    return this.http.get<Booking[]>(`${this.apiUrl}/user/${userId}`);
  }

  // GET /pnr/{pnr}
  getBookingByPnr(pnr: string): Observable<Booking> {
    return this.http.get<Booking>(`${this.apiUrl}/pnr/${pnr}`);
  }

  // PUT /cancel/{bookingId}
  cancelBooking(bookingId: number): Observable<any> {
    return this.http.put<any>(`${this.apiUrl}/cancel/${bookingId}`, {});
  }

  // GET /stripe/config
  getStripeConfig(): Observable<{ publishableKey: string }> {
    return this.http.get<{ publishableKey: string }>(`${this.apiUrl}/stripe/config`);
  }

  // POST /payment/create-intent
  createPaymentIntent(paymentRequest: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/payment/create-intent`, paymentRequest);
  }

  // POST /payment/confirm?sessionId=...
  confirmPayment(sessionId: string): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/payment/confirm?sessionId=${sessionId}`, {});
  }

  // POST /webhook/stripe (optional, usually handled server-side)
  sendStripeWebhook(payload: any, signature: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/webhook/stripe`, payload, {
      headers: {
        'Stripe-Signature': signature
      }
    });
  }
}
