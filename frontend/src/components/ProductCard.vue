<script setup>
import { priceText } from '../format'
import ProductImage from './ProductImage.vue'
import StarRating from './StarRating.vue'
import CautionBadge from './CautionBadge.vue'
import CompareToggle from './CompareToggle.vue'
import FunctionTags from './FunctionTags.vue'
import WishButton from './WishButton.vue'

defineProps({ card: { type: Object, required: true } })
const emit = defineEmits(['open'])
</script>

<template>
  <article>
    <div class="top">
      <button type="button" :aria-label="`${card.productName} 상세 보기`" @click="emit('open')"><ProductImage :src="card.image" /></button>
      <div class="buttons"><WishButton :card="card" /><CompareToggle :card="card" /></div>
    </div>
    <div>
      <p class="brand">{{ card.brandName }}</p>
      <div class="name">
        <h2><button type="button" @click="emit('open')">{{ card.productName }}</button></h2>
        <CautionBadge v-if="card.cautions" :cautions="card.cautions" />
      </div>
    </div>
    <div class="numbers">
      <StarRating :rating="card.rating" :review-cnt="card.reviewCnt" />
      <span :class="card.price === null ? 'no-price' : 'price'">{{ priceText(card.price) }}</span>
    </div>
    <FunctionTags v-if="card.functionTags" :tags="card.functionTags" />
    <p v-if="card.nutrients" class="nutrients" :title="card.nutrients">{{ card.nutrients }}</p>
  </article>
</template>

<style scoped>
article { display: flex; flex-direction: column; gap: 14px; min-width: 0; padding: 20px; border-radius: 20px; background: #fff; box-shadow: var(--shadow); }
.top { display: flex; justify-content: space-between; align-items: flex-end; }
.buttons { display: flex; flex-direction: column; align-items: flex-end; justify-content: space-between; height: 88px; }
.brand { color: var(--text-4); font-size: 13px; }
.name { display: flex; flex-direction: column; align-items: flex-start; gap: 6px; margin-top: 2px; }
h2 { font-size: 17px; font-weight: 800; line-height: 1.4; word-break: keep-all; overflow-wrap: anywhere; }
h2 button { font-weight: inherit; text-align: left; }
.numbers { display: flex; align-items: center; justify-content: space-between; margin-top: auto; }
.price { font-size: 18px; font-weight: 800; }
.no-price { color: var(--text-4); font-size: 14px; }
.nutrients {
  display: -webkit-box; overflow: hidden; -webkit-box-orient: vertical; -webkit-line-clamp: 2;
  padding-top: 12px; border-top: 1px solid var(--line-light); color: var(--text-3); font-size: 13px; line-height: 1.55;
}
</style>
