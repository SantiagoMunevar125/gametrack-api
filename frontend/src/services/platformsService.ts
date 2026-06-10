import api from './api'
import type { Platform } from '../types'

export const platformsService = {
  getAll: () => api.get<Platform[]>('/api/platforms').then(r => r.data),

  create: (data: Partial<Platform>) =>
    api.post<Platform>('/api/platforms', data).then(r => r.data),

  update: (id: number, data: Partial<Platform>) =>
    api.put<Platform>(`/api/platforms/${id}`, data).then(r => r.data),

  remove: (id: number) =>
    api.delete(`/api/platforms/${id}`)
}