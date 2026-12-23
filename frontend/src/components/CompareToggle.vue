<script setup>
import { computed } from 'vue'
import { isCompared, toggleCompare } from '../stores/compare'

const props = defineProps({ card: { type: Object, required: true } })
const on = computed(() => isCompared(props.card.productId))
</script>

<template>
  <button type="button" :class="{ on }" :aria-pressed="on" @click="toggleCompare(card)">
    {{ on ? '✓ 비교 담김' : '+ 비교 담기' }}
  </button>
</template>

<style scoped>
button {
  height: 36px; padding: 0 12px; border: 1px solid var(--line); border-radius: 999px;
  background: #fff; color: var(--text-2); font-size: 13px; font-weight: 700; white-space: nowrap;
}
.on { border-color: var(--green-500); background: var(--green-50); color: var(--green-700); }
</style>
