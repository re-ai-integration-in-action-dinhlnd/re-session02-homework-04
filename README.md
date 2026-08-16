# Spring AI: Chuyển đổi linh hoạt giữa Ollama (Local) & OpenRouter (Cloud)

Dự án Spring Boot mẫu cấu hình Spring AI hỗ trợ chuyển đổi linh hoạt giữa mô hình chạy tại máy cục bộ (Ollama) và mô hình chạy trên đám mây (OpenRouter) thông qua Spring Profiles.

---

## 1. Cấu hình các file

### 1.1 `build.gradle`
Khai báo `spring-ai-bom` cùng 2 starter `spring-ai-ollama-spring-boot-starter` và `spring-ai-openai-spring-boot-starter`. Task `bootRun` được cấu hình tự động nạp các biến từ file `.env` nếu có.

### 1.2 `src/main/resources/application.properties` (Default Profile)
Kích hoạt profile `local` làm mặc định:
```properties
spring.application.name=re-session02-homework-04
spring.profiles.active=local
```

### 1.3 `src/main/resources/application-local.properties` (Local Profile)
Kết nối Ollama local tại cổng `11434` với model `qwen2.5-coder:7b`:
```properties
spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.options.model=qwen2.5-coder:7b
spring.autoconfigure.exclude=org.springframework.ai.autoconfigure.openai.OpenAiAutoConfiguration
```

### 1.4 `src/main/resources/application-cloud.properties` (Cloud Profile)
Kết nối OpenRouter Cloud gọi model `google/gemini-2.5-flash` qua chuẩn tương thích OpenAI:
```properties
spring.ai.openai.base-url=https://openrouter.ai/api/v1
spring.ai.openai.api-key=${OPENROUTER_API_KEY}
spring.ai.openai.chat.options.model=google/gemini-2.5-flash
spring.autoconfigure.exclude=org.springframework.ai.autoconfigure.ollama.OllamaAutoConfiguration
```

---

## 2. Hướng dẫn chạy ứng dụng từ dòng lệnh (CLI)

### Chạy với Profile Cloud (OpenRouter)

#### Bước 1: Điền API Key vào file `.env`
Mở file `.env` và điền key OpenRouter của bạn:
```env
OPENROUTER_API_KEY=sk-or-v1-xxxxxxxxxxxxxxxxxxxx
```
*(File `.env` đã được cấu hình tự động bỏ qua trong `.gitignore` để tránh lộ thông tin nhạy cảm).*

#### Bước 2: Khởi chạy Spring Boot với profile `cloud`

**Sử dụng Gradle Wrapper (Tự động nhận diện `.env`):**
```bash
./gradlew bootRun --args='--spring.profiles.active=cloud'
```
*(Trên Windows: `gradlew.bat bootRun --args='--spring.profiles.active=cloud'`)*

**Hoặc chạy kèm biến môi trường trực tiếp trên 1 dòng (macOS / Linux):**
```bash
OPENROUTER_API_KEY="sk-or-v1-xxx" ./gradlew bootRun --args='--spring.profiles.active=cloud'
```

**Hoặc chạy từ file JAR đã đóng gói:**
```bash
./gradlew build -x test
OPENROUTER_API_KEY="sk-or-v1-xxx" java -jar build/libs/re-session02-homework-04-0.0.1-SNAPSHOT.jar --spring.profiles.active=cloud
```

---

### Chạy với Profile Local (Ollama - Mặc định)
Chỉ cần đảm bảo Ollama đang chạy (`ollama run qwen2.5-coder:7b`), sau đó chạy lệnh:
```bash
./gradlew bootRun
```
Hoặc chỉ định rõ profile:
```bash
./gradlew bootRun --args='--spring.profiles.active=local'
```

---

## 3. Kiểm tra hoạt động (Postman / cURL)

### Qua cURL:
```bash
curl "http://localhost:8080/api/ai/chat?message=Hello"
```

### Qua Postman:
- **GET Request:** `http://localhost:8080/api/ai/chat?message=Xin chào!`
- **POST Request:** `http://localhost:8080/api/ai/chat` với Body JSON:
  ```json
  {
    "message": "Viết một hàm Java tính giai thừa"
  }
  ```
