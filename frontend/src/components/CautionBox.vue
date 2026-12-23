<!-- 주의 이름과 설명을 보여주는 상자. type 1: 건강상태(빨강), 2: 병용(주황), 3: 중복(파랑) -->
<script setup>
defineProps({
  type: { type: Number, required: true },
  name: { type: String, required: true },
  content: { type: String, required: true },
})
</script>

<template>
  <div role="note" class="caution" :class="`type-${type}`">
    <strong>
      <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" stroke-linecap="round" aria-hidden="true"><circle cx="12" cy="12" r="9.5" /><path d="M12 7.5V13M12 16.6v.1" /></svg>
      {{ name }}
    </strong>
    <p>{{ content }}</p>
  </div>
</template>

<style scoped>
.caution { display: flex; flex-wrap: wrap; gap: 4px 16px; padding: 12px 16px; border: 1px solid; border-radius: 12px; }
strong { display: flex; flex: 0 0 168px; gap: 6px; font-size: 14px; line-height: 1.5; }
svg { flex: none; margin-top: 3px; }
p { flex: 1 1 240px; font-size: 13px; line-height: 1.6; word-break: keep-all; }
.type-1 { border-color: #fee2e2; background: #fef2f2; color: #7f1d1d; }
.type-1 strong { color: #b91c1c; }
.type-2 { border-color: #ffedd5; background: #fff7ed; color: #7c2d12; }
.type-2 strong { color: #b45309; }
.type-3 { border-color: #dbeafe; background: #eff6ff; color: #1e3a8a; }
.type-3 strong { color: #1d4ed8; }
</style>
