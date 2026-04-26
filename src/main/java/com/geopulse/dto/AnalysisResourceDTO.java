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
public class AnalysisResourceDTO {
    private Long id;
    private String slug;
    private String type;
    private String title;
    private String summary;
    private String source;
    private String url;
    private String sourceCountryIso;
    private String sourceCountryName;
    private String region;
    private List<String> topics;
    private String analyst;
    private String platform;
    private LocalDateTime publishedAt;
    private LocalDateTime fetchedAt;
}
