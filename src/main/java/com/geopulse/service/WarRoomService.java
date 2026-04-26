package com.geopulse.service;

import com.geopulse.dto.*;
import com.geopulse.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WarRoomService {

    private final ConflictService conflictService;
    private final NewsService newsService;
    private final AlertService alertService;
    private final ConflictEventRepository eventRepository;
    private final ConflictRepository conflictRepository;
    private final ConflictStatRepository statRepository;
    private final ConflictParticipantRepository participantRepository;

    @Transactional(readOnly = true)
    public WarRoomDTO getWarRoomData() {
        List<ConflictDTO> activeConflicts = conflictService.getActiveConflicts();

        List<ConflictEventDTO> recentEvents = conflictService.getRecentEvents(24);

        List<NewsArticleDTO> breakingNews = newsService.getBreakingNews();

        List<AlertDTO> alerts = alertService.getUnreadAlerts();

        long totalActiveConflicts = conflictRepository.countActiveConflicts();
        Long totalCasualties = statRepository.getTotalActiveCasualties();

        long totalCountriesAffected = participantRepository.findAll().stream()
                .filter(p -> "ACTIVE".equals(p.getConflict().getStatus()))
                .map(p -> p.getCountry().getId())
                .distinct()
                .count();

        long criticalAlerts = alerts.stream()
                .filter(a -> "BREAKING".equals(a.getAlertType()))
                .count();

        GlobalStatsDTO globalStats = GlobalStatsDTO.builder()
                .totalActiveConflicts((int) totalActiveConflicts)
                .totalCountriesAffected((int) totalCountriesAffected)
                .totalCasualties(totalCasualties != null ? totalCasualties : 0)
                .criticalAlerts((int) criticalAlerts)
                .build();

        return WarRoomDTO.builder()
                .activeConflicts(activeConflicts)
                .recentEvents(recentEvents)
                .breakingNews(breakingNews)
                .alerts(alerts)
                .globalStats(globalStats)
                .build();
    }
}
