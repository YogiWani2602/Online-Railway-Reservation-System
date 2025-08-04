export interface Passenger {
  name: string;
  age: number;
  gender: string;
  seatNumber?: string;
}


export interface BookingRequest {
  user: {
    username: string;
    email: string;
    phoneNumber: string;
    fullName: string;
  };
  trainId: string;
  trainName: string;
  source: string;
  destination: string;
  journeyDate: string;
  passengers: Passenger[];
  
}


export interface Booking {
  bookingId: number;
  pnr: string;
  trainId: string;
  trainName: string;
  source: string;
  destination: string;
  journeyDate: string;
  totalFare: number;
  status: string;
  createdAt: string; // Or Date
  user: {
    id: number;
    username: string
  passengers: Passenger[];
  status?: string;
  bookingDate?: string;
  trainName?: string;
  source?: string;
  destination?: string;
}
}