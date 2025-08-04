import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { BookingService } from '../../services/booking.service';
import { Booking } from '../../models/booking.model';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';

@Component({
  selector: 'app-booking-history',
  standalone: true,
  imports: [
    CommonModule,
    RouterModule,
    MatCardModule,
    MatButtonModule,
    MatIconModule,
    MatProgressSpinnerModule
  ],
  templateUrl: './booking-history.component.html',
  styleUrls: ['./booking-history.component.scss']
})
export class BookingHistoryComponent implements OnInit {
  bookings: Booking[] = [];
  loading = false;
  highlightedPnr: string | null = null;

  constructor(
    private bookingService: BookingService,
    private route: ActivatedRoute,
    private snackBar: MatSnackBar
  ) {}
  
ngOnInit(): void {
  this.route.queryParams.subscribe(params => {
    const userId = params['userId'];
    if (userId) {
      this.loadBookings(userId);
    } else {
      this.snackBar.open('User ID not found in query params', 'Close', { duration: 3000 });
    }
  });
}

loadBookings(userId: string): void {
  this.loading = true;
  this.bookingService.getBookingsByUser(userId).subscribe({
    next: (bookings) => {
      this.bookings = bookings;
      this.loading = false;
    },
    error: (error) => {
      this.loading = false;
      this.snackBar.open('Error loading bookings', 'Close', { duration: 3000 });
    }
  });
}
}