# 🎮 GameTrack API

API REST para registrar y hacer seguimiento de colecciones de videojuegos: qué tienes, en qué plataforma y en qué estado está cada juego. Incluye autenticación con JWT y una SPA en Vue 3 que consume la API.

## Stack
- **Backend:** Java 21 · Spring Boot 3.5 · Spring Data JPA · Spring Security + JWT (jjwt) · PostgreSQL · Lombok · springdoc OpenAPI (Swagger)
- **Frontend:** Vue 3 · Vite · TypeScript · Bootstrap 5

## Estructura
- `backend/` — API REST (paquete `com.project.gametrack`)
- `frontend/` — SPA (ver su propio README para correrla)

## Recursos de la API
- **Auth** — registro e inicio de sesión (JWT)
- **Games / Genres / Platforms** — catálogo de juegos, géneros y plataformas
- **Users / UserGames** — usuarios y su colección personal con estados

Documentación interactiva con Swagger UI en `/docs` al correr el backend.

## Cómo correr el backend
1. Requisitos: JDK 21, Maven y una base de datos PostgreSQL.
2. Configura la conexión en `backend/src/main/resources/application.properties`.
3. Desde `backend/`: `./mvnw spring-boot:run`
