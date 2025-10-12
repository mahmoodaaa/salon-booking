package com.microservice.offering_service.controller;

import com.microservice.offering_service.error.RecordNotFoundExciption;
import com.microservice.offering_service.model.dto.requset.CategoryDTO;
import com.microservice.offering_service.model.dto.requset.OfferingDTO;
import com.microservice.offering_service.model.dto.requset.SalonDTO;
import com.microservice.offering_service.model.dto.response.OfferingResponse;
import com.microservice.offering_service.model.entity.Offering;
import com.microservice.offering_service.service.OfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/offerings/")
public class OfferingController {
   @Autowired
   private OfferingService offeringService;

    @GetMapping("/get-all")
    public ResponseEntity<List<OfferingResponse>> getAllOfferings() {

     return ResponseEntity.ok(offeringService.getAllOfferings());
    }

    @GetMapping("/get-category-by-salonId/{salonId}")
    public ResponseEntity<Set<OfferingResponse>> getServiceBySalonId(@PathVariable Long salonId, @RequestParam(required = false) Long categoryId) {
      return ResponseEntity.ok(offeringService.getAllCategoryBySalonId(categoryId, salonId));
    }

    @GetMapping("/get-ids/{ids}")
    public Set<OfferingResponse> getOfferingByIds(@PathVariable Set<Long> ids) {
       return offeringService.getOfferingByIds(ids);
    }

    @GetMapping("get-by-id/{id}")
    public ResponseEntity<OfferingResponse> getOfferingById(@PathVariable Long id) {
        return ResponseEntity.ok(offeringService.getOfferingById(id));
    }

}
