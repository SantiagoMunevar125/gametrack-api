<template>
  <div class="gt-auth-wrap">
    <div class="gt-auth-box">
      <div class="gt-auth-title">Iniciar sesión</div>
      <p class="gt-auth-sub">Bienvenido de vuelta a GameTrack</p>

      <div v-if="error" class="gt-alert-error">{{ error }}</div>

      <div class="mb-3">
        <label class="form-label">Usuario</label>
        <input v-model="form.username" type="text" class="form-control" placeholder="tu_usuario" />
      </div>

      <div class="mb-3">
        <label class="form-label">Contraseña</label>
        <input v-model="form.password" type="password" class="form-control" placeholder="••••••••" />
      </div>

      <button class="btn btn-primary w-100 mb-3" :disabled="loading" @click="handleLogin">
        {{ loading ? 'Entrando…' : 'Entrar' }}
      </button>

      <p class="text-center" style="color:var(--text-muted);font-size:0.875rem">
        ¿No tienes cuenta?
        <RouterLink to="/register" style="color:var(--accent)">Regístrate</RouterLink>
      </p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useAuthStore } from '../store/auth'

const auth = useAuthStore()
const router = useRouter()
const route = useRoute()

const form = ref({ username: '', password: '' })
const loading = ref(false)
const error = ref('')

type ApiError = {
  message?: string
  error?: string
}

async function handleLogin() {
  error.value = ''

  if (!form.value.username || !form.value.password) {
    error.value = 'Completa todos los campos.'
    return
  }

  loading.value = true

  try {
    await auth.login(form.value)

    const redirect =
      (route.query.redirect as string) ||
      (auth.isAdmin ? '/admin' : '/dashboard')

    router.push(redirect)

  } catch (e: unknown) {
    const err = e as { response?: { data?: ApiError } }

    const data = err?.response?.data

    error.value =
      data?.error ||
      data?.message ||
      'Credenciales inválidas.'
  } finally {
    loading.value = false
  }
}
</script>