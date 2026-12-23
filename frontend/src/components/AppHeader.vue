<script setup>
import { auth } from '../stores/auth'
import AppLogo from './AppLogo.vue'
import MemberAvatar from './MemberAvatar.vue'

const menus = [
  { path: '/analysis', label: '분석' },
  { path: '/explore', label: '탐색' },
  { path: '/consult', label: '상담' },
]
</script>

<template>
  <header>
    <div class="inner">
      <RouterLink to="/"><AppLogo /></RouterLink>
      <nav aria-label="주요 메뉴">
        <RouterLink v-for="menu in menus" :key="menu.path" :to="menu.path">{{ menu.label }}</RouterLink>
      </nav>
      <RouterLink v-if="auth.memberId !== null" to="/mypage" class="my">MY<MemberAvatar :size="36" /></RouterLink>
      <RouterLink v-else to="/" class="my">로그인</RouterLink>
    </div>
  </header>
</template>

<style scoped>
header { border-bottom: 1px solid #eef0f3; background: #fff; }
.inner {
  display: flex; align-items: center; justify-content: space-between; gap: 12px;
  max-width: 1072px; margin: 0 auto; padding: 14px 64px;
}
nav { display: flex; gap: 4px; padding: 4px; border-radius: 999px; background: var(--gray-bg); }
nav a { padding: 10px 24px; border-radius: 999px; color: var(--text-3); font-size: 15px; font-weight: 500; white-space: nowrap; }
nav a.router-link-active { background: #fff; color: var(--text); font-weight: 700; box-shadow: 0 1px 3px rgba(0, 0, 0, 0.08); }
.my { display: flex; align-items: center; gap: 10px; min-height: 36px; font-size: 15px; font-weight: 700; white-space: nowrap; }

@media (max-width: 720px) {
  .inner { padding: 10px 16px; }
  nav a { padding: 8px 12px; font-size: 14px; }
}
</style>
