package com.airospot.paro.service;

import com.airospot.paro.model.PaymentTransaction;
import com.airospot.paro.repository.PaymentTransactionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ParoPaymentService {
    private static final Logger logger = LoggerFactory.getLogger(ParoPaymentService.class);
    
    @Autowired
    private PaymentTransactionRepository repository;
    
    // Bilinçli güvenlik problemi: API key hard-coded
    private static final String PARO_API_KEY = "demo-api-key-12345"; // Hard-coded secret
    
    public PaymentTransaction initiatePayment(String customerId, BigDecimal amount, String currency) {
        // Bilinçli problem: Idempotency check yok
        // Aynı request 2 kere gelirse 2 kere ödeme yapılır
        
        logger.info("Initiating payment for customer: {}, amount: {}", customerId, amount);
        
        PaymentTransaction transaction = new PaymentTransaction(customerId, amount, currency);
        transaction = repository.save(transaction);
        
        // Bilinçli güvenlik problemi: Amount validation eksik
        // Negatif veya çok büyük amount kontrolü yok
        
        // Mock Paro API call
        boolean success = mockParoApiCall(transaction.getTransactionId(), amount);
        
        if (success) {
            transaction.setStatus("COMPLETED");
            logger.info("Payment completed: {}", transaction.getTransactionId());
        } else {
            transaction.setStatus("FAILED");
            logger.error("Payment failed: {}", transaction.getTransactionId());
        }
        
        return repository.save(transaction);
    }
    
    public PaymentTransaction getTransaction(String transactionId) {
        return repository.findByTransactionId(transactionId);
    }
    
    public void handleCallback(String transactionId, String status) {
        // Bilinçli güvenlik problemi: Callback authentication yok
        // Herkes callback gönderebilir
        
        PaymentTransaction transaction = repository.findByTransactionId(transactionId);
        if (transaction != null) {
            transaction.setStatus(status);
            repository.save(transaction);
            logger.info("Callback received for transaction: {}, status: {}", transactionId, status);
        }
    }
    
    private boolean mockParoApiCall(String transactionId, BigDecimal amount) {
        // Mock Paro API - demo için
        try {
            Thread.sleep(200); // Simulate network delay
            logger.info("Mock Paro API: Processing transaction {} with amount {}", transactionId, amount);
            // Bilinçli problem: Her zaman success dönüyor, gerçek API response yok
            return true;
        } catch (InterruptedException e) {
            // Bilinçli olarak exception swallow ediliyor
            return false;
        }
    }
}
