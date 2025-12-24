package com.example.bookingservice.booking.service;

import com.example.bookingservice.booking.dto.BookingDetailsPayload;

public interface BookingService {

    void createBooking(BookingDetailsPayload bookingDetailsPayload);
}
