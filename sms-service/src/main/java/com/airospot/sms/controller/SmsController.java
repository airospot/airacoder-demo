package com.airospot.sms.controller;

import com.airospot.common.dto.ApiResponse;
import com.airospot.sms.dto.SendSmsRequest;
import com.airospot.sms.model.SmsMessage;
import com.airospot.sms.service.SmsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sms")
public class SmsController {
    
    @Autowired
    private SmsService smsService;
    
    @PostMapping("/send")
    public ResponseEntity<ApiResponse<SmsMessage>> sendSms(@RequestBody SendSmsRequest request) {
        // Bilinçli olarak validation eksik
        SmsMessage result = smsService.sendSms(request.getPhoneNumber(), request.getMessage());
        return ResponseEntity.ok(ApiResponse.success("SMS sent", result));
    }
    
    @GetMapping("/status/{id}")
    public ResponseEntity<ApiResponse<SmsMessage>> getStatus(@PathVariable Long id) {
        SmsMessage message = smsService.getSmsStatus(id);
        if (message == null) {
            return ResponseEntity.ok(ApiResponse.error("SMS not found"));
        }
        return ResponseEntity.ok(ApiResponse.success(message));
    }
}
