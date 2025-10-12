package com.microservice.booking_service.service.impl;

import com.microservice.booking_service.enums.BookingStatus;
import com.microservice.booking_service.error.RecordNotFoundExciption;
import com.microservice.booking_service.model.dto.requset.BookingDTO;
import com.microservice.booking_service.model.dto.requset.OfferingDTO;
import com.microservice.booking_service.model.dto.requset.SalonDTO;
import com.microservice.booking_service.model.dto.requset.UserDTO;
import com.microservice.booking_service.model.dto.response.BookingResponseDTO;
import com.microservice.booking_service.model.entity.Booking;
import com.microservice.booking_service.model.entity.SalonReport;
import com.microservice.booking_service.model.mapper.BookingMapper;
import com.microservice.booking_service.repository.BookingRepository;
import com.microservice.booking_service.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Schedules;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {
    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private BookingMapper bookingMapper;

    @Override
    public BookingResponseDTO createBooking(BookingDTO bookingDTO, UserDTO userDTO, SalonDTO salonDTO, Set<OfferingDTO> offeringDTOS) {

        int totalDuration = offeringDTOS.stream().mapToInt(OfferingDTO::getDuration).
                sum();
        LocalDateTime startBooking = bookingDTO.getStartTime();
        LocalDateTime endBooking = startBooking.plusMinutes(totalDuration);

        boolean isAvailable = isTimeSlotAvailable(salonDTO, startBooking, endBooking);
        int totalPrice = offeringDTOS.stream()
                .mapToInt(OfferingDTO::getPrice).sum();

        Set<Long> idList = offeringDTOS.stream()
                .map(OfferingDTO::getId)
                .collect(Collectors.toSet());

        Booking booking = new Booking();
        booking.setSalonId(salonDTO.getId());
        booking.setOfferingIds(idList);
        booking.setCustomerId(userDTO.getId());
        booking.setBookingStatus(BookingStatus.PENDING);
        booking.setStartTime(startBooking);
        booking.setEndTime(endBooking);

        return bookingMapper.toDTOResponse(bookingRepository.save(booking));
    }

    public Boolean isTimeSlotAvailable(SalonDTO salonDTO, LocalDateTime bookingStartTime, LocalDateTime bookingEndTime) {

        List<BookingResponseDTO> exitingBookings = getBookingBySalonId(salonDTO.getId());

        LocalDateTime salonOpenTime = salonDTO.getOpenTime().atDate(bookingStartTime.toLocalDate());//convert LocalTime to LocalTimeDate
        LocalDateTime salonCloseTime = salonDTO.getCloseTime().atDate(bookingEndTime.toLocalDate());//convert LocalTime to LocalTimeDate

        if (bookingStartTime.isBefore(salonOpenTime) || bookingEndTime.isAfter(salonCloseTime)) {
            throw new RecordNotFoundExciption(" Booking start time must with in working Hours ");
        }

        for (BookingResponseDTO exitingBooking : exitingBookings) {
            LocalDateTime exitBookingStartTime = exitingBooking.getStartTime();
            LocalDateTime exitBookingEndTime = exitingBooking.getEndTime();

            if (bookingStartTime.isBefore(exitBookingEndTime) && bookingEndTime.isAfter(exitBookingStartTime)) {

                throw new RecordNotFoundExciption("slot not available,choose different time ");
            }

            if (bookingStartTime.isEqual(exitBookingEndTime) || bookingEndTime.isEqual(exitBookingStartTime)) {

                throw new RecordNotFoundExciption("slot not available,choose different time ");
            }
        }
        return true;
    }

    @Override
    public BookingResponseDTO updateBooking(Long id, BookingDTO bookingDTO) {
        Booking booking = bookingRepository.findByIdAndBookingStatus(id, BookingStatus.PENDING)
                .orElseThrow(() -> new RecordNotFoundExciption("Booking not found"));

        booking.setBookingStatus(bookingDTO.getBookingStatus());

        return bookingMapper.toDTOResponse(bookingRepository.save(booking));
    }

    @Override
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAllByBookingStatus(BookingStatus.PENDING).stream()
                .map(bookingMapper::toDTOResponse).collect(Collectors.toList());
    }

    @Override
    public BookingResponseDTO getBooking(Long id) {
        return bookingRepository.findByIdAndBookingStatus(id, BookingStatus.PENDING)
                .map(bookingMapper::toDTOResponse)
                .orElseThrow(() -> new RecordNotFoundExciption("Booking not found with id: " + id));
    }

    @Override
    public List<BookingResponseDTO> getBookingByCustomerId(Long customerId) {
        return bookingRepository.findBookingByCustomerId(customerId).stream()
                .map(bookingMapper::toDTOResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<BookingResponseDTO> getBookingBySalonId(Long salonId) {
        return bookingRepository.findBookingBySalonId(salonId).stream()
                .map(bookingMapper::toDTOResponse)
                .collect(Collectors.toList());
    }
    @Override
    public List<BookingResponseDTO> getBookingByDate(LocalDate date, Long salonId) {

        List<BookingResponseDTO> allBookings = getBookingBySalonId(salonId);

        if (date == null) {

            return allBookings;
        }
        return allBookings.stream().filter(booking -> isSameDate(booking.getStartTime(), date) ||
                        isSameDate(booking.getEndTime(), date))
                .collect(Collectors.toList());


    }

    private boolean isSameDate(LocalDateTime dateTime,LocalDate date) {

        return dateTime.toLocalDate().equals(date);
    }

    @Override
    public BookingResponseDTO deleteBooking(Long id) {
        Booking booking = bookingRepository.findByIdAndBookingStatus(id,BookingStatus.PENDING)
                .orElseThrow(()->new RecordNotFoundExciption("Booking not found"));
        booking.setBookingStatus(BookingStatus.CANCELLED);
        return bookingMapper.toDTOResponse(bookingRepository.save(booking));
    }

    @Override
    public SalonReport getSalonReport(Long salonId) {

        List<BookingResponseDTO>bookings = getBookingBySalonId(salonId);

        Double totalEarnings = bookings.stream().mapToDouble(BookingResponseDTO::getTotalPrice)
                .sum();
        Integer totalBooking = bookings.size();
        List<BookingResponseDTO>cancelledBookings = bookings.stream()
                .filter(booking->booking.getBookingStatus().equals(BookingStatus.CANCELLED))
                .collect(Collectors.toList());

        Double totalRefund = cancelledBookings.stream().mapToDouble(BookingResponseDTO::getTotalPrice)
                .sum();

        SalonReport salonReport = new SalonReport();
        salonReport.setSalonId(salonId);
        salonReport.setTotalEarnings(totalEarnings);
        salonReport.setTotalBookings(totalBooking);
        salonReport.setCanceledBookings(cancelledBookings.size());
        salonReport.setTotalRefund(totalRefund);
        salonReport.setTotalBookings(totalBooking);

         return salonReport;

    }
}
