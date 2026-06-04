// - artist -

export interface AlbumSummary {
  id: number
  title: string
  releaseYear: number | null
  description: string | null
  coverUrl: string | null
}

export interface Artist {
  id: number
  name: string
  genre: string
  country: string
  formedYear: number | null
  bio: string | null
  albumCount: number
  albums: AlbumSummary[]
}

export interface ArtistForm {
  name: string
  genre: string
  country: string
  formedYear: number | null
  bio: string
}

// - album -

export interface Album {
  id: number
  title: string
  releaseYear: number | null
  coverUrl: string | null
  description: string | null
  artistId: number
  artistName: string
}

export interface AlbumForm {
  title: string
  releaseYear: number | null
  coverUrl: string
  description: string
  artistId: number | null
}

export interface ApiError {
  error: string
  fields?: Record<string, string>
}
