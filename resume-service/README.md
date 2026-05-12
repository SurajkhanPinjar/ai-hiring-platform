# Resume Service

Resume Service is a production-style Spring Boot microservice responsible for:

- Resume upload
- Resume metadata management
- Local/S3 storage handling
- Kafka event publishing
- AI processing pipeline triggering
- Resume status tracking

This service is part of the AI Hiring Platform microservices architecture.

---

# Tech Stack

- Java 17
- Spring Boot 3
- Spring Security
- Spring Data JPA
- PostgreSQL
- Apache Kafka
- Swagger/OpenAPI
- AWS S3 SDK
- Maven
- Lombok

---

# Project Structure

```text
resume-service/
│
├── src/main/java/com/aihiringplatform/resume/
│   │
│   ├── config/
│   │   ├── CorsConfig
│   │   ├── KafkaConsumerConfig
│   │   ├── KafkaProducerConfig
│   │   ├── S3Config
│   │   ├── SecurityConfig
│   │   └── SwaggerConfig
│   │
│   ├── controller/
│   │   └── ResumeController
│   │
│   ├── dto/
│   │   ├── ResumeEventDto
│   │   ├── ResumeResponse
│   │   ├── ResumeScoreResponse
│   │   └── ResumeUploadResponse
│   │
│   ├── entity/
│   │   ├── Resume
│   │   └── ResumeStatus
│   │
│   ├── exception/
│   │   ├── FileUploadException
│   │   ├── GlobalExceptionHandler
│   │   └── ResumeNotFoundException
│   │
│   ├── kafka/
│   │   ├── KafkaTopics
│   │   └── ResumeEventProducer
│   │
│   ├── mapper/
│   │   └── ResumeMapper
│   │
│   ├── repository/
│   │   └── ResumeRepository
│   │
│   ├── service/
│   │   ├── ResumeService
│   │   └── impl/
│   │       └── ResumeServiceImpl
│   │
│   ├── storage/
│   │   ├── FileStorageService
│   │   └── LocalStorageService
│   │
│   ├── util/
│   │   └── FileUtils
│   │
│   └── ResumeServiceApplication
│
├── src/main/resources/
│   └── application.yaml
│
├── uploads/
│   └── resumes/
│
└── pom.xml
```

---

# Features

## Resume Upload
- Multipart PDF upload support
- Local file storage
- S3-ready architecture
- Upload validation
- File sanitization

---

## Resume Metadata Management
Stores:
- Resume file information
- Upload timestamps
- Processing status
- AI evaluation score
- Parsed text

---

## Kafka Event-Driven Architecture
Publishes events for:
- Resume uploaded
- Resume processing
- Resume completed
- Resume failed

Topics:
- `resume-uploaded-topic`
- `resume-processing-topic`
- `resume-completed-topic`
- `resume-failed-topic`

---

## AI Processing Ready
Designed for:
- Resume parsing
- Skill extraction
- RAG pipelines
- LLM evaluation
- AI scoring systems
- Agentic workflows

---

# Resume Processing Flow

```text
Resume Upload API
        ↓
Local Storage / AWS S3
        ↓
Save Resume Metadata
        ↓
Publish Kafka Event
        ↓
AI Processing Service
        ↓
Resume Parsing + AI Scoring
        ↓
Update Resume Status
```

---

# Resume Status Lifecycle

```text
UPLOADED
    ↓
PROCESSING
    ↓
COMPLETED / FAILED
```

---

# API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/resumes/upload` | Upload resume |
| GET | `/api/resumes/{resumeId}` | Get resume by ID |
| GET | `/api/resumes/user/{userId}` | Get resumes by user |

---

# Upload Resume API

## Request

Content-Type:

```text
multipart/form-data
```

Parameters:
- `file`
- `userId`

---

## Example CURL

```bash
curl --location 'http://localhost:8082/api/resumes/upload' \
--form 'file=@"/Users/suraj/resume.pdf"' \
--form 'userId="1"'
```

---

# Swagger Documentation

Access Swagger UI:

```text
http://localhost:8082/swagger-ui/index.html
```

---

# PostgreSQL Setup

## Create Database

```bash
createdb resumedb
```

## Verify Database

```bash
psql -l
```

---

# Kafka Setup

Default Kafka bootstrap server:

```text
localhost:9092
```

---

# Application Configuration

Configured in:

```text
src/main/resources/application.yaml
```

Includes:
- PostgreSQL
- Kafka
- Multipart Upload
- Swagger/OpenAPI
- AWS S3
- JWT
- File Storage

---

# Run Application

## Build Project

```bash
mvn clean install
```

## Run Application

```bash
mvn spring-boot:run
```

---

# Current Engineering Concepts Implemented

- Microservices Architecture
- Layered Architecture
- DTO Pattern
- Repository Pattern
- Mapper Pattern
- Exception Handling
- Event-Driven Architecture
- Kafka Messaging
- Storage Abstraction
- REST APIs
- Swagger/OpenAPI
- Multipart Upload Processing
- Production-Style Configurations

---

# Future Enhancements

- AWS S3 upload implementation
- Resume parsing using Apache Tika
- OCR support
- AI scoring engine
- LangChain4j integration
- Vector database integration
- OpenAI/Ollama integration
- DLQ handling
- Kafka retry mechanisms
- Observability
- Prometheus + Grafana
- Distributed tracing
- Kubernetes deployment

---

# Service Status

Current Status:

- Application running successfully on port `8082`
- PostgreSQL integration working
- Swagger working
- Kafka configs ready
- Resume upload APIs ready
- Event publishing architecture ready
- AI processing integration pending

---

# Author

AI Hiring Platform Backend Engineering