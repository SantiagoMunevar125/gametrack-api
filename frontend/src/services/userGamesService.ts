import api from './api'
import type { UserGame } from '../types'

export const userGamesService = {
  getAll: () => api.get<UserGame[]>('/api/usergames').then((r) => r.data),
  create: (data: Partial<UserGame>) =>
    api.post<UserGame>('/api/usergames', data).then((r) => r.data),
  update: (id: number, data: Partial<UserGame>) =>
    api.put<UserGame>(`/api/usergames/${id}`, data).then((r) => r.data),
  remove: (id: number) => api.delete(`/api/usergames/${id}`)
}
