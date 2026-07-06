package com.cihangunhan.cinemacoreservice.service;

import com.cihangunhan.cinemacoreservice.dto.FilmResponse;
import com.cihangunhan.cinemacoreservice.entity.Film;
import com.cihangunhan.cinemacoreservice.exception.ResourceNotFoundException;
import com.cihangunhan.cinemacoreservice.repository.FilmRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FilmService {

    private final FilmRepository filmRepository;
    private final RestTemplate restTemplate;

    @Value("${tmdb.api.key}")
    private String tmdbApiKey;

    @Value("${tmdb.api.base-url}")
    private String tmdbBaseUrl;

    public FilmResponse fetchAndSaveFilm(Long tmdbId) {
        if (filmRepository.existsByTmdbId(tmdbId)) {
            return toResponse(filmRepository.findByTmdbId(tmdbId).get());
        }

        String url = tmdbBaseUrl + "/movie/" + tmdbId
                + "?api_key=" + tmdbApiKey + "&language=tr-TR";

        Map<String, Object> response = restTemplate.getForObject(url, Map.class);

        if (response == null) {
            throw new ResourceNotFoundException(
                    "TMDB'de film bulunamadı: " + tmdbId);
        }

        Film film = Film.builder()
                .tmdbId(tmdbId)
                .title((String) response.get("title"))
                .originalTitle((String) response.get("original_title"))
                .genre(extractGenre(response))
                .releaseDate(parseDate((String) response.get("release_date")))
                .duration((Integer) response.get("runtime"))
                .build();

        return toResponse(filmRepository.save(film));
    }

    public List<FilmResponse> getAllFilms() {
        return filmRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public FilmResponse getFilmById(Long id) {
        return toResponse(findById(id));
    }

    public FilmResponse getFilmByTmdbId(Long tmdbId) {
        return toResponse(
                filmRepository.findByTmdbId(tmdbId)
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Film", tmdbId)));
    }

    public List<FilmResponse> searchByTitle(String title) {
        return filmRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<FilmResponse> filterByGenre(String genre) {
        return filmRepository.findByGenreContainingIgnoreCase(genre)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public void deleteFilm(Long id) {
        findById(id);
        filmRepository.deleteById(id);
    }

    private Film findById(Long id) {
        return filmRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Film", id));
    }

    private String extractGenre(Map<String, Object> response) {
        List<Map<String, Object>> genres =
                (List<Map<String, Object>>) response.get("genres");
        if (genres == null || genres.isEmpty()) return null;
        return genres.stream()
                .map(g -> (String) g.get("name"))
                .collect(Collectors.joining(", "));
    }

    private LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) return null;
        return LocalDate.parse(dateStr);
    }

    private FilmResponse toResponse(Film film) {
        FilmResponse response = new FilmResponse();
        response.setId(film.getId());
        response.setTmdbId(film.getTmdbId());
        response.setTitle(film.getTitle());
        response.setOriginalTitle(film.getOriginalTitle());
        response.setGenre(film.getGenre());
        response.setReleaseDate(film.getReleaseDate());
        response.setDuration(film.getDuration());
        return response;
    }
}