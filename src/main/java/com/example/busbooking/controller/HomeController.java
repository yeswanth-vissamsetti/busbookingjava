package com.example.busbooking.controller;

import com.example.busbooking.entity.Booking;
import com.example.busbooking.entity.Bus;
import com.example.busbooking.repository.BusRepository;
import com.example.busbooking.service.BookingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private BusRepository busRepository;

    @Autowired
    private BookingService bookingService;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("buses",
                busRepository.findAll());

        return "index";
    }

    @GetMapping("/book/{id}")
    public String bookingPage(@PathVariable Long id, Model model) {

        Bus bus = busRepository.findById(id).orElse(null);

        model.addAttribute("bus", bus);
        model.addAttribute("booking", new Booking());

        return "booking";
    }

    @PostMapping("/confirm/{id}")
    public String confirmBooking(
            @PathVariable Long id,
            @ModelAttribute Booking booking,
            Model model) {

        String result = bookingService.bookTicket(id, booking);

        model.addAttribute("message", result);

        return "success";
    }
}
