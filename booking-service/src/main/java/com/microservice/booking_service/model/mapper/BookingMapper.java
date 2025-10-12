package com.microservice.booking_service.model.mapper;

import com.microservice.booking_service.model.dto.requset.BookingDTO;
import com.microservice.booking_service.model.dto.response.BookingResponseDTO;
import com.microservice.booking_service.model.entity.Booking;
import org.springframework.stereotype.Component;

@Component
public class BookingMapper {


    public Booking toEntity(BookingDTO bookingDTO) {

        return Booking.builder()
                .salonId(bookingDTO.getSalonId())
                .customerId(bookingDTO.getCustomerId())
                .startTime(bookingDTO.getStartTime())
                .endTime(bookingDTO.getEndTime())
                .bookingStatus(bookingDTO.getBookingStatus())
                .totalPrice(bookingDTO.getTotalPrice())
                .build();
    }

    public BookingResponseDTO toDTOResponse(Booking booking) {
        return BookingResponseDTO.builder()
                .id(booking.getId())
                .salonId(booking.getSalonId())
                .customerId(booking.getCustomerId())
                .startTime(booking.getStartTime())
                .endTime(booking.getEndTime())
                .bookingStatus(booking.getBookingStatus())
                .totalPrice(booking.getTotalPrice())
                .build();
    }

}
