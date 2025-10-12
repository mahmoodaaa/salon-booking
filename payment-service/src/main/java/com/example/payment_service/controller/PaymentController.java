package com.example.payment_service.controller;

import com.example.payment_service.enums.PaymentMethod;
import com.example.payment_service.error.RecordNotFoundExciption;
import com.example.payment_service.model.dto.requset.BookingDTO;
import com.example.payment_service.model.dto.response.PaymentLinkResponse;
import com.example.payment_service.model.dto.response.PaymentOrderResponse;
import com.example.payment_service.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments/")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;


    public ResponseEntity<PaymentLinkResponse> createPaymentLink(@RequestBody BookingDTO bookingDTO,@RequestParam PaymentMethod paymentMethod) {


        return null;
    }

@GetMapping("/get-id/{id}")
    public ResponseEntity<PaymentOrderResponse> getPaymentOrderById(@PathVariable Long id) {
        return ResponseEntity.ok().body(paymentService.getPaymentOrderById(id));
    }


    public List<PaymentOrderResponse> getPaymentOrderByPaymentId(String paymentId){


        return List.of();
    }


}
