<script setup>
import { ref } from 'vue'
import { updateStates } from '../api/members'
import { auth } from '../stores/auth'
import { loadStates, saveStates } from '../stores/states'
import { showToast } from '../stores/toast'
import { STATE_GROUPS } from '../constants'
import BaseModal from './BaseModal.vue'

const emit = defineEmits(['close', 'saved'])

const saved = loadStates(auth.memberId)
const selected = ref(saved ?? [])
const saving = ref(false)

async function save() {
  saving.value = true
  try {
    const { states } = await updateStates(selected.value)
    saveStates(auth.memberId, states)
    showToast('건강 상태를 저장했어요.')
    emit('saved')
    emit('close')
  } catch (e) {
    showToast(e.message)
  } finally {
    saving.value = false
  }
}
</script>

<template>
  <BaseModal label="건강 상태" @close="emit('close')">
    <h2>건강 상태</h2>
    <div class="body">
      <p class="lead">해당하는 항목을 모두 골라 주세요. 영양제 분석과 AI 상담에서 주의 성분을 안내할 때 반영돼요.</p>
      <p v-if="saved === null" class="warning">이 브라우저에서 저장한 기록이 없어서 비어 있어요. 저장하면 전에 골라 둔 상태는 지워지고 지금 고른 항목으로 바뀌어요.</p>
      <div v-for="(group, i) in STATE_GROUPS" :key="i" class="group">
        <label v-for="state in group" :key="state.id">
          <input v-model="selected" type="checkbox" :value="state.id">{{ state.name }}
        </label>
      </div>
    </div>
    <div class="bottom">
      <button type="button" class="btn btn-outline" @click="emit('close')">취소</button>
      <button type="button" class="btn btn-primary" :disabled="saving" @click="save">저장</button>
    </div>
  </BaseModal>
</template>

<style scoped>
h2 { padding: 26px 32px 18px; border-bottom: 1px solid #eef0f3; font-size: 22px; font-weight: 800; }
.body { display: flex; flex: 1; flex-direction: column; gap: 16px; min-height: 0; overflow-y: auto; padding: 24px 32px; }
.lead { color: var(--text-3); font-size: 14px; line-height: 1.6; word-break: keep-all; }
.warning { padding: 12px 16px; border-radius: 12px; background: #fff7ed; color: #7c2d12; font-size: 13px; line-height: 1.6; word-break: keep-all; }
.group { display: grid; grid-template-columns: repeat(auto-fill, minmax(136px, 1fr)); gap: 6px; }
label { display: flex; align-items: center; gap: 8px; height: 44px; padding: 0 12px; border-radius: 12px; background: #f7f8fa; font-size: 14px; white-space: nowrap; cursor: pointer; }
label:has(:checked) { background: var(--green-50); color: var(--green-700); font-weight: 700; }
label:has(:focus-visible) { outline: 2px solid var(--green-500); }
input { flex: none; width: 18px; height: 18px; margin: 0; border-radius: 50%; background: #d1d6db center / 12px no-repeat; appearance: none; outline: none; cursor: pointer; }
input { background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24' fill='none' stroke='%23fff' stroke-width='3.4' stroke-linecap='round' stroke-linejoin='round'%3E%3Cpath d='M5 12.5l4.5 4.5L19 7.5'/%3E%3C/svg%3E"); }
input:checked { background-color: var(--green-500); }
.bottom { display: flex; gap: 10px; padding: 16px 32px 24px; border-top: 1px solid var(--line-light); }
.bottom .btn { flex: 1; height: 52px; border-radius: 14px; font-size: 16px; }
.bottom .btn-primary { flex: 2; }
</style>
