package com.cihangunhan.cinemacoreservice.service;
import com.cihangunhan.cinemacoreservice.repository.KoltukRepository;
import com.cihangunhan.cinemacoreservice.repository.SeansKoltuguRepository;
import lombok.RequiredArgsConstructor;
import com.cihangunhan.cinemacoreservice.entity.Koltuk;
import com.cihangunhan.cinemacoreservice.entity.KoltukDurumu;
import com.cihangunhan.cinemacoreservice.entity.Seans;
import com.cihangunhan.cinemacoreservice.entity.SeansKoltuğu;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeansKoltuguService {
    private final KoltukRepository koltukRepository;
    private final SeansKoltuguRepository seansKoltuguRepository;
    public void createSeansKoltuklari(Seans seans) {
        List<Koltuk> koltuklar = koltukRepository.findBySalon_Id(
                seans.getSalon().getId());

        List<SeansKoltuğu> seansKoltuklari = koltuklar.stream()
                .map(koltuk -> SeansKoltuğu.builder()
                        .seans(seans)
                        .koltuk(koltuk)
                        .status(KoltukDurumu.BOS)
                        .build())
                .collect(Collectors.toList());

        seansKoltuguRepository.saveAll(seansKoltuklari);
    }
}
