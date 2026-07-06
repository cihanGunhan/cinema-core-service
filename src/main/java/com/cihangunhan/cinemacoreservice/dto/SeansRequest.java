package com.cihangunhan.cinemacoreservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter

public class SeansRequest {
    private Long filmId;
    private Long salonId;
    private LocalDateTime startTime;
    private BigDecimal price;
}
