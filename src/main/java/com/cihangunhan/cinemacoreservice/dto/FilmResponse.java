package com.cihangunhan.cinemacoreservice.dto;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter

public class FilmResponse {
    private Long id;
    private Long tmdbId;
    private String title;
    private String originalTitle;
    private String genre;
    private LocalDate releaseDate;
    private Integer duration;


}
