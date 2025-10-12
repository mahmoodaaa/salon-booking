package com.microservice.salon.service.model.mapper;

import com.microservice.salon.service.model.dto.requset.SalonDTO;
import com.microservice.salon.service.model.dto.response.SalonDTOResponse;
import com.microservice.salon.service.model.entity.Salon;
import org.springframework.stereotype.Component;

@Component
public class SalonMapper {

  public Salon toEntity(SalonDTO salonDTO) {

     return Salon.builder()
             .id(salonDTO.getId())
             .ownerId(salonDTO.getOwnerId())
             .name(salonDTO.getName())
             .email(salonDTO.getEmail())
             .city(salonDTO.getCity())
             .address(salonDTO.getAddress())
             .images(salonDTO.getImages())
             .phoneNumber(String.valueOf(salonDTO.getPhoneNumber()))
             .openTime(salonDTO.getOpenTime())
             .closeTime(salonDTO.getCloseTime())
             .salonStatus(salonDTO.getSalonStatus())
             .build();
 }

  public SalonDTOResponse toDTOResponse(Salon salon) {
      return SalonDTOResponse.builder()
              .id(salon.getId())
              .ownerId(salon.getOwnerId())
              .name(salon.getName())
              .email(salon.getEmail())
              .city(salon.getCity())
              .address(salon.getAddress())
              .images(salon.getImages())
              .phoneNumber(String.valueOf(salon.getPhoneNumber()))
              .openTime(salon.getOpenTime())
              .closeTime(salon.getCloseTime())
              .salonStatus(salon.getSalonStatus())
              .build();
  }


}
