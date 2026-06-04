<template>
  <div>
    <div class="d-flex flex-wrap align-items-center justify-content-between gap-3 mb-4">
      <div>
        <h2 class="mb-0 fw-bold"><i class="bi bi-vinyl me-2 text-primary"></i>Albums</h2>
        <p class="text-muted mb-0 small">{{ albums.length }} album{{ albums.length !== 1 ? 's' : '' }} in the catalogue</p>
      </div>
      <button class="btn btn-dark" @click="openCreate">
        <i class="bi bi-plus-lg me-1"></i>Add Album
      </button>
    </div>

    <div class="card border-0 shadow-sm mb-4">
      <div class="card-body">
        <div class="row g-2">
          <div class="col-md-8">
            <div class="input-group">
              <span class="input-group-text bg-white"><i class="bi bi-search text-muted"></i></span>
              <input
                v-model="searchQuery"
                type="text"
                class="form-control border-start-0"
                placeholder="Search albums by title…"
                @input="onSearch"
              />
              <button v-if="searchQuery" class="btn btn-outline-secondary" @click="clearSearch">
                <i class="bi bi-x"></i>
              </button>
            </div>
          </div>
          <div class="col-md-4">
            <button class="btn btn-outline-secondary w-100" @click="resetFilters">
              <i class="bi bi-arrow-counterclockwise me-1"></i>Reset
            </button>
          </div>
        </div>
      </div>
    </div>

    <AlertMessage :message="alert.message" :type="alert.type" @dismiss="alert.message = null" />

    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border text-primary" role="status"></div>
      <p class="text-muted mt-2">Loading albums…</p>
    </div>

    <div v-else-if="albums.length === 0" class="text-center py-5">
      <i class="bi bi-vinyl display-1 text-muted opacity-25"></i>
      <h4 class="mt-3 text-muted">No albums found</h4>
    </div>

    <div v-else class="row row-cols-1 row-cols-sm-2 row-cols-lg-3 row-cols-xl-4 g-4">
      <div v-for="album in albums" :key="album.id" class="col">
        <AlbumCard
          :album="album"
          @edit="openEdit"
          @delete="confirmDelete"
        />
      </div>
    </div>

    <AlbumFormModal
      :show="showForm"
      :album="selectedAlbum"
      @close="closeForm"
      @saved="onSaved"
    />

    <ConfirmModal
      :show="showConfirm"
      title="Delete Album"
      :message="`Are you sure you want to delete '${selectedAlbum?.title}'?`"
      @confirm="doDelete"
      @cancel="showConfirm = false"
    />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import type { Album } from '@/types'
import { albumApi } from '@/api/albums'
import AlbumCard from '@/components/albums/AlbumCard.vue'
import AlbumFormModal from '@/components/albums/AlbumFormModal.vue'
import ConfirmModal from '@/components/shared/ConfirmModal.vue'
import AlertMessage from '@/components/shared/AlertMessage.vue'

const albums = ref<Album[]>([])
const loading = ref(false)
const searchQuery = ref('')
const showForm = ref(false)
const showConfirm = ref(false)
const selectedAlbum = ref<Album | null>(null)
const alert = ref<{ message: string | null; type: 'success' | 'danger' }>({ message: null, type: 'success' })

onMounted(loadAlbums)

async function loadAlbums(params?: { search?: string }) {
  loading.value = true
  try {
    albums.value = await albumApi.getAll(params)
  } catch {
    showAlert('Failed to load albums.', 'danger')
  } finally {
    loading.value = false
  }
}

let searchTimer: ReturnType<typeof setTimeout>
function onSearch() {
  clearTimeout(searchTimer)
  searchTimer = setTimeout(() => {
    loadAlbums(searchQuery.value ? { search: searchQuery.value } : undefined)
  }, 300)
}

function clearSearch() { searchQuery.value = ''; loadAlbums() }
function resetFilters() { searchQuery.value = ''; loadAlbums() }

function openCreate() { selectedAlbum.value = null; showForm.value = true }
function openEdit(album: Album) { selectedAlbum.value = album; showForm.value = true }
function closeForm() { showForm.value = false; selectedAlbum.value = null }

function confirmDelete(album: Album) { selectedAlbum.value = album; showConfirm.value = true }

async function doDelete() {
  if (!selectedAlbum.value) return
  try {
    await albumApi.delete(selectedAlbum.value.id)
    albums.value = albums.value.filter(a => a.id !== selectedAlbum.value!.id)
    showAlert(`'${selectedAlbum.value.title}' deleted.`, 'success')
  } catch {
    showAlert('Failed to delete album.', 'danger')
  } finally {
    showConfirm.value = false
    selectedAlbum.value = null
  }
}

function onSaved(saved: Album) {
  const idx = albums.value.findIndex(a => a.id === saved.id)
  if (idx >= 0) albums.value[idx] = saved
  else albums.value.unshift(saved)
  showAlert(`'${saved.title}' ${idx >= 0 ? 'updated' : 'added'} successfully.`, 'success')
  closeForm()
}

function showAlert(message: string, type: 'success' | 'danger') {
  alert.value = { message, type }
}
</script>
