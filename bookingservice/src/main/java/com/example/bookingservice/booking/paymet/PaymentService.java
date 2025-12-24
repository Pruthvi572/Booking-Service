package com.example.bookingservice.booking.paymet;


import com.example.bookingservice.booking.dto.PaymentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient("PAYMENT-SERVICE")
public interface PaymentService {


    @PostMapping("/payment/details")
    void makePayment(@RequestBody PaymentDTO paymentDTO);
}
