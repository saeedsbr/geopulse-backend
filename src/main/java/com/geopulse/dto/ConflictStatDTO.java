package com.geopulse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConflictStatDTO {

    private Long id;
    private Long conflictId;
    private Long countryId;
    private String countryName;
    private int casualties;
    private double territoryChangeSqKm;
    private long economicLossUsd;
    private String confidenceLevel;
    private LocalDateTime recordedAt;
}
