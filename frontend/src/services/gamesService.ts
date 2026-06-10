import api from './api'
import type { Game } from '../types'

export const gamesService = {
  getAll: () => api.get<Game[]>('/api/games').then(r => r.data),

  getById: (id: number) =>
    api.get<Game>(`/api/games/${id}`).then(r => r.data),

  create: (data: Partial<Game>) =>
    api.post<Game>('/api/games', data).then(r => r.data),

  update: (id: number, data: Partial<Game>) =>
    api.put<Game>(`/api/games/${id}`, data).then(r => r.data),

  remove: (id: number) =>
    api.delete(`/api/games/${id}`).then(r => r.data)
}