package com.cihangunhan.cinemacoreservice.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "koltuklar")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Koltuk {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer seatNumber;

    @Column(nullable = false)
    private String row;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "salon_id", nullable = false)
    private Salon salon;
}

