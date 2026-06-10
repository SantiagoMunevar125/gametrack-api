<template>
  <aside class="gt-sidebar">
    <div class="sidebar-label">Usuario</div>
    <RouterLink to="/dashboard" class="sidebar-link">Dashboard</RouterLink>
    <RouterLink to="/my-games" class="sidebar-link">Mis juegos</RouterLink>

    <template v-if="auth.isAdmin">
      <div class="sidebar-label">Admin</div>
      <RouterLink to="/admin" class="sidebar-link">Resumen</RouterLink>
      <RouterLink to="/admin/games" class="sidebar-link">Juegos</RouterLink>
      <RouterLink to="/admin/platforms" class="sidebar-link">Plataformas</RouterLink>
      <RouterLink to="/admin/genres" class="sidebar-link">Géneros</RouterLink>
    </template>
  </aside>
</template>

<script setup lang="ts">
import { useAuthStore } from '../store/auth'
const auth = useAuthStore()
</script>
