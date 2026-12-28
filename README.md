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
src/com/mohaned/reservehub/
├── Main.java
├── model/
│   ├── User.java
│   ├── Resource.java
│   ├── Category.java
│   └── Booking.java
└── policy/
    └── BookingPolicy.java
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
- [ ] In-memory repositories
- [ ] Java collections and generics
- [ ] Service layer
- [ ] Spring Boot integration
- [ ] REST API development
- [ ] PostgreSQL integration
- [ ] Authentication and authorization
- [ ] Concurrent booking protection
- [ ] Redis caching
- [ ] Automated testing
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