package com.geopulse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CountryDashboardDTO {

    private CountryDTO country;
    private CountryProfileDTO profile;
    private List<ConflictDTO> activeConflicts;
    private List<ConflictDTO> historicalConflicts;
    private List<NewsArticleDTO> recentNews;
    private List<NewsArticleDTO> strategicWatch;
    private List<AnalysisVideoDTO> videos;
    private List<CountryRelationDTO> relations;
    private EconomicSummaryDTO economy;
}
