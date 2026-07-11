# Reservation WebFlux

Módulo de procesamiento asíncrono de eventos de reserva para el caso de estudio de la
compañía aérea, construido con **Spring Boot WebFlux** y **Project Reactor**.

No tiene conexión a base de datos: el flujo de reservas se genera en memoria y se
procesa de forma reactiva y no bloqueante mediante operadores funcionales.

## Stack

- Java 17
- Spring Boot 3.3.4 (spring-boot-starter-webflux)
- Project Reactor (Flux)

## Estructura del proyecto

```
src/main/java/com/aerolinea/reservation
├── ReservationWebfluxApplication.java   # Clase principal
├── model
│   └── ReservationEvent.java            # Modelo 100% inmutable
├── util
│   └── ReservationFilters.java          # Predicate y Consumer funcionales
└── controller
    └── ReservationController.java       # Endpoint reactivo
```

## Cómo ejecutar

```bash
mvn spring-boot:run
```

La aplicación levanta en `http://localhost:8080`.

## Endpoint

```
GET /api/reservations/stream
```

Devuelve un `Flux<ReservationEvent>` en formato JSON con las reservas válidas
(precio > 0 y con al menos un email), o una reserva por defecto si ninguna
reserva del flujo original cumple la condición.

### Prueba con curl

```bash
curl -i http://localhost:8080/api/reservations/stream
```

## Flujo de trabajo Git

Este repositorio sigue una estrategia de ramas por feature:

- `main`: rama estable/integración
- `feature/modelo-inmutable`: modelo `ReservationEvent`
- `feature/logica-funcional`: utilidades `ReservationFilters`
- `feature/api-reactiva`: controlador REST reactivo

Cada rama se integró a `main` mediante merge, con commits semánticos
(`feat:`, `chore:`, etc.).
