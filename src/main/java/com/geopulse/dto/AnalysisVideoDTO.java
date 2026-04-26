package com.geopulse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisVideoDTO {

    private Long id;
    private String title;
    private String description;
    private String youtubeVideoId;
    private String channelName;
    private String thumbnailUrl;
    private LocalDateTime publishedAt;
    private String duration;

    private List<String> relatedCountries;
    private Long conflictId;
}
