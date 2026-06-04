import api from './client'
import type { Artist, ArtistForm } from '@/types'

export const artistApi = {
  getAll(params?: { search?: string; genre?: string }): Promise<Artist[]> {
    return api.get('/artists', { params }).then(r => r.data)
  },

  getById(id: number): Promise<Artist> {
    return api.get(`/artists/${id}`).then(r => r.data)
  },

  getGenres(): Promise<string[]> {
    return api.get('/artists/genres').then(r => r.data)
  },

  create(data: ArtistForm): Promise<Artist> {
    return api.post('/artists', data).then(r => r.data)
  },

  update(id: number, data: ArtistForm): Promise<Artist> {
    return api.put(`/artists/${id}`, data).then(r => r.data)
  },

  delete(id: number): Promise<void> {
    return api.delete(`/artists/${id}`)
  }
}
