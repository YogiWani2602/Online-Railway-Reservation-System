import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { TrainService } from '../../services/train.service';
import { Train } from '../../models/train.model';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-train-search',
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
  templateUrl: './train-search.component.html',
  styleUrls: ['./train-search.component.scss']
})
export class TrainSearchComponent implements OnInit {
  searchForm!: FormGroup;
  trains: Train[] = [];
  loading = false;
  searched = false;
  minDate = new Date();

  stations = [
    'New Delhi', 'Mumbai Central', 'Chennai Central', 'Kolkata', 'Bangalore City',
    'Hyderabad', 'Pune Junction', 'Ahmedabad', 'Jaipur', 'Lucknow'
  ];

  constructor(
    private fb: FormBuilder,
    private router: Router,
    private trainService: TrainService,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.searchForm = this.fb.group({
      source: ['', Validators.required],
      destination: ['', Validators.required],
      journeyDate: ['', Validators.required]
    });

    const searchData = localStorage.getItem('trainSearch');
    if (searchData) {
      const search = JSON.parse(searchData);
      this.searchForm.patchValue(search);
      this.onSearch();
    }
  }

  onSearch(): void {
    if (this.searchForm.valid) {
      this.loading = true;
      this.searched = true;
      const { source, destination } = this.searchForm.value;
      
      this.trainService.searchTrains(source, destination).subscribe({
        next: (trains) => {
          this.trains = trains;
          this.loading = false;
        },
        error: () => {
          this.loading = false;
          this.snackBar.open('Error searching trains', 'Close', { duration: 3000 });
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

  bookTrain(train: Train): void {
    const journeyDate = this.searchForm.value.journeyDate;
    const searchData = {
      train: train,
      journeyDate: this.formatDate(journeyDate)
    };
    
    localStorage.setItem('selectedTrain', JSON.stringify(searchData));
    this.router.navigate(['/booking']);
  }

  calculateDuration(departureTime: string, arrivalTime: string): string {
    const [depHour, depMin] = departureTime.split(':').map(Number);
    const [arrHour, arrMin] = arrivalTime.split(':').map(Number);
    
    let totalMinutes = (arrHour * 60 + arrMin) - (depHour * 60 + depMin);
    if (totalMinutes < 0) totalMinutes += 24 * 60; // Next day arrival
    
    const hours = Math.floor(totalMinutes / 60);
    const minutes = totalMinutes % 60;
    
    return `${hours}h ${minutes}m`;
  }

  private formatDate(date: any): string {
    if (!date) return new Date().toISOString().split('T')[0];
    if (typeof date === 'string') return date;
    if (date instanceof Date) return date.toISOString().split('T')[0];
    return new Date(date).toISOString().split('T')[0];
  }
}