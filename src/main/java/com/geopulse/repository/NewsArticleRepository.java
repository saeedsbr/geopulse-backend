package com.geopulse.repository;

import com.geopulse.entity.NewsArticle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NewsArticleRepository extends JpaRepository<NewsArticle, Long> {
    Page<NewsArticle> findByCategory(String category, Pageable pageable);
    Page<NewsArticle> findByConfidenceLevel(String confidenceLevel, Pageable pageable);
    List<NewsArticle> findByPublishedAtAfterOrderByPublishedAtDesc(LocalDateTime since);

    @Query("SELECT n FROM NewsArticle n JOIN n.countries c WHERE c.id = :countryId ORDER BY n.publishedAt DESC")
    Page<NewsArticle> findByCountryId(@Param("countryId") Long countryId, Pageable pageable);

    @Query("SELECT n FROM NewsArticle n JOIN n.countries c WHERE c.isoCode = :isoCode ORDER BY n.publishedAt DESC")
    Page<NewsArticle> findByCountryIsoCode(@Param("isoCode") String isoCode, Pageable pageable);

    @Query("SELECT n FROM NewsArticle n WHERE n.conflict.id = :conflictId ORDER BY n.publishedAt DESC")
    Page<NewsArticle> findByConflictId(@Param("conflictId") Long conflictId, Pageable pageable);

    @Query("SELECT n FROM NewsArticle n ORDER BY n.publishedAt DESC")
    List<NewsArticle> findBreakingNews(Pageable pageable);
}
