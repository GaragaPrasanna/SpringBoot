package com.example.Movie_Ticket_Booking_System.service;

import com.example.Movie_Ticket_Booking_System.model.Booking;
import com.example.Movie_Ticket_Booking_System.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    public Booking updateBooking(Long id, Booking updatedBooking) {
        return bookingRepository.findById(id)
            .map(booking -> {
                booking.setBookingDate(updatedBooking.getBookingDate());
                booking.setSeats(updatedBooking.getSeats());
                booking.setMovie(updatedBooking.getMovie());
                booking.setTheater(updatedBooking.getTheater());
                booking.setCustomer(updatedBooking.getCustomer());
                return bookingRepository.save(booking);
            }).orElse(null);
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}
