<template>
  <div class="gt-auth-wrap">
    <div class="gt-auth-box">
      <div class="gt-auth-title">Crear cuenta</div>
      <p class="gt-auth-sub">Únete a GameTrack y lleva tu colección</p>

      <div v-if="error" class="gt-alert-error">{{ error }}</div>

      <div class="mb-3">
        <label class="form-label">Nombre</label>
        <input v-model="form.name" type="text" class="form-control" placeholder="Tu nombre" />
      </div>
      <div class="mb-3">
        <label class="form-label">Usuario</label>
        <input v-model="form.username" type="text" class="form-control" placeholder="usuario_unico" />
      </div>
      <div class="mb-3">
        <label class="form-label">Email</label>
        <input v-model="form.email" type="email" class="form-control" placeholder="tu@email.com" />
      </div>
      <div class="mb-3">
        <label class="form-label">Contraseña</label>
        <input v-model="form.password" type="password" class="form-control" placeholder="••••••••" />
      </div>
      <button class="btn btn-primary w-100 mb-3" :disabled="loading" @click="handleRegister">
        {{ loading ? 'Creando cuenta…' : 'Crear cuenta' }}
      </button>
      <p class="text-center" style="color:var(--text-muted);font-size:0.875rem">
        ¿Ya tienes cuenta?
        <RouterLink to="/login" style="color:var(--accent)">Inicia sesión</RouterLink>
      </p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '../store/auth'

const auth = useAuthStore()
const router = useRouter()

const form = ref({ name: '', username: '', email: '', password: '' })
const loading = ref(false)
const error = ref('')

async function handleRegister() {
  error.value = ''
  const { name, username, email, password } = form.value
  if (!name || !username || !email || !password) {
    error.value = 'Completa todos los campos.'
    return
  }
  loading.value = true
  try {
    await auth.register(form.value)
    router.push('/dashboard')
  } catch (e: unknown) {
    const err = e as { response?: { data?: { message?: string } } }
    error.value = err?.response?.data?.message || 'No se pudo crear la cuenta.'
  } finally {
    loading.value = false
  }
}
</script>
