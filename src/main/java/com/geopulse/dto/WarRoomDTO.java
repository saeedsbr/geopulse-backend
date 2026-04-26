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
public class WarRoomDTO {

    private List<ConflictDTO> activeConflicts;
    private List<ConflictEventDTO> recentEvents;
    private List<NewsArticleDTO> breakingNews;
    private List<AlertDTO> alerts;
    private GlobalStatsDTO globalStats;
}
