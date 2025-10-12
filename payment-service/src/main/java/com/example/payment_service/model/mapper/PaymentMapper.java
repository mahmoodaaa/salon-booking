package com.example.payment_service.model.mapper;

import com.example.payment_service.model.dto.requset.PaymentOrderDTO;
import com.example.payment_service.model.dto.response.PaymentOrderResponse;
import com.example.payment_service.model.entity.PaymentOrder;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {


     public PaymentOrder toEntity(PaymentOrderDTO paymentOrderDTO) {

         return PaymentOrder.builder()
                 .id(paymentOrderDTO.getId())
                 .paymentLinkId(paymentOrderDTO.getPaymentLinkId())
                 .amount(paymentOrderDTO.getAmount())
                 .bookingId(paymentOrderDTO.getBookingId())
                 .salonId(paymentOrderDTO.getSalonId())
                 .paymentMethod(paymentOrderDTO.getPaymentMethod())
                 .build();

     }

    public PaymentOrderResponse toResponse(PaymentOrder paymentOrder) {

        return PaymentOrderResponse.builder()
                .amount(paymentOrder.getAmount())
                .bookingId(paymentOrder.getBookingId())
                .salonId(paymentOrder.getSalonId())
                .paymentMethod(paymentOrder.getPaymentMethod())
                .build();


    }
}
