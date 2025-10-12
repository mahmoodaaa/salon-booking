package com.microservice.booking_service.repository;

import com.microservice.booking_service.enums.BookingStatus;
import com.microservice.booking_service.model.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findAllByBookingStatus(BookingStatus bookingStatus);

    Optional<Booking> findByIdAndBookingStatus(Long id, BookingStatus bookingStatus);

    List<Booking>findBookingByCustomerId(Long customerId);

    List<Booking>findBookingBySalonId(Long salonId);

    Set<Booking> findBookingByOfferingIds(Set<Long> offeringIds);

}
