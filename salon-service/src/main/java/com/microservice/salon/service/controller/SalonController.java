package com.microservice.salon.service.controller;

import com.microservice.salon.service.error.RecordNotFoundExciption;
import com.microservice.salon.service.model.dto.requset.SalonDTO;
import com.microservice.salon.service.model.dto.requset.UserDTO;
import com.microservice.salon.service.model.dto.response.SalonDTOResponse;
import com.microservice.salon.service.model.entity.Salon;
import com.microservice.salon.service.service.SalonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/salons/")
public class SalonController {

    @Autowired
    private SalonService salonService;

    @PostMapping("/add-salon")
    public ResponseEntity<SalonDTOResponse> createSalon(@RequestBody SalonDTO salonDTO) {
     UserDTO userDTO = new UserDTO();
     userDTO.setId(1L);
     return ResponseEntity.ok(salonService.createSalon(salonDTO, userDTO));

    }
    @PatchMapping("/{id}")
    public ResponseEntity<SalonDTOResponse> updateSalon(@PathVariable("id") Long salonId, @RequestBody SalonDTO salonDTO) {

        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);
        return ResponseEntity.ok(salonService.updateSalon(salonId,salonDTO, userDTO));
    }
    @GetMapping("get-salonId/{id}")
    public ResponseEntity<SalonDTOResponse> findSalonById(@PathVariable Long id) {
     return ResponseEntity.ok(salonService.findSalonById(id));
    }
    @GetMapping
    public ResponseEntity<List<SalonDTOResponse>> getAllSalons() {
        return ResponseEntity.ok(salonService.getAllSalons());
    }

    @GetMapping("get-ownerId/{ownerId}")
    public ResponseEntity<SalonDTOResponse> getSalonByOwnerId(@PathVariable Long ownerId) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);
        return ResponseEntity.ok(salonService.getSalonByOwnerId(userDTO.getId()));
    }

    @GetMapping("/search")
    public ResponseEntity<List<SalonDTOResponse>> getSalonByCity(@RequestParam String city) {
        return ResponseEntity.ok(salonService.getSalonByCity(city));

    }
    @DeleteMapping("/soft-delete")
    public ResponseEntity<Void> deleteSalon(@RequestParam Long id) {
         salonService.softDeleteSalon(id);
         return ResponseEntity.noContent().build();
    }


}
