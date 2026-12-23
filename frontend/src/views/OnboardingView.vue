<script setup>
import AppLogo from '../components/AppLogo.vue'
import GoogleLoginButton from '../components/GoogleLoginButton.vue'
import OnboardingIllust from '../components/OnboardingIllust.vue'

const points = ['NIH ODS, 식약처 검증 자료 기반', '사용자 맞춤형 위험성분 경고', '복용 현황 분석 · 개인화 리포트']
</script>

<template>
  <div class="onboarding">
    <header><AppLogo /></header>
    <main>
      <section class="intro">
        <h1>먹고 있는 영양제,<br><span>제대로 확인해 봤나요?</span></h1>
        <p>
          수많은 영양제 중 당신에게 꼭 맞는 단 하나를 찾아드려요.<br>
          필로그는 정확한 의학 정보에 기반하여<br>
          당신을 위한 맞춤형 영양 솔루션을 제공합니다.
        </p>
        <div class="actions">
          <GoogleLoginButton />
          <RouterLink to="/explore" class="browse">로그인 없이 둘러보기</RouterLink>
        </div>
        <ul>
          <li v-for="point in points" :key="point">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#059669" stroke-width="2.4" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M20 6 9 17l-5-5" /></svg>
            {{ point }}
          </li>
        </ul>
      </section>
      <section class="illust"><OnboardingIllust /></section>
    </main>
  </div>
</template>

<style scoped>
.onboarding { display: flex; flex-direction: column; min-height: 100vh; }
header, main { width: 100%; max-width: 1200px; margin: 0 auto; padding: 20px 64px; }
main { display: flex; flex: 1; flex-wrap: wrap; align-items: center; gap: 48px; padding-bottom: 64px; }
.intro { display: flex; flex: 1 1 420px; flex-direction: column; gap: 24px; }
.illust { display: flex; flex: 1 1 420px; justify-content: center; }
h1 { font-size: 52px; font-weight: 800; line-height: 1.25; letter-spacing: -1.5px; word-break: keep-all; }
h1 span { color: var(--green-600); }
.intro p { color: var(--text-3); font-size: 18px; line-height: 1.7; }
.actions { display: flex; flex-wrap: wrap; align-items: flex-start; gap: 12px 20px; margin-top: 8px; }
.browse { display: flex; align-items: center; height: 44px; padding: 0 20px; border-radius: 999px; background: var(--gray-bg); font-weight: 700; }
ul { display: flex; flex-wrap: wrap; gap: 12px 28px; margin-top: 8px; }
li { display: flex; align-items: center; gap: 8px; color: var(--text-3); font-size: 15px; }

@media (max-width: 720px) {
  header, main { padding-inline: 20px; }
  .intro, .illust { flex-basis: 100%; }
  h1 { font-size: 34px; }
  .intro p { font-size: 16px; }
  .intro p br { display: none; }
}
</style>
