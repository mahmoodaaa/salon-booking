package com.microservice.salon.service.model.dto.response;

import com.microservice.salon.service.enums.SalonStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class SalonDTOResponse {

    private Long id;
    private String name;
    List<String> images;
    private String email;
    private String phoneNumber;
    private String address;
    private String city;
    private Long ownerId;
    private LocalTime openTime;
    private LocalTime closeTime;
    private SalonStatus salonStatus ;

}
