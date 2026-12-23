<script setup>
import { computed, reactive, ref, watch } from 'vue'
import { deleteReview, getReviews, getReviewStatistic, postReview, updateReview } from '../api/reviews'
import { auth } from '../stores/auth'
import { showToast } from '../stores/toast'
import { REVIEW_SORTS } from '../constants'

const props = defineProps({ productId: { type: Number, required: true } })
const emit = defineEmits(['changed'])

const MIN = 10
const MAX = 1000

const reviews = ref(null)
const statistic = ref(null)
const sort = ref(REVIEW_SORTS[0].value)
const error = ref('')

// form.reviewId가 null이면 새 리뷰, 있으면 수정
const form = reactive({ open: false, reviewId: null, rating: 0, content: '' })
const saving = ref(false)
const deletingId = ref(null) // 삭제할지 다시 묻고 있는 리뷰
const canSave = computed(() => form.rating > 0 && form.content.trim().length >= MIN && !saving.value)

// 리뷰 응답에 회원 id가 없어서 닉네임으로 내 리뷰를 구분함.
// 닉네임이 같은 다른 사람 리뷰에도 버튼은 보이지만, 백엔드가 회원 id로 한 번 더 막아줌
const isMine = (review) => auth.memberId !== null && review.nickname === auth.nickname
const hasMine = computed(() => reviews.value?.some(isMine))

async function loadReviews() {
  try {
    reviews.value = await getReviews(props.productId, sort.value)
  } catch (e) {
    error.value = e.message
  }
}

async function loadStatistic() {
  try {
    statistic.value = await getReviewStatistic(props.productId)
  } catch (e) {
    error.value = e.message
  }
}

loadStatistic()
watch(sort, loadReviews, { immediate: true })

const percent = (count) => (statistic.value.reviewCnt ? Math.round((count / statistic.value.reviewCnt) * 100) : 0)

function openForm(review) {
  Object.assign(form, { open: true, reviewId: review?.reviewId ?? null, rating: review?.rating ?? 0, content: review?.content ?? '' })
}

function reloadAll() {
  loadReviews()
  loadStatistic()
  emit('changed')
}

async function save() {
  saving.value = true
  const body = { rating: form.rating, content: form.content }
  try {
    if (form.reviewId === null) await postReview(props.productId, body)
    else await updateReview(props.productId, form.reviewId, body)
    showToast(form.reviewId === null ? '리뷰를 등록했어요.' : '리뷰를 수정했어요.')
    form.open = false
    reloadAll()
  } catch (e) {
    showToast(e.message)
  } finally {
    saving.value = false
  }
}

async function remove(reviewId) {
  try {
    await deleteReview(props.productId, reviewId)
    showToast('리뷰를 삭제했어요.')
    form.open = false
    reloadAll()
  } catch (e) {
    showToast(e.message)
  } finally {
    deletingId.value = null
  }
}
</script>

