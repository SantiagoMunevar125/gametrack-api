import api from './api'
import type { Genre } from '../types'

export const genresService = {
  getAll: () => api.get<Genre[]>('/api/genres').then((r) => r.data),
  create: (data: Partial<Genre>) => api.post<Genre>('/api/genres', data).then((r) => r.data),
  update: (id: number, data: Partial<Genre>) =>
    api.put<Genre>(`/api/genres/${id}`, data).then((r) => r.data),
  remove: async (id: number) => {
  try {
    const res = await api.delete(`/api/genres/${id}`)
    return res.data
  } catch (err: any) {
    throw err.response?.data || err
  }
}
}
