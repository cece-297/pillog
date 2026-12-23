<script setup>
import { ref } from 'vue'
import { useRoute } from 'vue-router'
import { compare } from '../stores/compare'
import CompareModal from './CompareModal.vue'

const route = useRoute()
const open = ref(false)
</script>

<template>
  <!-- 탐색 화면에는 항상, 상담 화면에는 담은 제품이 있을 때만 보임. 다른 화면에는 안 보임 -->
  <button v-if="route.path === '/explore' || (route.path === '/consult' && compare.items.length)" type="button" class="fab" :class="{ 'above-input': route.path === '/consult' }" @click="open = true">
    <span class="circle">
      <svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="#fff" stroke-width="2.2" stroke-linecap="round" aria-hidden="true"><path d="M8 6h12M8 12h12M8 18h12M4 6h.01M4 12h.01M4 18h.01" /></svg>
      <span class="count">{{ compare.items.length }}</span>
    </span>
    <span class="label">비교하기</span>
  </button>
  <CompareModal v-if="open" @close="open = false" />
</template>

<style scoped>
.fab { position: fixed; right: 40px; bottom: 40px; z-index: 10; display: flex; flex-direction: column; align-items: center; gap: 6px; }
.circle {
  position: relative; display: flex; align-items: center; justify-content: center;
  width: 64px; height: 64px; border-radius: 50%; background: var(--text); box-shadow: 0 8px 24px rgba(16, 24, 40, 0.25);
}
.count {
  position: absolute; top: -4px; right: -4px; display: flex; align-items: center; justify-content: center;
  min-width: 24px; height: 24px; border: 2px solid #fff; border-radius: 999px;
  background: var(--green-600); color: #fff; font-size: 13px; font-weight: 800;
}
.label { padding: 4px 10px; border-radius: 999px; background: #fff; font-size: 14px; font-weight: 800; }

@media (max-width: 1240px) {
  .fab { right: 16px; bottom: 16px; }
  .circle { width: 52px; height: 52px; }
  .label { display: none; }
}

/* 상담 화면에서는 메시지 입력칸과 보내기 버튼을 가리지 않게 올림 */
.above-input { bottom: 148px; }
</style>
