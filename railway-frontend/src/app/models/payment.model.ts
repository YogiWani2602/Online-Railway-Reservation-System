export interface PaymentRequest {
  bookingId: number;
  userId: string;
  amount: number;
  currency: string;
  token: string;
}

export interface PaymentResponse {
  paymentId: string;
  bookingId: number;
  status: string;
  amount: number;
  receiptUrl: string;
  message: string;
}