<template>
  <div
    v-if="message"
    :class="`alert alert-${type} alert-dismissible fade show`"
    role="alert"
  >
    <i :class="iconClass" class="me-2"></i>
    {{ message }}
    <button type="button" class="btn-close" @click="$emit('dismiss')" aria-label="Close"></button>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'

const props = defineProps<{
  message: string | null
  type?: 'success' | 'danger' | 'warning' | 'info'
}>()

defineEmits<{ dismiss: [] }>()

const iconClass = computed(() => ({
  'bi bi-check-circle-fill': props.type === 'success',
  'bi bi-exclamation-triangle-fill': props.type === 'danger' || props.type === 'warning',
  'bi bi-info-circle-fill': props.type === 'info'
}))
</script>
