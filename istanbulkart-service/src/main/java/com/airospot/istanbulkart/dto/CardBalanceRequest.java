package com.airospot.istanbulkart.dto;

public class CardBalanceRequest {
    private String cardNumber;
    
    public CardBalanceRequest() {
    }

    public CardBalanceRequest(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
}
