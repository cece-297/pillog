<script setup>
import { computed, reactive } from 'vue'
import { getProduct } from '../api/products'
import { compare, removeCompare } from '../stores/compare'
import { dailyCost, priceText, won } from '../format'
import { nutrientColor } from '../nutrientColors'
import BaseModal from './BaseModal.vue'
import CautionBadge from './CautionBadge.vue'
import ProductImage from './ProductImage.vue'
import StarRating from './StarRating.vue'

const emit = defineEmits(['close'])

// 카드에는 제형, 1회 섭취량, n일분이 없어서 상세를 따로 불러옴. { productId: Product }
const details = reactive({})
const errors = reactive({})

for (const { productId } of compare.items) {
  getProduct(productId)
    .then((product) => { details[productId] = product })
    .catch((e) => { errors[productId] = e.message })
}

const products = computed(() => compare.items.map((card) => ({ card, detail: details[card.productId], error: errors[card.productId] })))
const columns = computed(() => ({
  gridTemplateColumns: `112px repeat(${compare.items.length}, minmax(0, 1fr))`,
  minWidth: `${112 + compare.items.length * 170}px`, // 좁은 화면에서는 가로로 스크롤
}))

const monthlyCost = (detail) => (detail.price === null ? null : dailyCost(detail) * 30)

// values 중 value가 최솟값이면 'min', 최댓값이면 'max'
function rank(value, values) {
  const min = Math.min(...values)
  const max = Math.max(...values)
  if (min === max) return ''
  return { [min]: 'min', [max]: 'max' }[value] ?? ''
}

// 30일 비용이 가장 싼 제품은 파랑, 가장 비싼 제품은 빨강
function costClass(detail) {
  const costs = products.value.map((p) => p.detail && monthlyCost(p.detail)).filter((cost) => cost != null)
  return { min: 'best', max: 'worst' }[rank(monthlyCost(detail), costs)]
}

// 별점이 가장 높은 제품은 파랑, 가장 낮은 제품은 빨강. 리뷰가 없는 제품은 빼고 비교
const latest = ({ card, detail }) => detail ?? card
function ratingClass(product) {
  const ratings = products.value.map(latest).filter((p) => p.reviewCnt > 0).map((p) => p.rating)
  return latest(product).reviewCnt > 0 ? { max: 'best', min: 'worst' }[rank(latest(product).rating, ratings)] : ''
}
</script>

<template>
  <BaseModal label="비교하기" :width="1040" @close="emit('close')">
    <h2>비교하기 <span>{{ compare.items.length }}</span></h2>
    <p v-if="!compare.items.length" class="notice">비교할 제품을 담아 주세요.</p>
    <div v-else class="scroll">
      <div class="row head" :style="columns">
        <div></div>
        <div v-for="{ card } in products" :key="card.productId" class="product">
          <button type="button" class="remove" :aria-label="`${card.productName} 비교에서 빼기`" @click="removeCompare(card.productId)">×</button>
          <ProductImage :src="card.image" />
          <p class="brand">{{ card.brandName }}</p>
          <p class="name">{{ card.productName }}</p>
          <CautionBadge v-if="card.cautions" :cautions="card.cautions" />
        </div>
      </div>
      <div class="row" :style="columns">
        <div class="title">리뷰</div>
        <div v-for="product in products" :key="product.card.productId">
          <StarRating :rating="latest(product).rating" :review-cnt="latest(product).reviewCnt" :class="ratingClass(product)" />
        </div>
      </div>
      <div class="row" :style="columns">
        <div class="title">기능성</div>
        <div v-for="{ card } in products" :key="card.productId" class="tags">
          <span v-for="tag in card.functionTags" :key="tag" class="tag">{{ tag }}</span>
        </div>
      </div>
      <div class="row" :style="columns">
        <div class="title">유효성분</div>
        <ul v-for="{ card } in products" :key="card.productId">
          <li v-for="name in card.nutrients?.split(' · ')" :key="name"><i :style="{ background: nutrientColor(name) }"></i>{{ name }}</li>
        </ul>
      </div>
      <div class="row" :style="columns">
        <div class="title">제형</div>
        <div v-for="{ card, detail, error } in products" :key="card.productId">{{ detail?.shapeName ?? error ?? '…' }}</div>
      </div>
      <div class="row" :style="columns">
        <div class="title">구성</div>
        <div v-for="{ card, detail } in products" :key="card.productId">
          <template v-if="detail">하루 {{ detail.portion }} × {{ detail.frequency }}회<br><span class="sub">{{ detail.days }}일분</span></template>
        </div>
      </div>
      <div class="row" :style="columns">
        <div class="title">가격</div>
        <div v-for="{ card, detail } in products" :key="card.productId">
          <p class="price" :class="detail && costClass(detail)">{{ priceText(card.price) }}</p>
          <p v-if="detail && detail.price !== null" class="sub">30일 기준 <b>{{ won(monthlyCost(detail)) }}</b></p>
        </div>
      </div>
    </div>
  </BaseModal>
</template>

<style scoped>
h2 { padding: 24px 32px 16px; font-size: 22px; font-weight: 800; }
h2 span { color: var(--green-600); }
.scroll { flex: 1; min-height: 0; overflow: auto; padding: 0 32px 24px; }
.row { display: grid; border-bottom: 1px solid var(--line-light); font-size: 14px; line-height: 1.5; }
.row > div, .row > ul { padding: 16px 12px; min-width: 0; }
.row:last-child { border-bottom: 0; }
.row > .title { padding-inline: 0; color: var(--text-5); font-size: 13px; font-weight: 700; }
.head { position: sticky; top: 0; z-index: 1; background: #fff; border-color: var(--line); }
.row > .product { position: relative; padding-top: 4px; }
.brand { margin-top: 10px; color: var(--text-4); font-size: 13px; }
.name { margin-bottom: 6px; font-size: 16px; font-weight: 800; line-height: 1.35; word-break: keep-all; overflow-wrap: anywhere; }
.remove { position: absolute; top: 0; right: 4px; width: 32px; height: 32px; color: var(--text-5); font-size: 20px; }
.tags { align-content: flex-start; }
.price { font-size: 18px; font-weight: 800; }
.best { color: #2563eb; }
.worst { color: #dc2626; }
li { display: flex; gap: 6px; }
li + li { margin-top: 4px; }
li i { flex: none; width: 8px; height: 8px; margin-top: 7px; border-radius: 50%; }
.sub { color: var(--text-4); font-size: 13px; }
.sub b { color: var(--text); }
</style>
