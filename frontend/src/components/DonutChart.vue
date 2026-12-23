<!-- 성분별 제품 수 도넛 그래프. items: [{ name, cnt }] (많은 순으로 정렬돼서 옴) -->
<script setup>
import { computed } from 'vue'

const props = defineProps({ items: { type: Array, required: true } })

const COLORS = ['#047857', '#10B981', '#34D399', '#6EE7B7', '#A7F3D0']
const REST_COLOR = '#D1D6DB'

// 성분이 많으면 색으로 구분이 안 돼서, 앞의 5개만 색을 주고 나머지는 '그 외'로 합침
const slices = computed(() => {
  const list = props.items.slice(0, COLORS.length).map((item, i) => ({ ...item, color: COLORS[i] }))
  const rest = props.items.slice(COLORS.length)
  if (rest.length) list.push({ name: `그 외 ${rest.length}종`, cnt: rest.reduce((sum, item) => sum + item.cnt, 0), color: REST_COLOR })

  const total = list.reduce((sum, slice) => sum + slice.cnt, 0)
  let offset = 0
  return list.map((slice) => {
    const percent = (slice.cnt / total) * 100
    const result = { ...slice, percent, offset }
    offset += percent
    return result
  })
})
const restNames = computed(() => props.items.slice(COLORS.length).map((item) => item.name).join(', '))
</script>

<template>
  <div class="donut">
    <div class="chart">
      <svg viewBox="0 0 160 160" aria-hidden="true">
        <!-- pathLength=100으로 두면 길이를 %로 그릴 수 있음 -->
        <circle v-for="slice in slices" :key="slice.name" cx="80" cy="80" r="62" fill="none" stroke-width="22" pathLength="100" :stroke="slice.color" :stroke-dasharray="`${slice.percent} 100`" :stroke-dashoffset="-slice.offset" />
      </svg>
      <p><strong>{{ items.length }}</strong>종</p>
    </div>
    <div class="legend">
      <ol>
        <li v-for="slice in slices" :key="slice.name"><i :style="{ background: slice.color }"></i><b>{{ slice.name }}</b><span>{{ slice.cnt }}개</span></li>
      </ol>
      <details v-if="restNames"><summary>그 외 성분 보기</summary><p>{{ restNames }}</p></details>
    </div>
  </div>
</template>

<style scoped>
.donut { display: flex; flex-wrap: wrap; align-items: center; gap: 24px 32px; }
.chart { position: relative; flex: none; width: 160px; height: 160px; }
svg { transform: rotate(-90deg); }
.chart p { position: absolute; inset: 0; display: flex; align-items: center; justify-content: center; gap: 2px; font-size: 14px; font-weight: 800; }
.chart strong { font-size: 24px; }
.legend { flex: 1 1 280px; min-width: 0; }
ol { display: grid; grid-template-columns: repeat(auto-fill, minmax(150px, 1fr)); gap: 0 20px; }
li { display: flex; align-items: center; gap: 10px; min-width: 0; padding: 9px 0; font-size: 14px; }
i { flex: none; width: 10px; height: 10px; border-radius: 50%; }
li b { flex: 1; min-width: 0; }
li span { color: var(--text-3); }
details { margin-top: 8px; color: var(--text-3); font-size: 13px; line-height: 1.6; }
summary { cursor: pointer; }
</style>
