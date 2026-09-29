# Gestion Foyer Salma

> A Spring Boot REST API for managing university residences and student room assignments — dormitories, blocks, rooms and reservations — persisted in MySQL and exposed as OpenAPI-documented endpoints.

---

## Table of Contents

- [Context](#context)
- [Tech Stack](#tech-stack)
- [Features](#features)
- [Domain Model](#domain-model)
- [Architecture](#architecture)
- [API Reference](#api-reference)
- [Installation & Running](#installation--running)
- [Project Structure](#project-structure)
- [Known Limitations](#known-limitations)

---

## Context

This repository is a **student lab exercise** (`labs`) in a Spring Boot / software architecture course, written as a single self-contained service named `gestionFoyerSalma`.

The following is directly observable from the repository:

- **Coursework nature.** The code comments are in French, and `ChambreRepository.java:19` carries the marker `/// Diapo 20` ("slide 20"), indicating the implementation follows a set of course slides. The service implements the classic dormitory-management exercise (`gestion de foyer`) that is commonly used to practise layered Spring Boot architecture.
- **Institution.** The Maven coordinates are `tn.esprit.spring:gestionFoyerSalma` and the base package is `tn.esprit.spring.gestionfoyersalma`, following the `tn.esprit.spring` convention used by ESPRIT (Tunisia).
- **Repository name.** `springboot-si-architecture-labs` — *SI* (systèmes d'information) / architecture.
- **Repository history.** Three commits (`1.0.0`, `1.0.1`, `1.0.2`) between 2025-12-02 and 2025-12-24. The initial commit `1.0.0` already contains the complete application; the two follow-ups are refactoring passes that **remove** code (61 insertions / 128 deletions, then 33 / 44):
  - `1.0.1` drops the `try`/`catch` + `ResponseEntity` wrappers in favour of direct returns, removes duplicate endpoints (`addWithUniversity2`, `parAnneeEtUniversite`) and simplifies the JPA mappings (explicit `@JoinColumn` / `@JoinTable` dropped, `CascadeType.ALL` added to `Bloc.foyer`).
  - `1.0.2` merges the two room-assignment methods into a single `affecterChambresABloc` returning a `Bloc`, and adds `ChambreRepository.findByReservationsContains` used by reservation cancellation.

There is no test suite, no CI configuration, no licence file, and no deployment descriptor in the repository.

## Tech Stack

| Technology | Version | Role |
|---|---|---|
| Java | 17 (`<java.version>`) | Language |
| Spring Boot | 3.5.5 | Framework (parent POM) |
| Spring Web | managed | REST controllers |
| Spring Data JPA / Hibernate | managed | Persistence, entity mapping |
| MySQL | `mysql-connector-j` (managed) | Relational database |
| Spring AOP + AspectJ | managed | Cross-cutting logging and profiling |
| springdoc-openapi (webmvc-ui) | 2.5.0 | OpenAPI/Swagger UI |
| Lombok | managed (optional) | Boilerplate (`@Getter`, `@Builder`, `@Slf4j`, …) |
| Maven | — | Build (`pom.xml`) |
| JUnit / spring-boot-starter-test | managed | Test dependency declared, **no tests written** |

## Features

### CRUD operations
Create / read / update / delete endpoints for `Foyer`, `Bloc`, `Chambre`, `Universite` and `Etudiant`. `Reservation` is managed through its dedicated booking and cancellation endpoints rather than a plain add/delete.

### Assignment operations
- Create a foyer **with its blocks** already attached and assign it to a university in a single call (`FoyerServiceImp.ajouterFoyerEtAffecterAUniversite`) — the owning side of the `Foyer → Bloc` relation is set before saving so Hibernate cascades correctly.
- Assign an existing foyer to a university by name (`UniversiteServiceImp.affecterFoyerAUniversite`).
- Unassign a foyer from a university (`desaffecterFoyerAUniversite`).
- Assign a batch of rooms to a block (`ChambreServiceImp.affecterChambresABloc`, body = list of room numbers).

### Queries
- Rooms by type **and** the capacity of their parent foyer — `findByTypeCAndBlocFoyerCapaciteFoyer`.
- Blocks belonging to a university — `findByFoyerUniversiteNomUniversite`.
- All rooms of a university, resolved by walking university → foyer → blocks → rooms.
- Rooms by block and type, implemented **twice**: once with Spring Data method keywords and once with an explicit JPQL `@Query`, kept side by side in `ChambreRepository.java:19-24` as a comparison of both styles.
- Unreserved rooms for a university and a room type, using a JPQL query with `NOT EXISTS` and a correlated subquery over reservations (`ChambreRepository.findChambresNonReservees`).
- Unreserved rooms for the current year, filtered in memory (`ChambreServiceImp.getChambresNonReserveesCetteAnnee`).

### Reservations
- Create a reservation for a room and a student. The identifier is **composed**, not generated: `numeroChambre-nomBloc-year` (e.g. `101-A-2026`), and the entity is flagged `estValide = true` with the current academic year (`ReservationServiceImp.ajouterReservation`).
- Cancel a reservation by student CIN: the reservation is flagged invalid, the student is detached from it, and the reservation is removed from the room.

### Cross-cutting concerns
- `PerformanceAspect` — `@Around` advice on **all** service methods, logging execution time in milliseconds.
- `ExecutionTimeAspect` — `@Around` advice on `ReservationServiceImp.ajouterReservation`, logging its duration.
- `LoggingAspect` — `@Before` / `@After` / `@AfterReturning` / `@AfterThrowing` advice on `FoyerServiceImp`, tracing entry, normal exit and error exit.
- `ReservationScheduler` — a `@Scheduled(fixedRate = 30000)` job that logs all rooms unreserved for the current year every 30 seconds. **See [Known Limitations](#known-limitations): it is currently inactive.**
- `@EnableAspectJAutoProxy` is enabled on the application class, so the aspects are active.

## Domain Model

Six entities in a `Universite → Foyer → Bloc → Chambre` containment chain, with a many-to-many reservation link to students.

```
Universite 1 ─── 1 Foyer
Foyer       1 ─── * Bloc
Bloc        1 ─── * Chambre
Chambre     1 ─── * Reservation
Etudiant    * ─── * Reservation
```

| Entity | Fields | Relationships |
|---|---|---|
| `Universite` | `idUniversite`, `nomUniversite`, `adresse` | `@OneToOne` → `Foyer` |
| `Foyer` | `idFoyer`, `nomFoyer`, `capaciteFoyer` | `@OneToOne` (mappedBy) → `Universite`; `@OneToMany` (cascade ALL) → `Bloc` |
| `Bloc` | `idBloc`, `nomBloc`, `capaciteBloc` | `@ManyToOne` (cascade ALL) → `Foyer`; `@OneToMany` (mappedBy) → `Chambre` |
| `Chambre` | `idChambre`, `numeroChambre`, `typeC` | `@ManyToOne` → `Bloc`; `@OneToMany` → `Reservation` |
| `Reservation` | `idReservation` (String, composed), `anneeUniversitaire`, `estValide` | `@ManyToMany` → `Etudiant` |
| `Etudiant` | `idEtudiant`, `nomEtudiant`, `prenomEtudiant`, `cin`, `ecole`, `dateNaissance` | `@ManyToMany` (mappedBy) → `Reservation` |

`TypeChambre` is an enum persisted as `EnumType.STRING` with values `SIMPLE`, `DOUBLE`, `TRIPLE`.

Design details worth noting:
- All `long` ids use `GenerationType.IDENTITY`.
- `Foyer.blocs` is the owning side and cascades `ALL`, so a foyer can be persisted together with its blocks.
- Back-references are broken with `@JsonIgnore` on `Bloc.foyer`, `Bloc.chambres` and `Foyer.universite` to prevent infinite JSON recursion.
- `@ToString.Exclude` is applied to the relational fields to keep `toString()` readable and cycle-free.
- `Reservation` implements `Serializable` and is built with Lombok's `@Builder`.

## Architecture

A conventional **three-layer Spring Boot monolith**, with one service interface per aggregate and AOP as a cross-cutting layer.

```
HTTP request
    │
    ▼
Controllers/          @RestController — routing and JSON binding
    │                  depends on the service INTERFACE
    ▼
Services/ServiceInterface/    IBloc, IChambre, IEtudiant, IFoyer, IReservation, IUniversite
    │                  depends on repositories
    ▼
Services/ServicesImpl/       @Service — business logic, @Transactional boundaries
    │
    ▼
Repository/           extends JpaRepository — Spring Data + derived queries + @Query JPQL
    │
    ▼
MySQL                 schema generated by Hibernate
```

Layered as **Controller → Service interface → Service implementation → Repository**:

- **Controllers** (`Controllers/`) are thin: six `@RestController` classes, each mapped to a resource. They inject the service *interface* only, never the implementation — so no controller depends on a concrete bean.
- **Services** are split into `ServiceInterface/` (contracts) and `ServicesImpl/` (implementations annotated `@Service`), wired by constructor injection through Lombok's `@AllArgsConstructor`. This keeps the domain contract independent of the implementation.
- **Repositories** (`Repository/`) are Spring Data JPA interfaces extending `JpaRepository`, combining derived query methods with hand-written JPQL.
- **Cross-cutting** concerns are kept out of the business code and implemented as aspects in `aspects/` and `config/`, plus a scheduled component in `Scheduler/`.
- **No DTO layer.** Entities are exposed directly as both the request and response payloads, and `ChambreServiceImp.affecterChambresABloc` returns a `Bloc` from a controller method whose subject is a list of rooms.

Transaction handling is minimal and mixed: `jakarta.transaction.Transactional` is used on `ReservationServiceImp.ajouterReservation` and `ChambreServiceImp.getChambresNonReserveesCetteAnnee`. Most write operations are simple single-repository `save()` calls and rely on Spring Data's default `@Transactional` behaviour.

## API Reference

Base URL: `http://localhost:8087/Foyer` (context path `/Foyer`, port `8087`).

Interactive documentation: **http://localhost:8087/Foyer/swagger-ui.html**

The controllers carry **no OpenAPI annotations** — springdoc infers the whole specification by convention from the mappings and the entity types, so the documentation is always in sync with the code but cannot include hand-written descriptions.

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/Foyer/univeriste/all` | List all universities |
| `POST` | `/Foyer/univeriste/add` | Create a university |
| `PUT` | `/Foyer/univeriste/update` | Update a university |
| `GET` | `/Foyer/univeriste/{id}` | Get a university by id |
| `DELETE` | `/Foyer/univeriste/delete/{id}` | *(handler body commented out — no-op)* |
| `PUT` | `/Foyer/univeriste/affecterFoyerAUniversite/{idFoyer}/{nomUniversite}` | Assign a foyer to a university |
| `PUT` | `/Foyer/univeriste/desaffecterFoyerAUniversite/{idUniversite}` | Unassign the foyer from a university |
| `GET` | `/Foyer/foyer/all` | List all foyers |
| `POST` | `/Foyer/foyer/add` | Create a foyer |
| `PUT` | `/Foyer/foyer/update` | Update a foyer |
| `GET` | `/Foyer/foyer/{id}` | Get a foyer by id |
| `DELETE` | `/Foyer/foyer/delete/{id}` | Delete a foyer |
| `POST` | `/Foyer/foyer/addWithUniversity/{idUniversite}` | Create a foyer with its blocks and assign it to a university |
| `GET` | `/Foyer/bloc/retreiveBlocs` | List all blocks |
| `POST` | `/Foyer/bloc/add` | Create a block |
| `PUT` | `/Foyer/bloc/update` | Update a block |
| `GET` | `/Foyer/bloc/{id}` | Get a block by id |
| `DELETE` | `/Foyer/bloc/delete/{id}` | Delete a block |
| `GET` | `/Foyer/bloc/byUniversite/{nomUniversite}` | Blocks of a university |
| `GET` | `/Foyer/chambre/all` | List all rooms |
| `POST` | `/Foyer/chambre/add` | Create a room |
| `PUT` | `/Foyer/chambre/update` | Update a room |
| `GET` | `/Foyer/chambre/{id}` | Get a room by id |
| `DELETE` | `/Foyer/chambre/delete/{id}` | *(handler body commented out — no-op)* |
| `GET` | `/Foyer/chambre/byTypeAndCapacite/{type}/{capacite}` | Rooms by type and parent foyer capacity |
| `PUT` | `/Foyer/chambre/affecterChambresABloc/{idBloc}` | Assign rooms to a block (body: list of room numbers) |
| `GET` | `/Foyer/chambre/parUniversite/{nomUniversite}` | Rooms of a university |
| `GET` | `/Foyer/chambre/parBlocEtType/{idBloc}/{typeC}` | Rooms by block and type |
| `GET` | `/Foyer/chambre/nonReservees?nomUniversite=&type=` | Unreserved rooms for a university and type |
| `GET` | `/Foyer/etudiant/all` | List all students *(returns an empty list — see limitations)* |
| `POST` | `/Foyer/etudiant/add` | Create students *(body is not annotated `@RequestBody`)* |
| `PUT` | `/Foyer/etudiant/update` | Update a student |
| `GET` | `/Foyer/etudiant/{id}` | Get a student by id |
| `DELETE` | `/Foyer/etudiant/delete/{id}` | Delete a student |
| `GET` | `/Foyer/reservation/all` | List all reservations |
| `PUT` | `/Foyer/reservation/update` | Update a reservation |
| `GET` | `/Foyer/reservation/{id}` | Get a reservation by id |
| `POST` | `/Foyer/reservation/ajouterReservation/{idChambre}/{cinEtudiant}` | Book a room for a student |
| `PUT` | `/Foyer/reservation/annuler/{cinEtudiant}` | Cancel a student's reservation |

`{type}` and `{typeC}` accept `SIMPLE`, `DOUBLE` or `TRIPLE`.

## Installation & Running

### Prerequisites

- **JDK 17** (the project targets Java 17; newer JDKs also compile it)
- **Apache Maven 3.6+**
- **MySQL** reachable on `localhost:3306`

> **Maven wrapper:** the repository contains `mvnw` / `mvnw.cmd`, but the `.mvn/wrapper/` directory (which holds `maven-wrapper.properties`) is **not committed**, so `./mvnw` fails. Use a locally installed `mvn`, or restore the wrapper with `mvn wrapper:wrapper`.

### Database configuration

All settings live in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/tpFoyerRevision?...&createDatabaseIfNotExist=true...
spring.datasource.username=root
spring.datasource.password=
```

- The schema is **`tpFoyerRevision`** and is created automatically on first start (`createDatabaseIfNotExist=true`).
- The credentials default to MySQL `root` with an **empty password**. Change `spring.datasource.username` / `spring.datasource.password` (or your MySQL user) to match your local setup.
- Hibernate manages the schema with `spring.jpa.hibernate.ddl-auto=update` and SQL is echoed to the console (`spring.jpa.show-sql=true`).
- `logging.file.name` is hardcoded to the absolute path `/Users/salmamahjoub/spring_file.log`. **Change it to a writable path on your machine**, or remove the property, otherwise logback will fail to open the file.

No schema migration tool (Flyway/Liquibase) and no `data.sql` / `import.sql` seeding is present — start with an empty database.

### Build and run

```bash
# from the project root
mvn clean install

# run directly
mvn spring-boot:run

# or run the packaged jar
java -jar target/gestionFoyerSalma-0.0.1-SNAPSHOT.jar
```

Once started, the service listens on:

| | URL |
|---|---|
| Base URL | http://localhost:8087/Foyer |
| Swagger UI | http://localhost:8087/Foyer/swagger-ui.html |
| OpenAPI JSON | http://localhost:8087/Foyer/v3/api-docs |

### Example requests

```bash
# create a university
curl -X POST http://localhost:8087/Foyer/univeriste/add \
  -H 'Content-Type: application/json' \
  -d '{"nomUniversite":"ESPRIT","adresse":"Tunis"}'

# create a foyer with its blocks, assigned to university id 1
curl -X POST http://localhost:8087/Foyer/foyer/addWithUniversity/1 \
  -H 'Content-Type: application/json' \
  -d '{"nomFoyer":"Foyer A","capaciteFoyer":500,"blocs":[{"nomBloc":"Bloc A","capaciteBloc":100}]}'

# book room 101 for the student whose CIN is 12345678
curl -X POST http://localhost:8087/Foyer/reservation/ajouterReservation/1/12345678
```

Because the aspects are active, every service call logs its execution time, and `FoyerServiceImp` calls additionally log method entry and exit.

## Project Structure

```
.
├── HELP.md                                  generated Spring reference
├── pom.xml                                  Maven build (Spring Boot 3.5.5, Java 17)
├── mvnw, mvnw.cmd                           Maven wrapper scripts (incomplete, see above)
└── src/main/
    ├── java/tn/esprit/spring/gestionfoyersalma/
    │   ├── GestionFoyerSalmaApplication.java  entry point (@SpringBootApplication, @EnableAspectJAutoProxy)
    │   ├── Controllers/                      @RestController — HTTP layer
    │   │   ├── BlocController.java
    │   │   ├── ChambreController.java
    │   │   ├── EtudiantController.java
    │   │   ├── FoyerController.java
    │   │   ├── ReservationController.java
    │   │   └── UniversiteController.java
    │   ├── Services/
    │   │   ├── ServiceInterface/            service contracts
    │   │   │   ├── IBloc.java, IChambre.java, IEtudiant.java
    │   │   │   └── IFoyer.java, IReservation.java, IUniversite.java
    │   │   └── ServicesImpl/                 @Service implementations
    │   │       ├── BlocServiceImp.java
    │   │       ├── ChambreServiceImp.java
    │   │       ├── EtudiantImp.java
    │   │       ├── FoyerServiceImp.java
    │   │       ├── ReservationServiceImp.java
    │   │       └── UniversiteServiceImp.java
    │   ├── Repository/                       Spring Data JPA repositories
    │   │   ├── BlocRepository.java          derived queries
    │   │   ├── ChambreRepository.java       derived queries + JPQL
    │   │   ├── EtudiantRepository.java      findByCin
    │   │   ├── FoyerRepository.java
    │   │   ├── ReservationRepository.java   findByEtudiants
    │   │   └── UniversiteRepository.java    findByNomUniversite
    │   ├── Entities/                         JPA entities
    │   │   ├── Bloc.java, Chambre.java, Etudiant.java
    │   │   ├── Foyer.java, Reservation.java, Universite.java
    │   │   └── TypeChambre.java             enum (SIMPLE, DOUBLE, TRIPLE)
    │   ├── aspects/
    │   │   ├── ExecutionTimeAspect.java     @Around on ajouterReservation
    │   │   └── PerformanceAspect.java       @Around on all services
    │   ├── config/
    │   │   └── LoggingAspect.java           @Before/@After/@AfterReturning/@AfterThrowing
    │   └── Scheduler/
    │       └── ReservationScheduler.java    @Scheduled(fixedRate = 30s)
    └── resources/
        └── application.properties            datasource, JPA, server, logging
```

## Known Limitations

These are the behaviours visible in the current code. They are listed for accuracy, not as design intent.

1. **The scheduler never runs.** `@EnableScheduling` is commented out on `GestionFoyerSalmaApplication.java:8`, so the `@Scheduled` job in `ReservationScheduler` is inert. Uncomment the annotation to activate it.
2. **`GET /etudiant/all` always returns an empty list.** `EtudiantImp.retrieveAllEtudiants()` returns `List.of()` (`EtudiantImp.java:24`) instead of querying the repository.
3. **`POST /etudiant/add` cannot accept a JSON body.** `EtudiantController.addEtudiants(List<Etudiant>)` is missing `@RequestBody`, so Spring treats the argument as a model attribute.
4. **Reservation lookup parses a String id as a `long`.** `ReservationServiceImp.retrieveReservation` calls `Long.parseLong(idReservation)`, but ids are composed strings such as `101-A-2026`; this throws `NumberFormatException`. `ReservationRepository` also declares `JpaRepository<Reservation, Long>` while the entity's `@Id` is a `String`.
5. **The student is looked up by the wrong id in `ajouterReservation`.** `ReservationServiceImp.java:44` calls `etudiantRepository.findById(idChambre)` — reusing the room id and ignoring the `cinEtudiant` argument, despite the parameter name.
6. **Two `DELETE` endpoints are no-ops.** `ChambreController.deleteChambre` and `UniversiteController.deleteUniversite` have their service calls commented out; both return `200` without deleting anything.
7. **URL typo:** the university controller is mapped to `/univeriste`, not `/universite`.
8. **No tests.** `spring-boot-starter-test` is declared but `src/test` does not exist.
9. **`Chambre.reservations` is an unmapped `@OneToMany`.** Without `mappedBy`, Hibernate creates an extra join table for it in addition to the `Chambre → Reservation` association.
10. **Hardcoded environment-specific values** in `application.properties`: the database credentials and the absolute log file path `/Users/salmamahjoub/spring_file.log`.
11. **In-memory filtering and eager `get()` calls.** `getChambresNonReserveesCetteAnnee` loads every room then filters in a stream, and several services use `findById(id).get()` which throws `NoSuchElementException` on a missing id.
12. **Incomplete Maven wrapper** — see [Installation](#installation--running).
13. **No `.gitignore`.** 45 build artefacts under `target/` (compiled `.class` files and the packaged JAR) are tracked in git, alongside two macOS `.DS_Store` files.
