<template>
  <div style="min-height:100vh;display:flex;flex-direction:column">
    <Navbar />
    <div class="gt-main">
      <Sidebar v-if="withSidebar" />
      <main class="gt-content">
        <slot />
      </main>
    </div>
  </div>
</template>

<script setup lang="ts">
import Navbar from './Navbar.vue'
import Sidebar from './Sidebar.vue'

withDefaults(defineProps<{ withSidebar?: boolean }>(), { withSidebar: false })
</script>
