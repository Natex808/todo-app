# Yapılacaklar Listesi (Spring Boot + JSON)

MBP 205 dersi proje ödevi için geliştirdiğim, görevleri bir **JSON dosyasına** kaydeden ve oradan okuyan basit bir Spring Boot uygulaması.

## Kullanılan teknolojiler
- Java 21 (Eclipse Temurin / OpenJDK)
- Spring Boot 4.2.0
- Maven (Maven Wrapper ile)
- Bağımlılıklar: Spring Web (`spring-boot-starter-webmvc`), Validation, Spring Boot DevTools
- Arayüz: düz HTML + JavaScript (`src/main/resources/static/index.html`)

## Çalıştırma
```bash
./mvnw spring-boot:run
```
veya IntelliJ IDEA'da `TodoAppApplication` sınıfını çalıştırın.

Tarayıcıda: http://localhost:8080

Görevler proje klasöründeki `data/todos.json` dosyasına kaydedilir (dosya yoksa ilk çalıştırmada oluşturulur).

## REST API
| Metot | Adres | Açıklama |
|---|---|---|
| GET | `/api/todos` | Tüm görevleri listeler |
| GET | `/api/todos/{id}` | Tek bir görevi getirir |
| POST | `/api/todos` | Yeni görev ekler |
| PUT | `/api/todos/{id}` | Görevi günceller |
| PATCH | `/api/todos/{id}/toggle` | Tamamlandı durumunu değiştirir |
| DELETE | `/api/todos/{id}` | Görevi siler |

Örnek istek gövdesi:
```json
{ "title": "Raporu bitir", "description": "Spring Boot ödevi" }
```

## Katmanlı yapı
```
com.ogrenci.todo_app
├── controller   → HTTP isteklerini karşılar (TodoController)
├── service      → İş kuralları (TodoService)
├── repository   → JSON dosyasına okuma/yazma (TodoRepository)
├── model        → Veri sınıfı (Todo)
├── dto          → İstek verisi ve doğrulama (TodoRequest)
└── exception    → Hata yönetimi (TodoNotFoundException, GlobalExceptionHandler)
```
