package com.example.busbooking.service;

import com.example.busbooking.entity.Booking;
import com.example.busbooking.entity.Bus;
import com.example.busbooking.repository.BookingRepository;
import com.example.busbooking.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private BusRepository busRepository;

    @Autowired
    private BookingRepository bookingRepository;

    public String bookTicket(Long busId, Booking booking) {

        Bus bus = busRepository.findById(busId).orElse(null);

        if (bus == null) {
            return "Bus not found";
        }

        if (bus.getAvailableSeats() < booking.getSeatsBooked()) {
            return "Not enough seats available";
        }

        bus.setAvailableSeats(
                bus.getAvailableSeats() - booking.getSeatsBooked());

        booking.setBus(bus);

        busRepository.save(bus);
        bookingRepository.save(booking);

        return "Ticket Booked Successfully";
    }
}
