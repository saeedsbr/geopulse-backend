package com.geopulse.repository;

import com.geopulse.entity.AnalysisVideo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AnalysisVideoRepository extends JpaRepository<AnalysisVideo, Long> {
    Optional<AnalysisVideo> findByYoutubeVideoId(String youtubeVideoId);
    List<AnalysisVideo> findByChannelName(String channelName);

    @Query("SELECT v FROM AnalysisVideo v JOIN v.countries c WHERE c.id = :countryId ORDER BY v.publishedAt DESC")
    List<AnalysisVideo> findByCountryId(@Param("countryId") Long countryId);

    @Query("SELECT v FROM AnalysisVideo v JOIN v.countries c WHERE c.isoCode = :isoCode ORDER BY v.publishedAt DESC")
    List<AnalysisVideo> findByCountryIsoCode(@Param("isoCode") String isoCode);

    @Query("SELECT v FROM AnalysisVideo v WHERE v.conflict.id = :conflictId ORDER BY v.publishedAt DESC")
    List<AnalysisVideo> findByConflictId(@Param("conflictId") Long conflictId);

    Page<AnalysisVideo> findAllByOrderByPublishedAtDesc(Pageable pageable);
}
