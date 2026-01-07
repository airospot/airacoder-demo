package com.airospot.notification.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NotificationOrchestratorService {
    private static final Logger logger = LoggerFactory.getLogger(NotificationOrchestratorService.class);
    
    @Autowired
    private RestTemplate restTemplate;
    
    // Bilinçli problem: Sync çağrı zinciri - event-driven değil
    // Her servis sırayla çağrılıyor, birisi başarısız olursa tüm flow duruyor
    
    public void processNotification(String eventType, String customerId, String message) {
        logger.info("Processing notification event: {} for customer: {}", eventType, customerId);
        
        // Bilinçli problem: Sync chain - SMS servisi çağrılıyor
        try {
            String smsUrl = "http://localhost:8081/api/sms/send";
            // SMS gönderiliyor (sync)
            logger.info("Calling SMS service synchronously...");
            // Burada gerçekte Feign client kullanılmalı ama sync çağrı yapılıyor
        } catch (Exception e) {
            // Bilinçli olarak exception swallow ediliyor
            logger.error("SMS service call failed", e);
        }
        
        // Bilinçli problem: Campaign servisi de sync çağrılıyor
        try {
            String campaignUrl = "http://localhost:8082/api/campaigns";
            logger.info("Calling Campaign service synchronously...");
            // Sync çağrı - event-driven değil
        } catch (Exception e) {
            logger.error("Campaign service call failed", e);
        }
        
        // Bilinçli problem: Payment servisi de sync çağrılıyor
        try {
            String paymentUrl = "http://localhost:8083/api/payments";
            logger.info("Calling Payment service synchronously...");
            // Tüm servisler sync çağrılıyor - anti-pattern
        } catch (Exception e) {
            logger.error("Payment service call failed", e);
        }
        
        logger.info("Notification processing completed (sync chain)");
    }
}
