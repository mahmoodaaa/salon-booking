package com.microservice.category_service.repository;

import com.microservice.category_service.enums.CategoryStatus;
import com.microservice.category_service.model.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {


    Category findCategoryByName(String name);
    Set<Category>findCategoryBySalonId(Long salonId);
    List<Category> findAllByCategoryStatus(CategoryStatus itemStatus);
    Optional<Category> findByIdAndCategoryStatus(Long id, CategoryStatus categoryStatus);
}
