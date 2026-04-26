package com.geopulse.controller;

import com.geopulse.dto.NewsArticleDTO;
import com.geopulse.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/news")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class NewsController {

    private final NewsService newsService;

    @GetMapping
    public ResponseEntity<Page<NewsArticleDTO>> getAllNews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(newsService.getAllNews(
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "publishedAt"))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<NewsArticleDTO> getNewsById(@PathVariable Long id) {
        return ResponseEntity.ok(newsService.getNewsById(id));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<Page<NewsArticleDTO>> getNewsByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(newsService.getNewsByCategory(category, PageRequest.of(page, size)));
    }

    @GetMapping("/country/{countryId}")
    public ResponseEntity<Page<NewsArticleDTO>> getNewsByCountry(
            @PathVariable Long countryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(newsService.getNewsByCountry(countryId, PageRequest.of(page, size)));
    }

    @GetMapping("/conflict/{conflictId}")
    public ResponseEntity<Page<NewsArticleDTO>> getNewsByConflict(
            @PathVariable Long conflictId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(newsService.getNewsByConflict(conflictId, PageRequest.of(page, size)));
    }

    @GetMapping("/breaking")
    public ResponseEntity<List<NewsArticleDTO>> getBreakingNews() {
        return ResponseEntity.ok(newsService.getBreakingNews());
    }

    @GetMapping("/recent")
    public ResponseEntity<List<NewsArticleDTO>> getRecentNews(
            @RequestParam(defaultValue = "24") int hours) {
        return ResponseEntity.ok(newsService.getRecentNews(hours));
    }
}
