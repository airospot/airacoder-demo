package com.airospot.paro.dto;

import java.math.BigDecimal;

public class PaymentRequest {
    private String customerId;
    private BigDecimal amount;
    private String currency;
    
    // Bilinçli olarak idempotency key eksik
    
    public PaymentRequest() {
    }

    public PaymentRequest(String customerId, BigDecimal amount, String currency) {
        this.customerId = customerId;
        this.amount = amount;
        this.currency = currency;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
