# Portfolio AI Assistant

An AI-powered chat assistant for a personal portfolio, built with **Spring Boot** and **Spring AI** with **Google's Gemini API**. It answers questions about the portfolio owner using context-aware responses driven by a simple Retrieval-Augmented Generation (RAG) pattern.

---

## Key Features

- **Context-Aware Chat** — Responses are grounded in `about-me.txt` and `system-prompt.txt`, preventing hallucination.
- **Simple RAG Pattern** — Context documents are loaded from the classpath and injected into each AI prompt.
- **Error Resilience** — Graceful fallback messages when the AI service is unavailable.

---

## Tech Stack

| Category   | Technology                     |
| ---------- | ------------------------------ |
| Language   | Java 21                        |
| Framework  | Spring Boot 3.5.13             |
| AI Library | Spring AI 1.1.0                |
| AI Model   | Google Gemini 2.5 Flash Lite   |
| Build Tool | Maven                          |
| Validation | Spring Boot Starter Validation |
| Testing    | Spring Boot Starter Test       |

---

## Project Structure

```
portfolio-ai-assistant/
├── src/main/java/com/khiancarasicas/portfolio_ai_assistant/
│   ├── PortfolioAiAssistantApplication.java   # Main entry point
│   ├── controller/
│   │   └── ChatController.java                # REST controller (POST /api/chat)
│   ├── service/
│   │   ├── ChatService.java                   # Orchestrates AI chat with RAG prompt
│   │   └── DocumentService.java               # Loads context files from classpath
│   ├── dto/
│   │   ├── ChatRequest.java                   # Request record (message)
│   │   └── ChatResponse.java                  # Response record (response)
│   └── exception/
│       └── GlobalExceptionHandler.java        # Global exception handling
│
├── src/main/resources/
│   ├── application.yaml                       # App configuration
│   └── data/
│       ├── about-me.txt                       # Portfolio context (bio, skills)
│       └── system-prompt.txt                  # AI behavior rules
│
├── src/test/java/                             # Unit & integration tests
├── pom.xml                                    # Maven dependencies & plugins
└── mvnw / mvnw.cmd                            # Maven wrapper scripts
```

---

## Setup, Installation & Running

### Prerequisites

- **Java 21** or higher
- **Maven** 3.8+ (or use the included Maven wrapper)
- A valid **Google Gemini API key** — get one at [Google AI Studio](https://aistudio.google.com/)

### Installation

1. **Clone the repository:**

   ```bash
   git clone https://github.com/00-khi/portfolio-ai-assistant.git
   cd portfolio-ai-assistant
   ```

2. **Set the Gemini API key** as an environment variable:

   **Windows (CMD):**

   ```cmd
   set GEMINI_API_KEY=your_api_key_here
   ```

   **Windows (PowerShell):**

   ```powershell
   $env:GEMINI_API_KEY="your_api_key_here"
   ```

   **Linux / macOS:**

   ```bash
   export GEMINI_API_KEY="your_api_key_here"
   ```

### Run Commands

```bash
# Build the project
./mvnw clean package          # Linux/macOS
mvnw.cmd clean package        # Windows

# Run the application (development)
./mvnw spring-boot:run        # Linux/macOS
mvnw.cmd spring-boot:run      # Windows

# Run tests
./mvnw test                   # Linux/macOS
mvnw.cmd test                 # Windows

# Build and run as standalone JAR
./mvnw clean package
java -jar target/portfolio-ai-assistant-0.0.1-SNAPSHOT.jar
```

The server starts on **http://localhost:8080**.

---

## Environment Variables

| Variable         | Description                | Required |
| ---------------- | -------------------------- | -------- |
| `GEMINI_API_KEY` | Your Google Gemini API key | Yes      |

---

## API Usage

### Chat Endpoint

Send a POST request to `/api/chat` with a JSON body containing the user's message.

**Endpoint:** `POST http://localhost:8080/api/chat`

**Request:**

```json
{
  "message": "What skills do you have?"
}
```

**Response:**

```json
{
  "response": "I work with Java, Spring Boot, Next.js, TypeScript, and I'm currently learning Docker and AI-integrated projects. 🚀"
}
```

### Example with cURL

```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d "{\"message\": \"Where are you from?\"}"
```

### Example with JavaScript (Fetch API)

```javascript
const res = await fetch("http://localhost:8080/api/chat", {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({ message: "What are you learning?" }),
});

const data = await res.json();
console.log(data.response);
```

---

## Configuration

Configuration lives in `src/main/resources/application.yaml`:

```yaml
spring:
  ai:
    model:
      chat: google-genai
    google:
      genai:
        api-key: ${GEMINI_API_KEY}
        chat:
          options:
            model: gemini-2.5-flash-lite
            temperature: 0.7

server:
  port: 8080
```

| Setting                | Value                   | Description                    |
| ---------------------- | ----------------------- | ------------------------------ |
| `server.port`          | `8080`                  | HTTP port the app listens on   |
| `spring.ai.model.chat` | `google-genai`          | AI provider selection          |
| `model`                | `gemini-2.5-flash-lite` | Gemini model used for chat     |
| `temperature`          | `0.7`                   | Creativity level (0.0–1.0)     |
| `api-key`              | `${GEMINI_API_KEY}`     | Read from environment variable |
