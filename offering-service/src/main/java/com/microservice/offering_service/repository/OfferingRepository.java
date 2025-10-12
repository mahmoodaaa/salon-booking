package com.microservice.offering_service.repository;

import com.microservice.offering_service.model.entity.Offering;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface OfferingRepository extends JpaRepository<Offering, Long> {
    
    Set<Offering> findOfferingBySalonIdAndCategoryId(Long salonId, Long categoryId);
    Set<Offering> findOfferingBySalonId(Long salonId);


}
