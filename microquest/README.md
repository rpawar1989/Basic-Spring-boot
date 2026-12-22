# MicroQuest

MicroQuest is a small Spring Boot API for discovering tiny local adventures. It is the starting point for learning Spring Boot and microservices one concept at a time.

The first version uses a short in-memory list. There is no database or external service yet, so you can focus on how an HTTP request reaches a controller and becomes JSON.

## Requirements

- Java 25 or newer (the latest Java LTS release)
- Internet access the first time you build (the Maven wrapper downloads Maven and project dependencies)

You do not need to install Maven separately.

## Run the application

From this `microquest` folder in PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

Alternatively, run the root-level `mvnw.cmd` from the parent workspace folder:

```powershell
.\mvnw.cmd spring-boot:run
```

The application starts on `http://localhost:8080`.

## Try the API

List the starter quests:

```powershell
Invoke-RestMethod http://localhost:8080/api/v1/quests
```

Filter quests by category (category matching is case-insensitive):

```powershell
Invoke-RestMethod "http://localhost:8080/api/v1/quests?category=outside"
```

Check whether the service is running:

```powershell
Invoke-RestMethod http://localhost:8080/api/v1/health
```

The quests endpoint returns JSON similar to:

```json
[
  {
    "id": "q-001",
    "title": "Take the scenic route",
    "description": "Walk a street nearby that you have never taken before.",
    "estimatedMinutes": 20,
    "category": "outside"
  }
]
```

## Run tests

```powershell
.\mvnw.cmd test
```

## Starter structure

- `api` — HTTP endpoints and request/response handling
- `service` — the initial quest lookup logic
- `domain` — the `Quest` data model
- `src/test` — API behavior tests

## Learning path

1. Understand the application entry point, controller, service, and model.
2. Add request parameters and input validation.
3. Add create/update/delete endpoints and error handling.
4. Persist quests with a database.
5. Add API documentation and integration tests.
6. Extract a second service and learn service-to-service communication.

We are keeping this as one small application first; splitting it into microservices will make more sense after the core concepts are clear.
