<template>
  <AppLayout :with-sidebar="true">
    <div class="d-flex align-items-center justify-content-between mb-4">
      <div class="gt-page-title" style="margin-bottom:0">Géneros</div>
      <button class="btn btn-primary btn-sm" @click="openAdd">+ Nuevo género</button>
    </div>

    <Loading v-if="loading" />
    <EmptyState v-else-if="genres.length === 0" icon="🏷️" title="Sin géneros" sub="Crea el primer género." />

    <div v-else class="table-responsive">
      <table class="table align-middle">
        <thead>
          <tr><th>Nombre</th><th>Descripción</th><th></th></tr>
        </thead>
        <tbody>
          <tr v-for="g in genres" :key="g.id">
            <td>{{ g.name }}</td>
            <td style="color:var(--text-muted)">{{ g.description }}</td>
            <td>
              <div class="d-flex gap-2 justify-content-end">
                <button class="btn btn-sm btn-outline-secondary" @click="openEdit(g)">Editar</button>
                <button class="btn btn-sm btn-outline-danger" @click="handleDelete(g.id)">Borrar</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div v-if="modal" class="modal-backdrop-custom" @click.self="closeModal">
      <div class="modal-dialog-custom">
        <div class="modal-content p-4">
          <div class="d-flex justify-content-between align-items-center mb-3">
            <h5 class="m-0">{{ editing ? 'Editar género' : 'Nuevo género' }}</h5>
            <button class="btn-close" @click="closeModal"></button>
          </div>
          <div v-if="formError" class="gt-alert-error">{{ formError }}</div>
          <div class="mb-3">
            <label class="form-label">Nombre</label>
            <input v-model="form.name" type="text" class="form-control" />
          </div>
          <div class="mb-3">
            <label class="form-label">Descripción</label>
            <textarea v-model="form.description" class="form-control" rows="2"></textarea>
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
import { genresService } from '../services/genresService'
import type { Genre } from '../types'

const genres = ref<Genre[]>([])
const loading = ref(true)
const modal = ref(false)
const editing = ref<Genre | null>(null)
const saving = ref(false)
const formError = ref('')
const form = ref({ name: '', description: '' })

onMounted(async () => {
  try { genres.value = await genresService.getAll() }
  finally { loading.value = false }
})

function openAdd() { editing.value = null; form.value = { name: '', description: '' }; formError.value = ''; modal.value = true }
function openEdit(g: Genre) { editing.value = g; form.value = { name: g.name, description: g.description }; formError.value = ''; modal.value = true }
function closeModal() { modal.value = false; editing.value = null }

async function handleSave() {
  formError.value = ''
  if (!form.value.name) { formError.value = 'El nombre es requerido.'; return }
  saving.value = true
  try {
    if (!editing.value) {
      const created = await genresService.create(form.value)
      genres.value.push(created)
    } else {
      const updated = await genresService.update(editing.value.id, form.value)
      const idx = genres.value.findIndex((g) => g.id === editing.value!.id)
      if (idx !== -1) genres.value[idx] = updated
    }
    closeModal()
  } catch { formError.value = 'No se pudo guardar.' }
  finally { saving.value = false }
}

async function handleDelete(id: number) {
  const confirmDelete = confirm('¿Seguro que quieres eliminar este género?')
  if (!confirmDelete) return

  try {
    await genresService.remove(id)
    genres.value = genres.value.filter((g) => g.id !== id)
  } catch (error: any) {
    console.log('ERROR BACKEND:', error?.response?.data)

    const msg =
      error?.response?.data?.message ||
      error?.message ||
      'No se puede eliminar el género'

    alert(msg)
  }
}
</script>

<style scoped>
.modal-backdrop-custom { position:fixed;inset:0;background:rgba(0,0,0,.65);display:flex;align-items:center;justify-content:center;z-index:1050;padding:1rem; }
.modal-dialog-custom { width:100%;max-width:420px; }
</style>
