package com.geopulse.service;

import com.geopulse.dto.SearchResponseDTO;
import com.geopulse.dto.SearchResultItemDTO;
import com.geopulse.entity.Conflict;
import com.geopulse.entity.Country;
import com.geopulse.entity.NewsArticle;
import com.geopulse.repository.ConflictRepository;
import com.geopulse.repository.CountryRepository;
import com.geopulse.repository.NewsArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final CountryRepository countryRepository;
    private final ConflictRepository conflictRepository;
    private final NewsArticleRepository newsArticleRepository;

    public SearchResponseDTO performSearch(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new SearchResponseDTO(new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), 0);
        }

        String lowerQuery = query.toLowerCase();

        // 1. Search Countries
        List<SearchResultItemDTO> matchedCountries = new ArrayList<>();
        List<Country> allCountries = countryRepository.findAll();
        for (Country c : allCountries) {
            boolean match = c.getName().toLowerCase().contains(lowerQuery) ||
                    (c.getRegion() != null && c.getRegion().toLowerCase().contains(lowerQuery));
            if (!match && c.getProfile() != null) {
                String summary = c.getProfile().getSummary();
                if (summary != null && summary.toLowerCase().contains(lowerQuery))
                    match = true;
            }
            if (match) {
                matchedCountries.add(SearchResultItemDTO.builder()
                        .id(c.getId().toString())
                        .type("COUNTRY")
                        .title(c.getName())
                        .description(c.getProfile() != null
                                ? (c.getProfile().getSummary() != null && c.getProfile().getSummary().length() > 100
                                        ? c.getProfile().getSummary().substring(0, 100) + "..."
                                        : c.getProfile().getSummary())
                                : "No profile available")
                        .url("/countries/" + c.getId())
                        .build());
            }
        }

        // 2. Search Conflicts
        List<SearchResultItemDTO> matchedConflicts = new ArrayList<>();
        List<Conflict> allConflicts = conflictRepository.findAll();
        for (Conflict c : allConflicts) {
            boolean match = c.getName().toLowerCase().contains(lowerQuery) ||
                    (c.getDescription() != null && c.getDescription().toLowerCase().contains(lowerQuery));
            if (match) {
                matchedConflicts.add(SearchResultItemDTO.builder()
                        .id(c.getId().toString())
                        .type("CONFLICT")
                        .title(c.getName())
                        .description(c.getDescription() != null && c.getDescription().length() > 100
                                ? c.getDescription().substring(0, 100) + "..."
                                : c.getDescription())
                        .url("/conflicts/" + c.getId())
                        .build());
            }
        }

        // 3. Search News
        List<SearchResultItemDTO> matchedNews = new ArrayList<>();
        List<NewsArticle> allNews = newsArticleRepository.findAll();
        for (NewsArticle n : allNews) {
            boolean match = n.getTitle().toLowerCase().contains(lowerQuery) ||
                    (n.getContent() != null && n.getContent().toLowerCase().contains(lowerQuery));
            if (match) {
                matchedNews.add(SearchResultItemDTO.builder()
                        .id(n.getId().toString())
                        .type("NEWS")
                        .title(n.getTitle())
                        .description(n.getContent() != null && n.getContent().length() > 100
                                ? n.getContent().substring(0, 100) + "..."
                                : n.getContent())
                        .url(n.getSourceUrl() != null ? n.getSourceUrl() : "#")
                        .build());
            }
        }

        long totalCount = matchedCountries.size() + matchedConflicts.size() + matchedNews.size();

        return new SearchResponseDTO(matchedCountries, matchedConflicts, matchedNews, totalCount);
    }
}
