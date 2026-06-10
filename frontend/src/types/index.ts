export interface User {
  id: number
  name: string
  username: string
  email: string
  role: 'USER' | 'ADMIN'
  active?: boolean
  createdAt?: string
}

export interface Platform {
  id: number
  name: string
  manufacturer: string
}

export interface Genre {
  id: number
  name: string
  description: string
}

export interface Game {
  id: number
  title: string
  description?: string
  releaseYear: number
  coverUrl?: string
  headerUrl?: string
  status: string
  developer?: string

  platformId?: number
  platform?: string

  genreId?: number
  genre?: string
}

export interface UserGame {
  id: number
  status: 'PENDING' | 'IN_PROGRESS' | 'COMPLETED' | 'ABANDONED'
  score: number | null
  review: string
  startedAt: string | null
  finishedAt: string | null
  mediaUrl: string
  user: User
  game: Game
}

export interface AuthResponse {
  token: string
  user: User
}

export interface LoginRequest {
  username: string
  password: string
}

export interface RegisterRequest {
  name: string
  username: string
  email: string
  password: string
}

export const STATUS_LABELS: Record<string, string> = {
  PENDING: 'Pendiente',
  IN_PROGRESS: 'En progreso',
  COMPLETED: 'Terminado',
  ABANDONED: 'Abandonado'
}
