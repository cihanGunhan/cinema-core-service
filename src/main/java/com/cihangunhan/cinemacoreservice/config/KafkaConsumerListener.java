package com.cihangunhan.cinemacoreservice.config;

import com.cihangunhan.cinemacoreservice.entity.KoltukDurumu;
import com.cihangunhan.cinemacoreservice.entity.SeansKoltuğu;
import com.cihangunhan.cinemacoreservice.exception.ResourceNotFoundException;
import com.cihangunhan.cinemacoreservice.repository.SeansKoltuguRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumerListener {

    private final SeansKoltuguRepository seansKoltuguRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "bilet-satildi", groupId = "cinema-core-group")
    public void handleBiletSatildi(String message) {
        try {
            Map<String, Object> event = objectMapper.readValue(message, Map.class);
            Long seansKoltukId = Long.valueOf(event.get("seansKoltukId").toString());

            SeansKoltuğu seansKoltuğu = seansKoltuguRepository.findById(seansKoltukId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "SeansKoltuğu", seansKoltukId));

            seansKoltuğu.setStatus(KoltukDurumu.DOLU);
            seansKoltuguRepository.save(seansKoltuğu);

            log.info("Koltuk DOLU yapıldı: {}", seansKoltukId);
        } catch (Exception e) {
            log.error("Kafka event işlenemedi: {}", e.getMessage());
        }
    }
}