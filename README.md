# SPA POC — Entry Manager

A POC SPA with a Spring Boot backend and a React frontend.

---

### Backend

```bash
cd backend
mvn spring-boot:run
```

API runs at `http://localhost:8080`.  
H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:spacpoc`)

### Frontend

```bash
cd frontend
npm install
npm run dev
```

App runs at `http://localhost:5173`.

**Demo credentials:** `admin` / `admin`

---

## Architecture Overview

```
spa-poc/
├── backend/
│   └── src/main/java/com/poc/
│       ├── domain/
│       │   ├── model/            
│       │   ├── repository/       
│       │   └── service/          
│       ├── api/                  
│       │   ├── controller/       
│       │   ├── dto/              
│       │   └── mapper/           
│       └── infrastructure/       
│           ├── persistence/      
│           └──  security/       
└── frontend/
    └── src/
        ├── api/          client.js (single HTTP module)
        ├── store/        Redux store + slices
        └── components/   LoginForm, EntryForm, EntryTable, MainPage
```

---

## Design Decisions

### Backend

#### Domain-Driven Design (lightweight)

The backend uses a simple domain driven design approach.

**Aggregate Root (`Entry`):** The `Entry` entity is its own aggregate root. It exposes a static factory method `Entry.create(...)` instead of a public constructor. Invariants live in the domain, not in a service or controller.

**Domain Repository Interface:** `EntryRepository` is an interface in the `domain.repository` package. The domain defines what it needs; the infrastructure provides it. `EntryRepositoryAdapter` in the infrastructure layer implements this interface using Spring Data JPA. This is the classic **Ports and Adapters** pattern at a very small scale.

**Value Object (`EntryType`):** The `EntryType` enum is a domain value object. The set of valid types is a business rule, not a UI concern.

**Domain Service (`EntryService`):** Orchestrates repository access and delegates object creation to the entity. It does not contain business rules — those stay in `Entry`.

#### Authentication & Authorization

Spring Security with stateless JWT:

1. Client calls `POST /api/auth/login` with credentials.
2. Server validates, returns a signed JWT.
3. Client stores token; sends it as `Authorization: Bearer <token>` on every subsequent request.
4. `JwtAuthenticationFilter` intercepts all requests, validates the token, and populates `SecurityContextHolder`.

In production we would:
- Store users in a database with hashed passwords
- Add role-based authorization (`@PreAuthorize`)

#### Validation — "Domain Leakage"

This is a nuanced topic. There are two complementary validation layers:

**API layer (`@Valid`, `@NotNull`, `@Size`):** Catches malformed requests early. Returns a clear `400 Bad Request` with field-level error messages before any domain logic runs.

**Domain layer (`Entry.create()`):** The domain always enforces its own invariants, regardless of how it's called — through the API, a batch job, a test, or a CLI. It does not trust that any caller has pre-validated.

**The solution used here:** The frontend fetches `GET /api/entries/types` to populate the dropdown. The frontend does not hardcode the list of valid types. The enum is the single source of truth.

---

### Frontend

#### React + Redux

- **State lives in the store**, not scattered across components
- **Components are presentational** — they read from the store and dispatch actions
- **Async logic lives in thunks** — `addEntry`, `loadEntries`, `loginThunk`
- **API calls are in one place** — `src/api/client.js`

This means the component code is clean and the data flow is predictable and debuggable.

#### MaterialUI

MUI provides accessible, well-tested components (TextField, Table, Button, AppBar) without writing custom CSS. The app uses the default MUI theme.

## Frontend–Backend Communication

**CORS** is configured on the backend to allow `localhost:5173` and `localhost:3000` in development.

---

### What Would Change in Production

- Replace in-memory users db table + service layer eg. `UserService`
- Move JWT secret to environment variable / secrets manager
- Add refresh token endpoint
- Add integration tests (`@SpringBootTest`, Testcontainers). Due to time constraints, the app doesn't have tests.
- Add pagination to `GET /api/entries`
- Configure Spring profiles (`dev` vs `prod`)
- Replace H2 with eg PostgreSQL
- Add role-based access control (`@PreAuthorize("hasRole('ADMIN')")`)
