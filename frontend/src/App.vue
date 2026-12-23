<script setup>
import { watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { auth } from './stores/auth'
import './stores/me' // 로그인하면 내 정보를 불러옴
import AppHeader from './components/AppHeader.vue'
import AppFooter from './components/AppFooter.vue'
import AppToast from './components/AppToast.vue'
import CompareButton from './components/CompareButton.vue'

const route = useRoute()
const router = useRouter()

// 로그아웃하거나 로그인이 만료되면 회원 전용 화면에서 내보냄
watch(() => auth.memberId, (memberId) => {
  if (memberId === null && route.meta.requiresAuth) router.push('/')
})
</script>

<template>
  <AppHeader v-if="!route.meta.bare" />
  <RouterView />
  <AppFooter v-if="!route.meta.bare && !route.meta.noFooter" />
  <CompareButton v-if="!route.meta.bare" />
  <AppToast />
</template>
