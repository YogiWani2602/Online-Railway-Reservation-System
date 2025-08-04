// package com.bookingservices.controller;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.CrossOrigin;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.bookingservices.dto.PaymentProcessRequest;
// import com.bookingservices.dto.UserBookingRequest;
// import com.bookingservices.dto.UserBookingResponse;
// import com.bookingservices.feignclient.PaymentResponse;
// import com.bookingservices.service.BookingService;
// import com.bookingservices.service.StripeBookingService;
// import com.bookingservices.dto.StripeSessionResponse;

// import jakarta.validation.Valid;

// @RestController
// @RequestMapping("/bookings")
// @CrossOrigin(origins = "*")
// public class BookingController {

//     @Autowired
//     private BookingService bookingService;
    
//     @Autowired
//     private StripeBookingService stripeBookingService;

//     // Book a ticket using DTO
//     @PostMapping("/book")
//     public ResponseEntity<UserBookingResponse> bookTicket(@Valid @RequestBody UserBookingRequest request) {
//         return ResponseEntity.ok(bookingService.bookTicket(request));
//     }

//     // Get all bookings
//     @GetMapping("/getall")
//     public ResponseEntity<List<UserBookingResponse>> getAllBookings() {
//         return ResponseEntity.ok(bookingService.getAllBookings());
//     }

//     // Get booking by PNR
//     @GetMapping("/pnr/{pnr}")
//     public ResponseEntity<UserBookingResponse> getBookingByPnr(@PathVariable String pnr) {
//         return ResponseEntity.ok(bookingService.getBookingByPnr(pnr));
//     }

//     // Cancel booking
//     @PutMapping("/cancel/{bookingId}")
//     public ResponseEntity<String> cancelBooking(@PathVariable Long bookingId) {
//         bookingService.cancelBooking(bookingId);
//         return ResponseEntity.ok("Booking cancelled successfully.");
//     }
    
//     // Create booking with Stripe session
//     @PostMapping("/create-with-stripe")
//     public ResponseEntity<StripeSessionResponse> createBookingWithStripe(@Valid @RequestBody UserBookingRequest request) {
//         StripeSessionResponse response = stripeBookingService.createBookingWithStripeSession(request);
//         return ResponseEntity.ok(response);
//     }
    
//     // Confirm booking after Stripe payment
//     @PostMapping("/confirm-stripe/{sessionId}")
//     public ResponseEntity<String> confirmStripeBooking(@PathVariable String sessionId) {
//         stripeBookingService.confirmBooking(sessionId);
//         return ResponseEntity.ok("Booking confirmed successfully");
//     }
    
//     // Process payment for a booking
//     @PostMapping("/payment")
//     public ResponseEntity<PaymentResponse> processPayment(@Valid @RequestBody PaymentProcessRequest request) {
//         PaymentResponse response = bookingService.processPayment(
//             request.getBookingId(),
//             request.getUserId(),
//             request.getAmount(),
//             request.getToken()
//         );
//         return ResponseEntity.ok(response);
//     }
// }
