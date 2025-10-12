package com.microservice.booking_service.controller;

import com.microservice.booking_service.model.dto.requset.BookingDTO;
import com.microservice.booking_service.model.dto.requset.OfferingDTO;
import com.microservice.booking_service.model.dto.requset.SalonDTO;
import com.microservice.booking_service.model.dto.requset.UserDTO;
import com.microservice.booking_service.model.dto.response.BookingResponseDTO;
import com.microservice.booking_service.model.entity.SalonReport;
import com.microservice.booking_service.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/bookings/")
public class BookingController {
    @Autowired
    private BookingService bookingService;

    @PostMapping("/create-booking")
    public ResponseEntity<BookingResponseDTO> createBooking(@RequestBody BookingDTO bookingDTO,  @RequestParam Long salonId) {

         UserDTO userDTO = new UserDTO();
         userDTO.setId(1L);
         SalonDTO salonDTO = new SalonDTO();
         salonDTO.setId(salonId);

         Set<OfferingDTO> offeringDTOSet = new HashSet<>();
       OfferingDTO offeringDTO = new OfferingDTO();
       offeringDTO.setId(1L);
       offeringDTO.setName("Hair cut-for men");
       offeringDTO.setDuration(45);
       offeringDTO.setPrice(150);

       offeringDTOSet.add(offeringDTO);

       return ResponseEntity.ok(bookingService.createBooking( bookingDTO,userDTO,salonDTO,offeringDTOSet));
    }

    @PatchMapping("/update-BookingStatus/{id}")
    public ResponseEntity<BookingResponseDTO> updateBooking(@PathVariable Long id,@RequestBody BookingDTO bookingDTO){
            return ResponseEntity.ok(bookingService.updateBooking(id,bookingDTO));
    }

    @GetMapping("get-by-BookingID")
    public ResponseEntity<List<BookingResponseDTO>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @GetMapping("get-by-id/{id}")
    public ResponseEntity<BookingResponseDTO> getBooking(@PathVariable Long id){

        return ResponseEntity.ok(bookingService.getBooking(id));

    }
    @GetMapping("get-by-customerID/{customerId}")
    public ResponseEntity<List<BookingResponseDTO>> getBookingByCustomerId(@PathVariable Long customerId){
              return ResponseEntity.ok(bookingService.getBookingByCustomerId(customerId));
    }

    @GetMapping("get-by-salonID/{salonId}")
    public ResponseEntity<List<BookingResponseDTO>> getBookingBySalonId(@PathVariable Long salonId){
       return ResponseEntity.ok(bookingService.getBookingBySalonId(salonId));
    }

   @GetMapping("slots/salon/{salonId}")
    public ResponseEntity<List<BookingResponseDTO>> getBookingByDate( @PathVariable Long salonId,@RequestParam LocalDate date)   {

        return ResponseEntity.ok(bookingService.getBookingByDate(date,salonId));
    }

    @DeleteMapping("/soft-delete/{id}")
    public ResponseEntity<BookingResponseDTO> deleteBooking(@PathVariable Long id){
            return ResponseEntity.ok(bookingService.deleteBooking(id));
    }

    @GetMapping("/report/{salonId}")
    public ResponseEntity<SalonReport> getSalonReport(@PathVariable Long salonId){
         return ResponseEntity.ok(bookingService.getSalonReport(salonId));
    }
}
