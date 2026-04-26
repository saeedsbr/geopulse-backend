package com.geopulse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimelineEventDTO {
    private String id; // Use prefix like "NEWS-1" or "CONFLICT-1"
    private String type; // "NEWS" or "CONFLICT"
    private String title;
    private String description;
    private LocalDateTime date;
    private String source;
    private String sourceUrl;
    private String confidenceLevel;
}
