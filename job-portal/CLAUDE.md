# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Context

`job-portal` is one module of a Spring course repository (the git root is the parent directory; `section-01/`, `section-02/` are separate, unrelated exercise projects). It is a REST backend (Spring Boot 4.2, Java 27, Spring Data JPA, MySQL, Lombok, springdoc-openapi) for a frontend running at `http://localhost:5173`.

## Commands

Run from `job-portal/` (use `mvnw.cmd` / `.\mvnw` on Windows):

- Build: `./mvnw clean package`
- Run: `./mvnw spring-boot:run`
- All tests: `./mvnw test`
- Single test: `./mvnw test -Dtest=JobPortalApplicationTests` (or `-Dtest=ClassName#method`)

Running the app (and `@SpringBootTest` tests) requires Docker: `spring-boot-docker-compose` starts the MySQL container from `docker-compose.yml` on startup and stops it on shutdown. Data persists in `%USERPROFILE%/job-portal/mysql`. DB connection is overridable via `DATABASE_HOST`, `DATABASE_PORT`, `DATABASE_NAME`, `DATABASE_USERNAME`, `DATABASE_PASSWORD` (defaults: localhost:3306, `job_portal_db`, root/root).

Swagger UI is served by springdoc at `/swagger-ui.html`.

## Architecture

Layering: `controller` → `service.abstraction` (`I*Service` interfaces) → `service.impl` → `repository` (Spring Data JPA) → `data.entity`. Controllers depend on the interfaces; DTOs live in `model.request` / `model.response` (records), and entity↔DTO mapping is done by hand in private methods of the service impls.

Cross-cutting conventions that span multiple files:

- **`/api` prefix**: `WebConfig.configurePathMatch` adds `/api` to every controller in `eu.quento.jobportal`, so `@RequestMapping("/companies")` is served at `/api/companies`. CORS is configured for `/api/**` in the same class.
- **API versioning** (Spring Framework 7 native): versions come from a media-type parameter, e.g. `Accept: application/vnd.quento+json;v=1.0`. Constants are in `ApiConstants`; default/supported version is `1.0`. Controllers declare `@RequestMapping(value = ..., version = "1.0")`.
- **Errors as RFC 9457 `ProblemDetail`**: `GlobalExceptionHandler` (extends `ResponseEntityExceptionHandler`) fills `type` with RFC 9110 links per status, returns a generic 500 for unhandled exceptions, and turns bean-validation failures into `ValidationProblemDetail` (adds an `errors: {field: [messages]}` map). Controllers signal 404 via `ResponseStatusException`.
- **JPA auditing**: entities extend `AuditableEntity` (`created_at/by`, `updated_at/by`); `@EnableJpaAuditing(auditorAwareRef = "auditorAwareImpl")` on the main class, and `AuditorAwareImpl` currently returns a fixed `"Anonymous User"` (placeholder until security is added).
- **Schema**: Hibernate `ddl-auto=update` manages the MySQL schema. `src/main/resources/sql/jobportal-schema.sql` / `jobportal-data.sql` were used for the earlier H2 setup (now commented out in `pom.xml` and `application.properties`) and are not run against MySQL automatically.
- Use `@EntityGraph` repository methods (e.g. `CompanyRepository.findWithJobsById`) to fetch lazy associations instead of relying on open-session-in-view.
- OpenAPI annotations (`@Tag`, `@Operation`, `@ApiResponse` with `ProblemDetail` schemas) are applied on controllers; keep new endpoints consistent with them.

## pom.xml notes

Several version pins/exclusions exist only as temporary CVE overrides (Tomcat, Hibernate, objenesis, `android-json` replaced by `org.json`) — each is commented with the reason and when to remove it. Preserve those comments when editing dependencies.
