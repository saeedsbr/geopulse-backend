package com.geopulse.repository;

import com.geopulse.entity.ConflictParticipant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ConflictParticipantRepository extends JpaRepository<ConflictParticipant, Long> {
    List<ConflictParticipant> findByConflictId(Long conflictId);
    List<ConflictParticipant> findByCountryId(Long countryId);
    List<ConflictParticipant> findByRole(String role);
}
