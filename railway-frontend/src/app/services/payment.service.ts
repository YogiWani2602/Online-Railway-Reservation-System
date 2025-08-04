import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface PaymentRequest {
  bookingId: string;
  userId: string;
  amount: number;
  currency: string;
  paymentMethod?: string;
  cardDetails?: {
    cardNumber: string;
    expiryDate: string;
    cvv: string;
  };
}

export interface PaymentResponse {
  id?: number;
  bookingId?: string;
  userId?: string;
  amount?: number;
  currency?: string;
  stripePaymentIntentId?: string;
  stripeChargeId?: string;
  status: string;
  paymentMethod?: string;
  createdAt?: string;
  updatedAt?: string;
  failureReason?: string;
  clientSecret?: string;
  message?: string;
}

@Injectable({
  providedIn: 'root'
})
export class PaymentService {
  private apiUrl = 'http://localhost:8084/payments';

  constructor(private http: HttpClient) {}

  createPaymentIntent(paymentData: PaymentRequest): Observable<PaymentResponse> {
    return this.http.post<PaymentResponse>(`${this.apiUrl}/create`, paymentData);
  }

  confirmPayment(paymentData: any): Observable<PaymentResponse> {
    return this.http.post<PaymentResponse>(`${this.apiUrl}/confirm-payment`, paymentData);
  }

  processPayment(paymentData: PaymentRequest): Observable<PaymentResponse> {
    return this.http.post<PaymentResponse>(`${this.apiUrl}/create`, paymentData);
  }

  getPaymentByBookingId(bookingId: string): Observable<PaymentResponse> {
    return this.http.get<PaymentResponse>(`${this.apiUrl}/booking/${bookingId}`);
  }

  getPaymentsByUserId(userId: string): Observable<PaymentResponse[]> {
    return this.http.get<PaymentResponse[]>(`${this.apiUrl}/user/${userId}`);
  }

  refundPayment(bookingId: string): Observable<PaymentResponse> {
    return this.http.post<PaymentResponse>(`${this.apiUrl}/refund/${bookingId}`, {});
  }
}