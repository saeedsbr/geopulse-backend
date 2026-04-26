package com.geopulse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EconomicSummaryDTO {

    private long gdpUsd;
    private long totalEconomicLoss;
    private int activeConflicts;
    private String trend; // IMPROVING, DECLINING, STABLE
}
