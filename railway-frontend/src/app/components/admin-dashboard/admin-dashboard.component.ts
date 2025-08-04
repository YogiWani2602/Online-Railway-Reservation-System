import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { TrainService } from '../../services/train.service';
import { BookingService } from '../../services/booking.service';
import { Train } from '../../models/train.model';
import { Booking } from '../../models/booking.model';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatTabsModule } from '@angular/material/tabs';
import { MatTableModule } from '@angular/material/table';
import { MatTooltipModule } from '@angular/material/tooltip';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';

@Component({
  selector: 'app-admin-dashboard',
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
    MatTabsModule,
    MatTableModule,
    MatTooltipModule,
    MatProgressSpinnerModule
  ],
  templateUrl: './admin-dashboard.component.html',
  styleUrls: ['./admin-dashboard.component.scss']
})
export class AdminDashboardComponent implements OnInit {
  trains: Train[] = [];
  selectedTrain: Train | null = null;
  trainForm!: FormGroup;
  pnrForm!: FormGroup;
  bookingDetails: Booking | null = null;
  
  loading = false;
  editMode = false;
  activeTab = 0;

  displayedColumns = ['trainid', 'trainName', 'source', 'destination', 'departureTime', 'arrivalTime', 'totalSeats', 'availableSeats', 'fare', 'runningDays', 'actions'];

  constructor(
    private fb: FormBuilder,
    private trainService: TrainService,
    private bookingService: BookingService,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.initForms();
    this.loadTrains();
  }

  initForms(): void {
    this.trainForm = this.fb.group({
      trainid: ['', [Validators.required, Validators.minLength(3)]],
      trainName: ['', [Validators.required, Validators.minLength(3)]],
      source: ['', Validators.required],
      destination: ['', Validators.required],
      departureTime: ['', Validators.required],
      arrivalTime: ['', Validators.required],
      totalSeats: ['', [Validators.required, Validators.min(1)]],
      availableSeats: ['', [Validators.required, Validators.min(0)]],
      fare: ['', [Validators.required, Validators.min(1)]],
      runningDays: [[], [Validators.required, Validators.minLength(1)]]
    });

    this.pnrForm = this.fb.group({
      pnr: ['', [Validators.required, Validators.pattern(/^[0-9]{10}$/)]]
    });
  }

  loadTrains(): void {
    this.loading = true;
    this.trainService.getAllTrains().subscribe({
      next: (trains) => {
        this.trains = trains;
        this.loading = false;
      },
      error: (error) => {
        this.loading = false;
        this.snackBar.open('Error loading trains', 'Close', { duration: 3000 });
      }
    });
  }

  onSubmitTrain(): void {
    if (this.trainForm.valid) {
      this.loading = true;
      const trainData = this.trainForm.value;

      if (this.editMode && this.selectedTrain) {
        this.trainService.updateTrain(this.selectedTrain.trainid, trainData).subscribe({
          next: () => {
            this.loading = false;
            this.snackBar.open('Train updated successfully', 'Close', { duration: 3000 });
            this.resetForm();
            this.loadTrains();
          },
          error: () => {
            this.loading = false;
            this.snackBar.open('Error updating train', 'Close', { duration: 3000 });
          }
        });
      } else {
        this.trainService.addTrain(trainData).subscribe({
          next: () => {
            this.loading = false;
            this.snackBar.open('Train added successfully', 'Close', { duration: 3000 });
            this.resetForm();
            this.loadTrains();
          },
          error: () => {
            this.loading = false;
            this.snackBar.open('Error adding train', 'Close', { duration: 3000 });
          }
        });
      }
    }
  }

  editTrain(train: Train): void {
    this.selectedTrain = train;
    this.editMode = true;
    this.trainForm.patchValue(train);
    this.activeTab = 0;
  }

  deleteTrain(train: Train): void {
    if (confirm(`Are you sure you want to delete train ${train.trainName}?`)) {
      this.trainService.deleteTrain(train.trainid).subscribe({
        next: () => {
          this.snackBar.open('Train deleted successfully', 'Close', { duration: 3000 });
          this.loadTrains();
        },
        error: () => {
          this.snackBar.open('Error deleting train', 'Close', { duration: 3000 });
        }
      });
    }
  }

  searchByPNR(): void {
    if (this.pnrForm.valid) {
      this.loading = true;
      this.bookingService.getBookingByPnr(this.pnrForm.value.pnr).subscribe({
        next: (booking) => {
          this.bookingDetails = booking;
          this.loading = false;
        },
        error: () => {
          this.loading = false;
          this.bookingDetails = null;
          this.snackBar.open('PNR not found', 'Close', { duration: 3000 });
        }
      });
    }
  }

  resetForm(): void {
    this.trainForm.reset();
    this.trainForm.patchValue({ runningDays: [] });
    this.selectedTrain = null;
    this.editMode = false;
  }

  resetPNRSearch(): void {
    this.pnrForm.reset();
    this.bookingDetails = null;
  }
}