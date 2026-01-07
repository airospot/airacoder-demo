package com.airospot.sms.service;

import com.airospot.sms.model.SmsMessage;
import com.airospot.sms.repository.SmsMessageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SmsService {
    private static final Logger logger = LoggerFactory.getLogger(SmsService.class);
    
    @Autowired
    private SmsMessageRepository repository;
    
    // Bilinçli olarak rate limit eksik
    private static final int MAX_SMS_PER_MINUTE = 100; // Hard-coded değer
    
    public SmsMessage sendSms(String phoneNumber, String message) {
        // Bilinçli problem: Idempotency check yok
        // Aynı request 2 kere gelirse 2 kere gönderir
        
        logger.info("Sending SMS to: {}", phoneNumber);
        
        SmsMessage smsMessage = new SmsMessage(phoneNumber, message);
        smsMessage = repository.save(smsMessage);
        
        // Mock provider - gerçekte sadece log basıyor
        boolean sent = mockSmsProvider(phoneNumber, message);
        
        if (sent) {
            smsMessage.setStatus("SENT");
            logger.info("SMS sent successfully to: {}", phoneNumber);
        } else {
            smsMessage.setStatus("FAILED");
            logger.error("SMS sending failed to: {}", phoneNumber);
        }
        
        return repository.save(smsMessage);
    }
    
    private boolean mockSmsProvider(String phoneNumber, String message) {
        // Mock provider - demo için
        try {
            Thread.sleep(100); // Simulate network delay
            logger.info("Mock SMS Provider: Sending to {} - {}", phoneNumber, message);
            return true;
        } catch (InterruptedException e) {
            // Bilinçli olarak exception swallow ediliyor
            return false;
        }
    }
    
    public SmsMessage getSmsStatus(Long id) {
        return repository.findById(id).orElse(null);
    }
}
