package com.geopulse.service;

import com.geopulse.entity.Country;
import com.geopulse.entity.NewsArticle;
import com.geopulse.repository.CountryRepository;
import com.geopulse.repository.NewsArticleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class SourceIngestionService {

    private final NewsArticleRepository newsArticleRepository;
    private final CountryRepository countryRepository;
    private final Random random = new Random();

    private final String[] mockTitles = {
            "Delegation arrives for high-level security dialogue",
            "Unconfirmed reports of border skirmishes in disputed territory",
            "New economic sanctions drafted affecting key trade sectors",
            "Joint military exercises announced amidst regional tensions",
            "Energy infrastructure disrupted following cyber-attack claims",
            "Diplomatic backchannels open to de-escalate crisis",
            "Protests linked to new policy reforms disrupt capital"
    };

    private final String[] mockContents = {
            "Regional sources report unexpected developments that could shift the balance of influence.",
            "Analysts warn that this latest move signals a breaking of previous tacit agreements.",
            "Global markets reacted swiftly to the announcement, reflecting growing uncertainty in the sector.",
            "Both sides have issued statements, but ground realities remain difficult to independently verify at this time.",
            "International observers are calling for restraint as rhetoric from leadership becomes increasingly sharp.",
            "This development adds another layer of complexity to an already tense historical relationship."
    };

    private final String[] mockSources = {
            "Reuters", "Al Jazeera", "Financial Times", "Nikkei Asia", "BBC News", "AP News"
    };

    private final String[] confidenceLevels = {
            "VERIFIED", "MEDIUM", "LOW", "DISPUTED"
    };

    // Run every 2 minutes (120,000 ms) to simulate a live feed for testing/demo
    // purposes.
    @Scheduled(fixedRate = 120000)
    public void ingestMockNews() {
        log.info("Running simulated source ingestion pipeline...");

        List<Country> countries = countryRepository.findAll();
        if (countries.isEmpty())
            return;

        // Pick 1-2 random countries to link this news to
        Country primaryCountry = countries.get(random.nextInt(countries.size()));
        Country secondaryCountry = random.nextBoolean() ? countries.get(random.nextInt(countries.size())) : null;

        String titleTemplate = mockTitles[random.nextInt(mockTitles.length)];
        String title = String.format("%s: %s", primaryCountry.getName(), titleTemplate);

        String content = mockContents[random.nextInt(mockContents.length)];
        String source = mockSources[random.nextInt(mockSources.length)];
        String confidence = confidenceLevels[random.nextInt(confidenceLevels.length)];

        NewsArticle article = NewsArticle.builder()
                .title(title)
                .content(content)
                .source(source)
                .sourceUrl("https://example.com/news/" + System.currentTimeMillis())
                .publishedAt(LocalDateTime.now())
                .fetchedAt(LocalDateTime.now())
                .confidenceLevel(confidence)
                .category("Simulated Intelligence")
                .build();

        // Save article first to generate ID
        NewsArticle savedArticle = newsArticleRepository.save(article);

        // Link countries
        savedArticle.setCountries(new java.util.ArrayList<>());
        savedArticle.getCountries().add(primaryCountry);
        if (secondaryCountry != null && !secondaryCountry.getId().equals(primaryCountry.getId())) {
            savedArticle.getCountries().add(secondaryCountry);
        }

        newsArticleRepository.save(savedArticle);

        log.info("Ingested new article: {} linked to {}", title, primaryCountry.getName());
    }
}
