package com.cihangunhan.cinemacoreservice.repository;
import com.cihangunhan.cinemacoreservice.entity.Seans;
import java.time.LocalDateTime;
import java.util.List;

import com.cihangunhan.cinemacoreservice.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;




@Repository
public interface SeansRepository extends JpaRepository<Seans, Long> {
    List<Seans> findByFilm_Id(Long filmId);
    List<Seans> findBySalon_Id(Long salonId);
    List<Seans> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);
    boolean existsBySalon_IdAndStartTime(Long salonId, LocalDateTime startTime);
}