package com.microservice.category_service.model.entity;

import com.microservice.category_service.enums.CategoryStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "category")
public class Category {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

  @Column(nullable = false )
    private String name;

    private String image;
  @Column(nullable = false )
    private Long salonId;

    private CategoryStatus categoryStatus = CategoryStatus.ACTIVE;



}
