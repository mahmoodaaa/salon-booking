package com.microservice.offering_service.controller;

import com.microservice.offering_service.model.dto.requset.CategoryDTO;
import com.microservice.offering_service.model.dto.requset.OfferingDTO;
import com.microservice.offering_service.model.dto.requset.SalonDTO;
import com.microservice.offering_service.model.dto.response.OfferingResponse;
import com.microservice.offering_service.service.OfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/salon-offerings/")
public class SalonOfferingController {

    @Autowired
    private OfferingService offeringService;

    @PostMapping("/add-offering")
    public ResponseEntity<OfferingResponse> createOffering(@RequestBody OfferingDTO offeringDTO) {
        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);

        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.setId(1L);

        return ResponseEntity.ok(offeringService.createOffering(offeringDTO,salonDTO,categoryDTO));
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<OfferingResponse> updateOffering(@PathVariable Long id, @RequestBody OfferingDTO offeringDTO) {
        return ResponseEntity.ok(offeringService.updateOffering(id,offeringDTO));
    }
}
