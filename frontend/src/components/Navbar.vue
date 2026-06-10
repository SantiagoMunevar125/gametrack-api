<template>
  <nav class="gt-navbar d-flex align-items-center justify-content-between">
    
    <!-- Navegación principal -->
    <div class="d-flex align-items-center gap-3">
      <RouterLink to="/" class="brand">
        GameTrack
      </RouterLink>

      <RouterLink to="/" class="nav-link">
        Catálogo
      </RouterLink>

      <RouterLink
        v-if="auth.isAuthenticated"
        to="/dashboard"
        class="nav-link"
      >
        Dashboard
      </RouterLink>

      <RouterLink
        v-if="auth.isAuthenticated"
        to="/my-games"
        class="nav-link"
      >
        Mis juegos
      </RouterLink>

      <RouterLink
        v-if="auth.isAdmin"
        to="/admin"
        class="nav-link"
      >
        Administración
      </RouterLink>
    </div>

    <!-- Acciones usuario -->
    <div class="d-flex align-items-center gap-2">
      <template v-if="auth.isAuthenticated">
        <span class="text-muted small">
          {{ auth.user?.username }}
        </span>

        <button
          class="btn btn-sm btn-outline-secondary"
          @click="handleLogout"
        >
          Salir
        </button>
      </template>

      <template v-else>
        <RouterLink
          to="/login"
          class="nav-link"
        >
          Iniciar sesión
        </RouterLink>

        <RouterLink
          to="/register"
          class="btn btn-sm btn-primary"
        >
          Registrarse
        </RouterLink>
      </template>
    </div>

  </nav>
</template>

<script setup lang="ts">
import { useAuthStore } from '../store/auth'
import { useRouter } from 'vue-router'

const auth = useAuthStore()
const router = useRouter()

function handleLogout() {
  auth.logout()
  router.push('/')
}
</script>