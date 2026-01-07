package com.airospot.istanbulkart.controller;

import com.airospot.common.dto.ApiResponse;
import com.airospot.istanbulkart.dto.CardBalanceRequest;
import com.airospot.istanbulkart.model.IstanbulkartCard;
import com.airospot.istanbulkart.service.IstanbulkartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/istanbulkart")
public class IstanbulkartController {
    
    @Autowired
    private IstanbulkartService istanbulkartService;
    
    @PostMapping("/balance")
    public ResponseEntity<ApiResponse<IstanbulkartCard>> getBalance(@RequestBody CardBalanceRequest request) {
        // Bilinçli olarak validation eksik
        IstanbulkartCard card = istanbulkartService.getCardBalance(request.getCardNumber());
        return ResponseEntity.ok(ApiResponse.success("Balance retrieved", card));
    }
    
    @GetMapping("/validate/{cardNumber}")
    public ResponseEntity<ApiResponse<Boolean>> validateCard(@PathVariable String cardNumber) {
        boolean isValid = istanbulkartService.validateCard(cardNumber);
        return ResponseEntity.ok(ApiResponse.success(isValid));
    }
}
