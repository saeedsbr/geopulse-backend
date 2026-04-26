package com.geopulse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SearchResultItemDTO {
    private String id;
    private String type; // "COUNTRY", "CONFLICT", "NEWS"
    private String title;
    private String description;
    private String url;
}
