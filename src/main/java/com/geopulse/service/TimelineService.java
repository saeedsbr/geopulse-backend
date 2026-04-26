package com.geopulse.service;

import com.geopulse.dto.TimelineEventDTO;
import com.geopulse.entity.ConflictEvent;
import com.geopulse.entity.NewsArticle;
import com.geopulse.repository.ConflictEventRepository;
import com.geopulse.repository.NewsArticleRepository;
import com.geopulse.repository.CountryRepository;
import com.geopulse.entity.Country;
import com.geopulse.entity.ConflictParticipant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TimelineService {

    private final CountryRepository countryRepository;
    private final ConflictEventRepository conflictEventRepository;
    private final NewsArticleRepository newsArticleRepository;

    public List<TimelineEventDTO> getCountryTimeline(Long countryId) {
        Country country = countryRepository.findById(countryId)
                .orElseThrow(() -> new RuntimeException("Country not found"));

        List<TimelineEventDTO> timeline = new ArrayList<>();

        // 1. Get News Articles linked to the country
        List<NewsArticle> articles = newsArticleRepository
                .findByCountryId(countryId, org.springframework.data.domain.Pageable.unpaged()).getContent();
        for (NewsArticle article : articles) {
            timeline.add(TimelineEventDTO.builder()
                    .id("NEWS-" + article.getId())
                    .type("NEWS")
                    .title(article.getTitle())
                    .description(article.getContent())
                    .date(article.getPublishedAt())
                    .source(article.getSource())
                    .sourceUrl(article.getSourceUrl())
                    .confidenceLevel(article.getConfidenceLevel())
                    .build());
        }

        // 2. Get Conflict Events for conflicts the country is participating in
        if (country.getConflictParticipations() != null) {
            for (ConflictParticipant participant : country.getConflictParticipations()) {
                if (participant.getConflict() != null) {
                    List<ConflictEvent> events = conflictEventRepository
                            .findByConflictIdOrderByEventDateDesc(participant.getConflict().getId());
                    for (ConflictEvent event : events) {
                        timeline.add(TimelineEventDTO.builder()
                                .id("CONFLICT-" + event.getId())
                                .type("CONFLICT_EVENT")
                                .title(event.getTitle())
                                .description(event.getDescription())
                                .date(event.getEventDate())
                                .source(event.getSource())
                                .sourceUrl(null)
                                .confidenceLevel(event.getConfidenceLevel())
                                .build());
                    }
                }
            }
        }

        // Sort combined list descending by date
        return timeline.stream()
                .sorted(Comparator.comparing(TimelineEventDTO::getDate).reversed())
                .collect(Collectors.toList());
    }
}
