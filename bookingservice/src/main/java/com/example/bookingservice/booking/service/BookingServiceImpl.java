package com.example.bookingservice.booking.service;


import com.example.bookingservice.booking.dto.BookingDetailsPayload;
import com.example.bookingservice.booking.dto.PaymentDTO;
import com.example.bookingservice.booking.entity.BookingEntity;
import com.example.bookingservice.booking.hotelservice.HotelService;
import com.example.bookingservice.booking.paymet.PaymentService;
import com.example.bookingservice.booking.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingServiceImpl implements BookingService{


    private final BookingRepository bookingRepository;
    private final HotelService hotelService;
    private final PaymentService paymentService;

    public BookingServiceImpl(BookingRepository bookingRepository, HotelService hotelService, PaymentService paymentService) {
        this.bookingRepository = bookingRepository;
        this.hotelService = hotelService;
        this.paymentService = paymentService;
    }


    @Override
    @Transactional
    public void createBooking(BookingDetailsPayload bookingDetailsPayload) {
        if (bookingDetailsPayload.getCheckOutDateAndTime().before(bookingDetailsPayload.getCheckInDateAndTime())) {
            throw new IllegalArgumentException("Check-out date must be after check-in date.");
        }
        int availableRooms = hotelService.checkRoomsAvailability(bookingDetailsPayload.getHotelId());
        if (availableRooms < bookingDetailsPayload.getNumberOfRoomsBooked()) {
            throw new RuntimeException("Not enough rooms available. Available rooms: " + availableRooms);
        }
        BookingEntity booking = new BookingEntity();
        booking.setHotelId(bookingDetailsPayload.getHotelId());
        booking.setUserId(bookingDetailsPayload.getUserId());
        booking.setCheckInDateAndTime(bookingDetailsPayload.getCheckInDateAndTime());
        booking.setCheckOutDateAndTime(bookingDetailsPayload.getCheckOutDateAndTime());
        booking.setNumberOfRoomsBooked(bookingDetailsPayload.getNumberOfRoomsBooked());
        bookingRepository.save(booking);
        PaymentDTO paymentDTO =new PaymentDTO();
        paymentDTO.setBookingId(booking.getBookingId());
        paymentDTO.setUserId(bookingDetailsPayload.getUserId());
        paymentDTO.setAmount(bookingDetailsPayload.getAmount());
        paymentService.makePayment(paymentDTO);
        hotelService.updateAvailableRooms(bookingDetailsPayload.getHotelId(), bookingDetailsPayload.getNumberOfRoomsBooked());
    }


}
