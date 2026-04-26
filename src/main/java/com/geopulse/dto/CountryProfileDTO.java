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
public class CountryProfileDTO {

    private Long countryId;
    private String countryName;
    private String isoCode;
    private String politicalSystem;
    private String currentLeadership;
    private String summary;
    private String warHistory;
    private String conflictRecord;
    private String strategicPrograms;
    private String intelligenceAssessment;
    private long population;
    private long gdpUsd;
    private String militaryStrength;
    private LocalDateTime lastUpdated;
}
