package com.airospot.sms.dto;

public class SendSmsRequest {
    private String phoneNumber;
    private String message;
    
    // Bilinçli olarak idempotency key eksik
    
    public SendSmsRequest() {
    }

    public SendSmsRequest(String phoneNumber, String message) {
        this.phoneNumber = phoneNumber;
        this.message = message;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
