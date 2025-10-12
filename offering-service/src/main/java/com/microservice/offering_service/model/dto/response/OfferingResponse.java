package com.microservice.offering_service.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OfferingResponse {

    private Long id;
    private String name;
    private String description;
    private String price;
    private String duration;
    private Long salonId;
    private Long categoryId;
    private String image;

}
