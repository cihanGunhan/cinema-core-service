package com.cihangunhan.cinemacoreservice.repository;

import com.cihangunhan.cinemacoreservice.entity.Koltuk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KoltukRepository extends JpaRepository<Koltuk, Long> {
    List<Koltuk> findBySalon_Id(Long salonId);
}
