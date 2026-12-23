<script setup>
import { computed, ref } from 'vue'
import { isWished, toggleWish } from '../stores/wish'

// labeled: 하트 옆에 "찜" 글자까지 보여줌 (상세 팝업용)
const props = defineProps({ card: { type: Object, required: true }, labeled: Boolean })
const on = computed(() => isWished(props.card.productId))
const busy = ref(false)

async function toggle() {
  busy.value = true
  await toggleWish(props.card.productId)
  busy.value = false
}
</script>

<template>
  <button type="button" :class="{ on, labeled }" :aria-pressed="on" :aria-label="`${card.productName} 찜`" :disabled="busy" @click="toggle">
    <svg :width="labeled ? 18 : 20" :height="labeled ? 18 : 20" viewBox="0 0 24 24" :fill="on ? 'currentColor' : 'none'" stroke="currentColor" stroke-width="2.2" stroke-linejoin="round" aria-hidden="true"><path d="M12 20s-7-4.4-7-10a4 4 0 0 1 7-2.6A4 4 0 0 1 19 10c0 5.6-7 10-7 10z" /></svg><template v-if="labeled">찜</template>
  </button>
</template>

<style scoped>
button {
  display: flex; flex: none; align-items: center; justify-content: center; gap: 6px;
  width: 44px; height: 44px; border-radius: 12px; color: var(--text-3);
}
.labeled { width: 88px; border: 1px solid var(--line); background: #fff; font-size: 15px; font-weight: 700; }
.on { background: #fef2f2; color: #dc2626; }
.labeled.on { border-color: #fecaca; }
</style>
