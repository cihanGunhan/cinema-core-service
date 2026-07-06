package com.cihangunhan.cinemacoreservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter

public class SeansResponse {
    private Long id;
    private Long filmId;
    private String filmTitle;
    private Long salonId;
    private String salonName;
    private LocalDateTime startTime;
    private BigDecimal price;
}
