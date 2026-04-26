package com.geopulse.repository;

import com.geopulse.entity.ConflictStat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ConflictStatRepository extends JpaRepository<ConflictStat, Long> {
    List<ConflictStat> findByConflictIdOrderByRecordedAtDesc(Long conflictId);
    List<ConflictStat> findByCountryIdOrderByRecordedAtDesc(Long countryId);

    @Query("SELECT SUM(cs.casualties) FROM ConflictStat cs WHERE cs.conflict.id = :conflictId")
    Long getTotalCasualties(@Param("conflictId") Long conflictId);

    @Query("SELECT SUM(cs.economicLossUsd) FROM ConflictStat cs WHERE cs.conflict.id = :conflictId")
    Long getTotalEconomicLoss(@Param("conflictId") Long conflictId);

    List<ConflictStat> findByRecordedAtBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT SUM(cs.casualties) FROM ConflictStat cs WHERE cs.conflict.status = 'ACTIVE'")
    Long getTotalActiveCasualties();
}
