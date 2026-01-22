# Airacoder Demo - Middleware Platform

> ⚠️ **DEMO PROJESİ**: Bu proje Airacoder'ın özelliklerini göstermek için oluşturulmuş bir demo projedir. Production-ready değildir ve bilinçli olarak eksik/hatalı kodlar içermektedir.

## 🎯 Proje Amacı

Bu proje, Airacoder'ın Java microservice mimarisini anlama, servisler arası ilişkileri çözme, API contract'ları okuma, bug/anti-pattern tespiti, yeni feature ekleme ve dokümantasyon üretme yeteneklerini göstermek için tasarlanmıştır.

## 🏗️ Mimari

```
API Gateway
   |
   ├── Auth Service
   |
   ├── Customer Service
   |
   ├── Campaign Service
   |
   ├── SMS Service
   |
   ├── Paro Payment Service
   |
   ├── Istanbulkart Integration Service
   |
   └── Notification Orchestrator
```

## 🛠️ Teknoloji Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Cloud 2023.0.0**
- **REST APIs**
- **OpenFeign / WebClient** (servisler arası iletişim)
- **H2 Database** (demo için in-memory)
- **Maven** (multi-module)

## 📁 Proje Yapısı

```
airacoder-demo/
├── api-gateway/              # API Gateway servisi
├── auth-service/             # Kimlik doğrulama servisi
├── customer-service/         # Müşteri yönetimi servisi
├── campaign-service/         # Kampanya yönetimi servisi
├── sms-service/              # SMS gönderme servisi
├── paro-payment-service/    # Paro ödeme servisi
├── istanbulkart-service/     # İstanbulkart entegrasyon servisi
├── notification-orchestrator/ # Bildirim orkestrasyon servisi
├── common-lib/               # Ortak kütüphane (DTO, Exception, Utils)
└── docs/                     # Dokümantasyon
```

## 🚀 Çalıştırma

### Tüm Servisleri Build Etme

```bash
mvn clean install
```

### Servisleri Çalıştırma

Her servis ayrı bir Spring Boot uygulamasıdır. Her birini ayrı terminalde çalıştırabilirsiniz:

```bash
# SMS Service
cd sms-service
mvn spring-boot:run

# Campaign Service
cd campaign-service
mvn spring-boot:run

# Paro Payment Service
cd paro-payment-service
mvn spring-boot:run

# ... diğer servisler
```

## 🧪 Bilinçli Demo Hataları

Bu proje, Airacoder'ın analiz yeteneklerini göstermek için bilinçli olarak eksik/hatalı kodlar içermektedir:

| Servis | Bilinçli Problem |
|--------|------------------|
| SMS Service | Duplicate send riski (idempotency eksik) |
| Campaign Service | Null check eksik, kampanya çakışması kontrolü yok |
| Paro Payment Service | Idempotency eksik, güvenlik açıkları |
| Istanbulkart Service | Timeout handling eksik, circuit breaker yok |
| Notification Orchestrator | Sync çağrı zinciri (event-driven değil) |

## 📚 Servisler

### 1. SMS Service
- SMS gönderme işlevselliği
- Rate limiting (basit)
- Mock provider (demo için)
- **Bilinçli Problem**: Aynı request 2 kere gelirse 2 kere gönderir (idempotency yok)

### 2. Campaign Service
- Kampanya oluşturma
- SMS/Push tetikleme
- Kullanıcı segmentasyonu (basit)
- **Bilinçli Problem**: Null check eksik, kampanya çakışması kontrolü yok

### 3. Paro Payment Service
- Ödeme başlatma
- Callback alma
- Transaction log
- **Bilinçli Problem**: Idempotency eksik, güvenlik açıkları

### 4. Istanbulkart Service
- Bakiye sorgulama
- Kart doğrulama
- Mock external API
- **Bilinçli Problem**: Timeout handling eksik, circuit breaker yok

### 5. Notification Orchestrator
- Event alma
- SMS/Campaign/Payment sonrası tetikleme
- **Bilinçli Problem**: Sync çağrı zinciri (event-driven değil)

## 🔍 Airacoder Demo Senaryoları

Bu proje ile Airacoder'da test edebileceğiniz senaryolar:

1. **Bug Tespiti**: "SMS servisinde idempotency eksik, ekleyelim mi?"
2. **Anti-pattern Tespiti**: "Notification Orchestrator'da sync chain var, event-driven yapıya geçelim mi?"
3. **Güvenlik Analizi**: "Paro Payment servisinde güvenlik açıkları var mı?"
4. **Mimari İyileştirme**: "Circuit breaker pattern ekleyelim mi?"
5. **API Contract Analizi**: "Servisler arası API contract'ları tutarlı mı?"
6. **Dokümantasyon**: "Flow diagram çıkar" veya "API dokümantasyonu oluştur"

## 📝 Notlar

- Bu proje **production-ready değildir**
- Tüm servisler **demo amaçlı** basit mantık içerir
- Database olarak **H2 in-memory** kullanılmaktadır
- Gerçek provider entegrasyonları **yoktur** (mock kullanılır)
- Bilinçli hatalar **Airacoder'ın analiz yeteneklerini göstermek** içindir

## 📄 Lisans

Bu proje demo amaçlıdır ve herhangi bir lisans kısıtlaması yoktur.

## 🤝 Katkıda Bulunma

Bu bir demo projedir. Airacoder testleri için kullanılabilir.

---

**Not**: Bu proje Airacoder'ın özelliklerini göstermek için oluşturulmuştur. Production ortamında kullanılmamalıdır.
