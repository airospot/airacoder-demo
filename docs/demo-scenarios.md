# Demo Senaryoları

Bu dokümantasyon, Airacoder'ın özelliklerini göstermek için kullanılabilecek demo senaryolarını içerir.

## Senaryo 1: Idempotency Eksikliği Tespiti

### SMS Service
**Problem**: Aynı SMS request'i 2 kere gönderilirse 2 kere SMS gönderilir.

**Airacoder'a Sorulacak:**
- "SMS servisinde idempotency eksik. Aynı request 2 kere gelirse duplicate SMS gönderiliyor. Bunu nasıl düzeltiriz?"

**Beklenen Çözüm:**
- Idempotency key eklenmesi
- Request deduplication mekanizması
- Database'de unique constraint

## Senaryo 2: Null Check Eksikliği

### Campaign Service
**Problem**: `discountRate` null olabilir ama null check yok, NullPointerException riski var.

**Airacoder'a Sorulacak:**
- "Campaign servisinde null check eksik. discountRate null olabilir ama kontrol edilmiyor. Bu sorunu nasıl çözeriz?"

**Beklenen Çözüm:**
- Null check eklenmesi
- Optional kullanımı
- Validation eklenmesi

## Senaryo 3: Güvenlik Açıkları

### Paro Payment Service
**Problem**: 
- API key hard-coded
- Callback authentication yok
- Amount validation eksik

**Airacoder'a Sorulacak:**
- "Paro Payment servisinde güvenlik açıkları var mı? Tespit edip düzeltelim."

**Beklenen Çözüm:**
- API key'in environment variable'a taşınması
- Callback authentication eklenmesi
- Amount validation eklenmesi

## Senaryo 4: Timeout Handling Eksikliği

### Istanbulkart Service
**Problem**: External API çağrısında timeout handling yok, circuit breaker yok.

**Airacoder'a Sorulacak:**
- "Istanbulkart servisinde timeout handling eksik. External API yavaş olursa thread block oluyor. Circuit breaker pattern ekleyelim mi?"

**Beklenen Çözüm:**
- Timeout configuration
- Circuit breaker pattern (Resilience4j)
- Retry mechanism

## Senaryo 5: Sync Chain Anti-pattern

### Notification Orchestrator
**Problem**: Tüm servisler sync çağrılıyor, event-driven değil.

**Airacoder'a Sorulacak:**
- "Notification Orchestrator'da sync chain var. Event-driven yapıya geçelim mi? Flow diagram çıkarabilir misin?"

**Beklenen Çözüm:**
- Event-driven architecture
- Message queue (Kafka/RabbitMQ)
- Async processing
- Flow diagram

## Senaryo 6: Kampanya Çakışması

### Campaign Service
**Problem**: Aynı tarihlerde birden fazla kampanya oluşturulabiliyor, çakışma kontrolü yok.

**Airacoder'a Sorulacak:**
- "Campaign servisinde kampanya çakışması kontrolü eksik. Aynı tarihlerde birden fazla kampanya oluşturulabiliyor. Bunu nasıl engelleriz?"

**Beklenen Çözüm:**
- Date range validation
- Database constraint
- Business rule implementation

## Senaryo 7: API Contract Analizi

**Airacoder'a Sorulacak:**
- "Servisler arası API contract'ları tutarlı mı? API dokümantasyonu oluştur."

**Beklenen Çıktı:**
- OpenAPI/Swagger dokümantasyonu
- Contract consistency analizi
- API versioning önerileri

## Senaryo 8: Exception Handling İyileştirmesi

**Problem**: Exception'lar swallow ediliyor, detaylı log yok.

**Airacoder'a Sorulacak:**
- "Exception handling'i iyileştir. Exception'lar düzgün loglanmıyor ve swallow ediliyor."

**Beklenen Çözüm:**
- Proper exception handling
- Structured logging
- Error response standardization

## Senaryo 9: Hard-coded Değerler

**Problem**: Birçok yerde hard-coded değerler var (timeout, rate limit, vb.)

**Airacoder'a Sorulacak:**
- "Hard-coded değerleri configuration'a taşı. Configuration management ekle."

**Beklenen Çözüm:**
- Configuration properties
- Environment-based configuration
- Configuration management service

## Senaryo 10: Yeni Feature Ekleme

**Airacoder'a Sorulacak:**
- "SMS servisine retry policy ekle. 3 kere denesin, başarısız olursa dead letter queue'ya göndersin."

**Beklenen Çözüm:**
- Retry mechanism
- Dead letter queue
- Configuration for retry attempts

## Test Senaryoları

1. **Duplicate SMS Test**: Aynı request'i 2 kere gönder, duplicate kontrolü yap
2. **Null Campaign Test**: discountRate null olan kampanya oluştur, exception kontrolü yap
3. **Payment Security Test**: Callback endpoint'ine authentication olmadan istek gönder
4. **Timeout Test**: Istanbulkart servisinde yavaş external API simüle et
5. **Sync Chain Test**: Notification Orchestrator'da tüm servislerin sync çağrıldığını doğrula
