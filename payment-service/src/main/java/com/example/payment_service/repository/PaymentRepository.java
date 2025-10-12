package com.example.payment_service.repository;

import com.example.payment_service.model.dto.response.PaymentLinkResponse;
import com.example.payment_service.model.entity.PaymentOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentOrder,Long> {

 List<PaymentOrder> findByPaymentLinkId(String id);
}
