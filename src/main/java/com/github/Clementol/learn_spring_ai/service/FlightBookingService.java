package com.github.Clementol.learn_spring_ai.service;

import com.github.Clementol.learn_spring_ai.entity.BookingStatus;
import com.github.Clementol.learn_spring_ai.entity.FlightBooking;
import com.github.Clementol.learn_spring_ai.repository.FlightBookingRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FlightBookingService {
    private final FlightBookingRepository flightBookingRepository;

    public FlightBooking createBooking(String userId, String destination, Instant departureTime) {
        boolean exist = flightBookingRepository.existsByUserIdAndDestinationAndDepartureTime(
                userId, destination, departureTime
        );
        if (exist) {
            throw new IllegalArgumentException(
                    "You already have a booking to " + destination + "on that date."
            );
        }

        FlightBooking booking = FlightBooking.builder()
                .userId(userId)
                .destination(destination)
                .departureTime(departureTime)
                .bookingStatus(BookingStatus.CONFIRMED)
                .build();
        return flightBookingRepository.save(booking);
    }

    public List<FlightBooking> getUserBookings(String userId) {
        return flightBookingRepository.findByUserIdOrderByDepartureTimeDesc(userId);
    }

    public FlightBooking updateBookingStatus(Long bookingId, String userId, BookingStatus bookingStatus) {
        FlightBooking booking = flightBookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException(("Booking not found")));

        if (!booking.getUserId().equals(userId)) {
            throw new IllegalArgumentException("You can only modify your own bookings");
        }

        booking.setBookingStatus(bookingStatus);
        return flightBookingRepository.save(booking);
    }
}
