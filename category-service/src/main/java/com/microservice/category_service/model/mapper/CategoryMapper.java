package com.microservice.category_service.model.mapper;

import com.microservice.category_service.model.dto.CategoryDTO;
import com.microservice.category_service.model.dto.CategoryResponseDTO;
import com.microservice.category_service.model.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryDTO categoryDTO) {

        return Category.builder()
                .id(categoryDTO.getId())
                .name(categoryDTO.getName())
                .salonId(categoryDTO.getSalonId())
                .image(categoryDTO.getImage())
                .categoryStatus(categoryDTO.getCategoryStatus())
                .build();
    }

    public CategoryResponseDTO toDTOResponse(Category category) {
        return CategoryResponseDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .image(category.getImage())
                .salonId(category.getSalonId())
                .categoryStatus(category.getCategoryStatus())
                .build();
    }
}
