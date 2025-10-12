package com.microservice.salon.service.model.entity;

import com.microservice.salon.service.enums.SalonStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalTime;
import java.util.List;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "salons")
public class Salon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false )
    private String name;


    @Column(nullable = false )
    private String email;

    @Column(nullable = false )
    private String phoneNumber;

    @Column(nullable = false )
    private String address;

    @Column(nullable = false )
    private String city;

    @Column(nullable = false )
    private Long ownerId;

    @Column(nullable = false )
    private LocalTime openTime;

    @Column(nullable = false )
    private LocalTime closeTime;

    @ElementCollection
    List<String>images;
    @Enumerated(EnumType.STRING)  // Adding Enum for status
    @Column(nullable = false)
    private SalonStatus salonStatus = SalonStatus.ACTIVE;

}
