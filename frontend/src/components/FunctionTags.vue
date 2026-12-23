<!-- 기능성 태그를 한 줄만 보여주고, 넘치는 태그는 개수(+n)로 보여줌 -->
<script setup>
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

const props = defineProps({ tags: { type: Array, required: true } })

const GAP = 6
const MORE_WIDTH = 40 // +n이 들어갈 자리

const root = ref(null)
const count = ref(props.tags.length) // 한 줄에 들어가는 태그 수
const moreLeft = ref(0)
const hidden = computed(() => props.tags.slice(count.value))

function fit() {
  const width = root.value.clientWidth
  const ends = [...root.value.querySelectorAll('.tag')].map((el) => el.offsetLeft + el.offsetWidth)
  if (ends.at(-1) <= width) {
    count.value = ends.length
    return
  }
  count.value = Math.max(1, ends.filter((end) => end + GAP + MORE_WIDTH <= width).length)
  moreLeft.value = ends[count.value - 1] + GAP
}

// 카드 너비가 바뀌거나 글꼴이 늦게 적용돼 태그 너비가 바뀌면 다시 계산
const observer = new ResizeObserver(fit)
onMounted(() => {
  fit()
  observer.observe(root.value)
  for (const el of root.value.querySelectorAll('.tag')) observer.observe(el)
})
onBeforeUnmount(() => observer.disconnect())
</script>

<template>
  <div ref="root" class="line">
    <span v-for="(tag, i) in tags" :key="tag" class="tag" :class="{ hidden: i >= count }">{{ tag }}</span>
    <span v-if="hidden.length" class="more" :style="{ left: `${moreLeft}px` }" :title="hidden.join(', ')">+{{ hidden.length }}</span>
  </div>
</template>

<style scoped>
.line { position: relative; display: flex; gap: 6px; overflow: hidden; }
.tag { flex: none; white-space: nowrap; }
.hidden { visibility: hidden; }
.more { position: absolute; top: 0; bottom: 0; display: flex; align-items: center; padding: 0 8px; border-radius: 8px; box-shadow: inset 0 0 0 1px var(--line); color: var(--text-3); font-size: 12px; font-weight: 700; }
</style>
