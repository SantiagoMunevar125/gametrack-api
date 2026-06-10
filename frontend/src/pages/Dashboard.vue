<template>
  <AppLayout :with-sidebar="true">
    <div class="gt-page-title">Dashboard</div>

    <p style="color:var(--text-muted);margin-bottom:1.5rem">
      Hola, <strong style="color:var(--text-primary)">{{ auth.user?.name }}</strong>. Aquí tienes un resumen de tu colección.
    </p>

    <Loading v-if="loading" />

    <div v-else class="row g-3 mb-4">
      <div class="col-6 col-md-3">
        <div class="gt-stat">
          <div class="gt-stat-value">{{ total }}</div>
          <div class="gt-stat-label">Total juegos</div>
        </div>
      </div>
      <div class="col-6 col-md-3">
        <div class="gt-stat">
          <div class="gt-stat-value" style="color:var(--success)">{{ completed }}</div>
          <div class="gt-stat-label">Terminados</div>
        </div>
      </div>
      <div class="col-6 col-md-3">
        <div class="gt-stat">
          <div class="gt-stat-value" style="color:var(--accent)">{{ inProgress }}</div>
          <div class="gt-stat-label">En progreso</div>
        </div>
      </div>
      <div class="col-6 col-md-3">
        <div class="gt-stat">
          <div class="gt-stat-value" style="color:var(--text-faint)">{{ pending }}</div>
          <div class="gt-stat-label">Pendientes</div>
        </div>
      </div>
    </div>

    <RouterLink to="/my-games" class="btn btn-primary btn-sm">Ver mi colección</RouterLink>
  </AppLayout>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import AppLayout from '../components/AppLayout.vue'
import Loading from '../components/Loading.vue'
import { userGamesService } from '../services/userGamesService'
import { useAuthStore } from '../store/auth'
import type { UserGame } from '../types'

const auth = useAuthStore()
const userGames = ref<UserGame[]>([])
const loading = ref(true)

const total = computed(() => userGames.value.length)
const completed = computed(() => userGames.value.filter((g) => g.status === 'COMPLETED').length)
const inProgress = computed(() => userGames.value.filter((g) => g.status === 'IN_PROGRESS').length)
const pending = computed(() => userGames.value.filter((g) => g.status === 'PENDING').length)

onMounted(async () => {
  try {
    userGames.value = await userGamesService.getAll()
  } finally {
    loading.value = false
  }
})
</script>
