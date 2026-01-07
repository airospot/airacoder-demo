# API Contracts

## SMS Service

### POST /api/sms/send
SMS gönderme

**Request:**
```json
{
  "phoneNumber": "5551234567",
  "message": "Test mesajı"
}
```

**Response:**
```json
{
  "success": true,
  "message": "SMS sent",
  "data": {
    "id": 1,
    "phoneNumber": "5551234567",
    "message": "Test mesajı",
    "status": "SENT",
    "sentAt": "2024-01-01T10:00:00"
  }
}
```

### GET /api/sms/status/{id}
SMS durumu sorgulama

## Campaign Service

### POST /api/campaigns
Kampanya oluşturma

**Request:**
```json
{
  "name": "Yılbaşı Kampanyası",
  "description": "Özel indirim",
  "discountRate": 20.0,
  "startDate": "2024-01-01T00:00:00",
  "endDate": "2024-01-31T23:59:59"
}
```

### GET /api/campaigns
Aktif kampanyaları listeleme

### POST /api/campaigns/{id}/trigger
Kampanya tetikleme

## Paro Payment Service

### POST /api/payments/initiate
Ödeme başlatma

**Request:**
```json
{
  "customerId": "CUST123",
  "amount": 100.00,
  "currency": "TRY"
}
```

### GET /api/payments/{transactionId}
Transaction sorgulama

### POST /api/payments/callback
Callback alma (public endpoint)

## Istanbulkart Service

### POST /api/istanbulkart/balance
Bakiye sorgulama

**Request:**
```json
{
  "cardNumber": "1234567890"
}
```

### GET /api/istanbulkart/validate/{cardNumber}
Kart doğrulama

## Notification Orchestrator

### POST /api/notifications/process
Notification işleme

**Request:**
```json
{
  "eventType": "PAYMENT_COMPLETED",
  "customerId": "CUST123",
  "message": "Ödeme tamamlandı"
}
```

## Notlar

- Tüm API'ler RESTful tasarım prensiplerine uygundur
- Response formatı standart `ApiResponse<T>` yapısındadır
- Authentication/Authorization **demo için basitleştirilmiştir**
- Validation **bilinçli olarak eksik** bırakılmıştır (Airacoder testleri için)
