package com.example.bookingservice.booking.controller;

import com.example.bookingservice.booking.dto.BookingDetailsPayload;
import com.example.bookingservice.booking.entity.BookingEntity;
import com.example.bookingservice.booking.repository.BookingRepository;
import com.example.bookingservice.booking.service.BookingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.example.bookingservice.booking.constants.EndpointConstants.Booking;

@RestController
@Slf4j
public class BookingController {


    private final BookingService bookingService;
    private final BookingRepository bookingRepository;

    @Autowired
    public BookingController(BookingService bookingService, BookingRepository bookingRepository) {
        this.bookingService = bookingService;
        this.bookingRepository = bookingRepository;
    }


    @PostMapping(Booking)
    public ResponseEntity<String> createbooking(@RequestBody BookingDetailsPayload bookingDetailsPayload) {
        log.info("Saving Booking Deatils");
        try {
            bookingService.createBooking(bookingDetailsPayload);
            return new ResponseEntity<>("Booked SucessFully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(Booking)
    public ResponseEntity<List<BookingEntity>> getBookedList() {
        log.info("Fetching all Booked List");
        try {
            List<BookingEntity> data = bookingRepository.findAll();
            return new ResponseEntity<>(data, HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
