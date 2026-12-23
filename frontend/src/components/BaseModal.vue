<!-- 팝업 틀. ESC, 바깥 클릭, X 버튼으로 닫힘. 포커스 가두기와 배경 막기는 dialog가 해줌 -->
<script>
let openCount = 0 // 팝업 위에 팝업이 떠 있을 때 위쪽만 닫아도 배경 스크롤이 안 풀리게 셈
</script>

<script setup>
import { onBeforeUnmount, onMounted, ref } from 'vue'

defineProps({
  label: { type: String, required: true },
  width: { type: Number, default: 640 },
})
const emit = defineEmits(['close'])

const dialog = ref(null)

onMounted(() => {
  dialog.value.showModal()
  dialog.value.focus() // 안 하면 첫 번째 버튼에 포커스 테두리가 생김
  openCount++
  document.body.style.overflow = 'hidden'
})
onBeforeUnmount(() => {
  if (--openCount === 0) document.body.style.overflow = ''
})
</script>

<template>
  <dialog
    ref="dialog"
    tabindex="-1"
    :aria-label="label"
    :style="{ width: `min(${width}px, calc(100vw - 32px))` }"
    @cancel.prevent="emit('close')"
    @mousedown.self="emit('close')"
  >
    <div class="box">
      <slot />
      <button type="button" class="close" aria-label="닫기" @click="emit('close')">
        <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" stroke-linecap="round" aria-hidden="true"><path d="M6 6l12 12M18 6 6 18" /></svg>
      </button>
    </div>
  </dialog>
</template>

<style scoped>
dialog {
  height: min(788px, calc(100dvh - 48px)); max-width: none; max-height: none; padding: 0; overflow: hidden;
  border: 0; border-radius: 24px; background: #fff; color: var(--text);
  box-shadow: 0 20px 60px rgba(16, 24, 40, 0.25);
}
dialog:focus { outline: none; }
dialog::backdrop { background: rgba(17, 24, 39, 0.45); }
.box { position: relative; display: flex; flex-direction: column; height: 100%; }
.close {
  position: absolute; top: 18px; right: 18px; display: flex; align-items: center; justify-content: center;
  width: 40px; height: 40px; border-radius: 12px; background: var(--gray-bg); color: var(--text-3);
}
</style>
