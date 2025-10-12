package com.example.payment_service.model.dto.response;

import com.example.payment_service.enums.PaymentMethod;
import com.example.payment_service.enums.PaymentOrderStatus;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentOrderResponse {

    private Long id;
    private Long amount;
    private String paymentLinkId;
    private Long userId;
    private Long bookingId;
    private Long salonId;
    private PaymentOrderStatus paymentStatus;
    private PaymentMethod paymentMethod;
}
