package com.microservice.offering_service.model.entity;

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
@Table(name = "offerings")
public class Offering {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false )
      private String name;
    @Column(nullable = false )
    private String description;

    @Column(nullable = false )
    private String price;

    @Column(nullable = false )
    private String duration;

    @Column(nullable = false )
    private Long salonId;

    @Column(nullable = false )
    private Long categoryId;

    @Column(nullable = false )
    private String image;



}
