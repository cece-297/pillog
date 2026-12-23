<script setup>
import AppLogo from './AppLogo.vue'
</script>

<template>
  <footer>
    <div class="inner">
      <AppLogo :height="24" />
      <p class="source">
        필로그의 기능성 분류는 식약처 「건강기능식품 공전」의 고시형 기능성 원료 기준을 따릅니다.<br>
        영양제 정보와 AI 상담 답변은 「NIH ODS 성분별 Fact Sheet」와 식약처 공시자료를 바탕으로 한 참고용 정보이며,<br>
        의사·약사의 진단이나 처방을 대신하지 않습니다.
      </p>
      <p class="copy">© 2026 pillog. All rights reserved.</p>
    </div>
  </footer>
</template>

<style scoped>
footer { border-top: 1px solid #dde1e6; background: #e9ecef; color: var(--text-3); font-size: 13px; }
.inner {
  display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 16px;
  max-width: 1072px; margin: 0 auto; padding: 32px 64px 36px;
}
.source { flex: 1 1 420px; max-width: 720px; line-height: 1.7; text-align: right; }
.copy { width: 100%; }

@media (max-width: 720px) {
  .inner { padding: 28px 20px; }
  .source { text-align: left; }
  .source br { display: none; }
}
</style>
