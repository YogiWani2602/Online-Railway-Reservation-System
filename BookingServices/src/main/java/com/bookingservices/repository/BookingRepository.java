package com.bookingservices.repository;

import com.bookingservices.entity.UserBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<UserBooking, Long> {
    Optional<UserBooking> findByPnr(String pnr);
    List<UserBooking> findByUserId(String userId);

}