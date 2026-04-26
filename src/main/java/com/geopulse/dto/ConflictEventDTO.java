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
public class ConflictEventDTO {

    private Long id;
    private Long conflictId;
    private String eventType;
    private String title;
    private String description;
    private Double latitude;
    private Double longitude;
    private LocalDateTime eventDate;
    private String source;
    private String confidenceLevel;
}
