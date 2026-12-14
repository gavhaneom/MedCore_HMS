# PRD mapping and implementation status

The supplied 28-page PRD specifies a Next.js 15 + NestJS + PostgreSQL + Prisma reference stack. The requested implementation instead uses React + Spring Boot + MySQL. Product requirements have been mapped to Java/Spring equivalents.

| PRD area | This starter |
|---|---|
| Authentication and 9 roles | JWT login/register; role enum; demo registration assigns Hospital Admin |
| Multi-tenancy | `hospitalId` field on core records; repository-level tenant isolation remains a required hardening task |
| Patients / Doctors | JPA entities and CRUD REST endpoints |
| Appointments | JPA entity and CRUD; unique doctor/time constraint; add patient conflict and transaction locking tests |
| EMR / prescriptions | JPA entities and CRUD foundation |
| Laboratory | Lab order/result entity and CRUD foundation |
| Pharmacy | Medicine/batch fields and CRUD foundation; FIFO/expiry validation remains to implement |
| Billing | Invoice entity and CRUD foundation; payment gateway/webhook not wired |
| Notifications | Notification entity plus WebSocket/STOMP endpoint |
| Analytics | Summary counts endpoint |
| Swagger | springdoc OpenAPI |
| Docker | MySQL + backend + frontend compose services |
| AWS | Deployment architecture documented in README; cloud deployment not performed |

## PRD design points to retain
- Use a permissions matrix for all nine roles.
- Keep patient, doctor and appointment soft-delete semantics; preserve medical records as append-only.
- Use pagination and indexes for hospitalId, patientId, doctorId and appointmentTime.
- Prevent double booking under concurrent requests.
- Verify payments on the server using signed gateway webhooks.
- Seed at least two fictional hospitals, eight doctors, thirty patients and two weeks of appointment history for a polished demo.
- Add unit, integration and end-to-end tests for tenant isolation, patient privacy, concurrent booking, refresh-token reuse, expired medicine and invoice totals.
