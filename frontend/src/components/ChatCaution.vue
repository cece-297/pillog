<!-- 상담 답변 안에 들어가는 주의 상자. type은 CautionBox와 같음 -->
<script setup>
defineProps({
  type: { type: Number, required: true },
  name: { type: String, required: true },
  content: { type: String, required: true },
})
</script>

<template>
  <div role="note" :class="`type-${type}`">
    <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
      <template v-if="type === 1"><circle cx="12" cy="12" r="9" /><path d="M12 8v5M12 16.5v.01" /></template>
      <template v-else><path d="M12 3 2 20h20z" /><path d="M12 10v4M12 17.5v.01" /></template>
    </svg>
    <p><b>{{ name }}</b> · {{ content }}</p>
  </div>
</template>

<style scoped>
div { display: flex; gap: 10px; padding: 14px 16px; border-radius: 14px; font-size: 14px; line-height: 1.6; }
svg { flex: none; margin-top: 1px; }
.type-1 { background: #fef2f2; color: #7f1d1d; stroke: #b91c1c; }
.type-2 { background: #fff4e5; color: #7c2d12; stroke: #b45309; }
.type-3 { background: #eff6ff; color: #1e3a8a; stroke: #1d4ed8; }
</style>
