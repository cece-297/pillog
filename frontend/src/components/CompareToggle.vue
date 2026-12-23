<script setup>
import { computed } from 'vue'
import { isCompared, toggleCompare } from '../stores/compare'

const props = defineProps({ card: { type: Object, required: true } })
const on = computed(() => isCompared(props.card.productId))
</script>

<template>
  <!-- 담기 전후 아이콘 크기가 같아서 버튼 너비가 안 바뀜 -->
  <button type="button" :class="{ on }" :aria-pressed="on" :aria-label="on ? '비교에서 빼기' : '비교 담기'" @click="toggleCompare(card)">
    <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="3" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path :d="on ? 'M5 12.5l4.5 4.5L19 7.5' : 'M12 5v14M5 12h14'" /></svg>비교
  </button>
</template>

<style scoped>
button {
  display: inline-flex; flex: none; align-items: center; justify-content: center; gap: 4px;
  height: 32px; padding: 0 10px; border: 1px solid var(--line); border-radius: 999px;
  background: #fff; color: var(--text-2); font-size: 13px; font-weight: 700; white-space: nowrap;
}
.on { border-color: var(--green-500); background: var(--green-50); color: var(--green-700); }
</style>
