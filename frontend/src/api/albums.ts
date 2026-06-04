import api from './client'
import type { Album, AlbumForm } from '@/types'

export const albumApi = {
  getAll(params?: { artistId?: number; search?: string }): Promise<Album[]> {
    return api.get('/albums', { params }).then(r => r.data)
  },

  getById(id: number): Promise<Album> {
    return api.get(`/albums/${id}`).then(r => r.data)
  },

  create(data: AlbumForm): Promise<Album> {
    return api.post('/albums', data).then(r => r.data)
  },

  update(id: number, data: AlbumForm): Promise<Album> {
    return api.put(`/albums/${id}`, data).then(r => r.data)
  },

  delete(id: number): Promise<void> {
    return api.delete(`/albums/${id}`)
  }
}
