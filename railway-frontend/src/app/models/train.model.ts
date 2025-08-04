export interface Train {
  trainid: string;
  trainName: string;
  source: string;
  destination: string;
  departureTime: string;
  arrivalTime: string;
  totalSeats: number;
  availableSeats: number;
  fare: number;
  runningDays: string[];
}

export interface TrainSearchRequest {
  source: string;
  destination: string;
  journeyDate: string;
}