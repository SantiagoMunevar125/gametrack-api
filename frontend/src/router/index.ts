import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '../store/auth'

// Public
import Home from '../pages/Home.vue'
import GameDetails from '../pages/GameDetails.vue'
import Login from '../pages/Login.vue'
import Register from '../pages/Register.vue'

// User
import Dashboard from '../pages/Dashboard.vue'
import MyGames from '../pages/MyGames.vue'

// Admin
import AdminDashboard from '../pages/AdminDashboard.vue'
import GamesManagement from '../pages/GamesManagement.vue'
import PlatformsManagement from '../pages/PlatformsManagement.vue'
import GenresManagement from '../pages/GenresManagement.vue'

const routes = [
  { path: '/', component: Home },
  { path: '/games/:id', component: GameDetails },
  { path: '/login', component: Login, meta: { guestOnly: true } },
  { path: '/register', component: Register, meta: { guestOnly: true } },
  { path: '/dashboard', component: Dashboard, meta: { requiresAuth: true } },
  { path: '/my-games', component: MyGames, meta: { requiresAuth: true } },
  { path: '/admin', component: AdminDashboard, meta: { requiresAdmin: true } },
  { path: '/admin/games', component: GamesManagement, meta: { requiresAdmin: true } },
  { path: '/admin/platforms', component: PlatformsManagement, meta: { requiresAdmin: true } },
  { path: '/admin/genres', component: GenresManagement, meta: { requiresAdmin: true } },
  { path: '/:pathMatch(.*)*', redirect: '/' }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to) => {
  const auth = useAuthStore()

  if (to.meta.guestOnly && auth.isAuthenticated) {
    return auth.isAdmin ? '/admin' : '/dashboard'
  }
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    return { path: '/login', query: { redirect: to.fullPath } }
  }
  if (to.meta.requiresAdmin && !auth.isAdmin) {
    if (!auth.isAuthenticated) return { path: '/login' }
    return '/dashboard'
  }
})

export default router
