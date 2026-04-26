package com.geopulse.service;

import com.geopulse.dto.*;
import com.geopulse.entity.*;
import com.geopulse.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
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
public class ConflictService {

    private final ConflictRepository conflictRepository;
    private final ConflictParticipantRepository participantRepository;
    private final ConflictStatRepository statRepository;
    private final ConflictEventRepository eventRepository;

    @Transactional(readOnly = true)
    @Cacheable(value = "conflicts", key = "'all'")
    public List<ConflictDTO> getAllConflicts() {
        return conflictRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "conflicts", key = "#id")
    public ConflictDTO getConflictById(Long id) {
        Conflict conflict = conflictRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conflict not found with id: " + id));
        return toDTO(conflict);
    }

    @Transactional(readOnly = true)
    public List<ConflictDTO> getActiveConflicts() {
        return conflictRepository.findByStatus("ACTIVE").stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ConflictDTO> getConflictsByRegion(String region) {
        return conflictRepository.findByRegion(region).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ConflictDTO> getConflictsByCountry(Long countryId) {
        return conflictRepository.findByCountryId(countryId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    @CacheEvict(value = "conflicts", allEntries = true)
    public ConflictDTO createConflict(ConflictDTO dto) {
        Conflict conflict = Conflict.builder()
                .name(dto.getName())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .status(dto.getStatus())
                .description(dto.getDescription())
                .region(dto.getRegion())
                .severity(dto.getSeverity())
                .build();
        conflict = conflictRepository.save(conflict);
        return toDTO(conflict);
    }

    @Transactional
    @CacheEvict(value = "conflicts", allEntries = true)
    public ConflictDTO updateConflict(Long id, ConflictDTO dto) {
        Conflict conflict = conflictRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conflict not found with id: " + id));
        conflict.setName(dto.getName());
        conflict.setStartDate(dto.getStartDate());
        conflict.setEndDate(dto.getEndDate());
        conflict.setStatus(dto.getStatus());
        conflict.setDescription(dto.getDescription());
        conflict.setRegion(dto.getRegion());
        conflict.setSeverity(dto.getSeverity());
        conflict = conflictRepository.save(conflict);
        return toDTO(conflict);
    }

    @CacheEvict(value = "conflicts", allEntries = true)
    public void deleteConflict(Long id) {
        conflictRepository.deleteById(id);
    }

    // Conflict Events
    @Transactional(readOnly = true)
    public List<ConflictEventDTO> getConflictEvents(Long conflictId) {
        return eventRepository.findByConflictIdOrderByEventDateDesc(conflictId).stream()
                .map(this::toEventDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ConflictEventDTO> getRecentEvents(int hours) {
        LocalDateTime since = LocalDateTime.now().minusHours(hours);
        return eventRepository.findRecentEvents(since).stream()
                .map(this::toEventDTO)
                .collect(Collectors.toList());
    }

    // Conflict Stats
    @Transactional(readOnly = true)
    public List<ConflictStatDTO> getConflictStats(Long conflictId) {
        return statRepository.findByConflictIdOrderByRecordedAtDesc(conflictId).stream()
                .map(this::toStatDTO)
                .collect(Collectors.toList());
    }

    // Mapping methods
    private ConflictDTO toDTO(Conflict conflict) {
        Long totalCasualties = statRepository.getTotalCasualties(conflict.getId());
        Long totalEconomicLoss = statRepository.getTotalEconomicLoss(conflict.getId());

        List<ConflictParticipantDTO> participants = participantRepository
                .findByConflictId(conflict.getId()).stream()
                .map(p -> ConflictParticipantDTO.builder()
                        .countryId(p.getCountry().getId())
                        .countryName(p.getCountry().getName())
                        .isoCode(p.getCountry().getIsoCode())
                        .role(p.getRole())
                        .build())
                .collect(Collectors.toList());

        return ConflictDTO.builder()
                .id(conflict.getId())
                .name(conflict.getName())
                .startDate(conflict.getStartDate())
                .endDate(conflict.getEndDate())
                .status(conflict.getStatus())
                .description(conflict.getDescription())
                .region(conflict.getRegion())
                .severity(conflict.getSeverity())
                .participants(participants)
                .totalCasualties(totalCasualties != null ? totalCasualties.intValue() : 0)
                .economicLossUsd(totalEconomicLoss != null ? totalEconomicLoss : 0L)
                .build();
    }

    private ConflictEventDTO toEventDTO(ConflictEvent event) {
        return ConflictEventDTO.builder()
                .id(event.getId())
                .conflictId(event.getConflict().getId())
                .eventType(event.getEventType())
                .title(event.getTitle())
                .description(event.getDescription())
                .latitude(event.getLatitude())
                .longitude(event.getLongitude())
                .eventDate(event.getEventDate())
                .source(event.getSource())
                .confidenceLevel(event.getConfidenceLevel())
                .build();
    }

    private ConflictStatDTO toStatDTO(ConflictStat stat) {
        return ConflictStatDTO.builder()
                .id(stat.getId())
                .conflictId(stat.getConflict().getId())
                .countryId(stat.getCountry() != null ? stat.getCountry().getId() : null)
                .countryName(stat.getCountry() != null ? stat.getCountry().getName() : null)
                .casualties(stat.getCasualties())
                .territoryChangeSqKm(stat.getTerritoryChangeSqKm())
                .economicLossUsd(stat.getEconomicLossUsd())
                .confidenceLevel(stat.getConfidenceLevel())
                .recordedAt(stat.getRecordedAt())
                .build();
    }
}
