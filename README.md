# ReserveHub

A resource booking and management system that enables
organizations to manage shared resources, control availability,
and handle reservations.

## Overview

ReserveHub supports resource reservation scenarios such as
university laboratories, meeting rooms, coworking spaces,
and shared equipment.

The project is being developed incrementally using Java,
with a planned migration to Spring Boot.

## Features

### In-Memory Persistence

- Generic repository abstraction.
- LinkedHashMap-backed entity storage.
- CRUD operations with generic identifiers.
- Optional-based entity retrieval.
- Secondary email indexing.
- Email uniqueness enforcement.
- Resource filtering by capacity and category.
- Multi-field resource sorting.
- Booking history retrieval.
- Booking aggregation by user.
- Booking statistics by status.

### Domain Models

- User management
- Resource management
- Resource categorization
- Booking lifecycle management
- Resource capacity validation
- Booking eligibility policies

## Technology Stack

### Current

- Java 21
- Git

### Planned

- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- PostgreSQL
- Spring Security
- JWT
- Redis
- Flyway
- Docker
- JUnit and Mockito
- Testcontainers

## Project Structure

```text
reservehub/
├── checks/
│   ├── Chapter2Checks.java
│   └── EmailIndexChecks.java
├── src/com/mohaned/reservehub/
│   ├── Main.java
│   ├── model/
│   │   ├── User.java
│   │   ├── Resource.java
│   │   ├── Category.java
│   │   └── Booking.java
│   ├── policy/
│   │   └── BookingPolicy.java
│   └── repository/
│       ├── Repository.java
│       ├── InMemoryRepository.java
│       ├── UserRepository.java
│       ├── ResourceRepository.java
│       ├── CategoryRepository.java
│       └── BookingRepository.java
├── .gitignore
└── README.md
```

## Booking Lifecycle

```mermaid
stateDiagram-v2
    [*] --> PENDING
    PENDING --> CONFIRMED
    PENDING --> CANCELLED
    CONFIRMED --> COMPLETED
    CONFIRMED --> CANCELLED
    COMPLETED --> [*]
    CANCELLED --> [*]
```

## Business Rules

- Only active users can create bookings.
- Resources must belong to an active category.
- Attendees must be greater than zero.
- Attendees cannot exceed resource capacity.
- BookingPolicy limits reservations to 50 attendees.
- Only pending bookings can be confirmed.
- Completed bookings cannot be cancelled.
- Cancelled bookings cannot be completed.

## Testing

The project includes 37 automated checks covering repository
operations, domain constraints and email index consistency.

### Compile source code and checks

```powershell
$files = Get-ChildItem -Path src,checks -Recurse -Filter *.java
javac -d out $files.FullName
```

### Run checks

```powershell
java -cp out Chapter2Checks
java -cp out EmailIndexChecks
```

### Test coverage

| Test suite | Checks |
|---|---:|
| Repository and domain validation | 27 |
| Email index consistency | 10 |
| Total | 37 |

## Getting Started

### Prerequisites

- JDK 21
- Git

### Clone the repository

```bash
git clone https://github.com/mohaned-emad/reservehub.git
cd reservehub
```

### Compile and run using PowerShell

```powershell
$files = Get-ChildItem -Recurse -Path src -Filter *.java
javac -d out $files.FullName
java -cp out com.mohaned.reservehub.Main
```

## Development Roadmap

- [x] Core domain models
- [x] Booking eligibility policy
- [x] Java collections and generics
- [x] Generic repository abstraction
- [x] In-memory repositories
- [x] Secondary email indexing
- [x] Booking aggregation queries
- [x] Initial automated checks
- [ ] Modern Java and Stream API
- [ ] Custom exception handling
- [ ] Date and time management
- [ ] Service layer
- [ ] SOLID principles and design patterns
- [ ] Spring Boot integration
- [ ] REST API development
- [ ] PostgreSQL integration
- [ ] Authentication and authorization
- [ ] Concurrent booking protection
- [ ] Redis caching
- [ ] JUnit and integration testing
- [ ] API documentation
- [ ] Docker deployment
- [ ] CI/CD pipeline

## Project Status

Under active development.

The current implementation is a Java console application.
Persistent storage and REST endpoints are planned for
subsequent development phases.

## Author

Mohaned Emad

[GitHub](https://github.com/mohaned-emad)