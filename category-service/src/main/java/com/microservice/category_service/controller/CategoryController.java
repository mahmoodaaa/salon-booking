package com.microservice.category_service.controller;

import com.microservice.category_service.CategoryService;
import com.microservice.category_service.enums.CategoryStatus;
import com.microservice.category_service.error.RecordNotFoundExciption;
import com.microservice.category_service.model.dto.CategoryDTO;
import com.microservice.category_service.model.dto.CategoryResponseDTO;
import com.microservice.category_service.model.dto.SalonDTO;
import com.microservice.category_service.model.entity.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;
@PostMapping("/add-category")
    public ResponseEntity<CategoryResponseDTO> createCategory(@RequestBody CategoryDTO categoryDTO) {
    SalonDTO salonDTO = new SalonDTO();
    salonDTO.setId(1L);

        return new ResponseEntity<>(categoryService.createCategory(categoryDTO,salonDTO), HttpStatus.CREATED);
    }
   @GetMapping("get-id/{id}")
    public ResponseEntity<CategoryResponseDTO> getCategoryId(@PathVariable Long id) {
       return new ResponseEntity<>(categoryService.getCategoryId(id), HttpStatus.OK);
    }
    @DeleteMapping("soft-delete/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);
      categoryService.deleteCategory(id,salonDTO);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }
    @GetMapping("get-salonId/{salonId}")
    public ResponseEntity<Set<CategoryResponseDTO>> getAllCategoryBySalonId(@PathVariable Long salonId) {
        return  ResponseEntity.ok(categoryService.getAllCategoryBySalonId(salonId));
    }

}
