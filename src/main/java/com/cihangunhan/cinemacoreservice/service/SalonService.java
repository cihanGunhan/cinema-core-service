package com.cihangunhan.cinemacoreservice.service;

import com.cihangunhan.cinemacoreservice.entity.Koltuk;
import com.cihangunhan.cinemacoreservice.exception.DuplicateResourceException;
import com.cihangunhan.cinemacoreservice.dto.SalonRequest;
import com.cihangunhan.cinemacoreservice.dto.SalonResponse;
import com.cihangunhan.cinemacoreservice.entity.Salon;
import com.cihangunhan.cinemacoreservice.exception.ResourceNotFoundException;
import com.cihangunhan.cinemacoreservice.repository.KoltukRepository;
import com.cihangunhan.cinemacoreservice.repository.SalonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SalonService {
    private final SalonRepository salonRepository;
    private final KoltukRepository koltukRepository;



    private Salon findById(Long id) {
        return salonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Salon", id));
    }

    public SalonResponse createSalon(SalonRequest request) {
        if (salonRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException(
                    "Bu isimde salon zaten var: " + request.getName());
        }

        Salon salon = Salon.builder()
                .name(request.getName())
                .capacity(request.getCapacity())
                .build();

        Salon savedSalon = salonRepository.save(salon);

        // Kapasiteye göre koltukları otomatik oluştur
        for (int i = 1; i <= request.getCapacity(); i++) {
            Koltuk koltuk = Koltuk.builder()
                    .seatNumber(i)
                    .row(String.valueOf((char) ('A' + (i - 1) / 10)))
                    .salon(savedSalon)
                    .build();
            koltukRepository.save(koltuk);
        }

        return toResponse(savedSalon);
    }

    public SalonResponse updateSalon(Long id,
                                           SalonRequest request) {
        Salon salon = findById(id);
        salon.setName(request.getName());
       salon.setCapacity(request.getCapacity());
        return toResponse(salonRepository.save(salon));
    }

    public void deleteSalon(Long id) {
        findById(id);
        salonRepository.deleteById(id);
    }

    public List<SalonResponse> getAllSalons() {
        return salonRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    public SalonResponse getSalonById(Long id) {
        return toResponse(findById(id));
    }
    private SalonResponse toResponse(Salon salon) {
        SalonResponse response = new SalonResponse();
        response.setId(salon.getId());
        response.setName(salon.getName());
        response.setCapacity(salon.getCapacity());
        return response;
    }

}
