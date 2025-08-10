package com.example.Movie_Ticket_Booking_System.repository;

import com.example.Movie_Ticket_Booking_System.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
}
