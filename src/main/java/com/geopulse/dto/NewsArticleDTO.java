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
public class NewsArticleDTO {

    private Long id;
    private String title;
    private String content;
    private String source;
    private String sourceUrl;
    private String imageUrl;
    private LocalDateTime publishedAt;
    private String confidenceLevel;
    private String category;

    private List<String> relatedCountries;
    private Long conflictId;
}
