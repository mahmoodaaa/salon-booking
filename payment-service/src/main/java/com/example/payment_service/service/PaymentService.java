package com.example.payment_service.service;

import com.example.payment_service.enums.PaymentMethod;
import com.example.payment_service.model.dto.requset.BookingDTO;
import com.example.payment_service.model.dto.requset.SalonDTO;
import com.example.payment_service.model.dto.requset.UserDTO;
import com.example.payment_service.model.dto.response.PaymentLinkResponse;
import com.example.payment_service.model.dto.response.PaymentOrderResponse;
import com.example.payment_service.model.entity.PaymentOrder;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;

import java.util.List;

public interface PaymentService {

 PaymentLinkResponse createOrder(UserDTO userDTO, BookingDTO bookingDTO, PaymentMethod paymentMethod) throws RazorpayException, StripeException;

  PaymentOrderResponse getPaymentOrderById(Long id);

  List<PaymentOrderResponse> getPaymentOrderByPaymentId(String paymentId);

 PaymentLink createRazorPaymentLink(UserDTO userDTO, Long amount, Long orderId) throws RazorpayException;

  String createStripePaymentLink(UserDTO userDTO, Long amount, Long orderId) throws StripeException;

}
