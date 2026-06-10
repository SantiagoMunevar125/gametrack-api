<template>
  <AppLayout :with-sidebar="true">
    <div class="d-flex align-items-center justify-content-between mb-4">
      <div class="gt-page-title" style="margin-bottom:0">Mis juegos</div>
      <button class="btn btn-primary btn-sm" @click="openAdd">+ Añadir juego</button>
    </div>

    <Loading v-if="loading" />

    <EmptyState
      v-else-if="userGames.length === 0"
      icon="🎮"
      title="Colección vacía"
      sub="Añade tus primeros juegos para empezar."
    />

    <div v-else class="row g-3">
      <div v-for="ug in userGames" :key="ug.id" class="col-12 col-md-6 col-lg-4">
        <UserGameCard :ug="ug" @edit="openEdit" @delete="handleDelete" />
      </div>
    </div>

    <!-- Modal -->
    <div v-if="modal" class="modal-backdrop-custom" @click.self="closeModal">
      <div class="modal-dialog-custom">
        <div class="modal-content p-4">
          <div class="d-flex justify-content-between align-items-center mb-3">
            <h5 class="m-0">{{ editing ? 'Editar entrada' : 'Añadir juego' }}</h5>
            <button class="btn-close" @click="closeModal"></button>
          </div>

          <div v-if="formError" class="gt-alert-error">{{ formError }}</div>

          <div v-if="!editing" class="mb-3">
            <label class="form-label">Juego</label>
            <select v-model="form.gameId" class="form-select">
              <option value="">Selecciona un juego</option>
              <option v-for="g in allGames" :key="g.id" :value="g.id">{{ g.title }}</option>
            </select>
          </div>

          <div class="mb-3">
            <label class="form-label">Estado</label>
            <select v-model="form.status" class="form-select">
              <option value="PENDING">Pendiente</option>
              <option value="IN_PROGRESS">En progreso</option>
              <option value="COMPLETED">Terminado</option>
              <option value="ABANDONED">Abandonado</option>
            </select>
          </div>

          <div class="mb-3">
            <label class="form-label">Puntuación (1–10)</label>
            <input v-model.number="form.score" type="number" min="1" max="10" class="form-control" placeholder="Opcional" />
          </div>

          <div class="mb-3">
            <label class="form-label">Reseña</label>
            <textarea v-model="form.review" class="form-control" rows="3" placeholder="Tu opinión…"></textarea>
          </div>

          <div class="mb-3">
            <label class="form-label">
              Captura personal o enlace (opcional)
            </label>

            <input
              v-model="form.mediaUrl"
              type="url"
              class="form-control"
              placeholder="https://... (screenshot, video o imagen)"
            />

            <div class="form-text">
              Opcional. Puedes añadir una captura propia, una imagen o un enlace relacionado con tu partida.
            </div>
          </div>

          <div class="row g-2 mb-3">
            <div class="col">
              <label class="form-label">Inicio</label>
              <input v-model="form.startedAt" type="date" class="form-control" />
            </div>
            <div class="col">
              <label class="form-label">Fin</label>
              <input v-model="form.finishedAt" type="date" class="form-control" />
            </div>
          </div>

          <div class="d-flex gap-2 justify-content-end">
            <button class="btn btn-outline-secondary btn-sm" @click="closeModal">Cancelar</button>
            <button class="btn btn-primary btn-sm" :disabled="saving" @click="handleSave">
              {{ saving ? 'Guardando…' : 'Guardar' }}
            </button>
          </div>
        </div>
      </div>
    </div>
  </AppLayout>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import AppLayout from '../components/AppLayout.vue'
import Loading from '../components/Loading.vue'
import EmptyState from '../components/EmptyState.vue'
import UserGameCard from '../components/UserGameCard.vue'
import { userGamesService } from '../services/userGamesService'
import { gamesService } from '../services/gamesService'
import type { UserGame, Game } from '../types'

const userGames = ref<UserGame[]>([])
const allGames = ref<Game[]>([])
const loading = ref(true)
const modal = ref(false)
const editing = ref<UserGame | null>(null)
const saving = ref(false)
const formError = ref('')

const defaultForm = () => ({
  gameId: '' as number | '',
  status: 'PENDING' as UserGame['status'],
  score: null as number | null,
  review: '',
  mediaUrl: '',
  startedAt: '',
  finishedAt: ''
})
const form = ref(defaultForm())

onMounted(async () => {
  try {
    ;[userGames.value, allGames.value] = await Promise.all([
      userGamesService.getAll(),
      gamesService.getAll()
    ])
  } finally {
    loading.value = false
  }
})

function openAdd() {
  editing.value = null
  form.value = defaultForm()
  formError.value = ''
  modal.value = true
}

function openEdit(ug: UserGame) {
  editing.value = ug
  form.value = {
    gameId: ug.game.id,
    status: ug.status,
    score: ug.score,
    review: ug.review || '',
    mediaUrl: ug.mediaUrl || '',
    startedAt: ug.startedAt?.substring(0, 10) || '',
    finishedAt: ug.finishedAt?.substring(0, 10) || ''
  }
  formError.value = ''
  modal.value = true
}

function closeModal() {
  modal.value = false
  editing.value = null
}

async function handleSave() {
  formError.value = ''
  if (!editing.value && !form.value.gameId) {
    formError.value = 'Selecciona un juego.'
    return
  }
  saving.value = true
  try {
    const payload: Record<string, unknown> = {
      status: form.value.status,
      score: form.value.score || 0,
      review: form.value.review,
      mediaUrl: form.value.mediaUrl,
      startedAt: form.value.startedAt || null,
      finishedAt: form.value.finishedAt || null
    }
    if (!editing.value) {
      payload.gameId = form.value.gameId
      const created = await userGamesService.create(payload as Partial<UserGame>)
      userGames.value.unshift(created)
    } else {
      const updated = await userGamesService.update(editing.value.id, payload as Partial<UserGame>)
      const idx = userGames.value.findIndex((g) => g.id === editing.value!.id)
      if (idx !== -1) userGames.value[idx] = updated
    }
    closeModal()
  } catch {
    formError.value = 'No se pudo guardar. Inténtalo de nuevo.'
  } finally {
    saving.value = false
  }
}

async function handleDelete(id: number) {
  if (!confirm('¿Borrar este juego de tu colección?')) return
  await userGamesService.remove(id)
  userGames.value = userGames.value.filter((g) => g.id !== id)
}
</script>

<style scoped>
.modal-backdrop-custom {
  position: fixed;
  inset: 0;
  background: rgba(0, 0, 0, 0.65);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1050;
  padding: 1rem;
}
.modal-dialog-custom {
  width: 100%;
  max-width: 480px;
  max-height: 90vh;
  overflow-y: auto;
}
</style>
