# PS038 – Enterprise Academic E-Library & Digital Resource Circulation System

A runnable Spring Boot microservices project for the Archivalia Digital Libraries use case.

## Services
- Eureka Server – service discovery
- API Gateway – centralized routing
- Auth Service – JWT login and registration
- Book Service – catalog, search, availability
- Borrow Service – borrow/return lifecycle and Book/Fine communication
- Fine Service – automatic late-fine calculation

## Architecture
Client → API Gateway → Auth / Book / Borrow / Fine
                         ↑
                    Eureka Server

Borrow Service → Book Service
Borrow Service → Fine Service

## Requirements
- JDK 17+
- Maven 3.9+
- Internet access for the first Maven dependency download

## Quick start – Windows
1. Open this folder in PowerShell.
2. Run `.\run-project.bat`.
3. Wait about 30–60 seconds for all services to start.
4. Open:
   - Eureka: http://localhost:8761
   - Gateway: http://localhost:8080

The batch file starts each service in its own terminal window.

## Quick start – Docker
Run:
`docker compose up --build`

Then open:
http://localhost:8761

## Demo credentials
The Auth Service has:
- user / user123
- admin / admin123

Login:
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "user",
  "password": "user123"
}

Copy the returned JWT and use:
Authorization: Bearer <TOKEN>

## Main APIs through the Gateway
POST /api/auth/login
POST /api/auth/register

GET  /api/books
GET  /api/books/search?query=java
GET  /api/books/{id}
POST /api/books
POST /api/borrow/{bookId}
GET  /api/borrow/my
POST /api/borrow/{borrowId}/return
GET  /api/fines/calculate?dueDate=YYYY-MM-DD&returnDate=YYYY-MM-DD

## Review-1 demonstration
1. Show Eureka with registered services.
2. Login and obtain JWT.
3. Search a book through the Gateway.
4. Borrow the book.
5. Return it.
6. Show automatic fine calculation for a late return.
7. Explain service-to-service communication and load-balanced routing.

This is an academic/demo implementation. For production, add HTTPS, persistent secrets, refresh tokens, stronger authorization, centralized logging, monitoring, rate limiting, and production databases.
