package com.geopulse.service;

import com.geopulse.dto.NewsArticleDTO;
import com.geopulse.entity.Country;
import com.geopulse.entity.NewsArticle;
import com.geopulse.repository.NewsArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NewsService {

    private final NewsArticleRepository newsRepository;

    @Transactional(readOnly = true)
    public Page<NewsArticleDTO> getAllNews(Pageable pageable) {
        return newsRepository.findAll(pageable).map(this::toDTO);
    }

    @Transactional(readOnly = true)
    public NewsArticleDTO getNewsById(Long id) {
        NewsArticle article = newsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("News article not found with id: " + id));
        return toDTO(article);
    }

    @Transactional(readOnly = true)
    public Page<NewsArticleDTO> getNewsByCategory(String category, Pageable pageable) {
        return newsRepository.findByCategory(category, pageable).map(this::toDTO);
    }

    @Transactional(readOnly = true)
    public Page<NewsArticleDTO> getNewsByCountry(Long countryId, Pageable pageable) {
        return newsRepository.findByCountryId(countryId, pageable).map(this::toDTO);
    }

    @Transactional(readOnly = true)
    public Page<NewsArticleDTO> getNewsByConflict(Long conflictId, Pageable pageable) {
        return newsRepository.findByConflictId(conflictId, pageable).map(this::toDTO);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "breaking-news")
    public List<NewsArticleDTO> getBreakingNews() {
        return newsRepository.findBreakingNews(PageRequest.of(0, 20)).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<NewsArticleDTO> getRecentNews(int hours) {
        LocalDateTime since = LocalDateTime.now().minusHours(hours);
        return newsRepository.findByPublishedAtAfterOrderByPublishedAtDesc(since).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private NewsArticleDTO toDTO(NewsArticle article) {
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
}
