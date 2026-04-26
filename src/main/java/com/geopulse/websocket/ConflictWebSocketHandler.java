package com.geopulse.websocket;

import com.geopulse.dto.ConflictEventDTO;
import com.geopulse.dto.AlertDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ConflictWebSocketHandler {

    private final SimpMessagingTemplate messagingTemplate;

    public void broadcastConflictEvent(ConflictEventDTO event) {
        messagingTemplate.convertAndSend("/topic/events", event);
        messagingTemplate.convertAndSend("/topic/conflict/" + event.getConflictId(), event);
    }

    public void broadcastAlert(AlertDTO alert) {
        messagingTemplate.convertAndSend("/topic/alerts", alert);
    }

    public void broadcastNewsUpdate(Object news) {
        messagingTemplate.convertAndSend("/topic/news", news);
    }
}
