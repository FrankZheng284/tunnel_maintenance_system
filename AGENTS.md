# AGENTS.md

## Project Overview

This is a backend system for a Tunnel Maintenance and Monitoring System.

Tech stack:
- Java 17
- Spring Boot 3
- Spring Data JPA (Hibernate)
- MySQL
- Lombok

Architecture:
- Monolithic backend
- RESTful API design
- AI module (Python FastAPI, called via HTTP)

---

## Project Structure

com.zwx.tunnel
├── controller       # REST API layer
├── service          # Service interfaces
├── service.impl     # Service implementations
├── repository       # JPA repositories
├── entity           # JPA entities (map to DB tables)
├── dto              # (optional) request objects
├── ai               # AI integration (HTTP calls)
├── config           # configuration
└── util             # utilities

---

## Database Design Rules

- Each table corresponds to one Entity
- Use camelCase in Java fields
- Use snake_case in database
- Use `Long` for all IDs
- Use `LocalDateTime` for DATETIME fields

Primary key:
- @Id + @GeneratedValue(strategy = GenerationType.IDENTITY)

DO NOT:
- Do not redesign database structure
- Do not change field names unless explicitly requested

---

## JPA Usage Rules

Repositories:
- All repositories extend JpaRepository<Entity, Long>
- Do NOT write SQL manually unless necessary

Service layer:
- Always go through Repository
- Do NOT access EntityManager directly

Exception handling:
- If entity not found → throw RuntimeException

---

## Coding Rules

General:
- Use Lombok (@Data)
- Use @Service for service classes
- Use @RestController for controllers
- Use @Autowired for dependency injection

Naming:
- Service interface: XxxService
- Implementation: XxxServiceImpl
- Controller: XxxController
- Repository: XxxRepository

---

## API Design Rules

- Use RESTful style

Examples:
GET     /device/list
GET     /device/{id}
POST    /device
PUT     /device/{id}
DELETE  /device/{id}

---

## Business Logic Rules

Important modules:

1. Device (core)
2. SensorData
3. Alarm
4. MaintenanceTask
5. MaintenanceRecord

Flow:
Device → SensorData → AI → Alarm → MaintenanceTask → MaintenanceRecord

---

## AI Integration Rules

- AI is a separate Python service
- Communicate via HTTP (REST API)
- DO NOT implement ML logic in Java
- Only send data and receive results

---

## What the Agent SHOULD DO

- Generate Service and Controller code
- Use existing Entity and Repository
- Follow package structure strictly
- Keep code simple and readable
- Prefer standard JPA methods

---

## What the Agent MUST NOT DO

- Do NOT create new frameworks
- Do NOT switch to MyBatis
- Do NOT modify database schema
- Do NOT introduce complex architecture
- Do NOT generate unnecessary abstractions

---

## Output Rules for Code Generation

- Output complete Java classes
- No explanations unless asked
- Ensure code compiles
- Follow Spring Boot conventions

---

## Development Priority

1. Device module (FIRST)
2. SensorData module
3. Alarm module
4. Maintenance module

Always implement one module at a time.