package com.geopulse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConflictDTO {

    private Long id;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private String description;
    private String region;
    private String severity;

    private List<ConflictParticipantDTO> participants;

    private int totalCasualties;
    private double territoryChangeSqKm;
    private long economicLossUsd;
}
