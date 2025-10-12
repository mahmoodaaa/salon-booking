package com.microservice.booking_service.service;

import com.microservice.booking_service.enums.BookingStatus;
import com.microservice.booking_service.model.dto.requset.*;
import com.microservice.booking_service.model.dto.response.BookingResponseDTO;
import com.microservice.booking_service.model.entity.SalonReport;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface BookingService {


    BookingResponseDTO createBooking(BookingDTO bookingDTO, UserDTO userDTO , SalonDTO salonDTO, Set<OfferingDTO>offeringDTOS);  //create Booking
    BookingResponseDTO updateBooking(Long id, BookingDTO bookingDTO);
    List<BookingResponseDTO> getAllBookings();
    BookingResponseDTO getBooking(Long id);
    List<BookingResponseDTO> getBookingByCustomerId(Long customerId);
    List<BookingResponseDTO> getBookingBySalonId(Long salonId);
    public List<BookingResponseDTO> getBookingByDate(LocalDate date, Long salonId)   ;
    BookingResponseDTO deleteBooking(Long id);//soft
    SalonReport getSalonReport(Long salonId);

}
