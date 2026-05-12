

# AI Processing Service

AI Processing Service is the core AI orchestration engine of the AI Hiring Platform.

This microservice is responsible for:

- Resume PDF parsing
- Resume text extraction
- Resume chunking
- Embedding generation
- Vector database storage
- Retrieval-Augmented Generation (RAG)
- LLM-based resume evaluation
- AI candidate scoring
- Kafka-driven async processing

This service integrates:

- Ollama LLMs
- Weaviate Vector Database
- Apache Tika
- Kafka
- PostgreSQL

---

# High-Level Architecture

```text
                  +----------------------+
                  |   Resume Service     |
                  +----------------------+
                              |
                              |
                   Resume Uploaded Event
                              |
                              v
                  +----------------------+
                  | AI Processing Service |
                  +----------------------+
                              |
          ------------------------------------------------
          |               |               |               |
          v               v               v               v
     PDF Parsing     Embeddings      Vector DB        LLM Scoring
     (Apache Tika)    (Ollama)       (Weaviate)        (Mistral)
          |
          v
     Resume Chunks
          |
          v
      RAG Retrieval
          |
          v
     Final AI Score
```

---

# Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend language |
| Spring Boot 3 | Microservice framework |
| Spring Security | API security |
| Spring Kafka | Event-driven architecture |
| PostgreSQL | Metadata persistence |
| Apache Tika | PDF parsing |
| Ollama | Local LLM inference |
| Mistral | AI evaluation model |
| Weaviate | Vector database |
| Swagger/OpenAPI | API documentation |
| Lombok | Boilerplate reduction |
| Maven | Build tool |

---

# Project Structure

```text
ai-processing-service/
│
├── config/
│   ├── KafkaConsumerConfig
│   ├── KafkaProducerConfig
│   ├── OllamaConfig
│   ├── SecurityConfig
│   ├── SwaggerConfig
│   └── WeaviateConfig
│
├── controller/
│   └── AiProcessingController
│
├── dto/
│   ├── EmbeddingRequest
│   ├── EmbeddingResponse
│   ├── RagQueryRequest
│   ├── RagQueryResponse
│   ├── ResumeParsedDto
│   ├── ResumeProcessingRequest
│   ├── ResumeProcessingResponse
│   └── ResumeScoreDto
│
├── embedding/
│   ├── EmbeddingService
│   └── OllamaEmbeddingService
│
├── entity/
│   ├── ProcessedResume
│   ├── ResumeChunk
│   └── ResumeEmbedding
│
├── exception/
│   ├── AiProcessingException
│   ├── EmbeddingException
│   └── PdfParsingException
│
├── kafka/
│   ├── KafkaTopics
│   ├── ResumeProcessedProducer
│   └── ResumeUploadedConsumer
│
├── llm/
│   ├── OllamaLlmService
│   ├── PromptTemplateService
│   └── ResumeScoringService
│
├── parser/
│   ├── ApacheTikaParserService
│   └── PdfParserService
│
├── rag/
│   ├── ContextBuilderService
│   ├── RagService
│   └── ResumeRetrieverService
│
├── repository/
│   ├── ProcessedResumeRepository
│   └── ResumeChunkRepository
│
├── service/
│   ├── ResumeProcessingService
│   └── ResumeProcessingServiceImpl
│
├── vector/
│   ├── VectorStoreService
│   └── WeaviateService
│
├── workflow/
│   ├── AiEvaluationWorkflow
│   └── ResumeProcessingWorkflow
│
└── AiProcessingServiceApplication
```

---

# Core AI Workflow

## End-to-End Processing Flow

```text
Resume Upload
      ↓
Kafka Event Published
      ↓
ResumeUploadedConsumer
      ↓
ResumeProcessingWorkflow
      ↓
Apache Tika PDF Parsing
      ↓
Extracted Resume Text
      ↓
Chunking
      ↓
Embedding Generation
      ↓
Weaviate Vector Storage
      ↓
RAG Retrieval
      ↓
Prompt Engineering
      ↓
Ollama LLM Evaluation
      ↓
AI Resume Score
      ↓
Resume Completed Event
```

---

# Features

## Resume Parsing

Implemented using Apache Tika.

Capabilities:
- PDF text extraction
- Metadata extraction
- Skill extraction
- Resume content normalization

---

## Embedding Generation

Implemented using Ollama embedding APIs.

Capabilities:
- Chunk-wise embeddings
- Semantic vector generation
- Embedding orchestration
- Vector pipeline processing

---

## Vector Database Integration

Implemented using Weaviate.

Capabilities:
- Semantic vector storage
- Similarity search
- Resume semantic retrieval
- RAG support

---

## RAG Pipeline

Capabilities:
- Chunk retrieval
- Context building
- AI query answering
- Semantic context injection

---

## AI Resume Evaluation

Implemented using Ollama + Mistral.

Capabilities:
- Skill matching
- Experience analysis
- Resume scoring
- AI-generated feedback
- Candidate evaluation

---

## Kafka Event Processing

Capabilities:
- Async resume processing
- Event-driven workflows
- Scalable orchestration
- Distributed processing

