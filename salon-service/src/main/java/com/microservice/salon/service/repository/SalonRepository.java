package com.microservice.salon.service.repository;

import com.microservice.salon.service.enums.SalonStatus;
import com.microservice.salon.service.model.entity.Salon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SalonRepository extends JpaRepository<Salon, Long> {

  Salon findByName(String name);
  Salon findByOwnerId(Long ownerId);

  @Query("SELECT s from Salon s where " + "lower(s.city) like lower(concat('%', :keyword, '%') )OR "+
                                          "lower(s.name) like lower(concat('%', :keyword, '%') )OR " +
                                          "lower(s.address) like lower(concat('%', :keyword, '%') )" )
  List<Salon>searchSalons(@Param("keyword") String keyword);

  List<Salon> findAllBySalonStatus(SalonStatus salonStatus);
  Optional<Salon> findByIdAndSalonStatus(Long id, SalonStatus salonStatus);


}
