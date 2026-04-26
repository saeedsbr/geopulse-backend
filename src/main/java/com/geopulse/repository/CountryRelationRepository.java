package com.geopulse.repository;

import com.geopulse.entity.CountryRelation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CountryRelationRepository extends JpaRepository<CountryRelation, Long> {
    List<CountryRelation> findByCountryId(Long countryId);
    List<CountryRelation> findByRelatedCountryId(Long relatedCountryId);
    List<CountryRelation> findByRelationType(String relationType);

    @Query("SELECT cr FROM CountryRelation cr WHERE cr.country.id = :countryId OR cr.relatedCountry.id = :countryId")
    List<CountryRelation> findAllRelationsForCountry(@Param("countryId") Long countryId);
}
