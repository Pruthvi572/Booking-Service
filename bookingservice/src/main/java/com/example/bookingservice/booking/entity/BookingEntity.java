package com.example.bookingservice.booking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Table(name = "booking_details")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "bookingid", length = 255)
    private String bookingId;


    @Column(name = "hotelid", length = 255, nullable = false)
    private String hotelId;

    @Column(name = "userid", nullable = false)
    private String userId;

    @Column(name = "checkindateandtime")
    private Date checkInDateAndTime;

    @Column(name = "checkoutdateandtime")
    private Date checkOutDateAndTime;

    @Column(name = "numberofroomsbooked")
    private int numberOfRoomsBooked;
}
