package com.bookingservices.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "bookings")
@Getter	
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserBooking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long bookingId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@Column(name = "user_identifier")
	private String userId;

	@NotBlank(message = "Train ID cannot be blank")
	private String trainId;

	// Denormalized fields for easier querying
	private String trainName;
	private String source;
	private String destination;

	@FutureOrPresent(message = "Journey date must be in the present or future")
	private LocalDate journeyDate;

	@NotBlank(message = "Status cannot be blank")
	private String status = "PENDING";

	@Positive(message = "Total fare must be a positive number")
	private Double totalFare;

	private String pnr;
	
	private String stripePaymentIntentId;
	
	private String stripeSessionId;
	
	@CreationTimestamp
	private LocalDateTime createdAt;

	@OneToMany(mappedBy = "booking", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonManagedReference
	private List<Passenger> passengers;
}
