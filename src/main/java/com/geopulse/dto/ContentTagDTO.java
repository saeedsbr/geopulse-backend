package com.geopulse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContentTagDTO {

    private Long id;
    private Long contentId;
    private String contentType;
    private String tagType;
    private String tagValue;
}
