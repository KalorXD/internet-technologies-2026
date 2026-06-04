<template>
  <Teleport to="body">
    <div v-if="show" class="modal fade show d-block" tabindex="-1" @click.self="$emit('close')">
      <div class="modal-dialog modal-dialog-centered modal-lg">
        <div class="modal-content shadow">
          <div class="modal-header bg-dark text-white">
            <h5 class="modal-title">
              <i :class="artist ? 'bi bi-pencil' : 'bi bi-plus-circle'" class="me-2"></i>
              {{ artist ? 'Edit Artist' : 'Add Artist' }}
            </h5>
            <button type="button" class="btn-close btn-close-white" @click="$emit('close')"></button>
          </div>

          <div class="modal-body">
            <AlertMessage :message="errorMsg" type="danger" @dismiss="errorMsg = null" />

            <div class="row g-3">
              <div class="col-md-6">
                <label class="form-label fw-semibold">Name <span class="text-danger">*</span></label>
                <input v-model="form.name" type="text" class="form-control" :class="{ 'is-invalid': errors.name }" placeholder="e.g. Radiohead" />
                <div class="invalid-feedback">{{ errors.name }}</div>
              </div>

              <div class="col-md-6">
                <label class="form-label fw-semibold">Genre <span class="text-danger">*</span></label>
                <input v-model="form.genre" type="text" class="form-control" :class="{ 'is-invalid': errors.genre }" placeholder="e.g. Alternative Rock" />
                <div class="invalid-feedback">{{ errors.genre }}</div>
              </div>

              <div class="col-md-6">
                <label class="form-label fw-semibold">Country <span class="text-danger">*</span></label>
                <input v-model="form.country" type="text" class="form-control" :class="{ 'is-invalid': errors.country }" placeholder="e.g. United Kingdom" />
                <div class="invalid-feedback">{{ errors.country }}</div>
              </div>

              <div class="col-md-6">
                <label class="form-label fw-semibold">Formed Year</label>
                <input v-model.number="form.formedYear" type="number" class="form-control" placeholder="e.g. 1985" min="1800" max="2100" />
              </div>

              <div class="col-12">
                <label class="form-label fw-semibold">Bio</label>
                <textarea v-model="form.bio" class="form-control" rows="3" placeholder="Short description of the artist..."></textarea>
              </div>
            </div>
          </div>

          <div class="modal-footer">
            <button class="btn btn-secondary" @click="$emit('close')">Cancel</button>
            <button class="btn btn-dark" :disabled="saving" @click="submit">
              <span v-if="saving" class="spinner-border spinner-border-sm me-1"></span>
              <i v-else :class="artist ? 'bi bi-check-lg' : 'bi bi-plus-lg'" class="me-1"></i>
              {{ artist ? 'Save Changes' : 'Add Artist' }}
            </button>
          </div>
        </div>
      </div>
    </div>
    <div v-if="show" class="modal-backdrop fade show"></div>
  </Teleport>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import type { Artist, ArtistForm } from '@/types'
import { artistApi } from '@/api/artists'
import AlertMessage from '@/components/shared/AlertMessage.vue'

const props = defineProps<{
  show: boolean
  artist?: Artist | null
}>()

const emit = defineEmits<{
  close: []
  saved: [artist: Artist]
}>()

const emptyForm = (): ArtistForm => ({ name: '', genre: '', country: '', formedYear: null, bio: '' })

const form = ref<ArtistForm>(emptyForm())
const errors = ref<Partial<ArtistForm & { name: string; genre: string; country: string }>>({})
const errorMsg = ref<string | null>(null)
const saving = ref(false)

watch(() => props.show, (v) => {
  if (v) {
    form.value = props.artist
      ? { name: props.artist.name, genre: props.artist.genre, country: props.artist.country, formedYear: props.artist.formedYear, bio: props.artist.bio ?? '' }
      : emptyForm()
    errors.value = {}
    errorMsg.value = null
  }
})

async function submit() {
  errors.value = {}
  errorMsg.value = null

  if (!form.value.name.trim()) { errors.value.name = 'Name is required'; return }
  if (!form.value.genre.trim()) { errors.value.genre = 'Genre is required'; return }
  if (!form.value.country.trim()) { errors.value.country = 'Country is required'; return }

  saving.value = true
  try {
    const saved = props.artist
      ? await artistApi.update(props.artist.id, form.value)
      : await artistApi.create(form.value)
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
