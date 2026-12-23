<script setup>
import { reactive, ref, watch } from 'vue'
import { searchProducts } from '../api/products'
import { FUNCTION_TAGS, PRODUCT_SORTS, SHAPES } from '../constants'
import { showToast } from '../stores/toast'
import { loadWishList } from '../stores/wish'
import ProductCard from '../components/ProductCard.vue'
import ProductDetailModal from '../components/ProductDetailModal.vue'
import SortMenu from '../components/SortMenu.vue'

const MAX_EXCLUDES = 10

// 백엔드 SearchDto와 이름이 같음
const form = reactive({ keyword: '', excludes: [], functionTags: [], shapes: [], minPrice: '', maxPrice: '' })
const excludeInput = ref('')
const sort = ref(PRODUCT_SORTS[0].value)

const products = ref(null)
const error = ref('')
const loading = ref(false)
const selected = ref(null) // 상세 팝업을 연 카드

let submitted = {} // 마지막으로 검색한 조건. 정렬만 바꿀 때는 입력 중인 조건 말고 이걸 씀
let lastRequest = 0

async function load() {
  const current = ++lastRequest
  loading.value = true
  error.value = ''
  try {
    const result = await searchProducts({ ...submitted, sort: sort.value })
    if (current === lastRequest) products.value = result // 늦게 도착한 이전 검색 결과는 버림
  } catch (e) {
    if (current === lastRequest) error.value = e.message
  } finally {
    if (current === lastRequest) loading.value = false
  }
}

function addExclude(event) {
  if (event?.isComposing) return // 한글 조합 중에 누른 엔터는 무시
  const word = excludeInput.value.trim()
  if (!word) return
  if (form.excludes.length >= MAX_EXCLUDES) {
    showToast(`제외어는 최대 ${MAX_EXCLUDES}개까지 넣을 수 있어요.`)
    return
  }
  if (!form.excludes.includes(word)) form.excludes.push(word)
  excludeInput.value = ''
}

function search() {
  addExclude() // 제외어를 적고 엔터 없이 바로 검색을 눌러도 반영되게 함
  if (form.minPrice !== '' && form.maxPrice !== '' && form.minPrice > form.maxPrice) {
    showToast('최소 가격이 최대 가격보다 커요.')
    return
  }
  submitted = { ...form, excludes: [...form.excludes], functionTags: [...form.functionTags], shapes: [...form.shapes] }
  load()
}

watch(sort, load, { immediate: true })
loadWishList() // 카드의 찜 표시에 사용
</script>

<template>
  <main class="page">
    <h1>영양제 탐색</h1>

    <form class="panel" @submit.prevent="search">
      <label class="keyword">
        <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#6B7684" stroke-width="2.2" stroke-linecap="round" aria-hidden="true"><circle cx="11" cy="11" r="7" /><path d="m20 20-3.5-3.5" /></svg>
        <span class="sr-only">검색어</span>
        <input v-model="form.keyword" type="text" placeholder="제품명, 브랜드, 성분 입력">
      </label>

      <div class="excludes">
        <strong>제외</strong>
        <span v-for="word in form.excludes" :key="word" class="exclude">
          {{ word }}
          <button type="button" :aria-label="`${word} 제외 해제`" @click="form.excludes = form.excludes.filter((w) => w !== word)">×</button>
        </span>
        <input v-model="excludeInput" type="text" placeholder="+ 제외어 추가" aria-label="제외어" title="브랜드, 유효성분, 제품명을 입력할 수 있어요" @keydown.enter.prevent="addExclude">
      </div>

      <hr>

      <div role="group" aria-label="기능성" class="condition">
        <strong>기능성</strong>
        <div>
          <label v-for="tag in FUNCTION_TAGS" :key="tag.id" class="chip"><input v-model="form.functionTags" type="checkbox" class="sr-only" :value="tag.id">{{ tag.name }}</label>
        </div>
      </div>
      <div role="group" aria-label="제형" class="condition">
        <strong>제형</strong>
        <div>
          <label v-for="shape in SHAPES" :key="shape.id" class="chip"><input v-model="form.shapes" type="checkbox" class="sr-only" :value="shape.id">{{ shape.name }}</label>
        </div>
      </div>
      <div role="group" aria-label="가격대" class="condition">
        <strong>가격대</strong>
        <div>
          <label class="price">최소<input v-model.number="form.minPrice" type="number" min="0" max="99999999">원</label>
          ~
          <label class="price">최대<input v-model.number="form.maxPrice" type="number" min="0" max="99999999">원</label>
        </div>
      </div>

      <button type="submit" class="submit">
        <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" stroke-linecap="round" aria-hidden="true"><circle cx="11" cy="11" r="7" /><path d="m20 20-3.5-3.5" /></svg>검색
      </button>
    </form>

    <div class="result-head">
      <p v-if="products">총 <span>{{ products.length }}</span>건</p>
      <SortMenu v-model="sort" :options="PRODUCT_SORTS" class="sort" />
    </div>

    <p v-if="error" class="notice">{{ error }}</p>
    <p v-else-if="!products" class="notice">불러오는 중이에요…</p>
    <p v-else-if="!products.length" class="notice">조건에 맞는 영양제가 없어요. 조건을 바꿔서 검색해 보세요.</p>
    <div v-else class="grid" :class="{ loading }">
      <ProductCard v-for="card in products" :key="card.productId" :card="card" @open="selected = card" />
    </div>

    <!-- 복용 목록이 바뀌면 병용, 중복 주의가 달라지고 리뷰가 바뀌면 별점이 달라져서 목록을 다시 불러옴 -->
    <ProductDetailModal v-if="selected" :card="selected" @close="selected = null" @taking-added="load" @review-changed="load" />
  </main>
