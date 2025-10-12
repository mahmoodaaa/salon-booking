package com.microservice.offering_service.service;

import com.microservice.offering_service.model.dto.requset.CategoryDTO;
import com.microservice.offering_service.model.dto.requset.OfferingDTO;
import com.microservice.offering_service.model.dto.requset.SalonDTO;
import com.microservice.offering_service.model.dto.response.OfferingResponse;

import java.util.List;
import java.util.Set;

public interface OfferingService {

    public OfferingResponse createOffering(OfferingDTO offeringDTO,SalonDTO salonDTO,CategoryDTO categoryDTO)  ;
    OfferingResponse updateOffering(Long id,OfferingDTO offeringDTO);
    List<OfferingResponse> getAllOfferings();
    Set<OfferingResponse> getAllCategoryBySalonId(Long salonId,Long categoryId);
    Set<OfferingResponse>getOfferingByIds(Set<Long> id);
    OfferingResponse getOfferingById(Long id);
}
