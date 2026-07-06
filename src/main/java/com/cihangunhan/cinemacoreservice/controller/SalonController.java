package com.cihangunhan.cinemacoreservice.controller;

import com.cihangunhan.cinemacoreservice.dto.SalonRequest;
import com.cihangunhan.cinemacoreservice.dto.SalonResponse;
import com.cihangunhan.cinemacoreservice.service.SalonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salons")
@RequiredArgsConstructor
public class SalonController {
    private final SalonService salonService;

    @GetMapping
    public ResponseEntity<List<SalonResponse>> getAllSalons(){
        return ResponseEntity.ok(salonService.getAllSalons());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalonResponse> getSalonById(@PathVariable Long id){
        return ResponseEntity.ok(salonService.getSalonById(id));}

    @PostMapping
    public ResponseEntity<SalonResponse> createSalon(
            @Valid @RequestBody SalonRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(salonService.createSalon(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalonResponse> updateSalon(
            @PathVariable Long id,
            @Valid @RequestBody SalonRequest request) {
        return ResponseEntity.ok(
                salonService.updateSalon(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSalon(
            @PathVariable Long id){
        salonService.deleteSalon(id);
        return ResponseEntity.noContent().build();
    }


}
