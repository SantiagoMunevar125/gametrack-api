<template>
  <AppLayout>
    <Loading v-if="loading" />

    <div v-else-if="game">
      <RouterLink to="/" style="color:var(--text-muted);font-size:0.875rem;text-decoration:none">
        ← Volver al catálogo
      </RouterLink>

      <div class="row mt-3 g-4">

        <!-- HEADER IMAGE (STEAM BANNER) -->
        <div class="col-12 col-md-5">
          <div class="gt-image-wrapper">

            <img
              v-if="game.coverUrl && !imgError"
              :src="game.coverUrl"
              :alt="game.title"
              class="gt-detail-hero"
              @error="imgError = true"
            />

            <div v-else class="gt-detail-hero-fallback">
              🎮
            </div>

          </div>
        </div>

        <!-- INFO -->
        <div class="col-12 col-md-7">
          <h1 style="font-size:1.6rem;font-weight:700;margin-bottom:0.5rem">
            {{ game.title }}
          </h1>

          <div class="d-flex flex-wrap gap-2 mb-3">
            <span class="badge rounded-pill">{{ game.platform }}</span>
            <span class="badge rounded-pill">{{ game.genre }}</span>
            <span class="badge rounded-pill">{{ game.releaseYear }}</span>
          </div>

          <p style="color:var(--text-muted);line-height:1.7;margin-bottom:1rem">
            {{ game.description }}
          </p>

          <div style="color:var(--text-faint);font-size:0.8rem">
            Desarrollador:
            <span style="color:var(--text-muted)">
              {{ game.developer }}
            </span>
          </div>

          <div v-if="auth.isAuthenticated" class="mt-4">
            <RouterLink to="/my-games" class="btn btn-primary btn-sm">
              Añadir a mi colección
            </RouterLink>
          </div>

          <div v-else class="mt-4">
            <RouterLink to="/login" class="btn btn-outline-secondary btn-sm">
              Inicia sesión para añadir a tu colección
            </RouterLink>
          </div>

        </div>
      </div>
    </div>
  </AppLayout>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import AppLayout from '../components/AppLayout.vue'
import Loading from '../components/Loading.vue'
import { gamesService } from '../services/gamesService'
import { useAuthStore } from '../store/auth'
import type { Game } from '../types'

const route = useRoute()
const auth = useAuthStore()

const game = ref<Game | null>(null)
const loading = ref(true)
const imgError = ref(false)

onMounted(async () => {
  try {
    game.value = await gamesService.getById(Number(route.params.id))
  } finally {
    loading.value = false
  }
})
</script>