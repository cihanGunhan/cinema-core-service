package com.cihangunhan.cinemacoreservice.repository;

import com.cihangunhan.cinemacoreservice.entity.KoltukDurumu;
import com.cihangunhan.cinemacoreservice.entity.SeansKoltuğu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SeansKoltuguRepository extends JpaRepository<SeansKoltuğu, Long> {
    List<SeansKoltuğu> findBySeansId(Long seansId);
    List<SeansKoltuğu> findBySeansIdAndStatus(Long seansId, KoltukDurumu status);
    Optional<SeansKoltuğu> findBySeansIdAndKoltukId(Long seansId, Long koltukId);
}