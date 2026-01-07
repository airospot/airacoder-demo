package com.airospot.notification.dto;

public class NotificationEvent {
    private String eventType;
    private String customerId;
    private String message;
    private Object payload;
    
    public NotificationEvent() {
    }

    public NotificationEvent(String eventType, String customerId, String message) {
        this.eventType = eventType;
        this.customerId = customerId;
        this.message = message;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getPayload() {
        return payload;
    }

    public void setPayload(Object payload) {
        this.payload = payload;
    }
}
