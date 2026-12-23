<!-- 제품 사진. DB에 사진이 없으면 약통 그림을 대신 보여줌 -->
<script setup>
defineProps({
  src: { type: String, default: null },
  size: { type: Number, default: 88 },
})
</script>

<template>
  <span class="image" :style="{ width: `${size}px`, height: `${size}px`, borderRadius: `${Math.max(14, size / 9)}px` }">
    <img v-if="src" :src="src" alt="">
    <svg v-else :height="size * 0.55" viewBox="0 0 40 48" aria-hidden="true">
      <rect x="10" y="2" width="20" height="9" rx="3" fill="#10B981" />
      <rect x="5" y="10" width="30" height="36" rx="8" fill="#FFFFFF" stroke="#A7F3D0" stroke-width="2" />
      <rect x="11" y="22" width="18" height="3" rx="1.5" fill="#10B981" />
      <rect x="11" y="29" width="12" height="3" rx="1.5" fill="#A7F3D0" />
    </svg>
  </span>
</template>

<style scoped>
.image { display: flex; flex: none; align-items: center; justify-content: center; overflow: hidden; background: var(--gray-bg); }
img { width: 100%; height: 100%; object-fit: cover; }
</style>
