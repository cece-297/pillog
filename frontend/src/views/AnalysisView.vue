<script setup>
import { computed, ref } from 'vue'
import { getReport } from '../api/report'
import { auth } from '../stores/auth'
import { dailyCost, won } from '../format'
import CautionBadge from '../components/CautionBadge.vue'
import CautionBox from '../components/CautionBox.vue'
import DonutChart from '../components/DonutChart.vue'
import PilliCharacter from '../components/PilliCharacter.vue'
import ProductDetailModal from '../components/ProductDetailModal.vue'
import ProductImage from '../components/ProductImage.vue'

const report = ref(null)
const error = ref('')
const selected = ref(null)
const showCosts = ref(false)

async function load() {
  try {
    report.value = await getReport()
  } catch (e) {
    error.value = e.message
  }
}
load()

// 같은 주의가 여러 제품에 걸리면 하나로 묶고 제품 이름을 모음. [{ ...caution, productNames }]
const cautions = computed(() => {
  const byName = new Map()
  for (const product of report.value.takingProducts) {
    for (const caution of product.cautions ?? []) {
      if (!byName.has(caution.cautionName)) byName.set(caution.cautionName, { ...caution, productNames: [] })
      byName.get(caution.cautionName).productNames.push(product.productName)
    }
  }
  return [...byName.values()].sort((a, b) => a.cautionType - b.cautionType)
})

const pricedProducts = computed(() => report.value.takingProducts.filter((product) => product.price !== null))
const now = new Date()
const today = [now.getFullYear(), now.getMonth() + 1, now.getDate()].map((n) => String(n).padStart(2, '0')).join('.')
</script>

<template>
  <main v-if="error"><p class="notice">{{ error }}</p></main>
  <main v-else-if="!report"><p class="notice">불러오는 중이에요…</p></main>
  <main v-else>
    <div class="hero">
      <section aria-label="필리의 분석">
        <PilliCharacter look="up" class="pilli-hero" />
        <div class="bubble">
          <span class="bubble-label">필리의 분석</span>
          <template v-if="report.takingCnt === 0">
            <p class="headline">{{ auth.nickname }}님, 아직 등록된 영양제가 없어요.</p>
            <p>드시고 있는 영양제를 추가하면 함께 먹을 때 주의할 점을 알려드려요.</p>
            <RouterLink to="/explore" class="btn btn-primary">영양제 찾아보기</RouterLink>
          </template>
          <template v-else-if="cautions.length">
            <p class="headline">{{ auth.nickname }}님, 지금 드시는 영양제에서 <em>주의할 점 {{ cautions.length }}가지</em>를 찾았어요.</p>
            <ul class="caution-list">
              <li v-for="caution in cautions" :key="caution.cautionName">
                <CautionBox :type="caution.cautionType" :name="caution.cautionName" :content="caution.cautionContent" />
                <p>해당 제품: {{ caution.productNames.join(', ') }}</p>
              </li>
            </ul>
          </template>
          <template v-else>
            <p class="headline">{{ auth.nickname }}님, 지금 드시는 영양제에서 <em>발견된 주의사항이 없어요.</em></p>
            <p>건강 상태를 등록하면 더 정확하게 확인할 수 있어요. <RouterLink to="/mypage?health=1" class="link">건강 상태 등록하기</RouterLink></p>
          </template>
        </div>
      </section>
    </div>

    <div class="page">
      <section aria-labelledby="report-title">
        <div class="section-head"><h2 id="report-title">복용 리포트</h2><span>{{ today }} 기준</span></div>
        <div class="report">
          <div class="card count">
            <h3>
              복용 중인 영양제
              <svg width="28" height="28" viewBox="0 0 24 24" aria-hidden="true"><g transform="rotate(-40 12 12)"><path d="M12 7H8a5 5 0 0 0 0 10h4z" fill="#D1FAE5" /><path d="M12 7h4a5 5 0 0 1 0 10h-4z" fill="#fff" /></g></svg>
            </h3>
            <p><strong>{{ report.takingCnt }}</strong>개<span>복용 중단 {{ report.stoppedCnt }}개</span></p>
          </div>
          <div class="card wide">
            <h3>주요 기능성 <small>제품 수 기준</small></h3>
            <div v-if="report.functionTags.length" class="tags">
              <span v-for="tag in report.functionTags" :key="tag.name" class="tag">{{ tag.name }} <span>{{ tag.cnt }}</span></span>
            </div>
            <p v-else class="empty">영양제를 추가하면 보여드려요.</p>
          </div>
          <div class="card wide">
            <h3>유효 성분 <small>제품 수 기준</small></h3>
            <DonutChart v-if="report.nutrients.length" :items="report.nutrients" />
            <p v-else class="empty">영양제를 추가하면 보여드려요.</p>
          </div>
          <div class="card cost">
            <h3>
              비용
              <button v-if="pricedProducts.length" type="button" class="cost-help" aria-label="영양제별 비용 보기" :aria-expanded="showCosts" @click="showCosts = !showCosts">
                <svg width="18" height="18" viewBox="0 0 24 24" fill="none" aria-hidden="true"><circle cx="12" cy="12" r="10" fill="#B0B8C1" /><path d="M12 11v5.5" stroke="#FFFFFF" stroke-width="2.2" stroke-linecap="round" /><circle cx="12" cy="7.6" r="1.35" fill="#fff" /></svg>
              </button>
            </h3>
            <div v-if="showCosts" role="dialog" aria-label="영양제별 비용" class="cost-popup">
              <div class="cost-popup-head"><strong>영양제별 비용</strong><button type="button" aria-label="닫기" @click="showCosts = false">×</button></div>
              <table>
                <thead><tr><th>영양제</th><th>하루</th><th>한 달 (30일)</th></tr></thead>
                <tbody>
                  <tr v-for="product in pricedProducts" :key="product.productId">
                    <td>{{ product.productName }}</td><td>{{ won(dailyCost(product)) }}</td><td>{{ won(dailyCost(product) * 30) }}</td>
                  </tr>
                </tbody>
                <tfoot><tr><td>합계</td><td>{{ won(report.dailyCost) }}</td><td>{{ won(report.monthlyCost) }}</td></tr></tfoot>
              </table>
            </div>
            <dl>
              <div><dt>하루</dt><dd>약 {{ report.dailyCost.toLocaleString('ko-KR') }}<small>원</small></dd></div>
              <div><dt>한 달 (30일)</dt><dd>{{ report.monthlyCost.toLocaleString('ko-KR') }}<small>원</small></dd></div>
            </dl>
            <ul class="cost-note">
              <li>실제 가격은 구매처와 시기에 따라 다를 수 있어요.</li>
              <li>가격 정보가 없는 영양제는 제외되었어요.</li>
            </ul>
          </div>
        </div>
      </section>

      <section v-if="report.takingCnt" aria-labelledby="taking-title">
        <div class="section-head"><h2 id="taking-title">복용 중인 영양제</h2><RouterLink to="/mypage" class="manage">관리하기<svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="m9 6 6 6-6 6" /></svg></RouterLink></div>
        <ul class="taking">
          <li v-for="product in report.takingProducts" :key="product.productId">
            <button type="button" class="card" @click="selected = product">
              <ProductImage :src="product.image" :size="56" />
              <span class="taking-text">
                <span class="brand">{{ product.brandName }}</span>
                <span class="name"><strong>{{ product.productName }}</strong><CautionBadge v-if="product.cautions" :cautions="product.cautions" /></span>
                <span class="nutrients">{{ product.nutrients }}</span>
                <span class="start">{{ product.startAt }} 시작</span>
              </span>
            </button>
          </li>
        </ul>
      </section>
    </div>

    <ProductDetailModal v-if="selected" :card="selected" @close="selected = null" />
  </main>
