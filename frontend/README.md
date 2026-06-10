# GameTrack — Frontend

SPA Vue 3 + Vite + TypeScript + Bootstrap 5 para gestionar colecciones de videojuegos, conectada a un backend Spring Boot JWT.

## Inicio rápido

```bash
# 1. Instalar dependencias
npm install

# 2. Configurar URL del backend
cp .env.example .env
# Edita .env y ajusta VITE_API_URL

# 3. Arrancar en desarrollo
npm run dev

# 4. Build de producción
npm run build
```

## Estructura

```
src/
├── components/   Navbar, Sidebar, GameCard, UserGameCard, Loading, EmptyState, AppLayout
├── pages/        Home, GameDetails, Login, Register, Dashboard, MyGames,
│                 AdminDashboard, GamesManagement, PlatformsManagement, GenresManagement
├── router/       index.ts — guards de rol
├── services/     api.ts (Axios + JWT), authService, gamesService, platformsService,
│                 genresService, userGamesService
├── store/        auth.ts (Pinia)
├── types/        index.ts — modelos del dominio
└── styles/       main.css — tema oscuro con variables CSS
```

## Roles

| Ruta              | Visitante | USER | ADMIN |
|-------------------|-----------|------|-------|
| /                 | ✓         | ✓    | ✓     |
| /games/:id        | ✓         | ✓    | ✓     |
| /login /register  | ✓         | —    | —     |
| /dashboard        | —         | ✓    | ✓     |
| /my-games         | —         | ✓    | ✓     |
| /admin/*          | —         | —    | ✓     |

## Variables de entorno

| Variable       | Default                  | Descripción        |
|----------------|--------------------------|--------------------|
| VITE_API_URL   | http://localhost:8080    | URL del backend    |
