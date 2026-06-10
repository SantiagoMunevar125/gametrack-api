<template>
  <div class="gt-empty">
    <div class="gt-empty-icon">{{ icon }}</div>
    <div class="gt-empty-title">{{ title }}</div>
    <div class="gt-empty-sub">{{ sub }}</div>
    <slot />
  </div>
</template>

<script setup lang="ts">
withDefaults(
  defineProps<{ icon?: string; title?: string; sub?: string }>(),
  { icon: '📭', title: 'Sin resultados', sub: 'No hay nada que mostrar aquí aún.' }
)
</script>
