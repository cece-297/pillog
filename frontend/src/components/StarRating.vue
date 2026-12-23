<script setup>
defineProps({
  rating: { type: Number, required: true },
  reviewCnt: { type: Number, required: true },
})
</script>

<template>
  <span class="rating">
    <svg width="16" height="16" viewBox="0 0 24 24" fill="#F59E0B" aria-hidden="true"><path d="m12 3 2.7 5.6 6.1.8-4.5 4.2 1.1 6-5.4-2.9-5.4 2.9 1.1-6L3.2 9.4l6.1-.8z" /></svg>
    <span class="sr-only">별점</span>{{ rating.toFixed(1) }}
    <span class="count">({{ reviewCnt.toLocaleString() }})</span>
  </span>
</template>

<style scoped>
.rating { display: inline-flex; align-items: center; gap: 4px; font-size: 14px; font-weight: 700; }
.count { color: var(--text-4); font-weight: 400; }
</style>
