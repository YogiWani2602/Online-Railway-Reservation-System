import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { TrainService } from '../../services/train.service';
import { BookingService } from '../../services/booking.service';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';

@Component({
  selector: 'app-home',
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
    MatDatepickerModule,
    MatNativeDateModule,
    MatProgressSpinnerModule
  ],
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.scss']
})
export class HomeComponent implements OnInit {
  searchForm!: FormGroup;
  pnrForm!: FormGroup;
  minDate = new Date();
  loading = false;

  stations = [
    'New Delhi', 'Mumbai Central', 'Chennai Central', 'Kolkata', 'Bangalore City',
    'Hyderabad', 'Pune Junction', 'Ahmedabad', 'Jaipur', 'Lucknow'
  ];

  constructor(
    private fb: FormBuilder,
    private router: Router,
    public authService: AuthService,
    private trainService: TrainService,
    private bookingService: BookingService,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.searchForm = this.fb.group({
      source: ['', Validators.required],
      destination: ['', Validators.required],
      journeyDate: ['', Validators.required],
      quota: ['GENERAL', Validators.required]
    });

    this.pnrForm = this.fb.group({
      pnr: ['', [Validators.required, Validators.pattern(/^[0-9]{10}$/)]]
    });
  }

  searchTrains(): void {
    if (this.searchForm.valid) {
      const formValue = this.searchForm.value;
      
      if (formValue.source === formValue.destination) {
        this.snackBar.open('Source and destination cannot be the same', 'Close', { duration: 3000 });
        return;
      }

      localStorage.setItem('trainSearch', JSON.stringify({
        source: formValue.source,
        destination: formValue.destination,
        journeyDate: this.formatDate(formValue.journeyDate),
        quota: formValue.quota
      }));
      
      this.router.navigate(['/trains']);
    }
  }

  checkPNR(): void {
    if (this.pnrForm.valid) {
      this.loading = true;
      this.bookingService.getBookingByPnr(this.pnrForm.value.pnr).subscribe({
        next: (booking) => {
          this.loading = false;
          this.router.navigate(['/bookings'], { queryParams: { pnr: this.pnrForm.value.pnr } });
        },
        error: (error) => {
          this.loading = false;
          this.snackBar.open('PNR not found or invalid', 'Close', { duration: 3000 });
        }
      });
    }
  }

  swapStations(): void {
    const source = this.searchForm.get('source')?.value;
    const destination = this.searchForm.get('destination')?.value;
    
    this.searchForm.patchValue({
      source: destination,
      destination: source
    });
  }

  navigateToTrains() {
    this.router.navigate(['/trains']);
  }

  navigateToLogin() {
    this.router.navigate(['/login']);
  }

  navigateToRegister() {
    this.router.navigate(['/register']);
  }

  private formatDate(date: Date): string {
    return date.toISOString().split('T')[0];
  }
}