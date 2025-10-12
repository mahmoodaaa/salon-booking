package com.microservice.category_service.model.dto;

import com.microservice.category_service.enums.CategoryStatus;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDTO {

    private Long id;
    private String name;
    private String image;
    private Long salonId;
    private CategoryStatus categoryStatus;



}
