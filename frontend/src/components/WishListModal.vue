<script setup>
import { ref } from 'vue'
import { loadWishList, wish } from '../stores/wish'
import { priceText } from '../format'
import BaseModal from './BaseModal.vue'
import CautionBadge from './CautionBadge.vue'
import FunctionTags from './FunctionTags.vue'
import ProductDetailModal from './ProductDetailModal.vue'
import ProductImage from './ProductImage.vue'
import StarRating from './StarRating.vue'
import WishButton from './WishButton.vue'

const emit = defineEmits(['close'])

const selected = ref(null) // 상세 팝업을 연 카드

loadWishList()
</script>

<template>
  <BaseModal label="찜" :width="720" @close="emit('close')">
    <h2>찜 <span v-if="wish.items">{{ wish.items.length }}</span></h2>
    <div class="scroll">
      <p v-if="wish.error" class="notice">{{ wish.error }}</p>
      <p v-else-if="!wish.items" class="notice">불러오는 중이에요…</p>
      <p v-else-if="!wish.items.length" class="notice">아직 찜한 영양제가 없어요.<br><RouterLink to="/explore" class="link">영양제 탐색하러 가기</RouterLink></p>
      <ul v-else>
        <li v-for="card in wish.items" :key="card.productId">
          <button type="button" :aria-label="`${card.productName} 상세 보기`" @click="selected = card"><ProductImage :src="card.image" /></button>
          <div class="info">
            <p class="brand">{{ card.brandName }}</p>
            <div class="name">
              <h3><button type="button" @click="selected = card">{{ card.productName }}</button></h3>
              <CautionBadge v-if="card.cautions" :cautions="card.cautions" />
            </div>
            <FunctionTags v-if="card.functionTags" :tags="card.functionTags" />
            <p v-if="card.nutrients" class="nutrients" :title="card.nutrients">{{ card.nutrients }}</p>
          </div>
          <WishButton :card="card" class="wish" />
          <div class="numbers">
            <StarRating :rating="card.rating" :review-cnt="card.reviewCnt" />
            <span :class="card.price === null ? 'no-price' : 'price'">{{ priceText(card.price) }}</span>
          </div>
        </li>
      </ul>
    </div>
  </BaseModal>

  <!-- 복용 목록이 바뀌면 주의가, 리뷰가 바뀌면 별점이 달라져서 다시 불러옴 -->
  <ProductDetailModal v-if="selected" :card="selected" @close="selected = null" @taking-added="loadWishList" @review-changed="loadWishList" />
</template>

<style scoped>
h2 { padding: 26px 32px 18px; border-bottom: 1px solid #eef0f3; font-size: 22px; font-weight: 800; }
h2 span, .link { color: var(--green-700); }
.link { font-weight: 700; }
.scroll { flex: 1; min-height: 0; overflow-y: auto; padding: 20px 32px 28px; }
ul { display: flex; flex-direction: column; gap: 14px; }
li { display: grid; grid-template-columns: auto minmax(0, 1fr) auto; grid-template-rows: auto 1fr; align-items: start; gap: 10px 18px; padding: 18px; border-radius: 20px; box-shadow: var(--shadow), inset 0 0 0 1px var(--line-light); }
li > :first-child, .info { grid-row: 1 / 3; }
.info { display: flex; flex-direction: column; gap: 10px; min-width: 0; }
.brand { margin-bottom: -8px; color: var(--text-4); font-size: 13px; }
.name { display: flex; align-items: center; gap: 6px 8px; }
h3 { font-size: 17px; font-weight: 800; line-height: 1.4; word-break: keep-all; overflow-wrap: anywhere; }
h3 button { font-weight: inherit; text-align: left; }
.wish { justify-self: end; }
.numbers { display: flex; flex-direction: column; align-items: flex-end; align-self: end; gap: 4px; }
.price { font-size: 17px; font-weight: 800; }
.no-price { color: var(--text-4); font-size: 14px; }
.nutrients { overflow: hidden; color: var(--text-3); font-size: 13px; line-height: 1.55; text-overflow: ellipsis; white-space: nowrap; }

@media (max-width: 720px) {
  h2 { padding-inline: 20px; }
  .scroll { padding: 16px 16px 20px; }
  li { gap: 10px 12px; padding: 14px; }
  .info { grid-row: 1; }
  .name { flex-wrap: wrap; } /* 좁은 화면에서 이름이 길면 태그를 다음 줄로 넘김 */
  .numbers { grid-area: 2 / 2 / 3 / 4; flex-direction: row; align-items: center; align-self: center; justify-content: space-between; }
}
</style>
