Airacoder şunları gösterecek:

Java microservice mimarisini anlayabiliyor

Servisler arası ilişkiyi çözüyor

API contract’ları okuyor

Bug / anti-pattern / iyileştirme öneriyor

Yeni feature ekleyebiliyor

Dokümantasyon & diagram üretebiliyor

PR / commit önerisi yapabiliyor

🧩 Demo Proje Konsepti

Proje Adı (öneri):

airo-middleware-demo


Senaryo:

Bir fintech / telco şirketinin Java tabanlı middleware platformu
SMS, Kampanya, Ödeme (Paro), İstanbulkart entegrasyonları var

🏗️ Genel Mimari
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


Teknoloji varsayımı (müşteriyle uyumlu):

Java 17

Spring Boot

REST

OpenFeign / WebClient

Kafka (opsiyonel)

PostgreSQL / H2 (demo)

Docker (opsiyonel ama çok güçlü demo olur)

📁 Repo Yapısı (GitHub için çok temiz)
airo-middleware-demo/
├── api-gateway/
├── auth-service/
├── customer-service/
├── campaign-service/
├── sms-service/
├── paro-payment-service/
├── istanbulkart-service/
├── notification-orchestrator/
├── common-lib/
│   ├── dto/
│   ├── exception/
│   └── utils/
├── docs/
│   ├── architecture.md
│   ├── api-contracts.md
│   └── demo-scenarios.md
└── README.md

🔌 Servis Rolleri (Özet)
1️⃣ SMS Service

SMS gönderme

Rate limit

Mock provider (demo için)

Hata senaryoları (timeout, retry)

👉 Airacoder demo:

“retry policy iyileştir”

“provider abstraction ekle”

2️⃣ Campaign Service

Kampanya oluştur

SMS / Push tetikle

Kullanıcı segmentasyonu (basit)

👉 Airacoder demo:

“kampanya çakışması bug’ı bul”

“new discount rule ekle”

3️⃣ Paro Payment Service

Ödeme başlat

Callback al

Transaction log

👉 Airacoder demo:

“idempotency eksik”

“security issue tespiti”

4️⃣ Istanbulkart Service

Bakiye sorgu

Kart doğrulama

Mock external API

👉 Airacoder demo:

“timeout handling ekle”

“circuit breaker öner”

5️⃣ Notification Orchestrator

Event alır

SMS / Campaign / Payment sonrası tetikleme yapar

👉 Airacoder demo:

“flow diagram çıkar”

“event-driven mi sync mi tartışması”

STRATEJİ (ÇOK ÖNEMLİ)
❌ Yapmayacağımız şeyler

%100 doğru production kod

Aşırı detaylı business logic

Gerçek provider entegrasyonu

✅ Yapacağımız şeyler

Spring Boot ayağa kalkan servisler

Controller / Service / Repository katmanları

Bilinçli:

❗ idempotency eksik

❗ exception swallow

❗ hard-coded değer

❗ sync çağrı zinciri

❗ missing validation

🧩 PLACEHOLDER KOD TASARIM PRENSİPLERİ
1️⃣ Her Serviste OLMAZSA OLMAZ Dosyalar

Her microservice aynı iskeletle gelsin:

controller/
service/
repository/
dto/
exception/


Ama:

repository → H2 / in-memory

service → basit, hatta hatalı

exception → incomplete

🧪 BİLİNÇLİ DEMO HATALARI (Airacoder Gold Mine)
Alan	Bilinçli Problem
SMS	duplicate send riski
Campaign	null check yok
Payment	idempotency yok
Istanbulkart	timeout yok
Orchestrator	sync chain
🧱 ÖRNEK: SMS SERVICE (Placeholder Mantık)

Ne olacak?

SMS gönderiyor gibi yapacak

Gerçekte sadece log basacak

Aynı request 2 kere gelirse 2 kere gönderir ❌

Airacoder demo’da:

“Bu serviste idempotency yok, ekleyelim mi?”

“Spring Boot 3 + Java 17 kullanarak
SMS, Campaign, Payment, Istanbulkart microservislerinden oluşan
bilinçli olarak eksik ama çalışan bir middleware demo projesi oluştur.

Controller / Service / Repository katmanları olsun

İş logic’i basit ve yer yer eksik olsun

Production-ready OLMASIN

Airacoder’ın analiz edebileceği hatalar bulunsun

H2 veya in-memory yapı kullan

README ekle ve demo amaçlı olduğunu belirt”
Demo kodu ne kadar kusursuzsa, Airacoder o kadar sönük görünür.

Bu yaklaşım:

Müşteride “bizim kodu da anlar” hissi

Senin için gerçek test ortamı

Satış + teknik güven = 💯