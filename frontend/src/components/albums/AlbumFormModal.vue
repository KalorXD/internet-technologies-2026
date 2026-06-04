<template>
  <Teleport to="body">
    <div v-if="show" class="modal fade show d-block" tabindex="-1" @click.self="$emit('close')">
      <div class="modal-dialog modal-dialog-centered modal-lg">
        <div class="modal-content shadow">
          <div class="modal-header bg-dark text-white">
            <h5 class="modal-title">
              <i :class="album ? 'bi bi-pencil' : 'bi bi-plus-circle'" class="me-2"></i>
              {{ album ? 'Edit Album' : 'Add Album' }}
            </h5>
            <button type="button" class="btn-close btn-close-white" @click="$emit('close')"></button>
          </div>

          <div class="modal-body">
            <AlertMessage :message="errorMsg" type="danger" @dismiss="errorMsg = null" />

            <div class="row g-3">
              <div class="col-12">
                <label class="form-label fw-semibold">Title <span class="text-danger">*</span></label>
                <input v-model="form.title" type="text" class="form-control" :class="{ 'is-invalid': errors.title }" placeholder="Album title" />
                <div class="invalid-feedback">{{ errors.title }}</div>
              </div>

              <div class="col-md-6">
                <label class="form-label fw-semibold">Artist <span class="text-danger">*</span></label>
                <select v-model="form.artistId" class="form-select" :class="{ 'is-invalid': errors.artistId }">
                  <option :value="null" disabled>Select an artist…</option>
                  <option v-for="a in artists" :key="a.id" :value="a.id">{{ a.name }}</option>
                </select>
                <div class="invalid-feedback">{{ errors.artistId }}</div>
              </div>

              <div class="col-md-6">
                <label class="form-label fw-semibold">Release Year</label>
                <input v-model.number="form.releaseYear" type="number" class="form-control" placeholder="e.g. 2001" min="1800" max="2100" />
              </div>

              <div class="col-12">
                <label class="form-label fw-semibold">Cover Image URL</label>
                <input v-model="form.coverUrl" type="url" class="form-control" placeholder="https://…" />
              </div>

              <div class="col-12">
                <label class="form-label fw-semibold">Description</label>
                <textarea v-model="form.description" class="form-control" rows="3" placeholder="Short description of the album..."></textarea>
              </div>
            </div>
          </div>

          <div class="modal-footer">
            <button class="btn btn-secondary" @click="$emit('close')">Cancel</button>
            <button class="btn btn-dark" :disabled="saving" @click="submit">
              <span v-if="saving" class="spinner-border spinner-border-sm me-1"></span>
              <i v-else :class="album ? 'bi bi-check-lg' : 'bi bi-plus-lg'" class="me-1"></i>
              {{ album ? 'Save Changes' : 'Add Album' }}
            </button>
          </div>
        </div>
      </div>
    </div>
    <div v-if="show" class="modal-backdrop fade show"></div>
  </Teleport>
</template>

<script setup lang="ts">
import { ref, watch, onMounted } from 'vue'
import type { Album, AlbumForm, Artist } from '@/types'
import { albumApi } from '@/api/albums'
import { artistApi } from '@/api/artists'
import AlertMessage from '@/components/shared/AlertMessage.vue'

const props = defineProps<{
  show: boolean
  album?: Album | null
  preselectedArtistId?: number | null
}>()

const emit = defineEmits<{
  close: []
  saved: [album: Album]
}>()

const emptyForm = (): AlbumForm => ({
  title: '',
  releaseYear: null,
  coverUrl: '',
  description: '',
  artistId: props.preselectedArtistId ?? null
})

const form = ref<AlbumForm>(emptyForm())
const errors = ref<Record<string, string>>({})
const errorMsg = ref<string | null>(null)
const saving = ref(false)
const artists = ref<Artist[]>([])

onMounted(async () => {
  artists.value = await artistApi.getAll()
})

watch(() => props.show, (v) => {
  if (v) {
    form.value = props.album
      ? { title: props.album.title, releaseYear: props.album.releaseYear, coverUrl: props.album.coverUrl ?? '', description: props.album.description ?? '', artistId: props.album.artistId }
      : emptyForm()
    errors.value = {}
    errorMsg.value = null
  }
})

async function submit() {
  errors.value = {}
  errorMsg.value = null

  if (!form.value.title.trim()) { errors.value.title = 'Title is required'; return }
  if (!form.value.artistId) { errors.value.artistId = 'Please select an artist'; return }

  saving.value = true
  try {
    const saved = props.album
      ? await albumApi.update(props.album.id, form.value)
      : await albumApi.create(form.value)
    emit('saved', saved)
  } catch (err: any) {
    const data = err?.response?.data
    if (data?.fields) errors.value = data.fields
    else errorMsg.value = data?.error ?? 'Something went wrong.'
  } finally {
    saving.value = false
  }
}
</script>
