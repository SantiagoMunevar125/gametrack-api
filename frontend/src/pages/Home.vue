<template>
  <AppLayout>
    <div class="gt-page-title">Catálogo de juegos</div>

    <div class="mb-4">
      <input
        v-model="search"
        type="text"
        class="form-control"
        placeholder="Buscar por título…"
        style="max-width:340px"
      />
    </div>

    <Loading v-if="loading" />

    <EmptyState
      v-else-if="!loading && filtered.length === 0"
      icon="🎮"
      title="Sin juegos"
      sub="No hay juegos en el catálogo todavía."
    />

    <div v-else class="row g-3">
      <div v-for="game in filtered" :key="game.id" class="col-6 col-md-4 col-lg-3">
        <GameCard :game="game" />
      </div>
    </div>
  </AppLayout>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import AppLayout from '../components/AppLayout.vue'
import GameCard from '../components/GameCard.vue'
import Loading from '../components/Loading.vue'
import EmptyState from '../components/EmptyState.vue'
import { gamesService } from '../services/gamesService'
import type { Game } from '../types'

const games = ref<Game[]>([])
const loading = ref(true)
const search = ref('')

const filtered = computed(() =>
  games.value.filter((g) =>
    g.title.toLowerCase().includes(search.value.toLowerCase())
  )
)

onMounted(async () => {
  try {
    games.value = await gamesService.getAll()
  } finally {
    loading.value = false
  }
})
</script>
