package com.geopulse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CountryRelationDTO {

    private Long id;
    private Long countryId;
    private String countryName;
    private Long relatedCountryId;
    private String relatedCountryName;
    private String relationType;
    private String description;
    private String strength;
}
