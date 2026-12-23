<script setup>
import { onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { login } from '../api/auth'
import { saveProfile, saveTokens } from '../stores/auth'

const SCRIPT_URL = 'https://accounts.google.com/gsi/client'
const clientId = import.meta.env.VITE_GOOGLE_CLIENT_ID

const route = useRoute()
const router = useRouter()
const box = ref(null)
const error = ref('')

function loadGoogleScript() {
  if (window.google?.accounts) return Promise.resolve()
  return new Promise((resolve, reject) => {
    const script = document.createElement('script')
    script.src = SCRIPT_URL
    script.onload = resolve
    script.onerror = reject
    document.head.append(script)
  })
}

async function onGoogleLogin({ credential }) {
  error.value = ''
  try {
    const result = await login(credential)
    saveProfile(credential)
    saveTokens(result)
    // 처음 가입한 회원은 건강 상태부터 고르게 함 (주의 안내에 필요함)
    router.push(result.isNewMember ? '/mypage?health=1' : route.query.redirect ?? '/analysis')
  } catch (e) {
    error.value = e.message
  }
}

onMounted(async () => {
  if (!clientId) {
    error.value = '.env 파일에 VITE_GOOGLE_CLIENT_ID를 넣어 주세요.'
    return
  }
  try {
    await loadGoogleScript()
  } catch {
    error.value = '구글 로그인을 불러오지 못했어요. 새로고침해 주세요.'
    return
  }
  if (!box.value) return // 불러오는 사이에 다른 화면으로 넘어감
  window.google.accounts.id.initialize({ client_id: clientId, callback: onGoogleLogin })
  window.google.accounts.id.renderButton(box.value, { theme: 'filled_black', size: 'large', shape: 'pill', text: 'continue_with', width: 280, locale: 'ko' })
})
</script>

<template>
  <div>
    <div ref="box" class="google"></div>
    <p v-if="error" role="alert">{{ error }}</p>
  </div>
</template>

<style scoped>
.google { min-height: 44px; }
p { margin-top: 8px; color: #b91c1c; font-size: 14px; }
</style>
