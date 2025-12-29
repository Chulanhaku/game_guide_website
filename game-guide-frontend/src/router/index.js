import { createRouter, createWebHistory } from 'vue-router'

import Login from '../pages/Login.vue'
import Register from '../pages/Register.vue'
import GuideList from '../pages/GuideList.vue'
import GuideDetail from '../pages/GuideDetail.vue'
import PublishGuide from '../pages/PublishGuide.vue'

const routes = [
  { path: '/', redirect: '/guides' },
  { path: '/login', component: Login },
  { path: '/register', component: Register },
  { path: '/guides', component: GuideList },
  { path: '/guides/:id', component: GuideDetail, props: true },
  { path: '/publish', component: PublishGuide },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

export default router
