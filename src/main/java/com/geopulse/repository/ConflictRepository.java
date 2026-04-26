package com.geopulse.repository;

import com.geopulse.entity.Conflict;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ConflictRepository extends JpaRepository<Conflict, Long> {
    List<Conflict> findByStatus(String status);
    List<Conflict> findByRegion(String region);
    List<Conflict> findBySeverity(String severity);

    @Query("SELECT c FROM Conflict c JOIN c.participants p WHERE p.country.id = :countryId")
    List<Conflict> findByCountryId(@Param("countryId") Long countryId);

    @Query("SELECT c FROM Conflict c WHERE c.status = 'ACTIVE' ORDER BY c.severity DESC")
    List<Conflict> findActiveConflictsBySeverity();

    @Query("SELECT COUNT(c) FROM Conflict c WHERE c.status = 'ACTIVE'")
    long countActiveConflicts();

    List<Conflict> findByStatusAndRegion(String status, String region);
}