</template>

<style scoped>
.hero { background: #c4ffe6; }
.hero section { display: flex; flex-wrap: wrap; align-items: flex-end; gap: 32px; max-width: 1072px; margin: 0 auto; padding: 44px 64px; }
.pilli-hero { flex: none; width: 182px; height: 270px; margin-bottom: -81px; }
.bubble { position: relative; flex: 1 1 480px; align-self: center; display: flex; flex-direction: column; align-items: flex-start; gap: 10px; min-width: 0; padding: 20px 28px; border-radius: 24px; background: #fff; box-shadow: 0 4px 20px rgba(6, 78, 59, 0.08); font-size: 15px; line-height: 1.6; }
.bubble::before { content: ''; position: absolute; left: -9px; bottom: 70px; width: 20px; height: 20px; border-radius: 4px; background: #fff; transform: rotate(45deg); }
.bubble-label { padding: 3px 10px; border-radius: 999px; background: var(--green-50); color: var(--green-700); font-size: 13px; font-weight: 700; }
.headline { font-size: 20px; font-weight: 700; line-height: 1.45; letter-spacing: -0.4px; word-break: keep-all; }
.headline em, .link { color: var(--green-700); font-style: normal; }
.link { font-weight: 700; text-decoration: underline; }
.caution-list { display: flex; flex-direction: column; gap: 10px; width: 100%; }
.caution-list li > p { margin: 4px 4px 0; color: var(--text-4); font-size: 13px; }

.page { display: flex; flex-direction: column; gap: 48px; padding-top: 72px; }
.section-head { display: grid; grid-template-columns: minmax(0, 1fr) auto minmax(0, 1fr); align-items: end; gap: 8px; margin-bottom: 20px; color: var(--text-3); font-size: 13px; }
.section-head h2 { grid-column: 2; }
.section-head > :last-child { justify-self: end; }
.manage { display: flex; align-items: center; gap: 4px; padding: 10px 14px; border-radius: 12px; background: var(--green-50); color: var(--green-700); font-size: 14px; font-weight: 700; white-space: nowrap; }
h2 { color: var(--text); font-size: 26px; font-weight: 800; letter-spacing: -0.5px; }
h3 { display: flex; align-items: baseline; justify-content: space-between; font-size: 17px; font-weight: 800; }
h3 small { color: var(--text-3); font-size: 13px; font-weight: 400; }
.card { min-width: 0; padding: 28px; border-radius: 24px; background: #fff; box-shadow: var(--shadow); }
.report { display: grid; grid-template-columns: repeat(3, minmax(0, 1fr)); gap: 20px; }
.report > .card { display: flex; flex-direction: column; gap: 20px; }
.wide { grid-column: span 2; }
.empty { color: var(--text-4); font-size: 14px; }

.count h3 { align-items: center; font-size: 15px; }
.count { justify-content: space-between; min-height: 172px; background: #05c485; color: #052e1c; }
.count p { display: flex; align-items: baseline; gap: 4px; font-size: 22px; font-weight: 800; }
.count strong { font-size: 64px; line-height: 1; letter-spacing: -2px; }
.count p span { margin-left: auto; font-size: 14px; font-weight: 700; }
.tag { padding: 7px 12px; font-size: 14px; }
.tag span { margin-left: 2px; color: #34d399; font-size: 13px; font-weight: 600; }

dl { display: flex; flex-direction: column; gap: 10px; }
dl div { display: flex; align-items: baseline; justify-content: space-between; }
dt { color: var(--text-3); font-size: 14px; }
dd { font-size: 18px; font-weight: 800; }
dd small { margin-left: 2px; font-size: 13px; font-weight: 700; }
.report > .cost { position: relative; gap: 14px; padding: 24px 24px 20px; }
.cost h3 { font-size: 16px; }
.cost-help { display: flex; align-items: center; justify-content: center; align-self: center; width: 22px; height: 22px; }
.cost-popup { position: absolute; top: 60px; right: 16px; z-index: 20; width: min(400px, calc(100vw - 72px)); padding: 20px 22px 16px; border-radius: 20px; background: #fff; box-shadow: 0 12px 40px rgba(16, 24, 40, 0.16); }
.cost-popup-head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; font-size: 15px; }
.cost-popup-head strong { font-weight: 800; }
.cost-popup-head button { width: 28px; height: 28px; border-radius: 8px; background: var(--gray-bg); color: var(--text-3); font-size: 16px; line-height: 1; }
table { width: 100%; border-collapse: collapse; font-size: 14px; }
th, td { padding: 10px 0 10px 12px; border-top: 1px solid var(--line-light); text-align: right; white-space: nowrap; }
th { padding-block: 8px; border: 0; color: var(--text-3); font-size: 12px; font-weight: 600; }
th:first-child, td:first-child { padding-left: 0; font-weight: 700; text-align: left; white-space: normal; word-break: keep-all; overflow-wrap: anywhere; }
th:first-child { font-weight: 600; }
tfoot td, tfoot td:first-child { padding-block: 12px 4px; border-color: var(--line); font-weight: 800; }
tfoot td:last-child { color: var(--green-700); }
.cost-note { margin-top: auto; padding: 10px 12px 10px 24px; border-radius: 10px; background: var(--gray-bg); color: var(--text-3); font-size: 12px; line-height: 1.5; list-style: disc; word-break: keep-all; }

.taking { display: grid; grid-template-columns: repeat(2, minmax(0, 1fr)); gap: 16px; }
.taking .card { display: flex; align-items: center; gap: 16px; width: 100%; height: 100%; padding: 20px; text-align: left; }
.taking-text { display: flex; flex: 1; flex-direction: column; align-items: flex-start; gap: 4px; min-width: 0; color: var(--text-3); font-size: 13px; line-height: 1.5; }
.name { display: flex; align-items: center; gap: 4px 8px; }
.taking-text strong { color: var(--text); font-size: 16px; font-weight: 800; }
.brand { color: var(--text-4); font-size: 12px; }
.nutrients { max-width: 100%; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.start { align-self: flex-end; margin-top: auto; font-size: 12px; }

@media (max-width: 900px) {
  .report { grid-template-columns: minmax(0, 1fr); }
  .wide { grid-column: auto; }
  .taking { grid-template-columns: minmax(0, 1fr); }
}
@media (max-width: 720px) {
  .hero section { justify-content: center; gap: 16px; padding: 28px 20px; }
  .bubble { flex-basis: 100%; padding: 20px; }
  .bubble::before { display: none; }
  .pilli-hero { width: 108px; height: 160px; margin-bottom: 0; }
  .page { padding-top: 40px; }
  .name { flex-wrap: wrap; } /* 좁은 화면에서 이름이 길면 태그를 다음 줄로 넘김 */
}
</style>
