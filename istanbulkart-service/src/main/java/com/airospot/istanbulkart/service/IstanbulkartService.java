package com.airospot.istanbulkart.service;

import com.airospot.istanbulkart.model.IstanbulkartCard;
import com.airospot.istanbulkart.repository.IstanbulkartCardRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class IstanbulkartService {
    private static final Logger logger = LoggerFactory.getLogger(IstanbulkartService.class);
    
    @Autowired
    private IstanbulkartCardRepository repository;
    
    // Bilinçli problem: Timeout değeri hard-coded ve çok yüksek
    private static final int TIMEOUT_SECONDS = 300; // 5 dakika - çok uzun
    
    public IstanbulkartCard getCardBalance(String cardNumber) {
        logger.info("Checking balance for card: {}", cardNumber);
        
        IstanbulkartCard card = repository.findByCardNumber(cardNumber);
        
        if (card == null) {
            // Yeni kart oluştur (demo için)
            card = new IstanbulkartCard(cardNumber, new BigDecimal("50.00"));
            card = repository.save(card);
        }
        
        // Bilinçli problem: Timeout handling yok
        // External API çağrısı timeout olursa thread block olur
        BigDecimal balance = mockExternalApiCall(cardNumber);
        
        card.setBalance(balance);
        card.setLastChecked(LocalDateTime.now());
        
        return repository.save(card);
    }
    
    public boolean validateCard(String cardNumber) {
        // Bilinçli problem: Circuit breaker yok
        // External API sürekli hata verirse her seferinde çağrı yapılır
        
        logger.info("Validating card: {}", cardNumber);
        
        try {
            boolean isValid = mockExternalApiCall(cardNumber) != null;
            logger.info("Card validation result: {}", isValid);
            return isValid;
        } catch (Exception e) {
            // Bilinçli olarak exception swallow ediliyor
            logger.error("Card validation failed", e);
            return false;
        }
    }
    
    private BigDecimal mockExternalApiCall(String cardNumber) {
        // Mock external API - demo için
        // Bilinçli problem: Timeout yok, circuit breaker yok
        
        try {
            // Simulate slow external API (bazen çok yavaş olabilir)
            int delay = (int)(Math.random() * 5000); // 0-5 saniye arası
            Thread.sleep(delay);
            
            logger.info("Mock Istanbulkart API: Checking card {}", cardNumber);
            
            // Bilinçli problem: Her zaman success dönüyor
            return new BigDecimal("50.00");
        } catch (InterruptedException e) {
            // Bilinçli olarak exception swallow ediliyor
            logger.error("External API call interrupted", e);
            return new BigDecimal("0.00");
        }
    }
}
