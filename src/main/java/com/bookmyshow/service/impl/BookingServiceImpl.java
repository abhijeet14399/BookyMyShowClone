package com.bookmyshow.service.impl;
import com.bookmyshow.entity.Booking;
import com.bookmyshow.entity.Ticket;
import com.bookmyshow.repository.BookingRepository;
import com.bookmyshow.repository.TicketRepository;
import com.bookmyshow.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.print.Book;
import java.util.List;
import java.util.Optional;
@Service
public class BookingServiceImpl implements BookingService {
    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TicketRepository ticketRepository;
    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    @Override
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }
    @Transactional
    @Override
    public Booking createBooking(Booking booking) {

        return bookingRepository.save(booking);
    }

    @Override
    public Booking updateBooking(Long id, Booking booking) {
        booking.setId(id);
        return bookingRepository.save(booking);
    }
    @Override
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}
