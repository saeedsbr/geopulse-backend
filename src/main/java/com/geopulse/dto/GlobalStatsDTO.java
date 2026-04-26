package com.geopulse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GlobalStatsDTO {

    private int totalActiveConflicts;
    private int totalCountriesAffected;
    private long totalCasualties;
    private int criticalAlerts;
}
