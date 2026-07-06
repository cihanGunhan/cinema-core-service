package com.cihangunhan.cinemacoreservice.controller;


import com.cihangunhan.cinemacoreservice.dto.*;
import com.cihangunhan.cinemacoreservice.service.SeansService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seanslar")
@RequiredArgsConstructor

public class SeansController {
    private final SeansService seansService;

    @GetMapping
    public ResponseEntity<List<SeansResponse>> getAllSeans() {
        return ResponseEntity.ok(seansService.getAllSeans());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SeansResponse> getSeansById(@PathVariable Long id) {
        return ResponseEntity.ok(seansService.getSeansById(id));
    }

    @GetMapping("/film/{filmId}")
    public ResponseEntity<List<SeansResponse>> getSeanslarByFilm(
            @PathVariable Long filmId) {
        return ResponseEntity.ok(seansService.getSeanslarByFilm(filmId));
    }

    @PostMapping
    public ResponseEntity<SeansResponse> createSeans(
            @Valid @RequestBody SeansRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(seansService.createSeans(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SeansResponse> updateSeans(
            @PathVariable Long id,
            @Valid @RequestBody SeansRequest request) {
        return ResponseEntity.ok(
                seansService.updateSeans(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeans(
            @PathVariable Long id){
        seansService.deleteSeans(id);
        return ResponseEntity.noContent().build();
    }
}
