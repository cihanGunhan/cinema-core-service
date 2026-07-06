package com.cihangunhan.cinemacoreservice.repository;

import com.cihangunhan.cinemacoreservice.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {
    Optional<Film> findByTmdbId(Long tmdbId);
    List<Film> findByTitleContainingIgnoreCase(String title);
    List<Film> findByGenreContainingIgnoreCase(String genre);
    boolean existsByTmdbId(Long tmdbId);
}

