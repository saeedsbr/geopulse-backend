package com.geopulse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SearchResponseDTO {
    private List<SearchResultItemDTO> countries;
    private List<SearchResultItemDTO> conflicts;
    private List<SearchResultItemDTO> news;
    private long totalResults;
}
