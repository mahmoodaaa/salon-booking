package com.example.payment_service.model.entity;

import com.example.payment_service.enums.PaymentMethod;
import com.example.payment_service.enums.PaymentOrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "payments")
public class PaymentOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false )
    private Long amount;

    @Column(nullable = false )
    private String paymentLinkId;

    @Column(nullable = false )
    private Long userId;

    @Column(nullable = false )
    private Long bookingId;

    @Column(nullable = false )
    private Long salonId;

    @Column(nullable = false )
    private PaymentOrderStatus paymentStatus = PaymentOrderStatus.PENDING;

    @Column(nullable = false )
    private PaymentMethod paymentMethod;
}