<template>
  <p v-if="error" class="notice">{{ error }}</p>
  <p v-else-if="!reviews || !statistic" class="notice">불러오는 중이에요…</p>
  <div v-else>
    <div class="statistic">
      <div class="average">
        <strong>{{ statistic.avg.toFixed(1) }}</strong>
        <span class="review-stars" aria-hidden="true">{{ '★'.repeat(Math.round(statistic.avg)) }}<i>{{ '★'.repeat(5 - Math.round(statistic.avg)) }}</i></span>
        <span>리뷰 {{ statistic.reviewCnt }}개</span>
      </div>
      <ul>
        <li v-for="star in [5, 4, 3, 2, 1]" :key="star">
          <span>{{ star }}점</span>
          <span class="bar"><i :style="{ width: `${percent(statistic[`cnt${star}`])}%` }"></i></span>
          <span class="percent">{{ percent(statistic[`cnt${star}`]) }}%</span>
        </li>
      </ul>
    </div>

    <p v-if="auth.memberId === null" class="guide">로그인하면 리뷰를 쓸 수 있어요.</p>
    <button v-else-if="!form.open && !hasMine" type="button" class="btn btn-soft write" @click="openForm()">
      <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M4 20h4L19 9l-4-4L4 16z" /><path d="m13 7 4 4" /></svg>리뷰 쓰기
    </button>

    <form v-if="form.open" @submit.prevent="save">
      <div role="radiogroup" aria-label="별점" class="stars">
        <button v-for="star in 5" :key="star" type="button" role="radio" :aria-checked="form.rating === star" :aria-label="`${star}점`" :class="{ on: star <= form.rating }" @click="form.rating = star">★</button>
      </div>
      <textarea v-model="form.content" rows="4" :maxlength="MAX" aria-label="리뷰 내용" :placeholder="`${MIN}자 이상 적어 주세요.`"></textarea>
      <div class="form-bottom">
        <span>{{ form.content.length }} / {{ MAX }}</span>
        <button type="button" class="btn btn-outline" @click="form.open = false">취소</button>
        <button type="submit" class="btn btn-primary" :disabled="!canSave">{{ form.reviewId === null ? '등록' : '수정' }}</button>
      </div>
    </form>

    <div class="list-head">
      <strong>전체 리뷰</strong>
      <div>
        <button v-for="option in REVIEW_SORTS" :key="option.value" type="button" :aria-pressed="sort === option.value" @click="sort = option.value">{{ option.label }}</button>
      </div>
    </div>
    <p v-if="!reviews.length" class="notice">아직 리뷰가 없어요.</p>
    <ul>
      <li v-for="review in reviews" :key="review.reviewId" class="review">
        <div class="review-head">
          <strong>{{ review.nickname }}</strong>
          <span class="review-stars" :aria-label="`${review.rating}점`">{{ '★'.repeat(review.rating) }}<i>{{ '★'.repeat(5 - review.rating) }}</i></span>
          <time>{{ review.regDate }}</time>
        </div>
        <p>{{ review.content }}</p>
        <div v-if="isMine(review)" class="mine">
          <template v-if="deletingId === review.reviewId">
            삭제할까요?
            <button type="button" class="danger" @click="remove(review.reviewId)">삭제</button>
            <button type="button" @click="deletingId = null">취소</button>
          </template>
          <template v-else>
            <button type="button" @click="openForm(review)">수정</button>
            <button type="button" @click="deletingId = review.reviewId">삭제</button>
          </template>
        </div>
      </li>
    </ul>
  </div>
</template>

<style scoped>
.statistic { display: flex; flex-wrap: wrap; align-items: center; gap: 16px 32px; padding: 24px 0; }
.average { display: flex; flex: 0 0 140px; flex-direction: column; align-items: center; gap: 8px; color: var(--text-5); font-size: 13px; }
.average .review-stars { font-size: 16px; }
.average strong { color: var(--text); font-size: 44px; font-weight: 800; line-height: 1; }
.statistic ul { display: flex; flex: 1 1 240px; flex-direction: column; gap: 6px; }
.statistic li { display: flex; align-items: center; gap: 10px; color: var(--text-3); font-size: 13px; }
.bar { flex: 1; height: 8px; overflow: hidden; border-radius: 999px; background: var(--gray-bg); }
.bar i { display: block; height: 100%; border-radius: 999px; background: var(--green-500); }
.percent { width: 36px; text-align: right; }

.guide { padding: 14px; border-radius: 12px; background: var(--gray-bg); color: var(--text-3); font-size: 14px; text-align: center; }
.write { width: 100%; background: #fff; }
form { display: flex; flex-direction: column; gap: 10px; padding: 18px; border: 1px solid var(--line); border-radius: 14px; }
.stars button { padding: 0 3px; color: #d1d6db; font-size: 30px; line-height: 1; }
.stars .on { color: #fbbf24; }
textarea { width: 100%; padding: 12px 14px; border: 1px solid var(--line); border-radius: 12px; font-size: 14px; line-height: 1.6; resize: vertical; }
.form-bottom { display: flex; align-items: center; gap: 8px; }
.form-bottom span { margin-right: auto; color: var(--text-5); font-size: 13px; }

.list-head { display: flex; flex-wrap: wrap; justify-content: space-between; gap: 8px; padding: 20px 0 12px; font-size: 14px; }
.list-head button { padding: 4px 6px; color: var(--text-4); font-size: 13px; }
.list-head button[aria-pressed='true'] { color: var(--text); font-weight: 700; }
.review { padding: 18px 0; border-top: 1px solid var(--line-light); font-size: 14px; }
.review-head { display: flex; align-items: center; gap: 8px; }
.review-stars { color: #fbbf24; font-size: 13px; letter-spacing: 1px; }
.review-stars i { color: #e5e8eb; font-style: normal; }
time { margin-left: auto; color: var(--text-5); font-size: 12px; }
.review p { margin-top: 10px; color: var(--text-2); line-height: 1.7; white-space: pre-line; overflow-wrap: anywhere; }
.mine { display: flex; align-items: center; gap: 6px; margin-top: 10px; color: var(--text-3); font-size: 13px; }
.mine button { height: 30px; padding: 0 10px; border: 1px solid var(--line); border-radius: 8px; }
.mine .danger { border-color: #fecaca; background: #fef2f2; color: #b91c1c; }
</style>
