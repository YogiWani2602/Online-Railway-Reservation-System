import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, FormArray, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { BookingService } from '../../services/booking.service';
import { AuthService } from '../../services/auth.service';
import { Train } from '../../models/train.model';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatDividerModule } from '@angular/material/divider';

@Component({
  selector: 'app-booking',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    MatButtonModule,
    MatIconModule,
    MatProgressSpinnerModule,
    MatDividerModule
  ],
  templateUrl: './booking.component.html',
  styleUrls: ['./booking.component.scss']
})
export class BookingComponent implements OnInit {
  bookingForm!: FormGroup;
  selectedTrain!: Train;
  journeyDate!: string;
  loading = false;
  totalAmount = 0;

  constructor(
    private fb: FormBuilder,
    private bookingService: BookingService,
    private authService: AuthService,
    private router: Router,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    const trainData = localStorage.getItem('selectedTrain');
    if (!trainData) {
      this.router.navigate(['/trains']);
      return;
    }

    const data = JSON.parse(trainData);
    this.selectedTrain = data.train;
    this.journeyDate = data.journeyDate;

    this.bookingForm = this.fb.group({
      passengers: this.fb.array([this.createPassengerForm()])
    });

    this.calculateTotal();
  }

  get passengers(): FormArray {
    return this.bookingForm.get('passengers') as FormArray;
  }

  createPassengerForm(): FormGroup {
    return this.fb.group({
      name: ['', [Validators.required, Validators.minLength(2)]],
      age: ['', [Validators.required, Validators.min(1), Validators.max(120)]],
      gender: ['', Validators.required]
    });
  }

  addPassenger(): void {
    if (this.passengers.length < 6) {
      this.passengers.push(this.createPassengerForm());
      this.calculateTotal();
    }
  }

  removePassenger(index: number): void {
    if (this.passengers.length > 1) {
      this.passengers.removeAt(index);
      this.calculateTotal();
    }
  }

  calculateTotal(): void {
    this.totalAmount = this.passengers.length * this.selectedTrain.fare;
  }

  onSubmit(): void {
    if (this.bookingForm.valid) {
      this.loading = true;
      
     const currentUser = this.authService.getCurrentUser();

const bookingRequest = {
  user: {
    username: currentUser?.username || 'guest',
    email: currentUser?.email || 'guest@example.com',
   fullName: `${currentUser?.firstName} ${currentUser?.lastName}` || 'Guest User',
   phoneNumber: currentUser?.phone || '0000000000',
  },
  trainId: this.selectedTrain.trainid,
  trainName: this.selectedTrain.trainName, // Add this line
  source: this.selectedTrain.source, // Add this line
  destination: this.selectedTrain.destination, // Add this line
  journeyDate: this.journeyDate,
  passengers: this.passengers.value.map((p: any) => ({
    name: p.name,
    age: p.age,
    gender: p.gender
    
  }))
};


      this.bookingService.createBooking(bookingRequest).subscribe({
        next: (stripeResponse) => {
          this.loading = false;
          // Redirect to Stripe checkout URL
          window.location.href = stripeResponse.checkoutUrl;
        },
        error: (error) => {
          this.loading = false;
          if (error.status === 0) {
            this.snackBar.open('BookingService unavailable. Please ensure backend is running on port 8085.', 'Close', { duration: 5000 });
          } else {
            this.snackBar.open('Booking failed. Please try again.', 'Close', { duration: 3000 });
          }
        }
      });
    }
  }

  proceedToStripePayment(booking: any): void {
    const bookingData = {
      ...booking,
      trainName: this.selectedTrain.trainName,
      source: this.selectedTrain.source,
      destination: this.selectedTrain.destination,
      totalAmount: this.totalAmount
    };
    localStorage.setItem('currentBooking', JSON.stringify(bookingData));
    this.router.navigate(['/payment'], { 
      queryParams: { 
        bookingId: booking.pnr || 'temp_' + Date.now(), 
        amount: this.totalAmount 
      } 
    });
  }

  goBack(): void {
    this.router.navigate(['/trains']);
  }
}