# 🔗 URL Shortener Service

A production-ready **URL Shortener** built with **Java 17** and **Spring Boot 3.5.7**, developed as part of a technical evaluation.  
This service converts long URLs into compact, persistent short urls  and allows retrieval of the original URL.

---

## 🚀 Features

✅ Generate a short URL from a long one  
✅ Retrieve the original URL from its short version  
✅ Identical long URLs always produce the same short code  
✅ Short codes are **unique** and limited to **10 characters**  
✅ Persistent storage via **PostgreSQL** and **Liquibase**  
✅ Fully validated URLs with error handling  
✅ Extensive unit and integration testing  
✅ Swagger API documentation built in

---

## 🧱 Architecture Overview

The system follows a clean layered architecture:


| Layer | Responsibility |
|-------|----------------|
| **Controller** | Exposes REST endpoints for shortening and retrieving URLs |
| **Service** | Handles business logic, validation, and collision-safe code generation |
| **Repository** | Persists data using Spring Data JPA |
| **Database** | PostgreSQL with Liquibase-managed migrations |

---

## 🧩 Tech Stack

| Category | Technology                                     |
|-----------|------------------------------------------------|
| Language | **Java 17**                                    |
| Framework | **Spring Boot 3.5.7**                          |
| ORM | **Spring Data JPA**                            |
| Database | **PostgreSQL**                                 |
| Migrations | **Liquibase**                                  |
| Hashing | **SHA-512** (via Apache Commons Codec)         |
| Testing | **JUnit 5**, **MockMvc**, **Spring Boot Test** |
| Build Tool | **Maven**                                      |
| Documentation         | Swagger (Springdoc OpenAPI) |

---

🧪 Swagger UI

Once the application is running, open the Swagger documentation at:

👉 http://localhost:8080/swagger-ui/index.html

Endpoints Overview
HTTP Method	Endpoint	Description
POST	/api/url/shorten	Generate a short URL
GET	/api/url/{shortCode}	Retrieve the original URL


## ⚙️ Setup Instructions

### 🪶 Prerequisites
- Java 17+
- Maven 3+
- PostgreSQL running locally 

### 🧾 Database Configuration
In `application.yml`:

```yaml
spring:
  datasource:
    driver-class-name: org.postgresql.Driver
    url: jdbc:postgresql://localhost:5432/url-service
    username: postgres
    password: root
  liquibase:
    change-log: classpath:db/changelog/db.changelog-master.xml
base:
  url: http://localhost:8080/

💡 Liquibase will automatically create the database tables on startup.

▶️ Running the Application

mvn clean install
mvn spring-boot:run

The API will start at:
👉 http://localhost:8080

📡 API Endpoints
1️⃣ Shorten a URL

POST /api/url/shorten

Request Body
{
  "originalUrl": "https://example.com/test/long/url/path"
}

Response
{
  "shortUrl": "http://localhost:8080/1da890b751",
  "shortCode": "1da890b751"
}

2️⃣ Retrieve Original URL

GET /api/url/{shortCode}

Example
GET /api/url/1da890b751

Response
{
  "originalUrl": "https://example.com/test/long/url/path"
}

🧪 Testing

The project includes comprehensive tests that cover:

URL shortening and retrieval

Validation of invalid URLs

Persistence across sessions

Duplicate URL handling

Short code length verification

Run all tests with:

mvn test

🧠 Design Choices & Justifications
Design Choice	Reasoning
SHA-512 Hashing (10 chars)	Simple, deterministic, and collision-resistant for identical URLs
Liquibase	Ensures database schema consistency across environments
Spring Data JPA	Reduces boilerplate for repository access
FunctionalError & @ControllerAdvice	Provides clean global error handling
Unit + Integration Tests	Ensures correctness, persistence, and reliability


