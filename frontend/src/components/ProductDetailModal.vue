<script setup>
import { computed, ref } from 'vue'
import { getProduct } from '../api/products'
import { addTaking } from '../api/members'
import { auth } from '../stores/auth'
import { showToast } from '../stores/toast'
import { priceText } from '../format'
import BaseModal from './BaseModal.vue'
import CautionBox from './CautionBox.vue'
import CompareToggle from './CompareToggle.vue'
import ProductImage from './ProductImage.vue'
import ProductReviews from './ProductReviews.vue'
import StarRating from './StarRating.vue'

// 상세 응답에는 기능성 태그가 없어서 목록에서 쓰던 ProductCard를 그대로 받음
const props = defineProps({ card: { type: Object, required: true } })
const emit = defineEmits(['close', 'taking-added', 'review-changed'])

const product = ref(null)
const error = ref('')
const tab = ref('info')
const adding = ref(false)

async function load() {
  try {
    product.value = await getProduct(props.card.productId)
  } catch (e) {
    error.value = e.message
  }
}
load()

// DB의 줄바꿈으로 문장을 나눔
const precautions = computed(() => (product.value.precaution ?? '').split('\n').map((line) => line.trim()).filter(Boolean))

async function add() {
  if (auth.memberId === null) {
    showToast('로그인하면 내 영양제에 추가할 수 있어요.')
    return
  }
  adding.value = true
  try {
    await addTaking(props.card.productId)
    showToast('내 영양제에 추가했어요.')
    emit('taking-added')
  } catch (e) {
    showToast(e.message)
  } finally {
    adding.value = false
  }
}

// 리뷰가 바뀌면 평균 별점과 리뷰 수도 다시 불러옴
function onReviewChanged() {
  load()
  emit('review-changed')
}
</script>

<template>
  <BaseModal :label="card.productName" :width="760" @close="emit('close')">
    <p v-if="error" class="notice">{{ error }}</p>
    <p v-else-if="!product" class="notice">불러오는 중이에요…</p>
    <div v-else class="scroll">
      <div class="summary">
        <ProductImage :src="product.image" :size="168" />
        <div class="summary-text">
          <p class="brand">{{ product.brandName }}</p>
          <h2>{{ product.productName }}</h2>
          <StarRating :rating="product.rating" :review-cnt="product.reviewCnt" />
          <div v-if="card.functionTags" class="tags">
            <span v-for="tag in card.functionTags" :key="tag" class="tag">{{ tag }}</span>
          </div>
          <dl>
            <div><dt>제형</dt><dd>{{ product.shapeName }}</dd></div>
            <div><dt>구성</dt><dd>하루 {{ product.portion }} × {{ product.frequency }}회, {{ product.days }}일분</dd></div>
          </dl>
          <p class="price">{{ priceText(product.price) }}</p>
        </div>
      </div>

      <div v-if="product.cautions" class="cautions">
        <CautionBox v-for="caution in product.cautions" :key="caution.cautionName" :type="caution.cautionType" :name="caution.cautionName" :content="caution.cautionContent" />
      </div>

      <div class="actions">
        <button type="button" class="btn btn-primary" :disabled="adding" @click="add">내 영양제에 추가</button>
        <CompareToggle :card="card" class="compare" />
      </div>

      <div role="tablist" class="tabs">
        <button type="button" role="tab" :aria-selected="tab === 'info'" @click="tab = 'info'">제품 정보</button>
        <button type="button" role="tab" :aria-selected="tab === 'review'" @click="tab = 'review'">리뷰 <span>{{ product.reviewCnt }}</span></button>
      </div>

      <div v-if="tab === 'info'" class="info">
        <section>
          <h3>유효성분</h3>
          <ul class="nutrients">
            <li v-for="nutrient in product.nutrients" :key="nutrient.nutrientId">
              <h4>{{ nutrient.nutrientName }}</h4>
              <div>
                <p><b>기능성</b>{{ nutrient.functionality }}</p>
                <p v-if="nutrient.precaution"><b>주의사항</b>{{ nutrient.precaution }}</p>
              </div>
            </li>
          </ul>
        </section>
        <section v-if="product.instruction">
          <h3>섭취방법</h3>
          <p>{{ product.instruction }}</p>
        </section>
        <section v-if="precautions.length">
          <h3>주의사항</h3>
          <ul><li v-for="(line, i) in precautions" :key="i">{{ line }}</li></ul>
        </section>
        <section v-if="product.ingredient">
          <h3>전성분</h3>
          <p>{{ product.ingredient }}</p>
        </section>
      </div>
      <ProductReviews v-else :product-id="card.productId" @changed="onReviewChanged" />
    </div>
  </BaseModal>
</template>

<style scoped>
.scroll { flex: 1; min-height: 0; overflow-y: auto; padding: 28px 32px; }
.summary { display: flex; flex-wrap: wrap; gap: 24px; }
.summary-text { display: flex; flex: 1 1 300px; flex-direction: column; align-items: flex-start; gap: 8px; padding-right: 40px; }
.brand { color: var(--text-4); font-size: 14px; }
h2 { margin-top: -6px; font-size: 21px; font-weight: 800; line-height: 1.4; }
dl { display: flex; flex-direction: column; gap: 3px; font-size: 14px; line-height: 1.5; }
dl div { display: flex; gap: 12px; }
dt { flex: 0 0 40px; color: var(--text-5); }
dd { font-weight: 500; }
.price { font-size: 22px; font-weight: 800; }
.cautions { display: flex; flex-direction: column; gap: 6px; margin-top: 18px; }
.actions { display: flex; gap: 8px; margin-top: 16px; }
.actions .btn { flex: 1; }
.compare { height: 44px; border-radius: 12px; font-size: 15px; }

.tabs { position: sticky; top: -28px; display: flex; gap: 24px; margin-top: 14px; border-bottom: 1px solid #eef0f3; background: #fff; }
.tabs button { height: 48px; margin-bottom: -1px; border-bottom: 2px solid transparent; color: var(--text-5); font-size: 16px; font-weight: 500; }
.tabs button[aria-selected='true'] { border-color: var(--text); color: var(--text); font-weight: 700; }
.tabs span { font-size: 14px; }

.info section { padding: 24px 0; border-bottom: 1px solid var(--line-light); color: var(--text-3); font-size: 14px; line-height: 1.7; }
.info section:last-child { border-bottom: 0; }
h3 { margin-bottom: 14px; color: var(--text); font-size: 16px; font-weight: 800; }
.info section > ul:not(.nutrients) { padding-left: 18px; list-style: disc; }
.nutrients { display: flex; flex-direction: column; gap: 8px; }
.nutrients li { display: flex; flex-wrap: wrap; gap: 8px 20px; padding: 16px 18px; border-radius: 14px; background: #f7f8fa; font-size: 13px; line-height: 1.55; }
h4 { flex: 0 0 132px; margin: 0; color: var(--text); font-size: 15px; font-weight: 800; }
.nutrients li > div { display: flex; flex: 1 1 260px; flex-direction: column; gap: 12px; white-space: pre-line; }
.nutrients b { display: block; color: var(--text); }

@media (max-width: 720px) {
  .scroll { padding: 20px; }
  .tabs { top: -20px; }
}
</style>