</template>

<style scoped>
h1 { margin-bottom: 20px; font-size: 26px; font-weight: 800; letter-spacing: -0.5px; }
form { display: flex; flex-direction: column; gap: 20px; overflow: hidden; padding: 28px 28px 0; }
.keyword { display: flex; align-items: center; gap: 10px; height: 56px; padding: 0 18px; border-radius: 16px; background: var(--gray-bg); }
.keyword:focus-within, .price:focus-within { box-shadow: 0 0 0 2px var(--green-500); }
.keyword input, .price input { min-width: 0; border: 0; background: none; outline: none; }
.keyword input { flex: 1; font-size: 16px; }

.excludes { display: flex; flex-wrap: wrap; align-items: center; gap: 8px; margin-top: -6px; font-size: 14px; }
.excludes strong { margin-right: 4px; color: var(--text-3); }
.exclude { display: inline-flex; align-items: center; gap: 4px; height: 34px; padding: 0 6px 0 12px; border-radius: 999px; background: #fef2f2; color: #b91c1c; font-weight: 500; }
.exclude button { width: 24px; height: 24px; font-size: 18px; line-height: 1; }
.excludes input { width: 130px; height: 34px; padding: 0 14px; border: 1px dashed #c9ced6; border-radius: 999px; }
hr { width: 100%; margin: 0; border: 0; border-top: 1px solid var(--line-light); }

.condition { display: flex; gap: 16px; color: var(--text-4); }
.condition > strong { flex: 0 0 64px; margin-top: 9px; color: var(--text); font-size: 15px; }
.condition > div { display: flex; flex-wrap: wrap; align-items: center; gap: 8px; }
.chip { position: relative; padding: 9px 16px; border: 1px solid var(--line); border-radius: 999px; color: var(--text-2); font-size: 14px; font-weight: 500; line-height: 1.3; cursor: pointer; }
.chip:has(:checked) { border-color: var(--green-500); background: var(--green-50); color: var(--green-700); font-weight: 700; }
.chip:has(:focus-visible) { outline: 2px solid var(--green-500); outline-offset: 2px; }
.price { display: flex; align-items: center; gap: 6px; height: 42px; padding: 0 12px; border-radius: 12px; background: var(--gray-bg); color: var(--text-3); font-size: 14px; }
.price input { width: 84px; color: var(--text); font-size: 15px; text-align: right; appearance: textfield; }
.price input::-webkit-inner-spin-button { display: none; }
.submit { display: flex; align-items: center; justify-content: center; gap: 8px; height: 60px; margin: 4px -28px 0; background: var(--green-600); color: #fff; font-size: 17px; font-weight: 700; }

.result-head { display: flex; align-items: center; min-height: 42px; margin: 32px 4px 16px; font-weight: 700; }
.result-head p span { color: var(--green-700); }
.sort { margin-left: auto; }
.grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 20px; }
.loading { opacity: 0.5; }

@media (max-width: 720px) {
  form { padding: 20px 20px 0; }
  .submit { margin-inline: -20px; }
  .condition { flex-direction: column; gap: 8px; }
  .condition > strong { flex: none; }
}
</style>
