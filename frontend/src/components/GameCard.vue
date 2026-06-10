<template>
  <RouterLink :to="`/games/${game.id}`" class="gt-card d-block text-decoration-none">

    <!-- 🎮 COVER (CATÁLOGO STEAM STYLE) -->
    <img
      v-if="game.headerUrl && !imgError"
      :src="game.headerUrl"
      :alt="game.title"
      class="gt-card-img"
      @error="imgError = true"
    />

    <div v-else class="gt-card-img-fallback">
      🎮
    </div>

    <!-- INFO -->
    <div class="gt-card-body">
      <div class="gt-card-title">{{ game.title }}</div>

      <div class="gt-card-meta">
        {{ game.platform }} • {{ game.releaseYear }}
      </div>

      <div class="mt-2">
        <span class="badge" :class="`badge-status-${game.status}`">
          {{ game.genre }}
        </span>
      </div>
    </div>

  </RouterLink>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import type { Game } from '../types'

defineProps<{ game: Game }>()

const imgError = ref(false)
</script>