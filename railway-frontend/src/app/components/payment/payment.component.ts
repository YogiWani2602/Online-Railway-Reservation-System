import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { PaymentService } from '../../services/payment.service';
import { BookingService } from '../../services/booking.service';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';

declare var Stripe: any;

declare global {
  interface Window {
    Stripe: any;
  }
}

@Component({
  selector: 'app-payment',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatCardModule,
    MatButtonModule,
    MatFormFieldModule,
    MatInputModule,
    MatIconModule,
    MatProgressSpinnerModule
  ],
  templateUrl: './payment.component.html',
  styleUrls: ['./payment.component.scss']
})
export class PaymentComponent implements OnInit {
  bookingId!: string;
  amount!: number;
  booking: any;
  loading = false;
  paymentProcessing = false;
  
  private stripe: any;
  private elements: any;
  private cardElement: any;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private paymentService: PaymentService,
    private bookingService: BookingService,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.route.queryParams.subscribe(params => {
      this.bookingId = params['bookingId'];
      this.amount = params['amount'];
    });

    const bookingData = localStorage.getItem('currentBooking');
    if (bookingData) {
      this.booking = JSON.parse(bookingData);
    }

    this.loadStripe();
  }

  loadStripe(): void {
    // Stripe is loaded from index.html
    setTimeout(() => {
      this.initializeStripe();
    }, 100);
  }

  initializeStripe(): void {
    this.stripe = (window as any).Stripe('pk_test_51HvLAKSGF462tmrPiHnHDjC00z6RmNnHl'); // Test publishable key
    
    this.elements = this.stripe.elements();
    this.cardElement = this.elements.create('card', {
      style: {
        base: {
          fontSize: '16px',
          color: '#424770',
          '::placeholder': {
            color: '#aab7c4',
          },
        },
      },
    });
    
    setTimeout(() => {
      this.cardElement.mount('#card-element');
    }, 100);
  }

  async processPayment(): Promise<void> {
    this.paymentProcessing = true;

    try {
      // Create payment intent on backend
      const paymentIntent = await this.paymentService.createPaymentIntent({
        bookingId: this.bookingId,
        userId: 'user123',
        amount: this.amount,
        currency: 'inr'
      }).toPromise();

      if (paymentIntent.status === 'SUCCESS') {
        // Mock successful payment confirmation
        await this.confirmBooking(paymentIntent.stripePaymentIntentId || 'mock_payment_id');
      } else {
        this.paymentProcessing = false;
        this.snackBar.open(`Payment failed: ${paymentIntent.message}`, 'Close', { duration: 5000 });
      }
    } catch (error) {
      this.paymentProcessing = false;
      this.snackBar.open('Payment processing failed', 'Close', { duration: 3000 });
    }
  }

  async confirmBooking(paymentIntentId: string): Promise<void> {
    try {
      // Mock successful booking confirmation
      const pnr = 'PNR' + Date.now().toString().slice(-7);
      
      this.paymentProcessing = false;
      
      this.snackBar.open(
        `Payment successful! Your PNR is ${pnr}`, 
        'Close', 
        { duration: 5000 }
      );

      // Clear stored booking data
      localStorage.removeItem('currentBooking');
      localStorage.removeItem('selectedTrain');

      // Redirect to booking success page
      this.router.navigate(['/booking-success'], { 
        queryParams: { pnr: pnr } 
      });
    } catch (error) {
      this.paymentProcessing = false;
      this.snackBar.open('Booking confirmation failed', 'Close', { duration: 3000 });
    }
  }

  goBack(): void {
    this.router.navigate(['/booking']);
  }
}