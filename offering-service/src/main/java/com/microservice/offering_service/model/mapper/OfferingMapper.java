package com.microservice.offering_service.model.mapper;

import com.microservice.offering_service.model.dto.requset.OfferingDTO;
import com.microservice.offering_service.model.dto.response.OfferingResponse;
import com.microservice.offering_service.model.entity.Offering;
import org.springframework.stereotype.Component;

@Component
public class OfferingMapper {

    public Offering toEntity(OfferingDTO offeringDTO) {

        return Offering.builder()
                .id(offeringDTO.getId())
                .name(offeringDTO.getName())
                .description(offeringDTO.getDescription())
                .price(offeringDTO.getPrice())
                .duration(offeringDTO.getDuration())
                .salonId(offeringDTO.getSalonId())
                .categoryId(offeringDTO.getCategoryId())
                .image(offeringDTO.getImage())
                .build();
    }

    public OfferingResponse toDTOResponse(Offering offering) {
        return OfferingResponse.builder()
                .id(offering.getId())
                .name(offering.getName())
                .description(offering.getDescription())
                .price(offering.getPrice())
                .duration(offering.getDuration())
                .salonId(offering.getSalonId())
                .categoryId(offering.getCategoryId())
                .image(offering.getImage())
                .build();
    }
}
