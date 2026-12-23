<!-- 리뷰 작성/수정 창. review가 있으면 수정 -->
<script setup>
import { computed, reactive } from 'vue'

const props = defineProps({ review: { type: Object, default: null }, saving: Boolean })
const emit = defineEmits(['save', 'cancel'])

const MIN = 10
const MAX = 1000

const form = reactive({ rating: props.review?.rating ?? 0, content: props.review?.content ?? '' })
const canSave = computed(() => form.rating > 0 && form.content.trim().length >= MIN && !props.saving)
</script>

<template>
  <form @submit.prevent="emit('save', { ...form })">
    <div role="radiogroup" aria-label="별점" class="stars">
      <button v-for="star in 5" :key="star" type="button" role="radio" :aria-checked="form.rating === star" :aria-label="`${star}점`" :class="{ on: star <= form.rating }" @click="form.rating = star">★</button>
    </div>
    <textarea v-model="form.content" rows="4" :maxlength="MAX" aria-label="리뷰 내용" :placeholder="`${MIN}자 이상 적어 주세요.`"></textarea>
    <div class="form-bottom">
      <span>{{ form.content.length }} / {{ MAX }}</span>
      <button type="button" class="btn btn-outline" @click="emit('cancel')">취소</button>
      <button type="submit" class="btn btn-primary" :disabled="!canSave">{{ review ? '수정' : '등록' }}</button>
    </div>
  </form>
</template>

<style scoped>
form { display: flex; flex-direction: column; gap: 10px; padding: 18px; border: 1px solid var(--line); border-radius: 14px; }
.stars button { padding: 0 3px; color: #d1d6db; font-size: 30px; line-height: 1; }
.stars .on { color: #fbbf24; }
textarea { width: 100%; padding: 12px 14px; border: 1px solid var(--line); border-radius: 12px; font-size: 14px; line-height: 1.6; resize: vertical; }
.form-bottom { display: flex; align-items: center; gap: 8px; }
.form-bottom span { margin-right: auto; color: var(--text-5); font-size: 13px; }
</style>
