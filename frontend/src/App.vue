<template>
  <div class="d-flex flex-column min-vh-100">
    <nav class="navbar navbar-expand-md navbar-dark bg-dark sticky-top shadow-sm">
      <div class="container">
        <RouterLink class="navbar-brand d-flex align-items-center gap-2" to="/">
          <i class="bi bi-music-note-beamed fs-4"></i>
          <span class="fw-semibold">Music Catalogue</span>
        </RouterLink>

        <button
          class="navbar-toggler"
          type="button"
          data-bs-toggle="collapse"
          data-bs-target="#mainNav"
          aria-controls="mainNav"
          aria-expanded="false"
          aria-label="Toggle navigation"
        >
          <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="mainNav">
          <ul class="navbar-nav ms-auto mb-2 mb-md-0">
            <li class="nav-item">
              <RouterLink class="nav-link" :class="{ active: route.path.startsWith('/artists') }" to="/artists">
                <i class="bi bi-people me-1"></i>Artists
              </RouterLink>
            </li>
            <li class="nav-item">
              <RouterLink class="nav-link" :class="{ active: route.path.startsWith('/albums') }" to="/albums">
                <i class="bi bi-vinyl me-1"></i>Albums
              </RouterLink>
            </li>
          </ul>
        </div>
      </div>
    </nav>

    <main class="flex-grow-1 bg-light py-4">
      <div class="container">
        <RouterView />
      </div>
    </main>

    <footer class="bg-dark text-secondary text-center py-3 small">
      Gleb Moroz (2023230102) &copy; {{ new Date().getFullYear() }} | Internet Technologies &amp; Web Services
    </footer>
  </div>
</template>

<script setup lang="ts">
import { useRoute } from 'vue-router'
const route = useRoute()
</script>

<style>
body {
  font-family: 'Segoe UI', system-ui, sans-serif;
}
.navbar-brand {
  letter-spacing: 0.02em;
}
</style>
