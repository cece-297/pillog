<script setup>
import { ref } from 'vue'
import { searchProducts } from '../api/products'
import { deleteReview, getMyReviews, updateReview } from '../api/reviews'
import { showToast } from '../stores/toast'
import BaseModal from './BaseModal.vue'
import ProductDetailModal from './ProductDetailModal.vue'
import ProductImage from './ProductImage.vue'
import ReviewForm from './ReviewForm.vue'

const emit = defineEmits(['close'])

const reviews = ref(null)
const error = ref('')
const editingId = ref(null) // 수정 창을 연 리뷰
const deletingId = ref(null) // 삭제할지 다시 묻고 있는 리뷰
const busy = ref(false)
const selected = ref(null) // 상세 팝업을 연 카드

async function load() {
  try {
    reviews.value = await getMyReviews()
  } catch (e) {
    error.value = e.message
  }
}
load()

async function change(apiCall, message) {
  busy.value = true
  try {
    await apiCall()
    showToast(message)
    editingId.value = null
    deletingId.value = null
    await load()
  } catch (e) {
    showToast(e.message)
  } finally {
    busy.value = false
  }
}

const save = (review, body) => change(() => updateReview(review.productId, review.reviewId, body), '리뷰를 수정했어요.')
const remove = (review) => change(() => deleteReview(review.productId, review.reviewId), '리뷰를 삭제했어요.')

function edit(review) {
  deletingId.value = null
  editingId.value = review.reviewId
}

// 상세 팝업에는 기능성 태그까지 있는 ProductCard가 필요해서 제품명으로 검색해 찾음
async function openDetail(review) {
  try {
    const cards = await searchProducts({ keyword: review.productName })
    const card = cards.find((item) => item.productId === review.productId)
    if (card) selected.value = card
    else showToast('제품 정보를 찾지 못했어요.')
  } catch (e) {
    showToast(e.message)
  }
}
</script>

<template>
  <BaseModal label="작성한 리뷰" :width="720" @close="emit('close')">
    <h2>작성한 리뷰 <span v-if="reviews">{{ reviews.length }}</span></h2>
    <div class="scroll">
      <p v-if="error" class="notice">{{ error }}</p>
      <p v-else-if="!reviews" class="notice">불러오는 중이에요…</p>
      <p v-else-if="!reviews.length" class="notice">아직 작성한 리뷰가 없어요.</p>
      <ul v-else>
        <li v-for="review in reviews" :key="review.reviewId">
          <button type="button" :aria-label="`${review.productName} 상세 보기`" @click="openDetail(review)"><ProductImage :src="review.image" :size="64" /></button>
          <div class="info">
            <p class="brand">{{ review.brandName }}</p>
            <h3><button type="button" @click="openDetail(review)">{{ review.productName }}</button></h3>
            <ReviewForm v-if="editingId === review.reviewId" :review="review" :saving="busy" class="form" @save="save(review, $event)" @cancel="editingId = null" />
            <template v-else>
              <div class="meta">
                <span class="stars" role="img" :aria-label="`${review.rating}점`">{{ '★'.repeat(review.rating) }}<i>{{ '★'.repeat(5 - review.rating) }}</i></span>
                <time>{{ review.regDate }}</time>
              </div>
              <p v-if="review.content" class="content">{{ review.content }}</p>
              <div class="mine">
                <template v-if="deletingId === review.reviewId">
                  삭제할까요?
                  <button type="button" class="danger" :disabled="busy" @click="remove(review)">삭제</button>
                  <button type="button" @click="deletingId = null">취소</button>
                </template>
                <template v-else>
                  <button type="button" @click="edit(review)">수정</button>
                  <button type="button" @click="deletingId = review.reviewId">삭제</button>
                </template>
              </div>
            </template>
          </div>
        </li>
      </ul>
    </div>
  </BaseModal>

  <ProductDetailModal v-if="selected" :card="selected" @close="selected = null" @review-changed="load" />
</template>

<style scoped>
h2 { padding: 26px 32px 18px; border-bottom: 1px solid #eef0f3; font-size: 22px; font-weight: 800; }
h2 span { color: var(--green-700); }
.scroll { flex: 1; min-height: 0; overflow-y: auto; padding: 20px 32px 28px; }
ul { display: flex; flex-direction: column; gap: 14px; }
li { display: flex; align-items: flex-start; gap: 18px; padding: 18px; border-radius: 20px; box-shadow: var(--shadow), inset 0 0 0 1px var(--line-light); }
.info { flex: 1; min-width: 0; }
.brand { color: var(--text-4); font-size: 13px; }
h3 { margin-top: 2px; font-size: 17px; font-weight: 800; line-height: 1.4; word-break: keep-all; overflow-wrap: anywhere; }
h3 button { font-weight: inherit; text-align: left; }
.form { margin-top: 10px; }
.meta { display: flex; align-items: center; gap: 10px; margin-top: 6px; }
.stars { color: #fbbf24; font-size: 14px; letter-spacing: 1px; }
.stars i { color: #e5e8eb; font-style: normal; }
time { color: var(--text-5); font-size: 13px; }
.content { margin-top: 10px; color: var(--text-2); font-size: 14px; line-height: 1.7; white-space: pre-line; overflow-wrap: anywhere; }
.mine { display: flex; align-items: center; gap: 6px; margin-top: 12px; color: var(--text-3); font-size: 13px; }
.mine button { height: 30px; padding: 0 10px; border: 1px solid var(--line); border-radius: 8px; }
.mine .danger { border-color: #fecaca; background: #fef2f2; color: #b91c1c; }

@media (max-width: 720px) {
  h2 { padding-inline: 20px; }
  .scroll { padding: 16px 16px 20px; }
  li { gap: 12px; padding: 14px; }
  .form { padding: 0; border: 0; border-radius: 0; }
}
</style>
