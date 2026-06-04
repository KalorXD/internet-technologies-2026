<template>
  <div>
    <div class="d-flex flex-wrap align-items-center justify-content-between gap-3 mb-4">
      <div>
        <h2 class="mb-0 fw-bold"><i class="bi bi-people me-2 text-primary"></i>Artists</h2>
        <p class="text-muted mb-0 small">{{ artists.length }} artist{{ artists.length !== 1 ? 's' : '' }} in the catalogue</p>
      </div>
      <button class="btn btn-dark" @click="openCreate">
        <i class="bi bi-plus-lg me-1"></i>Add Artist
      </button>
    </div>

    <div class="card border-0 shadow-sm mb-4">
      <div class="card-body">
        <div class="row g-2">
          <div class="col-md-6">
            <div class="input-group">
              <span class="input-group-text bg-white"><i class="bi bi-search text-muted"></i></span>
              <input
                v-model="searchQuery"
                type="text"
                class="form-control border-start-0"
                placeholder="Search artists by name…"
                @input="onSearch"
              />
              <button v-if="searchQuery" class="btn btn-outline-secondary" @click="clearSearch">
                <i class="bi bi-x"></i>
              </button>
            </div>
          </div>
          <div class="col-md-4">
            <select v-model="genreFilter" class="form-select" @change="onGenreFilter">
              <option value="">All genres</option>
              <option v-for="g in genres" :key="g" :value="g">{{ g }}</option>
            </select>
          </div>
          <div class="col-md-2">
            <button class="btn btn-outline-secondary w-100" @click="resetFilters" title="Reset filters">
              <i class="bi bi-arrow-counterclockwise me-1"></i>Reset
            </button>
          </div>
        </div>
      </div>
    </div>

    <AlertMessage :message="alert.message" :type="alert.type" @dismiss="alert.message = null" />

    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border text-primary" role="status"></div>
      <p class="text-muted mt-2">Loading artists…</p>
    </div>

    <div v-else-if="artists.length === 0" class="text-center py-5">
      <i class="bi bi-people display-1 text-muted opacity-25"></i>
      <h4 class="mt-3 text-muted">No artists found</h4>
      <p class="text-muted small">Try adjusting your search or add a new artist.</p>
    </div>

    <div v-else class="row row-cols-1 row-cols-sm-2 row-cols-lg-3 row-cols-xl-4 g-4">
      <div v-for="artist in artists" :key="artist.id" class="col">
        <ArtistCard
          :artist="artist"
          @edit="openEdit"
          @delete="confirmDelete"
        />
      </div>
    </div>

    <ArtistFormModal
      :show="showForm"
      :artist="selectedArtist"
      @close="closeForm"
      @saved="onSaved"
    />

    <ConfirmModal
      :show="showConfirm"
      title="Delete Artist"
      :message="`Are you sure you want to delete '${selectedArtist?.name}'? All their albums will also be deleted.`"
      @confirm="doDelete"
      @cancel="showConfirm = false"
    />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import type { Artist } from '@/types'
import { artistApi } from '@/api/artists'
import ArtistCard from '@/components/artists/ArtistCard.vue'
import ArtistFormModal from '@/components/artists/ArtistFormModal.vue'
import ConfirmModal from '@/components/shared/ConfirmModal.vue'
import AlertMessage from '@/components/shared/AlertMessage.vue'

const artists = ref<Artist[]>([])
const genres = ref<string[]>([])
const loading = ref(false)
const searchQuery = ref('')
const genreFilter = ref('')
const showForm = ref(false)
const showConfirm = ref(false)
const selectedArtist = ref<Artist | null>(null)
const alert = ref<{ message: string | null; type: 'success' | 'danger' }>({ message: null, type: 'success' })

onMounted(async () => {
  await Promise.all([loadArtists(), loadGenres()])
})

async function loadArtists(params?: { search?: string; genre?: string }) {
  loading.value = true
  try {
    artists.value = await artistApi.getAll(params)
  } catch {
    showAlert('Failed to load artists.', 'danger')
  } finally {
    loading.value = false
  }
}

async function loadGenres() {
  genres.value = await artistApi.getGenres()
}

let searchTimer: ReturnType<typeof setTimeout>
function onSearch() {
  clearTimeout(searchTimer)
  searchTimer = setTimeout(() => {
    genreFilter.value = ''
    loadArtists(searchQuery.value ? { search: searchQuery.value } : undefined)
  }, 300)
}

function onGenreFilter() {
  searchQuery.value = ''
  loadArtists(genreFilter.value ? { genre: genreFilter.value } : undefined)
}

function clearSearch() {
  searchQuery.value = ''
  loadArtists()
}

function resetFilters() {
  searchQuery.value = ''
  genreFilter.value = ''
  loadArtists()
}

function openCreate() {
  selectedArtist.value = null
  showForm.value = true
}

function openEdit(artist: Artist) {
  selectedArtist.value = artist
  showForm.value = true
}

function closeForm() {
  showForm.value = false
  selectedArtist.value = null
}

function confirmDelete(artist: Artist) {
  selectedArtist.value = artist
  showConfirm.value = true
}

async function doDelete() {
  if (!selectedArtist.value) return
  try {
    await artistApi.delete(selectedArtist.value.id)
    artists.value = artists.value.filter(a => a.id !== selectedArtist.value!.id)
    showAlert(`'${selectedArtist.value.name}' deleted.`, 'success')
    await loadGenres()
  } catch {
    showAlert('Failed to delete artist.', 'danger')
  } finally {
    showConfirm.value = false
    selectedArtist.value = null
  }
}

function onSaved(saved: Artist) {
  const idx = artists.value.findIndex(a => a.id === saved.id)
  if (idx >= 0) artists.value[idx] = saved
  else artists.value.unshift(saved)
  showAlert(`'${saved.name}' ${idx >= 0 ? 'updated' : 'added'} successfully.`, 'success')
  closeForm()
  loadGenres()
}

function showAlert(message: string, type: 'success' | 'danger') {
  alert.value = { message, type }
}
</script>
