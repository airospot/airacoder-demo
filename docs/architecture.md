# Mimari Dokümantasyon

## Genel Bakış

Bu proje, fintech/telco sektörü için Java tabanlı bir middleware platformudur. Microservice mimarisi kullanılarak geliştirilmiştir.

## Mimari Diyagram

```
                    API Gateway (8080)
                           |
        +------------------+------------------+
        |                  |                  |
   Auth Service    Customer Service    Campaign Service
   (8086)          (8087)              (8082)
                                            |
        +------------------+------------------+
        |                  |                  |
   SMS Service      Paro Payment      Istanbulkart
   (8081)           Service (8083)     Service (8084)
                                            |
                           Notification Orchestrator (8085)
```

## Servisler

### 1. API Gateway (Port: 8080)
- Tüm isteklerin giriş noktası
- Routing ve load balancing
- Authentication/Authorization (basit)

### 2. Auth Service (Port: 8086)
- Kullanıcı kimlik doğrulama
- Token yönetimi
- Session yönetimi

### 3. Customer Service (Port: 8087)
- Müşteri bilgileri yönetimi
- Müşteri profilleri
- Segmentasyon

### 4. Campaign Service (Port: 8082)
- Kampanya oluşturma ve yönetimi
- Kampanya kuralları
- SMS/Push tetikleme

### 5. SMS Service (Port: 8081)
- SMS gönderme
- Rate limiting
- Mock provider entegrasyonu

### 6. Paro Payment Service (Port: 8083)
- Ödeme işlemleri
- Transaction yönetimi
- Callback handling

### 7. Istanbulkart Service (Port: 8084)
- Kart doğrulama
- Bakiye sorgulama
- Mock external API

### 8. Notification Orchestrator (Port: 8085)
- Event processing
- Servisler arası koordinasyon
- Notification flow yönetimi

## Teknoloji Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Cloud 2023.0.0**
- **H2 Database** (in-memory, demo için)
- **Maven** (multi-module)
- **OpenFeign** (servisler arası iletişim)
- **REST APIs**

## Veri Akışı

1. Client → API Gateway
2. API Gateway → Auth Service (authentication)
3. API Gateway → İlgili servis
4. Servis → Diğer servisler (gerekirse)
5. Notification Orchestrator → SMS/Campaign/Payment servisleri

## Notlar

- Bu proje **demo amaçlıdır** ve production-ready değildir
- Tüm servisler **H2 in-memory database** kullanmaktadır
- Gerçek provider entegrasyonları **yoktur** (mock kullanılır)
- Bilinçli olarak **eksik/hatalı kodlar** içermektedir (Airacoder testleri için)
