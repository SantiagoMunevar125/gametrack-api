<template>
  <AppLayout :with-sidebar="true">
    <div class="d-flex align-items-center justify-content-between mb-4">
      <div class="gt-page-title" style="margin-bottom:0">Plataformas</div>
      <button class="btn btn-primary btn-sm" @click="openAdd">+ Nueva plataforma</button>
    </div>

    <Loading v-if="loading" />
    <EmptyState v-else-if="platforms.length === 0" icon="🕹️" title="Sin plataformas" sub="Crea la primera plataforma." />

    <div v-else class="table-responsive">
      <table class="table align-middle">
        <thead>
          <tr><th>Nombre</th><th>Fabricante</th><th></th></tr>
        </thead>
        <tbody>
          <tr v-for="p in platforms" :key="p.id">
            <td>{{ p.name }}</td>
            <td style="color:var(--text-muted)">{{ p.manufacturer }}</td>
            <td>
              <div class="d-flex gap-2 justify-content-end">
                <button class="btn btn-sm btn-outline-secondary" @click="openEdit(p)">Editar</button>
                <button class="btn btn-sm btn-outline-danger" @click="handleDelete(p.id)">Borrar</button>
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
            <h5 class="m-0">{{ editing ? 'Editar plataforma' : 'Nueva plataforma' }}</h5>
            <button class="btn-close" @click="closeModal"></button>
          </div>
          <div v-if="formError" class="gt-alert-error">{{ formError }}</div>
          <div class="mb-3">
            <label class="form-label">Nombre</label>
            <input v-model="form.name" type="text" class="form-control" />
          </div>
          <div class="mb-3">
            <label class="form-label">Fabricante</label>
            <input v-model="form.manufacturer" type="text" class="form-control" />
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
import { platformsService } from '../services/platformsService'
import type { Platform } from '../types'

const platforms = ref<Platform[]>([])
const loading = ref(true)
const modal = ref(false)
const editing = ref<Platform | null>(null)
const saving = ref(false)
const formError = ref('')
const form = ref({ name: '', manufacturer: '' })

onMounted(async () => {
  try { platforms.value = await platformsService.getAll() }
  finally { loading.value = false }
})

function openAdd() { editing.value = null; form.value = { name: '', manufacturer: '' }; formError.value = ''; modal.value = true }
function openEdit(p: Platform) { editing.value = p; form.value = { name: p.name, manufacturer: p.manufacturer }; formError.value = ''; modal.value = true }
function closeModal() { modal.value = false; editing.value = null }

async function handleSave() {
  formError.value = ''
  if (!form.value.name) { formError.value = 'El nombre es requerido.'; return }
  saving.value = true
  try {
    if (!editing.value) {
      const created = await platformsService.create(form.value)
      platforms.value.push(created)
    } else {
      const updated = await platformsService.update(editing.value.id, form.value)
      const idx = platforms.value.findIndex((p) => p.id === editing.value!.id)
      if (idx !== -1) platforms.value[idx] = updated
    }
    closeModal()
  } catch { formError.value = 'No se pudo guardar.' }
  finally { saving.value = false }
}

async function handleDelete(id: number) {
  const confirmDelete = confirm('¿Seguro que quieres eliminar esta plataforma?')
  if (!confirmDelete) return

  try {
    await platformsService.remove(id)
    platforms.value = platforms.value.filter((p) => p.id !== id)
  } catch (error: any) {
    const status = error?.response?.status
    const message = error?.response?.data?.message

    if (status === 409) {
      alert(message || 'No se puede eliminar la plataforma porque tiene juegos asociados')
      return
    }

    alert(message || 'No se pudo eliminar la plataforma')
  }
}
</script>

<style scoped>
.modal-backdrop-custom { position:fixed;inset:0;background:rgba(0,0,0,.65);display:flex;align-items:center;justify-content:center;z-index:1050;padding:1rem; }
.modal-dialog-custom { width:100%;max-width:400px; }
</style>
