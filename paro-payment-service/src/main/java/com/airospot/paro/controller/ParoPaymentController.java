package com.airospot.paro.controller;

import com.airospot.common.dto.ApiResponse;
import com.airospot.paro.dto.PaymentRequest;
import com.airospot.paro.model.PaymentTransaction;
import com.airospot.paro.service.ParoPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class ParoPaymentController {
    
    @Autowired
    private ParoPaymentService paymentService;
    
    @PostMapping("/initiate")
    public ResponseEntity<ApiResponse<PaymentTransaction>> initiatePayment(@RequestBody PaymentRequest request) {
        // Bilinçli olarak validation eksik
        // Bilinçli güvenlik problemi: Authentication/Authorization yok
        PaymentTransaction transaction = paymentService.initiatePayment(
            request.getCustomerId(),
            request.getAmount(),
            request.getCurrency()
        );
        return ResponseEntity.ok(ApiResponse.success("Payment initiated", transaction));
    }
    
    @GetMapping("/{transactionId}")
    public ResponseEntity<ApiResponse<PaymentTransaction>> getTransaction(@PathVariable String transactionId) {
        PaymentTransaction transaction = paymentService.getTransaction(transactionId);
        if (transaction == null) {
            return ResponseEntity.ok(ApiResponse.error("Transaction not found"));
        }
        return ResponseEntity.ok(ApiResponse.success(transaction));
    }
    
    @PostMapping("/callback")
    public ResponseEntity<ApiResponse<String>> handleCallback(
            @RequestParam String transactionId,
            @RequestParam String status) {
        // Bilinçli güvenlik problemi: Public endpoint, authentication yok
        paymentService.handleCallback(transactionId, status);
        return ResponseEntity.ok(ApiResponse.success("Callback processed"));
    }
}
