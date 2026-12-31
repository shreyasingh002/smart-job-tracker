# Smart Job Application Tracker

A Java Spring Boot REST API to track job applications, interview stages and follow-ups — built by Shreya Singh.

## Features
- CRUD for job applications (company, role, platform, status, applied date)
- Status pipeline: APPLIED → SCREENING → INTERVIEW → OFFER / REJECTED
- Search by company, role or status
- Follow-up reminders for applications with no update in 7+ days
- Dashboard stats: total applications, by status, response rate
- Input validation and global exception handling

## Tech Stack
Java 17, Spring Boot 3, Spring Data JPA, Hibernate, SQL (H2/MySQL), REST APIs, JUnit

## Run
```bash
mvn spring-boot:run
# API at http://localhost:8080/api/applications
```

## API
| Method | Endpoint | Description |
|---|---|---|
| POST | /api/applications | Add application |
| GET | /api/applications | List all |
| GET | /api/applications?status=INTERVIEW | Filter by status |
| PUT | /api/applications/{id}/status | Update status |
| GET | /api/applications/stats | Dashboard stats |
| GET | /api/applications/follow-ups | Stale applications needing follow-up |
