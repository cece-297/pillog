<script setup>
import { computed, ref, watch } from 'vue'
import { getReviews, getReviewStatistic, postReview } from '../api/reviews'
import { auth } from '../stores/auth'
import { showToast } from '../stores/toast'
import { REVIEW_SORTS } from '../constants'
import ReviewForm from './ReviewForm.vue'

const props = defineProps({ productId: { type: Number, required: true } })
const emit = defineEmits(['changed'])

const reviews = ref(null)
const statistic = ref(null)
const sort = ref(REVIEW_SORTS[0].value)
const error = ref('')

const formOpen = ref(false)
const saving = ref(false)

// 이미 쓴 제품이면 쓰기 버튼을 숨김. 수정과 삭제는 마이페이지의 내 리뷰 목록에서 함
const isMine = (review) => auth.memberId !== null && review.memberId === auth.memberId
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

function reloadAll() {
  loadReviews()
  loadStatistic()
  emit('changed')
}

async function save(body) {
  saving.value = true
  try {
    await postReview(props.productId, body)
    showToast('리뷰를 등록했어요.')
    formOpen.value = false
    reloadAll()
  } catch (e) {
    showToast(e.message)
  } finally {
    saving.value = false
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
    <button v-else-if="!formOpen && !hasMine" type="button" class="btn btn-soft write" @click="formOpen = true">
      <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M4 20h4L19 9l-4-4L4 16z" /><path d="m13 7 4 4" /></svg>리뷰 쓰기
    </button>

    <ReviewForm v-if="formOpen" :saving="saving" @save="save" @cancel="formOpen = false" />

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

.list-head { display: flex; flex-wrap: wrap; justify-content: space-between; gap: 8px; padding: 20px 0 12px; font-size: 14px; }
.list-head button { padding: 4px 6px; color: var(--text-4); font-size: 13px; }
.list-head button[aria-pressed='true'] { color: var(--text); font-weight: 700; }
.review { padding: 18px 0; border-top: 1px solid var(--line-light); font-size: 14px; }
.review-head { display: flex; align-items: center; gap: 8px; }
.review-stars { color: #fbbf24; font-size: 13px; letter-spacing: 1px; }
.review-stars i { color: #e5e8eb; font-style: normal; }
time { margin-left: auto; color: var(--text-5); font-size: 12px; }
.review p { margin-top: 10px; color: var(--text-2); line-height: 1.7; white-space: pre-line; overflow-wrap: anywhere; }
</style>
