package com.toshiba.istanbulkart.controller;

import com.toshiba.common.dto.ApiResponse;
import com.toshiba.istanbulkart.dto.CardBalanceRequest;
import com.toshiba.istanbulkart.model.IstanbulkartCard;
import com.toshiba.istanbulkart.service.IstanbulkartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for handling Istanbulkart related requests.
 * This class provides endpoints to retrieve card balance and validate cards.
 */
@RestController
@RequestMapping("/api/istanbulkart")
public class IstanbulkartController {
    
    @Autowired
    private IstanbulkartService istanbulkartService;
    
    /**
     * Retrieves the balance of the specified Istanbulkart.
     *
     * @param request the request containing the card number for which the balance is to be retrieved
     * @return a ResponseEntity containing the ApiResponse with the IstanbulkartCard object and a success message
     */
    @PostMapping("/balance")
    public ResponseEntity<ApiResponse<IstanbulkartCard>> getBalance(@RequestBody CardBalanceRequest request) {
        // Note: Validation is intentionally omitted
        IstanbulkartCard card = istanbulkartService.getCardBalance(request.getCardNumber());
        return ResponseEntity.ok(ApiResponse.success("Balance retrieved", card));
    }
    
    /**
     * Validates the specified Istanbulkart number.
     *
     * @param cardNumber the card number to be validated
     * @return a ResponseEntity containing the ApiResponse with a boolean indicating if the card is valid
     */
    @GetMapping("/validate/{cardNumber}")
    public ResponseEntity<ApiResponse<Boolean>> validateCard(@PathVariable String cardNumber) {
        boolean isValid = istanbulkartService.validateCard(cardNumber);
        return ResponseEntity.ok(ApiResponse.success(isValid));
    }
}