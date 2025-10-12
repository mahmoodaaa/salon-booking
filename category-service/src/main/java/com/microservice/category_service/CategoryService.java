package com.microservice.category_service;

import com.microservice.category_service.model.dto.CategoryDTO;
import com.microservice.category_service.model.dto.CategoryResponseDTO;
import com.microservice.category_service.model.dto.SalonDTO;

import java.util.List;
import java.util.Set;

public interface CategoryService {

    CategoryResponseDTO createCategory(CategoryDTO categoryDTO, SalonDTO salonDTO);
    CategoryResponseDTO updateCategory(CategoryDTO categoryDTO);
    CategoryResponseDTO getCategoryId(Long categoryId);
    void deleteCategory(Long categoryId,SalonDTO salonDTO);
    List<CategoryResponseDTO> getAllCategories();
    Set<CategoryResponseDTO> getAllCategoryBySalonId(Long salonId);


}
