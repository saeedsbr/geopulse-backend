package com.geopulse.service;

import com.geopulse.dto.*;
import com.geopulse.entity.*;
import com.geopulse.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CountryService {

        private final CountryRepository countryRepository;
        private final CountryProfileRepository profileRepository;
        private final CountryRelationRepository relationRepository;
        private final ConflictRepository conflictRepository;
        private final NewsArticleRepository newsRepository;
        private final AnalysisVideoRepository videoRepository;
        private final ConflictStatRepository statRepository;

        private static final List<String> ANALYSIS_WATCHLIST = List.of(
                        "USA", "CHN", "IND", "SAU", "PAK", "IRN", "ISR", "RUS", "UKR", "GBR", "FRA", "DEU", "TUR", "EGY", "JPN");

        @Transactional(readOnly = true)
        public List<CountryDTO> getAllCountries() {
                return countryRepository.findAll().stream()
                                .map(this::toDTO)
                                .collect(Collectors.toList());
        }

        @Transactional(readOnly = true)
        public CountryDTO getCountryById(Long id) {
                Country country = countryRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Country not found with id: " + id));
                return toDTO(country);
        }

        @Transactional(readOnly = true)
        public CountryDTO getCountryByIsoCode(String isoCode) {
                Country country = countryRepository.findByIsoCode(isoCode.toUpperCase())
                                .orElseThrow(() -> new RuntimeException("Country not found with ISO code: " + isoCode));
                return toDTO(country);
        }

        @Transactional(readOnly = true)
        @Cacheable(value = "country-dashboard", key = "#isoCode")
        public CountryDashboardDTO getCountryDashboard(String isoCode) {
                Country country = countryRepository.findByIsoCode(isoCode.toUpperCase())
                                .orElseThrow(() -> new RuntimeException("Country not found with ISO code: " + isoCode));

                CountryDTO countryDTO = toDTO(country);

                CountryProfileDTO profileDTO = profileRepository.findByCountryId(country.getId())
                                .map(this::toProfileDTO)
                                .orElse(null);

                List<ConflictDTO> activeConflicts = conflictRepository.findByCountryId(country.getId()).stream()
                                .filter(c -> "ACTIVE".equals(c.getStatus()))
                                .map(this::toConflictDTO)
                                .collect(Collectors.toList());

                List<ConflictDTO> historicalConflicts = conflictRepository.findByCountryId(country.getId()).stream()
                                .filter(c -> !"ACTIVE".equals(c.getStatus()))
                                .map(this::toConflictDTO)
                                .collect(Collectors.toList());

                List<NewsArticleDTO> recentNews = newsRepository
                                .findByCountryIsoCode(isoCode.toUpperCase(), PageRequest.of(0, 10))
                                .getContent().stream()
                                .map(this::toNewsDTO)
                                .collect(Collectors.toList());

                List<NewsArticleDTO> strategicWatch = recentNews.stream()
                                .filter(article -> {
                                        String text = (article.getTitle() + " " + article.getContent()).toLowerCase();
                                        return text.contains("iran")
                                                        || text.contains("tehran")
                                                        || text.contains("gulf")
                                                        || text.contains("nuclear")
                                                        || text.contains("missile")
                                                        || text.contains("sanction")
                                                        || text.contains("proxy");
                                })
                                .collect(Collectors.toList());

                List<AnalysisVideoDTO> videos = videoRepository
                                .findByCountryIsoCode(isoCode.toUpperCase()).stream()
                                .map(this::toVideoDTO)
                                .collect(Collectors.toList());

                List<CountryRelationDTO> relations = relationRepository
                                .findAllRelationsForCountry(country.getId()).stream()
                                .map(this::toRelationDTO)
                                .collect(Collectors.toList());

                long totalEconomicLoss = statRepository.findByCountryIdOrderByRecordedAtDesc(country.getId())
                                .stream()
                                .mapToLong(s -> s.getEconomicLossUsd() != null ? s.getEconomicLossUsd() : 0)
                                .sum();

                EconomicSummaryDTO economy = EconomicSummaryDTO.builder()
                                .gdpUsd(profileDTO != null ? profileDTO.getGdpUsd() : 0)
                                .totalEconomicLoss(totalEconomicLoss)
                                .activeConflicts(activeConflicts.size())
                                .trend("STABLE")
                                .build();

                return CountryDashboardDTO.builder()
                                .country(countryDTO)
                                .profile(profileDTO)
                                .activeConflicts(activeConflicts)
                                .historicalConflicts(historicalConflicts)
                                .recentNews(recentNews)
                                .strategicWatch(strategicWatch)
                                .videos(videos)
                                .relations(relations)
                                .economy(economy)
                                .build();
        }

        @Transactional(readOnly = true)
        public List<CountryDTO> getAnalysisWatchlistCountries() {
                return countryRepository.findByIsoCodeIn(ANALYSIS_WATCHLIST).stream()
                                .sorted(Comparator.comparing(country -> ANALYSIS_WATCHLIST.indexOf(country.getIsoCode())))
                                .map(this::toDTO)
                                .collect(Collectors.toList());
        }

        public CountryDTO createCountry(CountryDTO dto) {
                Country country = Country.builder()
                                .name(dto.getName())
                                .isoCode(dto.getIsoCode().toUpperCase())
                                .region(dto.getRegion())
                                .flagUrl(dto.getFlagUrl())
                                .build();
                country = countryRepository.save(country);
                return toDTO(country);
        }

        private CountryDTO toDTO(Country country) {
                return CountryDTO.builder()
                                .id(country.getId())
                                .name(country.getName())
                                .isoCode(country.getIsoCode())
                                .region(country.getRegion())
                                .flagUrl(country.getFlagUrl())
                                .build();
        }

        private CountryProfileDTO toProfileDTO(CountryProfile profile) {
                return CountryProfileDTO.builder()
                                .countryId(profile.getCountry().getId())
                                .countryName(profile.getCountry().getName())
                                .isoCode(profile.getCountry().getIsoCode())
                                .politicalSystem(profile.getPoliticalSystem())
                                .currentLeadership(profile.getCurrentLeadership())
                                .summary(profile.getSummary())
                                .warHistory(profile.getWarHistory())
                                .conflictRecord(profile.getConflictRecord())
                                .strategicPrograms(profile.getStrategicPrograms())
                                .intelligenceAssessment(profile.getIntelligenceAssessment())
                                .population(profile.getPopulation())
                                .gdpUsd(profile.getGdpUsd())
                                .militaryStrength(profile.getMilitaryStrength())
                                .lastUpdated(profile.getLastUpdated())
                                .build();
        }

        private CountryRelationDTO toRelationDTO(CountryRelation relation) {
                return CountryRelationDTO.builder()
                                .id(relation.getId())
                                .countryId(relation.getCountry().getId())
                                .countryName(relation.getCountry().getName())
                                .relatedCountryId(relation.getRelatedCountry().getId())
                                .relatedCountryName(relation.getRelatedCountry().getName())
                                .relationType(relation.getRelationType())
                                .description(relation.getDescription())
                                .strength(relation.getStrength() != null ? relation.getStrength().toString() : null)
                                .build();
        }

        private NewsArticleDTO toNewsDTO(NewsArticle article) {
                return NewsArticleDTO.builder()
                                .id(article.getId())
                                .title(article.getTitle())
                                .content(article.getContent())
                                .source(article.getSource())
                                .sourceUrl(article.getSourceUrl())
                                .imageUrl(article.getImageUrl())
                                .publishedAt(article.getPublishedAt())
                                .confidenceLevel(article.getConfidenceLevel())
                                .category(article.getCategory())
                                .relatedCountries(article.getCountries().stream()
                                                .map(Country::getName)
                                                .collect(Collectors.toList()))
                                .conflictId(article.getConflict() != null ? article.getConflict().getId() : null)
                                .build();
        }

        private ConflictDTO toConflictDTO(Conflict conflict) {
                List<ConflictParticipantDTO> participantDTOs = conflict.getParticipants() != null
                                ? conflict.getParticipants().stream()
                                                .map(p -> ConflictParticipantDTO.builder()
                                                                .countryId(p.getCountry().getId())
                                                                .countryName(p.getCountry().getName())
                                                                .isoCode(p.getCountry().getIsoCode())
                                                                .role(p.getRole())
                                                                .build())
                                                .collect(Collectors.toList())
                                : List.of();

                return ConflictDTO.builder()
                                .id(conflict.getId())
                                .name(conflict.getName())
                                .startDate(conflict.getStartDate())
                                .endDate(conflict.getEndDate())
                                .status(conflict.getStatus())
                                .severity(conflict.getSeverity())
                                .region(conflict.getRegion())
                                .description(conflict.getDescription())
                                .participants(participantDTOs)
                                .build();
        }

        private AnalysisVideoDTO toVideoDTO(AnalysisVideo video) {
                return AnalysisVideoDTO.builder()
                                .id(video.getId())
                                .title(video.getTitle())
                                .description(video.getDescription())
                                .youtubeVideoId(video.getYoutubeVideoId())
                                .channelName(video.getChannelName())
                                .thumbnailUrl(video.getThumbnailUrl())
                                .publishedAt(video.getPublishedAt())
                                .duration(video.getDuration())
                                .relatedCountries(video.getCountries().stream()
                                                .map(Country::getName)
                                                .collect(Collectors.toList()))
                                .conflictId(video.getConflict() != null ? video.getConflict().getId() : null)
                                .build();
        }
}
