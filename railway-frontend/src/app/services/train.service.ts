import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Train, TrainSearchRequest } from '../models/train.model';

@Injectable({
  providedIn: 'root'
})
export class TrainService {
  private apiUrl = 'http://localhost:8082/api/trains';

  constructor(private http: HttpClient) {}

  searchTrains(source: string, destination: string): Observable<Train[]> {
    return this.http.get<Train[]>(`${this.apiUrl}/search?source=${source}&destination=${destination}`);
  }

  getAllTrains(): Observable<Train[]> {
    return this.http.get<Train[]>(this.apiUrl);
  }

  getTrainById(id: number): Observable<Train> {
    return this.http.get<Train>(`${this.apiUrl}/${id}`);
  }

  addTrain(train: Partial<Train>): Observable<Train> {
    return this.http.post<Train>(this.apiUrl, train);
  }

  updateTrain(id: string, train: Partial<Train>): Observable<Train> {
    return this.http.put<Train>(`${this.apiUrl}/${id}`, train);
  }

  deleteTrain(id: string): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}