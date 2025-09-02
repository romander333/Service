## Mini Test: Two Spring Boot Apps with Postgres and Docker
📌 Overview

This project demonstrates a minimal microservices setup with two Spring Boot services and Postgres, orchestrated using docker-compose.

auth-api (Service A):
Handles user authentication (register/login with JWT) and exposes a protected /process endpoint. Calls data-api for text transformation and logs the result in Postgres.

data-api (Service B):
Provides a /transform endpoint that only accepts requests from auth-api via a shared internal token. Performs a simple text transformation.

Postgres:
Stores users and processing logs.

# ⚙️ Architecture

auth-api (Spring Boot, Web + Security + JPA)

data-api (Spring Boot, Web)

postgres (database)

Communication:

Client → auth-api → data-api

Auth via JWT, internal communication secured with X-Internal-Token.

# 📂 Repo Structure
/auth-api        # Spring Boot project for authentication + processing
/data-api        # Spring Boot project for text transformation
docker-compose.yml
README.md

# 🛠️ Requirements

Docker & Docker Compose

Maven (for local build, optional if building inside Docker)

# 🚀 Run Instructions
1. Build applications
   mvn -f auth-api/pom.xml clean package -DskipTests
   mvn -f data-api/pom.xml clean package -DskipTests

2. Start with Docker Compose
   docker compose up -d --build


Services:

auth-api: http://localhost:8080

data-api: http://localhost:8081

postgres: running internally

# 🔑 Environment Variables

Set in docker-compose.yml:

auth-api

POSTGRES_URL=jdbc:postgresql://postgres:5432/demo

POSTGRES_USER=demo

POSTGRES_PASSWORD=demo

JWT_SECRET=secret-key

INTERNAL_TOKEN=my-internal-secret

data-api

INTERNAL_TOKEN=my-internal-secret

postgres

POSTGRES_DB=demo

POSTGRES_USER=demo

POSTGRES_PASSWORD=demo

# 📘 API Endpoints
Note: The curl examples are shown for Unix/Linux shells (bash).
> On Windows PowerShell, you can either:
> 1) Use Git Bash or WSL, or
> 2) Test the endpoints using Postman or any REST client.
1. Register
   curl -X POST http://localhost:8080/api/auth/register \
   -H "Content-Type: application/json" \
   -d '{"email":"a@a.com","password":"pass"}'


Response: 201 Created

2. Login
   curl -X POST http://localhost:8080/api/auth/login \
   -H "Content-Type: application/json" \
   -d '{"email":"a@a.com","password":"pass"}'


Response example:

{ "token": "jwt-token-here" }

3. Process (Protected)
   curl -X POST http://localhost:8080/api/process \
   -H "Authorization: Bearer <token>" \
   -H "Content-Type: application/json" \
   -d '{"text":"hello"}'


Expected response:

{ "input": "hello", "result": "olleh" }


Also, a row is stored in processing_log table.

# ✅ Acceptance Criteria

Register & login works via auth-api.

/process requires JWT token.

auth-api calls data-api with X-Internal-Token.

data-api rejects requests without a valid internal token.

Processing logs are stored in Postgres.

# 🗂️ Database Schema
users
id (UUID)	email	password_hash
processing_log
id (UUID)	user_id	input_text	output_text	created_at
🧹 Cleanup
docker compose down -v