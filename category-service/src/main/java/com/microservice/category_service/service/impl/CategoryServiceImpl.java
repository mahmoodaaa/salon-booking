package com.microservice.category_service.service.impl;

import com.microservice.category_service.CategoryService;
import com.microservice.category_service.enums.CategoryStatus;
import com.microservice.category_service.error.RecordNotFoundExciption;
import com.microservice.category_service.model.dto.CategoryDTO;
import com.microservice.category_service.model.dto.CategoryResponseDTO;
import com.microservice.category_service.model.dto.SalonDTO;
import com.microservice.category_service.model.entity.Category;
import com.microservice.category_service.model.mapper.CategoryMapper;
import com.microservice.category_service.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private CategoryMapper categoryMapper;
    @Override
    public CategoryResponseDTO createCategory(CategoryDTO categoryDTO, SalonDTO salonDTO) {

       Category category = categoryMapper.toEntity(categoryDTO);
       Category save = categoryRepository.save(category);
       return categoryMapper.toDTOResponse(save);
    }

    @Override
    public CategoryResponseDTO updateCategory(CategoryDTO categoryDTO) {
        return null;
    }

    @Override
    public CategoryResponseDTO getCategoryId(Long id) {
        return categoryRepository.findByIdAndCategoryStatus(id,CategoryStatus.ACTIVE)
                .map(categoryMapper::toDTOResponse)
                .orElseThrow(()-> new RecordNotFoundExciption("Category not found"));
    }

    @Override
    public void deleteCategory(Long id,SalonDTO salonDTO) {
        Category category = categoryRepository.findByIdAndCategoryStatus(id,CategoryStatus.ACTIVE)
                .orElseThrow(() -> new RecordNotFoundExciption("Category id not found"));
        category.setCategoryStatus(CategoryStatus.INACTIVE);
          categoryRepository.save(category);

    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        return categoryRepository.findAllByCategoryStatus(CategoryStatus.ACTIVE)
                .stream().map(categoryMapper::toDTOResponse).toList();
    }

    @Override
    public Set<CategoryResponseDTO> getAllCategoryBySalonId(Long salonId) {
      return categoryRepository.findCategoryBySalonId(salonId).stream()
              .map(categoryMapper::toDTOResponse).collect(Collectors.toSet());
    }
}
