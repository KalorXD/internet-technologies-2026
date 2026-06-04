<template>
  <div class="card h-100 shadow-sm border-0">
    <div class="position-relative overflow-hidden" style="aspect-ratio:1/1;background:#1a1a2e">
      <img
        v-if="album.coverUrl"
        :src="album.coverUrl"
        :alt="album.title"
        class="w-100 h-100 object-fit-cover"
        @error="imgError = true"
      />
      <div v-else class="w-100 h-100 d-flex align-items-center justify-content-center">
        <i class="bi bi-vinyl text-secondary" style="font-size:4rem;opacity:.4"></i>
      </div>
      <span v-if="album.releaseYear" class="position-absolute bottom-0 end-0 badge bg-dark m-2">
        {{ album.releaseYear }}
      </span>
    </div>

    <div class="card-body d-flex flex-column">
      <h6 class="card-title fw-bold mb-1 text-truncate">{{ album.title }}</h6>
      <RouterLink :to="`/artists/${album.artistId}`" class="text-muted small text-decoration-none mb-2 d-block text-truncate">
        <i class="bi bi-person me-1"></i>{{ album.artistName }}
      </RouterLink>

      <p v-if="album.description" class="card-text small text-muted flex-grow-1 mb-3"
         style="display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;overflow:hidden">
        {{ album.description }}
      </p>
      <div v-else class="flex-grow-1"></div>

      <div class="d-flex gap-2 mt-auto">
        <button class="btn btn-sm btn-outline-secondary flex-grow-1" @click="$emit('edit', album)">
          <i class="bi bi-pencil me-1"></i>Edit
        </button>
        <button class="btn btn-sm btn-outline-danger" @click="$emit('delete', album)">
          <i class="bi bi-trash"></i>
        </button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import type { Album } from '@/types'

defineProps<{ album: Album }>()
defineEmits<{ edit: [album: Album]; delete: [album: Album] }>()

const imgError = ref(false)
</script>
