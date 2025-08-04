import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';

@Component({
  selector: 'app-booking-success',
  standalone: true,
  imports: [
    CommonModule,
    MatCardModule,
    MatButtonModule,
    MatIconModule
  ],
  template: `
    <div class="success-container">
      <mat-card class="success-card">
        <mat-card-content>
          <div class="success-icon">
            <mat-icon color="primary">check_circle</mat-icon>
          </div>
          
          <h2>Booking Confirmed!</h2>
          
          <div class="booking-details">
            <p><strong>Your PNR:</strong> {{pnr}}</p>
            <p><strong>Status:</strong> Confirmed</p>
            <p><strong>Payment:</strong> Successful</p>
          </div>
          
          <div class="actions">
            <button mat-raised-button color="primary" (click)="viewBookings()">
              <mat-icon>list</mat-icon>
              View My Bookings
            </button>
            
            <button mat-stroked-button (click)="bookAnother()">
              <mat-icon>add</mat-icon>
              Book Another Ticket
            </button>
          </div>
        </mat-card-content>
      </mat-card>
    </div>
  `,
  styles: [`
    .success-container {
      display: flex;
      justify-content: center;
      align-items: center;
      min-height: 60vh;
      padding: 20px;
    }
    
    .success-card {
      max-width: 500px;
      text-align: center;
      padding: 40px 20px;
    }
    
    .success-icon mat-icon {
      font-size: 80px;
      height: 80px;
      width: 80px;
      color: #4caf50;
    }
    
    h2 {
      color: #333;
      margin: 20px 0;
    }
    
    .booking-details {
      background: #f5f5f5;
      padding: 20px;
      border-radius: 8px;
      margin: 20px 0;
    }
    
    .actions {
      display: flex;
      gap: 16px;
      justify-content: center;
      flex-wrap: wrap;
      margin-top: 30px;
    }
  `]
})
export class BookingSuccessComponent implements OnInit {
  pnr: string = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.route.queryParams.subscribe(params => {
      this.pnr = params['pnr'] || 'N/A';
    });
  }

  viewBookings(): void {
    this.router.navigate(['/bookings']);
  }

  bookAnother(): void {
    this.router.navigate(['/trains']);
  }
}