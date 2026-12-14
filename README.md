# MedCore HMS — Hospital Management System

A Java 21 + Spring Boot + React starter implementation using MySQL, Spring Data JPA/Hibernate, Spring Security, JWT, REST, Swagger, WebSocket and Docker.

> **Important:** This is a development/demo starter, not a certified clinical system. Use fictional data only. Before real hospital use, complete security hardening, audit/compliance review, backups, encryption, access-control testing, payment verification and clinical validation.

## Stack
- Frontend: React, Vite, HTML5, CSS3, Bootstrap
- Backend: Java 21, Spring Boot 3.4, Spring Data JPA, Hibernate
- Database: MySQL 8
- Security: Spring Security + JWT (access-token demo)
- API docs: springdoc Swagger UI
- Real-time: Spring WebSocket/STOMP
- Build/deployment: Maven, Docker Compose; AWS deployment notes below

## Included starter modules
Login/register, dashboard, patients, doctors, appointments, EMR, prescriptions, laboratory, pharmacy inventory, billing, notifications and analytics.
The frontend provides a working dashboard shell and module navigation. Backend entities and REST endpoints provide a foundation to extend each workflow.

## Requirements
- JDK 21
- Docker Desktop (recommended) OR MySQL 8 installed locally
- Node.js 20+
- Maven 3.9+ (or use the included Maven wrapper after adding one)

## Run with Docker (easiest)
1. Extract the ZIP.
2. Open a terminal in the `MedCore-HMS` folder.
3. Copy `.env.example` to `.env` and change the JWT secret for your environment.
4. Run:
   ```bash
   docker compose up --build
   ```
5. Open:
   - Frontend: http://localhost:5173
   - Backend: http://localhost:8080
   - Swagger: http://localhost:8080/swagger-ui/index.html
   - Health: http://localhost:8080/actuator/health

Docker Compose starts MySQL, backend and frontend. The first backend start may take a minute while Maven downloads dependencies.

## Run without Docker
### 1. Start MySQL
Create a database named `medcore_hms`. Update the database username/password in `backend/src/main/resources/application.yml` or environment variables.

### 2. Start backend
```bash
cd backend
mvn spring-boot:run
```

### 3. Start frontend (new terminal)
```bash
cd frontend
npm install
npm run dev
```
Open http://localhost:5173.

## Demo account
Register a new account from the UI. The registration endpoint assigns the `HOSPITAL_ADMIN` role for this demo. Do not use this default role assignment in a real deployment.

## API examples
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/patients`
- `POST /api/patients`
- `GET /api/doctors`
- `POST /api/appointments`
- `GET /api/analytics/summary`
- `GET /api/notifications`
- Swagger UI: `/swagger-ui/index.html`

Most business endpoints require `Authorization: Bearer <accessToken>`. Login returns a JWT. The starter uses a simple access-token flow; refresh-token rotation, email OTP and password reset must be added before production.

## Project layout
```
MedCore-HMS/
  backend/     Spring Boot REST API, security, JPA entities
  frontend/    React + Bootstrap dashboard
  docker-compose.yml
  .env.example
```

## Important implementation notes
- The PRD describes PostgreSQL/Next.js/NestJS in its original approved stack. This version deliberately adapts the same product scope and domain requirements to your requested React + Java 21 + Spring Boot + MySQL stack.
- Tenant isolation is represented by `hospitalId` fields in the domain model. Enforce tenant scoping in every repository query/service before production.
- Payments are represented as invoice/payment status data only. Connect Razorpay/Stripe using server-side verified webhooks; never trust a browser payment-success flag.
- AWS deployment: build the backend Docker image and deploy to ECS or EC2; use RDS for MySQL, S3 for uploaded reports, Secrets Manager for credentials, HTTPS via ALB/Nginx, and CloudWatch for logs. Do not expose MySQL publicly.
- WebSocket endpoint: `/ws`; application destination prefix `/app`, broker `/topic`.
- Medical records should be append-only in a real implementation. Add immutable audit trails and encryption at rest/in transit.

## Suggested next development milestones
1. Add hospital/department onboarding and complete role-permission matrix.
2. Add doctor weekly availability and transactional double-booking prevention.
3. Complete EMR, prescription PDF, lab review and pharmacy FIFO/expiry workflows.
4. Implement invoice line items and verified Razorpay webhook.
5. Add tests for tenant isolation, patient privacy, booking concurrency, inventory expiry and invoice totals.
6. Add CI/CD, architecture diagram, ER diagram, seeded fictional demo data and a 5–8 minute walkthrough.
