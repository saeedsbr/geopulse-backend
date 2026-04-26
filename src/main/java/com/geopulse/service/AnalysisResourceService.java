package com.geopulse.service;

import com.geopulse.dto.AnalysisResourceDTO;
import com.geopulse.entity.AnalysisResource;
import com.geopulse.repository.AnalysisResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnalysisResourceService {

    private final AnalysisResourceRepository analysisResourceRepository;

    @Transactional(readOnly = true)
    public List<AnalysisResourceDTO> getLatestAnalysis(String countryIso) {
        List<AnalysisResource> resources = (countryIso == null || countryIso.isBlank())
                ? analysisResourceRepository.findTop100ByOrderByPublishedAtDesc()
                : analysisResourceRepository.findBySourceCountryIsoOrderByPublishedAtDesc(countryIso.toUpperCase());

        return resources.stream().map(this::toDTO).collect(Collectors.toList());
    }

    private AnalysisResourceDTO toDTO(AnalysisResource resource) {
        return AnalysisResourceDTO.builder()
                .id(resource.getId())
                .slug(resource.getSlug())
                .type(resource.getType())
                .title(resource.getTitle())
                .summary(resource.getSummary())
                .source(resource.getSource())
                .url(resource.getResourceUrl())
                .sourceCountryIso(resource.getSourceCountryIso())
                .sourceCountryName(resource.getSourceCountryName())
                .region(resource.getRegion())
                .topics(Arrays.stream(resource.getTopicTags().split(","))
                        .map(String::trim)
                        .filter(tag -> !tag.isBlank())
                        .collect(Collectors.toList()))
                .analyst(resource.getAnalyst())
                .platform(resource.getPlatform())
                .publishedAt(resource.getPublishedAt())
                .fetchedAt(resource.getFetchedAt())
                .build();
    }
}
