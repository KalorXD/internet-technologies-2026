<template>
  <div>
    <!-- back -->
    <RouterLink to="/artists" class="btn btn-sm btn-outline-secondary mb-4">
      <i class="bi bi-arrow-left me-1"></i>Back to Artists
    </RouterLink>

    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border text-primary" role="status"></div>
    </div>

    <div v-else-if="!artist" class="text-center py-5">
      <i class="bi bi-exclamation-circle display-1 text-danger opacity-50"></i>
      <h4 class="mt-3">Artist not found</h4>
    </div>

    <template v-else>
      <AlertMessage :message="alert.message" :type="alert.type" @dismiss="alert.message = null" />

      <div class="card border-0 shadow-sm mb-4">
        <div class="card-body p-4">
          <div class="d-flex flex-wrap justify-content-between align-items-start gap-3">
            <div>
              <div class="d-flex align-items-center gap-3 mb-2">
                <h2 class="mb-0 fw-bold">{{ artist.name }}</h2>
                <span class="badge bg-primary fs-6">{{ artist.genre }}</span>
              </div>
              <div class="text-muted mb-3">
                <i class="bi bi-geo-alt me-1"></i>{{ artist.country }}
                <span v-if="artist.formedYear" class="ms-3">
                  <i class="bi bi-calendar me-1"></i>Formed {{ artist.formedYear }}
                </span>
                <span class="ms-3">
                  <i class="bi bi-vinyl me-1"></i>{{ artist.albumCount }} album{{ artist.albumCount !== 1 ? 's' : '' }}
                </span>
              </div>
              <p v-if="artist.bio" class="mb-0 text-secondary" style="max-width:700px">{{ artist.bio }}</p>
            </div>

            <div class="d-flex gap-2">
              <button class="btn btn-outline-secondary" @click="openEditArtist">
                <i class="bi bi-pencil me-1"></i>Edit
              </button>
              <button class="btn btn-outline-danger" @click="confirmDeleteArtist">
                <i class="bi bi-trash me-1"></i>Delete
              </button>
            </div>
          </div>
        </div>
      </div>

      <!-- albums section -->
      <div class="d-flex align-items-center justify-content-between mb-3">
        <h4 class="mb-0 fw-semibold"><i class="bi bi-vinyl me-2"></i>Albums</h4>
        <button class="btn btn-sm btn-dark" @click="openAddAlbum">
          <i class="bi bi-plus-lg me-1"></i>Add Album
        </button>
      </div>

      <div v-if="artist.albums.length === 0" class="text-center py-4 text-muted">
        <i class="bi bi-vinyl display-3 opacity-25"></i>
        <p class="mt-2">No albums yet. Add one above.</p>
      </div>

      <div v-else class="row row-cols-1 row-cols-sm-2 row-cols-lg-3 row-cols-xl-4 g-4">
        <div v-for="album in fullAlbums" :key="album.id" class="col">
          <AlbumCard
            :album="album"
            @edit="openEditAlbum"
            @delete="confirmDeleteAlbum"
          />
        </div>
      </div>
    </template>

    <ArtistFormModal
      :show="showArtistForm"
      :artist="artist"
      @close="showArtistForm = false"
      @saved="onArtistSaved"
    />

    <AlbumFormModal
      :show="showAlbumForm"
      :album="selectedAlbum"
      :preselected-artist-id="artist?.id"
      @close="showAlbumForm = false"
      @saved="onAlbumSaved"
    />

    <ConfirmModal
      :show="showDeleteArtist"
      title="Delete Artist"
      :message="`Delete '${artist?.name}' and all their albums?`"
      @confirm="doDeleteArtist"
      @cancel="showDeleteArtist = false"
    />

    <ConfirmModal
      :show="showDeleteAlbum"
      title="Delete Album"
      :message="`Delete '${selectedAlbum?.title}'?`"
      @confirm="doDeleteAlbum"
      @cancel="showDeleteAlbum = false"
    />
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import type { Artist, Album } from '@/types'
import { artistApi } from '@/api/artists'
import { albumApi } from '@/api/albums'
import AlbumCard from '@/components/albums/AlbumCard.vue'
import AlbumFormModal from '@/components/albums/AlbumFormModal.vue'
import ArtistFormModal from '@/components/artists/ArtistFormModal.vue'
import ConfirmModal from '@/components/shared/ConfirmModal.vue'
import AlertMessage from '@/components/shared/AlertMessage.vue'

const route = useRoute()
const router = useRouter()

const artist = ref<Artist | null>(null)
const loading = ref(false)
const showArtistForm = ref(false)
const showAlbumForm = ref(false)
const showDeleteArtist = ref(false)
const showDeleteAlbum = ref(false)
const selectedAlbum = ref<Album | null>(null)
const alert = ref<{ message: string | null; type: 'success' | 'danger' }>({ message: null, type: 'success' })

const fullAlbums = computed<Album[]>(() =>
  (artist.value?.albums ?? []).map(s => ({
    id: s.id,
    title: s.title,
    releaseYear: s.releaseYear,
    coverUrl: s.coverUrl,
    description: s.description,
    artistId: artist.value!.id,
    artistName: artist.value!.name
  }))
)

onMounted(loadArtist)

async function loadArtist() {
  loading.value = true
  try {
    artist.value = await artistApi.getById(Number(route.params.id))
  } catch {
    artist.value = null
  } finally {
    loading.value = false
  }
}

function openEditArtist() { showArtistForm.value = true }
function confirmDeleteArtist() { showDeleteArtist.value = true }

async function doDeleteArtist() {
  if (!artist.value) return
  await artistApi.delete(artist.value.id)
  router.push('/artists')
}

function onArtistSaved(saved: Artist) {
  artist.value = saved
  showArtistForm.value = false
}

function openAddAlbum() { selectedAlbum.value = null; showAlbumForm.value = true }
function openEditAlbum(album: Album) { selectedAlbum.value = album; showAlbumForm.value = true }
function confirmDeleteAlbum(album: Album) { selectedAlbum.value = album; showDeleteAlbum.value = true }

async function doDeleteAlbum() {
  if (!selectedAlbum.value) return
  await albumApi.delete(selectedAlbum.value.id)
  showDeleteAlbum.value = false
  selectedAlbum.value = null
  await loadArtist()
}

async function onAlbumSaved() {
  showAlbumForm.value = false
  await loadArtist()
}
</script>
