import { createRouter, createWebHistory } from 'vue-router'
import { auth } from './stores/auth'
import OnboardingView from './views/OnboardingView.vue'

const routes = [
  { path: '/', component: OnboardingView, meta: { bare: true } }, // bare: 메뉴, 푸터 없는 화면
  { path: '/analysis', component: () => import('./views/AnalysisView.vue'), meta: { requiresAuth: true } },
  { path: '/explore', component: () => import('./views/ExploreView.vue') },
  { path: '/consult', component: () => import('./views/ConsultView.vue'), meta: { requiresAuth: true, noFooter: true } },
  { path: '/mypage', component: () => import('./views/MyPageView.vue'), meta: { requiresAuth: true } },
  { path: '/:path(.*)*', redirect: '/' },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior: () => ({ top: 0 }),
})

router.beforeEach((to) => {
  const loggedIn = auth.memberId !== null
  // 로그인이 필요한 화면이면 온보딩으로 보내고, 로그인 후 원래 가려던 화면으로 돌아오게 함
  if (to.meta.requiresAuth && !loggedIn) return { path: '/', query: { redirect: to.fullPath } }
  if (to.path === '/' && loggedIn) return '/analysis'
})

export default router
