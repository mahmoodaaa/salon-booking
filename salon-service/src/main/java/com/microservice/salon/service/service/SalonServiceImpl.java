package com.microservice.salon.service.service;

import com.microservice.salon.service.enums.SalonStatus;
import com.microservice.salon.service.error.RecordNotFoundExciption;
import com.microservice.salon.service.model.dto.requset.SalonDTO;
import com.microservice.salon.service.model.dto.requset.UserDTO;
import com.microservice.salon.service.model.dto.response.SalonDTOResponse;
import com.microservice.salon.service.model.entity.Salon;
import com.microservice.salon.service.model.mapper.SalonMapper;
import com.microservice.salon.service.repository.SalonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SalonServiceImpl implements SalonService {

    @Autowired
     private SalonRepository salonRepository;

    @Autowired
    private SalonMapper salonMapper;

    @Override
    public SalonDTOResponse createSalon(SalonDTO salonDTO, UserDTO userDTO) {
        Salon salon = salonMapper.toEntity(salonDTO);
        Salon salonSaved = salonRepository.save(salon);
        return salonMapper.toDTOResponse(salonSaved);
    }

    @Override
    public SalonDTOResponse updateSalon(Long id, SalonDTO salonDTO, UserDTO user) {

        Salon existingSalon = salonRepository.findById(id).orElse(null);
        if (salonDTO!=null && salonDTO.getOwnerId().equals(user.getId())) {
            existingSalon.setName(salonDTO.getName());
            existingSalon.setEmail(salonDTO.getEmail());
            existingSalon.setAddress(salonDTO.getAddress());
            existingSalon.setCity(salonDTO.getCity());
            existingSalon.setImages(salonDTO.getImages());
            existingSalon.setOwnerId(salonDTO.getOwnerId());
            existingSalon.setPhoneNumber(String.valueOf(salonDTO.getPhoneNumber()));
            existingSalon.setOpenTime(salonDTO.getOpenTime());
        }
        throw new RecordNotFoundExciption("Salon not found");
    }

    @Override
    public SalonDTOResponse findSalonById(Long id) {
        return salonRepository.findByIdAndSalonStatus(id, SalonStatus.ACTIVE)
                .map(salonMapper::toDTOResponse)
                .orElseThrow(() -> new RecordNotFoundExciption("Salon not found"));
    }

    @Override
    public List<SalonDTOResponse> getAllSalons() {
        return salonRepository.findAllBySalonStatus(SalonStatus.ACTIVE).stream()
                .map(salonMapper::toDTOResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SalonDTOResponse getSalonByOwnerId(Long ownerId) {
      Salon salon = salonRepository.findByOwnerId(ownerId);
      return salonMapper.toDTOResponse(salon);


    }

    @Override
    public List<SalonDTOResponse> getSalonByCity(String city) {
        List<Salon>salons =  salonRepository.searchSalons(city);
        if(salons.isEmpty()){
            throw new RecordNotFoundExciption("No City found with the name: " + city);
        }
        return salons.stream()
                .map(salonMapper::toDTOResponse).collect(Collectors.toList());
    }

    @Override
    public void softDeleteSalon(Long id) {
         Optional<Salon> salon = salonRepository.findByIdAndSalonStatus(id, SalonStatus.ACTIVE);
         if (salon.isPresent()) {

             Salon salonDeleted = salon.get();
               salonDeleted.setSalonStatus(SalonStatus.INACTIVE);
               salonRepository.save(salonDeleted);
         }
    }

}
