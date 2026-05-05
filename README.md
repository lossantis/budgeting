# 💰 Budgeting

A Spring Boot application that combines **budget management**, **DDD-inspired architecture**, and **Spring AI** capabilities such as chat, speech-to-text, and text-to-speech.

This project reflects how I structure backend systems to keep the **domain model clean and independent**, while integrating real-world concerns like HTTP APIs, persistence, containerisation, and AI providers.

---

## ✨ What this project demonstrates

- 🧩 **Domain-Driven Design (DDD)** with clear boundaries between domain, application, and infrastructure
- 🚀 **Spring Boot 4** for API development and dependency management
- 💾 **Spring Data JPA + MySQL** for persistence
- 🤖 **Spring AI + OpenAI** for conversational and speech features
- 🛠️ **Automated developer workflow** with Maven, Spotless, and Lefthook

---

## 🧠 Architecture overview

This diagram illustrates a **Clean Architecture / DDD-inspired structure**, where the domain remains isolated and external concerns are handled through adapters.

```mermaid
mindmap
  root((Budgeting))
    Domain
      Transaction
      Category
      TransactionId
      TransactionRepository
    Application
      PersistTransactionUseCase
      ListTransactionsByCategoryUseCase
      input
      output
    Infrastructure
      HTTP
        TransactionController
        Request/Response DTOs
      Persistence
        TransactionEntity
        JpaTransactionRepository
        TransactionEntityRepository
      AI
        Chat
        Speech-to-text
        Text-to-speech
    External
      MySQL
      OpenAI
      Docker Compose
      Maven
      Lefthook
```

---

## 🧱 DDD approach

This project applies **DDD in a pragmatic and lightweight way**, focusing on clarity and maintainability rather than over-engineering.

### 🧩 Domain layer

The `domain` package contains the core business model:

- `Transaction` as the central entity
- `Category` and `TransactionId` as explicit domain concepts
- `TransactionRepository` defined as a **domain port**

The domain is **fully independent of frameworks** such as Spring or JPA.

---

### ⚙️ Application layer

The `application` package defines the **use cases**:

- `PersistTransactionUseCase`
- `ListTransactionsByCategoryUseCase`

Responsibilities:

1. Receive input
2. Execute business logic
3. Interact with domain through ports
4. Return output models

This keeps business flows **explicit, testable, and easy to follow**.

---

### 🌐 Infrastructure layer

The `infrastructure` package provides adapters for external systems:

- HTTP layer (controllers and DTOs)
- Persistence layer (JPA entities and repositories)
- AI integration

Example: `JpaTransactionRepository` implements the domain contract and handles mapping between domain and persistence models.

---

### 🎯 Why this matters

- 🔒 **Business logic is isolated** from frameworks
- 🔄 **Infrastructure can be replaced** without affecting the domain
- 🧭 **Use cases are explicit and readable**
- 🧪 **Testing is straightforward**

This structure scales well without compromising clarity.

---

## 📦 Dependencies

### 🧱 Core

- `spring-boot-starter`
- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `mysql-connector-j`

---

### 🤖 AI

- `spring-ai-bom`
- `spring-ai-starter-model-openai`

---

### 🧪 Development and testing

- `spring-boot-starter-test`
- `h2` (in-memory database for tests)
- `lombok`
- `spring-boot-docker-compose`

---

## 🔧 Build and tooling

- `spotless-maven-plugin` → code formatting
- `maven-surefire-plugin` → unit tests
- `maven-failsafe-plugin` → integration tests
- `spring-boot-maven-plugin` → packaging and execution
- `maven-compiler-plugin` → compilation setup

---

## 🔑 OpenAI configuration

Available Maven profiles:

- `openai-key-from-env`
- `openai-key-from-dotenv`

These allow flexible configuration without hardcoding secrets.

---

## 🪝 Lefthook

Used to automate Git hooks and enforce quality checks locally.

### pre-commit

- format code
- validate formatting
- compile

### commit-msg

- validate commit message format

### pre-push

- run full verification (`mvn clean verify`)

---

### Setup

```bash
./scripts/setup.sh
```

---

## 🖥️ Local environment

### OpenAI

```properties
OPENAI_API_KEY=your_key_here
```

---

### Database

Docker Compose starts a local MySQL instance:

- database: `transaction`
- user: `app`
- password: `app`
- port: `33307`

---

## 🎯 Why this project is relevant

This project demonstrates:

- 🧠 clean and maintainable backend architecture
- 🧩 clear separation of concerns
- ⚙️ pragmatic use of DDD
- 🤖 real-world AI integration
- 🛠️ production-like development workflow

It is not just a CRUD example, but a **structured backend designed to scale and evolve**.
