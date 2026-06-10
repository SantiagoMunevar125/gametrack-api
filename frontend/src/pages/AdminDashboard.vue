<template>
  <AppLayout :with-sidebar="true">
    <div class="gt-page-title">Panel de administración</div>
    <p style="color:var(--text-muted);margin-bottom:2rem">
      Gestiona el catálogo de juegos, plataformas y géneros desde aquí.
    </p>

    <Loading v-if="loading" />

    <div v-else class="row g-3">
      <div class="col-12 col-md-4">
        <div class="gt-stat">
          <div class="gt-stat-value">{{ counts.games }}</div>
          <div class="gt-stat-label">Juegos en catálogo</div>
          <RouterLink to="/admin/games" class="btn btn-sm btn-outline-secondary mt-3 d-inline-block">
            Gestionar
          </RouterLink>
        </div>
      </div>
      <div class="col-12 col-md-4">
        <div class="gt-stat">
          <div class="gt-stat-value">{{ counts.platforms }}</div>
          <div class="gt-stat-label">Plataformas</div>
          <RouterLink to="/admin/platforms" class="btn btn-sm btn-outline-secondary mt-3 d-inline-block">
            Gestionar
          </RouterLink>
        </div>
      </div>
      <div class="col-12 col-md-4">
        <div class="gt-stat">
          <div class="gt-stat-value">{{ counts.genres }}</div>
          <div class="gt-stat-label">Géneros</div>
          <RouterLink to="/admin/genres" class="btn btn-sm btn-outline-secondary mt-3 d-inline-block">
            Gestionar
          </RouterLink>
        </div>
      </div>
    </div>
  </AppLayout>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import AppLayout from '../components/AppLayout.vue'
import Loading from '../components/Loading.vue'
import { gamesService } from '../services/gamesService'
import { platformsService } from '../services/platformsService'
import { genresService } from '../services/genresService'

const loading = ref(true)
const counts = ref({ games: 0, platforms: 0, genres: 0 })

onMounted(async () => {
  try {
    const [games, platforms, genres] = await Promise.all([
      gamesService.getAll(),
      platformsService.getAll(),
      genresService.getAll()
    ])
    counts.value = { games: games.length, platforms: platforms.length, genres: genres.length }
  } finally {
    loading.value = false
  }
})
</script>
