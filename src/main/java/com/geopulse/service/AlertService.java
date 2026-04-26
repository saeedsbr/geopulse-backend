package com.geopulse.service;

import com.geopulse.dto.AlertDTO;
import com.geopulse.entity.Alert;
import com.geopulse.repository.AlertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AlertService {

    private final AlertRepository alertRepository;

    @Transactional(readOnly = true)
    public List<AlertDTO> getUnreadAlerts() {
        return alertRepository.findByReadFalseOrderByCreatedAtDesc().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<AlertDTO> getAllAlerts(Pageable pageable) {
        return alertRepository.findAllByOrderByCreatedAtDesc(pageable).map(this::toDTO);
    }

    public AlertDTO createAlert(AlertDTO dto) {
        Alert alert = Alert.builder()
                .title(dto.getTitle())
                .message(dto.getMessage())
                .alertType(dto.getAlertType())
                .severity(dto.getSeverity())
                .createdAt(LocalDateTime.now())
                .read(false)
                .build();
        alert = alertRepository.save(alert);
        return toDTO(alert);
    }

    @Transactional
    public void markAsRead(Long id) {
        Alert alert = alertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alert not found with id: " + id));
        alert.setRead(true);
        alertRepository.save(alert);
    }

    @Transactional
    public void markAllAsRead() {
        List<Alert> unread = alertRepository.findByReadFalseOrderByCreatedAtDesc();
        unread.forEach(a -> a.setRead(true));
        alertRepository.saveAll(unread);
    }

    public long getUnreadCount() {
        return alertRepository.countByReadFalse();
    }

    private AlertDTO toDTO(Alert alert) {
        return AlertDTO.builder()
                .id(alert.getId())
                .title(alert.getTitle())
                .message(alert.getMessage())
                .alertType(alert.getAlertType())
                .severity(alert.getSeverity())
                .conflictId(alert.getConflict() != null ? alert.getConflict().getId() : null)
                .conflictName(alert.getConflict() != null ? alert.getConflict().getName() : null)
                .countryId(alert.getCountry() != null ? alert.getCountry().getId() : null)
                .countryName(alert.getCountry() != null ? alert.getCountry().getName() : null)
                .createdAt(alert.getCreatedAt())
                .read(alert.isRead())
                .build();
    }
}
