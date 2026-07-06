package com.cihangunhan.cinemacoreservice.service;

import org.springframework.transaction.annotation.Transactional;
import com.cihangunhan.cinemacoreservice.dto.SeansRequest;
import com.cihangunhan.cinemacoreservice.dto.SeansResponse;
import com.cihangunhan.cinemacoreservice.entity.Film;
import com.cihangunhan.cinemacoreservice.entity.Salon;
import com.cihangunhan.cinemacoreservice.entity.Seans;
import com.cihangunhan.cinemacoreservice.exception.DuplicateResourceException;
import com.cihangunhan.cinemacoreservice.exception.ResourceNotFoundException;
import com.cihangunhan.cinemacoreservice.repository.FilmRepository;
import com.cihangunhan.cinemacoreservice.repository.SalonRepository;
import com.cihangunhan.cinemacoreservice.repository.SeansRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeansService {
    private final SeansKoltuguService seansKoltuguService;
    private final SeansRepository seansRepository;
    private final FilmRepository filmRepository;
    private final SalonRepository salonRepository;

    private Seans findById(Long id) {
        return seansRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seans", id));
    }
    @Transactional
    public SeansResponse createSeans(SeansRequest request) {
        Film film = filmRepository.findById(request.getFilmId())
                .orElseThrow(() -> new ResourceNotFoundException("Film", request.getFilmId()));

        Salon salon = salonRepository.findById(request.getSalonId())
                .orElseThrow(() -> new ResourceNotFoundException("Salon", request.getSalonId()));

        if (request.getStartTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Geçmiş tarihe seans oluşturulamaz");
        }

        if (seansRepository.existsBySalon_IdAndStartTime(
                request.getSalonId(), request.getStartTime())) {
            throw new DuplicateResourceException(
                    "Bu salonda bu saatte zaten bir seans var");
        }

        Seans seans = Seans.builder()
                .film(film)
                .salon(salon)
                .startTime(request.getStartTime())
                .price(request.getPrice())
                .build();

        Seans savedSeans = seansRepository.save(seans);
        seansKoltuguService.createSeansKoltuklari(savedSeans);
        return toResponse(savedSeans);
    }


    private SeansResponse toResponse(Seans seans) {
        SeansResponse response = new SeansResponse();
        response.setId(seans.getId());
        response.setFilmId(seans.getFilm().getId());
        response.setFilmTitle(seans.getFilm().getTitle());
        response.setSalonId(seans.getSalon().getId());
        response.setSalonName(seans.getSalon().getName());
        response.setStartTime(seans.getStartTime());
        response.setPrice(seans.getPrice());
        return response;
    }
    public List<SeansResponse> getAllSeans() {
        return seansRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    public SeansResponse getSeansById(Long id) {
        return toResponse(findById(id));
    }
    public SeansResponse updateSeans(Long id, SeansRequest request) {
        Seans seans = findById(id);

        Film film = filmRepository.findById(request.getFilmId())
                .orElseThrow(() -> new ResourceNotFoundException("Film", request.getFilmId()));

        Salon salon = salonRepository.findById(request.getSalonId())
                .orElseThrow(() -> new ResourceNotFoundException("Salon", request.getSalonId()));

        seans.setFilm(film);
        seans.setSalon(salon);
        seans.setStartTime(request.getStartTime());
        seans.setPrice(request.getPrice());

        return toResponse(seansRepository.save(seans));
    }
    public void deleteSeans(Long id) {
        findById(id);
        seansRepository.deleteById(id);
    }
    public List<SeansResponse> getSeanslarByFilm(Long filmId) {
        return seansRepository.findByFilm_Id(filmId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    }

