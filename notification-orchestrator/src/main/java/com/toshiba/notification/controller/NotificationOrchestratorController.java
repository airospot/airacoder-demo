package com.airospot.notification.controller;

import com.airospot.common.dto.ApiResponse;
import com.airospot.notification.dto.NotificationEvent;
import com.airospot.notification.service.NotificationOrchestratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationOrchestratorController {
    
    @Autowired
    private NotificationOrchestratorService orchestratorService;
    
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
