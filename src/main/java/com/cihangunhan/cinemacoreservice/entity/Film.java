package com.cihangunhan.cinemacoreservice.entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@Entity
@Table(name = "films")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Long tmdbId;


    @Column(nullable = false)
    private String title;

    private String originalTitle;
    private String genre;
    private LocalDate releaseDate;
    private Integer duration;
}
