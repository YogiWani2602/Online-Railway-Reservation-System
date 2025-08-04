// package com.bookingservices.mockito;

// import com.bookingservices.repository.BookingRepository;
// import com.bookingservices.service.BookingServiceImpl;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.mockito.*;

// import java.util.Optional;

// import static org.junit.jupiter.api.Assertions.*;
// import static org.mockito.Mockito.*;

// class BookingTest {

//     @InjectMocks
//     private BookingServiceImpl bookingService;

//     @Mock
//     private BookingRepository bookingRepository;

//     @BeforeEach
//     void setUp() {
//         MockitoAnnotations.openMocks(this);
//     }

// //    @Test
// //    void testGetBookingByPnr() {
// //        // Arrange
// //        String pnr = "ABC12345";
// //        UserBooking booking = new UserBooking();
// //        booking.setPnr(pnr);
// //
// //        whenRepository.findByPnr(pnr)).thenReturn(booking);
// //
// //        // Act
// //        UserBooking result = bookingService.getBookingByPnr(pnr);
// //
// //        // Assert
// //        assertNotNull(result);
// //        assertEquals(pnr, result.getPnr());
// //        verify(bookingRepository).findByPnr(pnr);
// //    }

// //    @Test
// //    void testCancelBooking_Success() {
// //        // Arrange
// //        Long bookingId = 1L;
// //        UserBooking booking = new UserBooking();
// //        booking.setId(bookingId);
// //        booking.setStatus("CONFIRMED");
// //
// //        when(bookingRepository.findById(bookingId)).thenReturn(Optional.of(booking));
// //        when(bookingRepository.save(any(UserBooking.class))).thenReturn(booking);
// //
// //        // Act
// //        bookingService.cancelBooking(bookingId);
// //
// //        // Assert
// //        assertEquals("CANCELLED", booking.getStatus());
// //        verify(bookingRepository).save(booking);
// //    }

//     @Test
//     void testCancelBooking_NotFound() {
//         // Arrange
//         Long bookingId = 99L;
//         when(bookingRepository.findById(bookingId)).thenReturn(Optional.empty());

//         // Act & Assert
//         RuntimeException exception = assertThrows(RuntimeException.class, () -> {
//             bookingService.cancelBooking(bookingId);
//         });

//         assertEquals("Booking not found with ID: 99", exception.getMessage());
//         verify(bookingRepository, never()).save(any());
//     }
// }
