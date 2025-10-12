package com.microservice.offering_service.service;

import com.microservice.offering_service.error.RecordNotFoundExciption;
import com.microservice.offering_service.model.dto.requset.CategoryDTO;
import com.microservice.offering_service.model.dto.requset.OfferingDTO;
import com.microservice.offering_service.model.dto.requset.SalonDTO;
import com.microservice.offering_service.model.dto.response.OfferingResponse;
import com.microservice.offering_service.model.entity.Offering;
import com.microservice.offering_service.model.mapper.OfferingMapper;
import com.microservice.offering_service.repository.OfferingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class OfferingServiceImpl implements OfferingService {

    @Autowired
    private OfferingRepository offeringRepository;
    @Autowired
    private OfferingMapper offeringMapper;


    @Override
    public OfferingResponse createOffering(OfferingDTO offeringDTO,SalonDTO salonDTO,CategoryDTO categoryDTO) {

        Offering offering = offeringMapper.toEntity(offeringDTO);
        Offering save = offeringRepository.save(offering);
        return offeringMapper.toDTOResponse(save);
    }

    @Override
    public OfferingResponse updateOffering(Long id, OfferingDTO offeringDTO) {

        Offering offering = offeringRepository.findById(id).orElse(null);
    if(offering == null) {

        throw new RecordNotFoundExciption("Offering-service not found with id: " + id);
    }
    offering.setName(offeringDTO.getName());
    offering.setDescription(offeringDTO.getDescription());
      offering.setDuration(offeringDTO.getDuration());
      offering.setPrice(offeringDTO.getPrice());
      offering.setImage(offeringDTO.getImage());

      return offeringMapper.toDTOResponse(offeringRepository.save(offering));

    }

    @Override
    public List<OfferingResponse> getAllOfferings() {
        return offeringRepository.findAll().stream()
                .map(offeringMapper::toDTOResponse)
                .collect(Collectors.toList());
    }
    

    @Override
    public Set<OfferingResponse> getAllCategoryBySalonId(Long salonId, Long categoryId) {
        Set<Offering> offering = offeringRepository.findOfferingBySalonId(salonId);
         if(categoryId != null ) {
             offering = offering.stream().filter(offeringService -> offeringService.getCategoryId() != null &&
                     offeringService.getCategoryId().equals(categoryId)).collect(Collectors.toSet());

         }

             return offering.stream().map(offeringMapper::toDTOResponse).collect(Collectors.toSet());
    }

    @Override
    public Set<OfferingResponse> getOfferingByIds(Set<Long> id) {
        return offeringRepository.findAllById(id).
                stream().map(offeringMapper::toDTOResponse)
                .collect(Collectors.toSet());

    }

    @Override
    public OfferingResponse getOfferingById(Long id) {
        return offeringRepository.findById(id)
                .map(offeringMapper::toDTOResponse)
                .orElseThrow(()-> new RecordNotFoundExciption("Offering-Service not found"));

    }
}
