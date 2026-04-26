package com.geopulse.repository;

import com.geopulse.entity.ConflictEvent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ConflictEventRepository extends JpaRepository<ConflictEvent, Long> {
    List<ConflictEvent> findByConflictIdOrderByEventDateDesc(Long conflictId);
    Page<ConflictEvent> findByConflictId(Long conflictId, Pageable pageable);
    List<ConflictEvent> findByEventType(String eventType);

    @Query("SELECT ce FROM ConflictEvent ce WHERE ce.eventDate >= :since ORDER BY ce.eventDate DESC")
    List<ConflictEvent> findRecentEvents(@Param("since") LocalDateTime since);

    @Query("SELECT ce FROM ConflictEvent ce ORDER BY ce.eventDate DESC")
    List<ConflictEvent> findLatestEvents(Pageable pageable);
}
