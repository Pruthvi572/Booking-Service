package com.example.bookingservice.booking.dto;


import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingDetailsPayload implements Serializable {

    private String hotelId;
    private String userId;
    private Date checkInDateAndTime;
    private Date checkOutDateAndTime;
    private int numberOfRoomsBooked;
    private double amount;
}
