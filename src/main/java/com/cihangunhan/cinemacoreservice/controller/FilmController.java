package com.cihangunhan.cinemacoreservice.controller;

import com.cihangunhan.cinemacoreservice.dto.FilmResponse;
import com.cihangunhan.cinemacoreservice.service.FilmService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/films")
@RequiredArgsConstructor
public class FilmController {
    private final FilmService filmService;

    @GetMapping
    public ResponseEntity<List<FilmResponse>> getAllFilms(){
        return ResponseEntity.ok(filmService.getAllFilms());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FilmResponse> getFilmById(@PathVariable Long id){
        return ResponseEntity.ok(filmService.getFilmById(id));
    }
    @GetMapping("/tmdb/{tmdbId}")
    public ResponseEntity<FilmResponse> getFilmByTmdbId(
            @PathVariable Long tmdbId){
        return ResponseEntity.ok(filmService.getFilmByTmdbId(tmdbId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<FilmResponse>> searchByTitle(
        @RequestParam String title){
        return ResponseEntity.ok(
                filmService.searchByTitle(title));
    }

    @GetMapping("/genre")
    public ResponseEntity<List<FilmResponse>> filterByGenre(
            @RequestParam String genre){
        return ResponseEntity.ok(
                filmService.filterByGenre(genre));
    }

    @PostMapping("/fetch/{tmdbId}")
    public ResponseEntity<FilmResponse> fetchAndSaveFilm(
            @PathVariable Long tmdbId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(filmService.fetchAndSaveFilm(tmdbId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFilm(
            @PathVariable Long id){
        filmService.deleteFilm(id);
        return ResponseEntity.noContent().build();
    }

}
