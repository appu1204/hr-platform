# Enterprise HR Platform

A modular microservices-based Human Resources (HR) platform built with **Java 21**, **Spring Boot**, **Maven**, and **MySQL**.

---

## Architecture Overview

The platform is organized as a multi-module monorepo where each domain microservice is developed and tested independently before integration.

| Service | Path | Responsibility | Status |
| :--- | :--- | :--- | :--- |
| **Employee Service** | `services/employee-service` | Employee onboarding, profiles, departments, and status lifecycle | In Development |
| **Attendance Service** | `services/attendance-service` | Daily attendance, shifts, and leave tracking | Skeleton |
| **Payroll Service** | `services/payroll-service` | Salary structure, deductions, and payroll runs | Skeleton |
| **Notification Service** | `services/notification-service` | Asynchronous email and system notifications | Skeleton |
| **Gateway Service** | `services/gateway-service` | Unified API gateway, routing, and edge security | Planned |

---

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot 4.2.0 (WebMVC, Data JPA, Validation, Actuator)
- **Database:** MySQL (`mysql-connector-j`)
- **Build Tool:** Apache Maven (with included Maven Wrapper `mvnw` / `mvnw.cmd`)
- **Utilities:** Lombok

---

## Repository Structure

```text
hr-platform/
├── .github/workflows/       # CI/CD pipelines
├── docker/                  # Containerization and local compose configs
├── docs/                    # Architecture diagrams and API documentation
├── infrastructure/          # Cloud and deployment manifests
├── services/                # Domain microservices
│   ├── employee-service/
│   ├── attendance-service/
│   ├── notification-service/
│   └── payroll-service/
├── .gitignore
├── pom.xml                  # Parent Maven POM (com.hr:hr-platform)
└── README.md
```

---

## Git Branching Workflow

This repository follows a structured **Git Flow** workflow:

```text
main                       (Production / release-ready builds only)
 └── develop               (Integration branch with base skeleton & completed services)
      └── feature/<name>   (Isolated feature branches, built and merged one at a time)
```

1. **Branch from `develop`** for a single service (for example, `feature/employee-service`).
2. **Develop and test** exclusively inside that service's folder.
3. **Merge into `develop`** (`--no-ff` or Pull Request) once tests pass.
4. **Promote `develop` to `main`** when services are verified and ready for production release.

---

## Prerequisites

- **Java Development Kit (JDK) 21+**
- **MySQL 8+** (for local database persistence)
- **Git**

*(No global Maven installation is required — use the included `mvnw` / `mvnw.cmd` wrapper inside each service.)*

---

## Getting Started

1. **Clone the repository and switch to `develop`:**
   ```bash
   git clone https://github.com/appu1204/hr-platform.git
   cd hr-platform
   git checkout develop
   ```

2. **Configure local environment / database properties** inside the target service's `src/main/resources/application.properties` (or a git-ignored `application-local.properties` / `.env`).

3. **Run tests for a service:**
   - **Windows (PowerShell):**
     ```powershell
     .\services\employee-service\mvnw.cmd -f .\services\employee-service\pom.xml test
     ```
   - **Linux / macOS:**
     ```bash
     ./services/employee-service/mvnw -f ./services/employee-service/pom.xml test
     ```

4. **Run a service locally:**
   - **Windows (PowerShell):**
     ```powershell
     .\services\employee-service\mvnw.cmd -f .\services\employee-service\pom.xml spring-boot:run
     ```
   - **Linux / macOS:**
     ```bash
     ./services/employee-service/mvnw -f ./services/employee-service/pom.xml spring-boot:run
     ```

---

## Contributing & Coding Standards

- Create feature branches from `develop` using `feature/<service-name>`.
- Keep business logic, controllers, DTOs, and repositories scoped cleanly within the service module.
- Write clear Javadoc on public service/controller contracts and concise inline comments explaining *why* non-obvious business rules exist.
- Ensure all unit and integration tests pass before merging back into `develop`.
