<script setup>
import { auth } from '../stores/auth'

defineProps({ size: { type: Number, required: true } })
</script>

<template>
  <span class="avatar" :style="{ width: `${size}px`, height: `${size}px`, fontSize: `${size * 0.4}px` }">
    <img v-if="auth.picture" :src="auth.picture" alt="" referrerpolicy="no-referrer">
    <template v-else>{{ auth.nickname.charAt(0) }}</template>
  </span>
</template>

<style scoped>
.avatar {
  display: flex; flex: none; align-items: center; justify-content: center; overflow: hidden;
  border-radius: 50%; background: var(--green-100); color: var(--green-700); font-weight: 800;
}
img { width: 100%; height: 100%; object-fit: cover; }
</style>
