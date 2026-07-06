package com.cihangunhan.cinemacoreservice.repository;

import com.cihangunhan.cinemacoreservice.entity.Salon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalonRepository extends JpaRepository<Salon, Long> {
    boolean existsByName(String name);
}
