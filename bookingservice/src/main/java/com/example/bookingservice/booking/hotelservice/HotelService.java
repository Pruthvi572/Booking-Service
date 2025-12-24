package com.example.bookingservice.booking.hotelservice;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient("HOTEL-SERVICE")
public interface HotelService {


    @GetMapping("/hotel/rooms/check")
    int checkRoomsAvailability(@RequestParam String hotelId);


    @PutMapping("/hotel/rooms/update")
    void updateAvailableRooms(@RequestParam("hotelId") String hotelId, @RequestParam("bookedRooms") int bookedRooms);
}
