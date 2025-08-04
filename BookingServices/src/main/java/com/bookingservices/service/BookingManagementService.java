package com.bookingservices.service;

import com.bookingservices.dto.BookingRequestDto;
import com.bookingservices.dto.BookingResponseDto;
import com.bookingservices.entity.Passenger;
import com.bookingservices.entity.User;
import com.bookingservices.entity.UserBooking;
import com.bookingservices.repository.BookingRepository;
import com.bookingservices.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingManagementService {
    
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final StripePaymentService stripePaymentService;
    
    @Transactional
    public BookingResponseDto createBooking(BookingRequestDto request) {
        try {
            log.info("Creating booking for user: {}", request.getUser().getUsername());
            
            // Find or create user
            User user = findOrCreateUser(request.getUser());
            
            // Calculate total fare (₹500 per passenger)
            double totalFare = request.getPassengers().size() * 500.0;
            
            // Create passengers
            List<Passenger> passengers = request.getPassengers().stream()
                .map(p -> Passenger.builder()
                    .name(p.getName())
                    .age(p.getAge())
                    .gender(p.getGender())
                    .build())
                .collect(Collectors.toList());
            
            // Create booking
            UserBooking booking = UserBooking.builder()
                .user(user)
                .userId(user.getId().toString())
                .trainId(request.getTrainId())
                // Denormalize train details for easier history lookup
                // .trainName(request.getTrainName())
                // .source(request.getSource())
                // .destination(request.getDestination())
                .journeyDate(request.getJourneyDate())
                .totalFare(totalFare)
                .status("PENDING")
                .passengers(passengers)
                .build();
            
            // Set booking reference for passengers
            passengers.forEach(p -> p.setBooking(booking));
            
            // Save booking
            UserBooking savedBooking = bookingRepository.save(booking);
            
            // Create Stripe checkout session
            String checkoutUrl = null;
            try {
                var session = stripePaymentService.createCheckoutSession(savedBooking.getBookingId());
                checkoutUrl = session.getUrl();
                savedBooking.setStripeSessionId(session.getId());
                bookingRepository.save(savedBooking);
            } catch (Exception e) {
                log.error("Error creating Stripe session: {}", e.getMessage());
            }
            
            log.info("Booking created with ID: {}", savedBooking.getBookingId());
            
            return convertToResponseDto(savedBooking, checkoutUrl);
            
        } catch (Exception e) {
            log.error("Error creating booking: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to create booking: " + e.getMessage());
        }
    }
    
    public List<BookingResponseDto> getAllBookings() {
        return bookingRepository.findAll().stream()
            .map(booking -> convertToResponseDto(booking, null))
            .collect(Collectors.toList());
    }
    // public List<BookingResponseDto> getBookingsByUser(String userId) {
    //     List<UserBooking> bookings = bookingRepository.findByUserId(userId);
    //     // It's standard to return an empty list if no bookings are found.
    //     return bookings.stream()
    //         .map(booking -> convertToResponseDto(booking, null))
    //         .collect(Collectors.toList());
    // }
    public List<UserBooking> getBookingsByUserId(String userId) {
    return bookingRepository.findByUserId(userId);
}


    public BookingResponseDto getBookingByPnr(String pnr) {
        UserBooking booking = bookingRepository.findByPnr(pnr)
            .orElseThrow(() -> new RuntimeException("Booking not found with PNR: " + pnr));
        return convertToResponseDto(booking, null);
    }
    
    @Transactional
    public void cancelBooking(Long bookingId) {
        UserBooking booking = bookingRepository.findById(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + bookingId));
        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);
    }
    
    private User findOrCreateUser(BookingRequestDto.UserDto userDto) {
        return userRepository.findByUsername(userDto.getUsername())
            .orElseGet(() -> {
                User newUser = User.builder()
                    .username(userDto.getUsername())
                    .email(userDto.getEmail())
                    .phoneNumber(userDto.getPhoneNumber())
                    .fullName(userDto.getFullName())
                    .build();
                return userRepository.save(newUser);
            });
    }
   
    
    private BookingResponseDto convertToResponseDto(UserBooking booking, String checkoutUrl) {
        return BookingResponseDto.builder()
            .bookingId(booking.getBookingId())
            .pnr(booking.getPnr())
            .trainId(booking.getTrainId())
            .journeyDate(booking.getJourneyDate())
            .totalFare(booking.getTotalFare())
            .status(booking.getStatus())
            .createdAt(booking.getCreatedAt())
            .stripeSessionId(booking.getStripeSessionId())
            .checkoutUrl(checkoutUrl)
            .user(BookingResponseDto.UserResponseDto.builder()
                .id(booking.getUser().getId())
                .username(booking.getUser().getUsername())
                .email(booking.getUser().getEmail())
                .phoneNumber(booking.getUser().getPhoneNumber())
                .fullName(booking.getUser().getFullName())
                .build())
            .passengers(booking.getPassengers().stream()
                .map(p -> BookingResponseDto.PassengerResponseDto.builder()
                    .id(p.getId())
                    .name(p.getName())
                    .age(p.getAge())
                    .gender(p.getGender())
                    .build())
                .collect(Collectors.toList()))
            .build();
    }
}