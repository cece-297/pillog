<!-- 정렬 메뉴. options: [{ value, label }] -->
<script setup>
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

const props = defineProps({ options: { type: Array, required: true } })
const sort = defineModel({ type: String, required: true })

const root = ref(null)
const open = ref(false)
const label = computed(() => props.options.find((option) => option.value === sort.value).label)

function pick(value) {
  sort.value = value
  open.value = false
}

// 메뉴 바깥을 누르면 닫음
function onOutside(event) {
  if (!root.value.contains(event.target)) open.value = false
}
onMounted(() => document.addEventListener('mousedown', onOutside))
onBeforeUnmount(() => document.removeEventListener('mousedown', onOutside))
</script>

<template>
  <div ref="root" class="sort" @keydown.esc="open = false">
    <button type="button" class="current" aria-haspopup="menu" :aria-expanded="open" @click="open = !open">
      {{ label }}
      <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" stroke-linecap="round" aria-hidden="true"><path d="m6 9 6 6 6-6" /></svg>
    </button>
    <div v-if="open" role="menu" aria-label="정렬">
      <button v-for="option in options" :key="option.value" type="button" role="menuitemradio" :aria-checked="option.value === sort" @click="pick(option.value)">
        {{ option.label }}
        <svg v-if="option.value === sort" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="#059669" stroke-width="2.6" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M5 12.5l4.5 4.5L19 7.5" /></svg>
      </button>
    </div>
  </div>
</template>

<style scoped>
.sort { position: relative; font-size: 14px; }
.current { display: flex; align-items: center; gap: 4px; padding: 10px 14px; border-radius: 10px; background: #fff; color: var(--text-2); font-weight: 700; }
.current[aria-expanded='true'] svg { transform: rotate(180deg); }
[role='menu'] { position: absolute; top: calc(100% + 6px); right: 0; z-index: 20; width: 168px; padding: 6px; border-radius: 14px; background: #fff; box-shadow: 0 10px 30px rgba(16, 24, 40, 0.14), 0 0 0 1px rgba(16, 24, 40, 0.04); }
[role='menuitemradio'] { display: flex; align-items: center; justify-content: space-between; width: 100%; height: 40px; padding: 0 10px; border-radius: 10px; color: var(--text-3); font-weight: 500; }
[aria-checked='true'] { background: var(--gray-bg); color: var(--text); font-weight: 700; }
</style>
