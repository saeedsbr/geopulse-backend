package com.geopulse.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "conflict_stats")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConflictStat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conflict_id", nullable = false)
    private Conflict conflict;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id")
    private Country country;

    @Column
    private Integer casualties;

    @Column(name = "territory_change_sq_km")
    private Double territoryChangeSqKm;

    @Column(name = "economic_loss_usd")
    private Long economicLossUsd;

    @Column(name = "confidence_level", nullable = false)
    private String confidenceLevel;

    @Column(name = "recorded_at", nullable = false)
    private LocalDateTime recordedAt;
}
