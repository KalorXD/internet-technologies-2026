<template>
  <Teleport to="body">
    <div v-if="show" class="modal fade show d-block" tabindex="-1" @click.self="$emit('cancel')">
      <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content shadow">
          <div class="modal-header border-0 pb-0">
            <h5 class="modal-title">
              <i class="bi bi-exclamation-triangle-fill text-warning me-2"></i>
              {{ title }}
            </h5>
            <button type="button" class="btn-close" @click="$emit('cancel')"></button>
          </div>
          <div class="modal-body pt-2">{{ message }}</div>
          <div class="modal-footer border-0 pt-0">
            <button class="btn btn-secondary" @click="$emit('cancel')">Cancel</button>
            <button class="btn btn-danger" @click="$emit('confirm')">
              <i class="bi bi-trash me-1"></i>Delete
            </button>
          </div>
        </div>
      </div>
    </div>
    <div v-if="show" class="modal-backdrop fade show"></div>
  </Teleport>
</template>

<script setup lang="ts">
defineProps<{
  show: boolean
  title?: string
  message?: string
}>()

defineEmits<{ confirm: []; cancel: [] }>()
</script>