---

# Kafka Topics

| Topic | Purpose |
|---|---|
| resume-uploaded-topic | Trigger AI processing |
| resume-processing-topic | Processing status updates |
| resume-completed-topic | Resume AI processing completed |
| resume-failed-topic | Processing failure events |
| embedding-generated-topic | Embedding generation events |
| rag-processing-topic | RAG pipeline events |

---

# API Endpoints

## Base URL

```text
http://localhost:8083/api/ai
```

---

# 1. Process Resume API

## Endpoint

```text
POST /process
```

## Request

```json
{
  "resumeId": 1,
  "userId": 101,
  "fileName": "resume.pdf",
  "fileUrl": "/uploads/resume.pdf",
  "jobDescription": "Looking for Senior Backend Engineer with Kafka and AI experience",
  "model": "mistral",
  "generateEmbeddings": true,
  "enableRag": true
}
```

## Response

```json
{
  "resumeId": 1,
  "userId": 101,
  "processingStatus": "COMPLETED",
  "aiScore": 88.0,
  "summary": "Strong backend engineering profile",
  "embeddingsGenerated": true,
  "ragEnabled": true,
  "success": true,
  "message": "Resume processed successfully"
}
```

---

# 2. Get Processing Status

## Endpoint

```text
GET /status/{resumeId}
```

## Example

```text
GET /status/1
```

---

# 3. Get AI Resume Score

## Endpoint

```text
GET /score/{resumeId}
```

## Example Response

```json
{
  "resumeId": 1,
  "overallScore": 88.0,
  "skillMatchScore": 90.0,
  "experienceScore": 85.0,
  "educationScore": 82.0,
  "matchedSkills": [
    "Java",
    "Kafka",
    "Microservices"
  ],
  "missingSkills": [
    "AWS",
    "Kubernetes"
  ],
  "strengths": "Strong backend engineering",
  "weaknesses": "Limited DevOps certifications",
  "recommendedRole": "Senior AI Backend Engineer"
}
```

---

# 4. RAG Query API

## Endpoint

```text
POST /rag/query
```

## Request

```json
{
  "resumeId": 1,
  "query": "Does the candidate have Kafka experience?",
  "topK": 3,
  "model": "mistral"
}
```

## Response

```json
{
  "resumeId": 1,
  "query": "Does the candidate have Kafka experience?",
  "retrievedChunks": [
    "Worked extensively with Kafka and microservices"
  ],
  "generatedResponse": "Candidate has strong Kafka experience",
  "retrievedChunkCount": 1,
  "success": true,
  "model": "mistral"
}
```

---

# Swagger Documentation

## Swagger UI

```text
http://localhost:8083/swagger-ui/index.html
```

## OpenAPI Docs

```text
http://localhost:8083/v3/api-docs
```

---

# PostgreSQL Setup

## Create Database

```bash
createdb aidb
```

## Verify Database

```bash
psql -l
```

---

# Ollama Setup

## Install Ollama

Official Website:

https://ollama.com

---

## Pull Mistral Model

```bash
ollama pull mistral
```

## Run Ollama

```bash
ollama serve
```

---

# Weaviate Setup

## Docker Run

```bash
docker run -d \
  -p 8080:8080 \
  semitechnologies/weaviate:latest
```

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

# Actuator Endpoints

## Health Check

```text
http://localhost:8083/actuator/health
```

## Metrics

```text
http://localhost:8083/actuator/metrics
```

---

# Production Engineering Concepts Implemented

| Concept | Status |
|---|---|
| Microservices | ✅ |
| Kafka Eventing | ✅ |
| AI Orchestration | ✅ |
| Vector Databases | ✅ |
| Embedding Pipelines | ✅ |
| RAG Architecture | ✅ |
| LLM Integration | ✅ |
| Async Processing | ✅ |
| Prompt Engineering | ✅ |
| Semantic Search | ✅ |
| Distributed Systems | ✅ |
| Workflow Orchestration | ✅ |
| Swagger/OpenAPI | ✅ |
| Layered Architecture | ✅ |
| DTO Pattern | ✅ |
| Repository Pattern | ✅ |

---

# Future Enhancements

Planned improvements:

- LangChain4j integration
- Advanced chunking strategies
- Redis caching
- Retry + DLQ support
- Kubernetes deployment
- OpenAI support
- Multi-model orchestration
- Observability dashboards
- Prometheus + Grafana
- Elasticsearch integration
- Streaming inference
- Resume ranking engine
- AI recruiter chatbot
- Agentic workflows

---

# Current Service Status

| Feature | Status |
|---|---|
| Kafka Integration | ✅ |
| Resume Parsing | ✅ |
| Embedding Generation | ✅ |
| Weaviate Integration | ✅ |
| RAG Pipeline | ✅ |
| Ollama Integration | ✅ |
| AI Resume Evaluation | ✅ |
| Swagger | ✅ |
| PostgreSQL | ✅ |
| Workflow Orchestration | ✅ |

---

# Author

AI Hiring Platform Backend Engineering