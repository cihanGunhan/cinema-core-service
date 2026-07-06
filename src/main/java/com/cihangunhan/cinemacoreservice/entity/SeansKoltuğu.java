package com.cihangunhan.cinemacoreservice.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "seans_koltuklari")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class SeansKoltuğu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seans_id", nullable = false)
    private Seans seans;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "koltuk_id", nullable = false)
    private Koltuk koltuk;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private KoltukDurumu status;

}
