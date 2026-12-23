<!-- 카드에 붙는 주의 배지. 첫 번째 주의와 나머지 개수(+n)만 보여줌. 주의는 백엔드가 중요한 순서로 정렬해서 줌 -->
<script setup>
defineProps({ cautions: { type: Array, required: true } })
</script>

<template>
  <span class="badges">
    <span class="badge" :class="`type-${cautions[0].cautionType}`">{{ cautions[0].cautionName }}</span>
    <span v-if="cautions.length > 1" class="more" :title="cautions.slice(1).map((c) => c.cautionName).join(', ')">
      +{{ cautions.length - 1 }}
    </span>
  </span>
</template>

<style scoped>
.badges { display: inline-flex; gap: 4px; }
.badge, .more { padding: 4px 8px; border-radius: 8px; font-size: 12px; font-weight: 700; white-space: nowrap; }
.more { box-shadow: inset 0 0 0 1px var(--line); color: var(--text-3); }
.type-1 { background: #fef2f2; color: #b91c1c; } /* 건강상태 */
.type-2 { background: #fff4e5; color: #b45309; } /* 병용 */
.type-3 { background: #eff6ff; color: #1d4ed8; } /* 중복 */
</style>
