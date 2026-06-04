<template>
  <div class="card h-100 shadow-sm border-0">
    <div class="card-body d-flex flex-column">
      <div class="d-flex justify-content-between align-items-start mb-2">
        <h5 class="card-title mb-0 fw-bold text-truncate me-2">{{ artist.name }}</h5>
        <span class="badge bg-primary text-nowrap">{{ artist.genre }}</span>
      </div>

      <div class="text-muted small mb-2">
        <i class="bi bi-geo-alt me-1"></i>{{ artist.country }}
        <span v-if="artist.formedYear" class="ms-3">
          <i class="bi bi-calendar me-1"></i>{{ artist.formedYear }}
        </span>
      </div>

      <p class="card-text small text-muted flex-grow-1 mb-3" style="display:-webkit-box;-webkit-line-clamp:3;-webkit-box-orient:vertical;overflow:hidden">
        {{ artist.bio ?? 'No bio available.' }}
      </p>

      <div class="mb-3">
        <span class="badge bg-secondary">
          <i class="bi bi-vinyl me-1"></i>{{ artist.albumCount }} album{{ artist.albumCount !== 1 ? 's' : '' }}
        </span>
      </div>

      <div class="d-flex gap-2 mt-auto">
        <RouterLink :to="`/artists/${artist.id}`" class="btn btn-sm btn-outline-primary flex-grow-1">
          <i class="bi bi-eye me-1"></i>View
        </RouterLink>
        <button class="btn btn-sm btn-outline-secondary" @click="$emit('edit', artist)">
          <i class="bi bi-pencil"></i>
        </button>
        <button class="btn btn-sm btn-outline-danger" @click="$emit('delete', artist)">
          <i class="bi bi-trash"></i>
        </button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import type { Artist } from '@/types'

defineProps<{ artist: Artist }>()
defineEmits<{ edit: [artist: Artist]; delete: [artist: Artist] }>()
</script>
