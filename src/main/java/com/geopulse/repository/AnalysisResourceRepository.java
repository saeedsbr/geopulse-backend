package com.geopulse.repository;

import com.geopulse.entity.AnalysisResource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnalysisResourceRepository extends JpaRepository<AnalysisResource, Long> {
    Optional<AnalysisResource> findBySlug(String slug);
    List<AnalysisResource> findBySourceCountryIsoOrderByPublishedAtDesc(String sourceCountryIso);
    List<AnalysisResource> findTop100ByOrderByPublishedAtDesc();
}
