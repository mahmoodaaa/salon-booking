package com.microservice.salon.service.service;

import com.microservice.salon.service.model.dto.requset.SalonDTO;
import com.microservice.salon.service.model.dto.requset.UserDTO;
import com.microservice.salon.service.model.dto.response.SalonDTOResponse;

import java.util.List;

public interface SalonService {

     SalonDTOResponse createSalon(SalonDTO salonDTO, UserDTO userDTO);

     SalonDTOResponse updateSalon(Long id,SalonDTO salonDTO, UserDTO userDTO);

     SalonDTOResponse findSalonById(Long id);

     List<SalonDTOResponse> getAllSalons();

     SalonDTOResponse getSalonByOwnerId(Long ownerId);

     List<SalonDTOResponse>getSalonByCity(String city);
      void softDeleteSalon(Long id);

}
