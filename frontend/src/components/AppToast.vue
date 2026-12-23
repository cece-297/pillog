<script setup>
import { nextTick, ref, watch } from 'vue'
import { toast } from '../stores/toast'

const el = ref(null)

// 팝업(dialog)은 항상 맨 위에 그려져서 z-index로는 못 넘음. popover를 새로 열면 팝업보다 위에 뜸
watch(toast, async (message) => {
  el.value.hidePopover()
  if (!message) return
  await nextTick()
  el.value.showPopover()
})
</script>

<template>
  <div ref="el" popover="manual" role="status">{{ toast }}</div>
</template>

<style scoped>
div {
  inset: auto auto 40px 50%; margin: 0; padding: 14px 22px; transform: translateX(-50%);
  max-width: calc(100vw - 32px); border: 0; border-radius: 14px;
  background: var(--text); color: #fff; font-size: 15px; font-weight: 500;
  box-shadow: 0 10px 30px rgba(16, 24, 40, 0.25);
}
</style>
