<template>
  <AppLayout :with-sidebar="true">
    <div class="d-flex align-items-center justify-content-between mb-4">
      <div class="gt-page-title" style="margin-bottom:0">Gestión de juegos</div>
      <button class="btn btn-primary btn-sm" @click="openAdd">+ Nuevo juego</button>
    </div>

    <Loading v-if="loading" />

    <EmptyState v-else-if="games.length === 0" icon="🎮" title="Sin juegos" sub="Crea el primer juego del catálogo." />

    <div v-else class="table-responsive">
      <table class="table align-middle">
        <thead>
          <tr>
            <th>Portada</th>
            <th>Título</th>
            <th>Plataforma</th>
            <th>Género</th>
            <th>Año</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="game in games" :key="game.id">
            <td style="width:56px">
              <img
                v-if="game.coverUrl"
                :src="game.coverUrl"
                :alt="game.title"
                class="gt-card-img"
                @error="(e) => ((e.target as HTMLImageElement).style.display='none')"
                />
              <span v-else style="font-size:1.2rem">🎮</span>
            </td>
            <td>{{ game.title }}</td>
            <td style="color:var(--text-muted)">{{ game.platform }}</td>
            <td style="color:var(--text-muted)">{{ game.genre }}</td>
            <td style="color:var(--text-muted)">{{ game.releaseYear }}</td>
            <td>
              <div class="d-flex gap-2 justify-content-end">
                <button class="btn btn-sm btn-outline-secondary" @click="openEdit(game)">Editar</button>
                <button class="btn btn-sm btn-outline-danger" @click="handleDelete(game.id)">Borrar</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Modal -->
    <div v-if="modal" class="modal-backdrop-custom" @click.self="closeModal">
      <div class="modal-dialog-custom">
        <div class="modal-content p-4">
          <div class="d-flex justify-content-between align-items-center mb-3">
            <h5 class="m-0">{{ editing ? 'Editar juego' : 'Nuevo juego' }}</h5>
            <button class="btn-close" @click="closeModal"></button>
          </div>

          <div v-if="formError" class="gt-alert-error">{{ formError }}</div>

          <div class="mb-3">
            <label class="form-label">Título</label>
            <input v-model="form.title" type="text" class="form-control" />
          </div>
          <div class="mb-3">
            <label class="form-label">Descripción</label>
            <textarea v-model="form.description" class="form-control" rows="3"></textarea>
          </div>
          <div class="row g-2 mb-3">
            <div class="col">
              <label class="form-label">Año de lanzamiento</label>
              <input v-model.number="form.releaseYear" type="number" class="form-control" />
            </div>
            <div class="col">
              <label class="form-label">Desarrollador</label>
              <input v-model="form.developer" type="text" class="form-control" />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-label">URL de imagen</label>
            <input v-model="form.coverUrl" type="url" class="form-control"/>
            <input v-model="form.headerUrl" type="url" class="form-control"/>
          </div>
          <div class="mb-3">
            <label class="form-label">Estado</label>
            <select v-model="form.status" class="form-select">
            <option value="ACTIVO">Activo</option>
            <option value="INACTIVO">Inactivo</option>
            </select>
          </div>
          <div class="row g-2 mb-3">
            <div class="col">
              <label class="form-label">Plataforma</label>
              <select v-model="form.platformId" class="form-select">
                <option value="">Seleccionar</option>
                <option v-for="p in platforms" :key="p.id" :value="p.id">{{ p.name }}</option>
              </select>
            </div>
            <div class="col">
              <label class="form-label">Género</label>
              <select v-model="form.genreId" class="form-select">
                <option value="">Seleccionar</option>
                <option v-for="g in genres" :key="g.id" :value="g.id">{{ g.name }}</option>
              </select>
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
import { gamesService } from '../services/gamesService'
import { platformsService } from '../services/platformsService'
import { genresService } from '../services/genresService'
import type { Game, Platform, Genre } from '../types'

const games = ref<Game[]>([])
const platforms = ref<Platform[]>([])
const genres = ref<Genre[]>([])
const loading = ref(true)
const modal = ref(false)
const editing = ref<Game | null>(null)
const saving = ref(false)
const formError = ref('')

const defaultForm = () => ({
  title: '',
  description: '',
  releaseYear: new Date().getFullYear(),
  developer: '',
  coverUrl: '',
  headerUrl: '',
  status: 'ACTIVO',
  platformId: '' as number | '',
  genreId: '' as number | ''
})
const form = ref(defaultForm())

onMounted(async () => {
  try {
    ;[games.value, platforms.value, genres.value] = await Promise.all([
      gamesService.getAll(), platformsService.getAll(), genresService.getAll()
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

function openEdit(game: Game) {
  editing.value = game

  form.value = {
    title: game.title,
    description: game.description || '',
    releaseYear: game.releaseYear,
    coverUrl: game.coverUrl ||  '',
    headerUrl: game.headerUrl || '',
    developer: game.developer || '',
    status: game.status || 'ACTIVO',
    platformId: game.platformId || '',
    genreId: game.genreId || ''
  }

  formError.value = ''
  modal.value = true
}

function closeModal() { modal.value = false; editing.value = null }

async function handleSave() {
  formError.value = ''

  if (!form.value.title) {
    formError.value = 'El título es requerido.'
    return
  }

  if (!form.value.platformId) {
    formError.value = 'Debe seleccionar una plataforma.'
    return
  }

  if (!form.value.genreId) {
    formError.value = 'Debe seleccionar un género.'
    return
  }

  saving.value = true

  try {
    const payload = {
      title: form.value.title,
      description: form.value.description,
      releaseYear: form.value.releaseYear,
      coverUrl:form.value.coverUrl,
      headerUrl:form.value.headerUrl,
      status: form.value.status,
      developer: form.value.developer,
      platformId: Number(form.value.platformId),
      genreId: Number(form.value.genreId)
    }

    console.log('Payload enviado:', payload)

    if (!editing.value) {
      const created = await gamesService.create(payload)
      games.value.unshift(created)
    } else {
      const updated = await gamesService.update(editing.value.id, payload)
      const idx = games.value.findIndex(g => g.id === editing.value!.id)

      if (idx !== -1) {
        games.value[idx] = updated
      }
    }

    closeModal()

  } catch (error) {
    console.error(error)
    formError.value = 'No se pudo guardar.'
  } finally {
    saving.value = false
  }
}

async function handleDelete(id: number) {
  if (!confirm('¿Borrar este juego del catálogo?')) return
  await gamesService.remove(id)
  games.value = games.value.filter((g) => g.id !== id)
}
</script>

<style scoped>
.modal-backdrop-custom {
  position: fixed; inset: 0; background: rgba(0,0,0,.65);
  display: flex; align-items: center; justify-content: center;
  z-index: 1050; padding: 1rem;
}
.modal-dialog-custom { width: 100%; max-width: 520px; max-height: 90vh; overflow-y: auto; }
</style>
