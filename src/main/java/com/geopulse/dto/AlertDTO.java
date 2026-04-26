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
public class AlertDTO {

    private Long id;
    private String title;
    private String message;
    private String alertType;
    private String severity;
    private Long conflictId;
    private String conflictName;
    private Long countryId;
    private String countryName;
    private LocalDateTime createdAt;
    private boolean read;
}
