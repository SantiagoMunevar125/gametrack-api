<template>
  <div class="gt-card">
    <!-- Portada oficial del juego -->
    <img
      v-if="ug.game?.headerUrl && !imgError"
      :src="ug.game.headerUrl"
      :alt="ug.game.title"
      class="gt-card-img"
      @error="imgError = true"
    />
    <div v-else class="gt-card-img-fallback">🎮</div>

    <div class="gt-card-body">
      <div class="gt-card-title">
        {{ ug.game?.title }}
      </div>

      <div class="d-flex align-items-center gap-2 mt-1 mb-2">
        <span
          class="badge"
          :class="`badge-status-${ug.status}`"
          style="font-size:0.7rem;padding:0.3em 0.6em"
        >
          {{ STATUS_LABELS[ug.status] }}
        </span>

        <span v-if="ug.score && ug.score > 0" class="gt-score">
          {{ ug.score }}/10
        </span>
      </div>

      <p
        v-if="ug.review"
        class="gt-card-meta mb-2"
        style="line-height:1.4"
      >
        {{ ug.review }}
      </p>

      <!-- Screenshot o contenido del usuario (opcional) -->
      <div v-if="ug.mediaUrl" class="mt-3">
        <div class="gt-card-meta mb-1">
          Captura personal
        </div>

        <img
          v-if="isImage(ug.mediaUrl) && !mediaError"
          :src="ug.mediaUrl"
          class="w-100 rounded"
          style="max-height:160px;object-fit:cover"
          @error="mediaError = true"
          alt="Captura del usuario"
        />

        <a
          v-else
          :href="ug.mediaUrl"
          target="_blank"
          rel="noopener noreferrer"
          class="gt-card-meta text-decoration-underline"
        >
          Ver contenido adjunto
        </a>
      </div>

      <div class="d-flex gap-2 mt-3">
        <button
          class="btn btn-sm btn-outline-secondary flex-fill"
          @click="$emit('edit', ug)"
        >
          Editar
        </button>

        <button
          class="btn btn-sm btn-outline-danger"
          @click="$emit('delete', ug.id)"
        >
          Borrar
        </button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import type { UserGame } from '../types'
import { STATUS_LABELS } from '../types'

defineProps<{ ug: UserGame }>()

defineEmits<{
  edit: [ug: UserGame]
  delete: [id: number]
}>()

const imgError = ref(false)
const mediaError = ref(false)

function isImage(url: string) {
  return /\.(jpg|jpeg|png|gif|webp|svg)(\?.*)?$/i.test(url)
}
</script>