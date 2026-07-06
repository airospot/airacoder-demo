package com.toshiba.notification.controller;

import com.toshiba.common.dto.ApiResponse;
import com.toshiba.notification.dto.NotificationEvent;
import com.toshiba.notification.service.NotificationOrchestratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for handling notification-related requests.
 * This class provides endpoints to process notifications.
 */
@RestController
@RequestMapping("/api/notifications")
public class NotificationOrchestratorController {
    
    @Autowired
    private NotificationOrchestratorService orchestratorService;
    
    /**
     * Processes a notification event.
     *
     * @param event the notification event containing details such as event type, customer ID, and message.
     * @return a ResponseEntity containing an ApiResponse with a success message.
     */
    @PostMapping("/process")
    public ResponseEntity<ApiResponse<String>> processNotification(@RequestBody NotificationEvent event) {
        orchestratorService.processNotification(
            event.getEventType(),
            event.getCustomerId(),
            event.getMessage()
        );
        return ResponseEntity.ok(ApiResponse.success("Notification processed"));
    }
}