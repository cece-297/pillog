<script setup>
import { computed, reactive, ref } from 'vue'
import { auth } from '../stores/auth'
import { loadMe, me, saveMe } from '../stores/me'
import { showToast } from '../stores/toast'
import { STATE_GROUPS } from '../constants'
import BaseModal from './BaseModal.vue'
import MemberAvatar from './MemberAvatar.vue'

const emit = defineEmits(['close', 'saved'])

const MAX_NICKNAME = 12
const GENDERS = [{ value: 'F', name: '여성' }, { value: 'M', name: '남성' }]

const form = reactive({ nickname: '', gender: null, height: '', weight: '', states: [] })
const ready = ref(false) // 서버 값을 불러오기 전에 빈 값이 저장되지 않게 함
const error = ref('')
const saving = ref(false)
const nicknameInput = ref(null) // 닉네임 입력 중인 값. 입력 중이 아니면 null
const email = computed(() => me.info.email)

async function load() {
  try {
    await loadMe()
    const { nickname, gender, height, weight, states } = me.info
    Object.assign(form, { nickname, gender, height: height ?? '', weight: weight ?? '', states: [...states] })
    ready.value = true
  } catch (e) {
    error.value = e.message
  }
}
load()

// 닉네임을 바꿀 수 있으면 true
function doneNickname() {
  const nickname = nicknameInput.value.trim()
  if (nickname !== form.nickname && (!nickname || nickname.length > MAX_NICKNAME)) {
    showToast(`닉네임은 1자에서 ${MAX_NICKNAME}자까지 쓸 수 있어요.`)
    return false
  }
  form.nickname = nickname
  nicknameInput.value = null
  return true
}

function onNicknameEnter(event) {
  if (!event.isComposing) doneNickname() // 한글 조합 중에 누른 엔터는 무시
}

async function save() {
  if (saving.value || (nicknameInput.value !== null && !doneNickname())) return
  saving.value = true
  try {
    await saveMe({
      nickname: form.nickname === me.info.nickname ? null : form.nickname, // null이면 안 바꿈
      gender: form.gender,
      height: form.height === '' ? null : form.height,
      weight: form.weight === '' ? null : form.weight,
      states: form.states,
    })
    showToast('내 정보를 저장했어요.')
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
  <BaseModal label="내 정보" @close="emit('close')">
    <h2>내 정보</h2>
    <p v-if="error" class="notice">{{ error }}</p>
    <p v-else-if="!ready" class="notice">불러오는 중이에요…</p>
    <form v-else @submit.prevent="save">
      <div class="body">
        <div class="profile">
          <MemberAvatar :size="88" />
          <div v-if="nicknameInput === null" class="nickname">
            <div>
              <strong>{{ form.nickname }}</strong>
              <p>{{ email }} · 구글 계정</p>
            </div>
            <button type="button" @click="nicknameInput = form.nickname">닉네임 변경</button>
          </div>
          <div v-else class="nickname-edit">
            <div>
              <input v-model="nicknameInput" type="text" :maxlength="MAX_NICKNAME" aria-label="닉네임" @keydown.enter.prevent="onNicknameEnter">
              <button type="button" @click="doneNickname">완료</button>
            </div>
            <p>최대 {{ MAX_NICKNAME }}자까지 쓸 수 있어요.</p>
          </div>
        </div>

        <div role="radiogroup" aria-labelledby="gender-title">
          <span id="gender-title" class="title">성별</span>
          <div class="genders">
            <label v-for="gender in GENDERS" :key="gender.value"><input v-model="form.gender" type="radio" name="gender" class="sr-only" :value="gender.value">{{ gender.name }}</label>
          </div>
        </div>

        <div class="sizes">
          <label><span class="title">키</span><span class="number"><input v-model.number="form.height" type="number" min="50" max="250"><i>cm</i></span></label>
          <label><span class="title">몸무게</span><span class="number"><input v-model.number="form.weight" type="number" min="10" max="300"><i>kg</i></span></label>
        </div>

        <fieldset>
          <legend class="title">건강 상태 <span>· 해당하는 항목을 모두 골라 주세요</span></legend>
          <div v-for="(group, i) in STATE_GROUPS" :key="i" class="group">
            <label v-for="state in group" :key="state.id"><input v-model="form.states" type="checkbox" :value="state.id">{{ state.name }}</label>
          </div>
          <p>선택한 건강 상태는 영양제 분석과 AI 상담에서 주의 성분을 안내할 때 반영돼요.</p>
        </fieldset>
      </div>
      <div class="bottom">
        <button type="button" class="btn btn-outline" @click="emit('close')">취소</button>
        <button type="submit" class="btn btn-primary" :disabled="saving">저장</button>
      </div>
    </form>
  </BaseModal>
</template>

<style scoped>
h2 { padding: 26px 32px 18px; border-bottom: 1px solid #eef0f3; font-size: 22px; font-weight: 800; letter-spacing: -0.4px; }
form { display: flex; flex: 1; flex-direction: column; min-height: 0; }
.body { display: flex; flex: 1; flex-direction: column; gap: 24px; min-height: 0; overflow-y: auto; padding: 24px 32px 28px; scrollbar-width: thin; }
.body > * { flex: none; }
.title { display: block; margin-bottom: 8px; color: var(--text-2); font-size: 14px; font-weight: 700; }
.title span { color: var(--text-5); font-weight: 500; }

.profile { display: flex; align-items: center; gap: 20px; padding: 18px 20px; border: 1px solid #eef0f3; border-radius: 18px; }
.nickname { display: flex; flex: 1; align-items: center; justify-content: space-between; gap: 12px; min-width: 0; }
.nickname > div { min-width: 0; overflow-wrap: anywhere; }
.nickname strong { font-size: 20px; font-weight: 800; letter-spacing: -0.4px; }
.nickname p { margin-top: 4px; color: var(--text-5); font-size: 13px; }
.nickname button { flex: none; color: var(--text-4); font-size: 13px; font-weight: 500; text-decoration: underline; text-underline-offset: 3px; }
.nickname-edit { flex: 1; min-width: 0; }
.nickname-edit > div { display: flex; gap: 8px; }
.nickname-edit input { height: 44px; }
.nickname-edit button { flex: none; height: 44px; padding: 0 16px; border-radius: 12px; background: var(--text); color: #fff; font-size: 14px; font-weight: 700; }
.nickname-edit p { margin-top: 6px; color: var(--text-5); font-size: 12px; }

input[type='text'], input[type='number'] { width: 100%; min-width: 0; padding: 0 14px; border: 1px solid var(--line); border-radius: 12px; outline: none; font-size: 16px; }
input[type='text']:focus, input[type='number']:focus { border-color: var(--green-500); box-shadow: 0 0 0 3px rgba(16, 185, 129, 0.15); }

.genders { display: grid; grid-template-columns: 1fr 1fr; gap: 8px; padding: 4px; border-radius: 14px; background: var(--gray-bg); }
.genders label { position: relative; display: flex; align-items: center; justify-content: center; height: 42px; border-radius: 10px; color: var(--text-5); font-size: 15px; font-weight: 500; cursor: pointer; }
.genders label:has(:checked) { background: #fff; box-shadow: 0 1px 3px rgba(16, 24, 40, 0.12); color: var(--text); font-weight: 700; }
.genders label:has(:focus-visible), .group label:has(:focus-visible) { outline: 2px solid var(--green-500); }

.sizes { display: grid; grid-template-columns: 1fr 1fr; gap: 12px; }
.number { position: relative; display: block; }
.number input { height: 48px; padding-right: 48px; appearance: textfield; }
.number input::-webkit-inner-spin-button { display: none; }
.number i { position: absolute; top: 50%; right: 14px; color: var(--text-5); font-size: 15px; font-style: normal; transform: translateY(-50%); }

fieldset { min-width: 0; margin: 0; padding: 0; border: 0; }
legend { padding: 0; }
.group { display: grid; grid-template-columns: repeat(4, minmax(0, 1fr)); gap: 6px; margin-top: 4px; }
.group + .group { margin-top: 16px; }
.group label { display: flex; align-items: center; gap: 8px; height: 44px; padding: 0 12px; border-radius: 12px; background: #f7f8fa; color: var(--text-2); font-size: 14px; font-weight: 500; white-space: nowrap; cursor: pointer; }
.group label:has(:checked) { background: var(--green-50); color: #065f46; font-weight: 700; }
.group input { flex: none; width: 18px; height: 18px; margin: 0; border-radius: 50%; background: #d1d6db center / 12px no-repeat; appearance: none; outline: none; cursor: pointer; }
.group input { background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24' fill='none' stroke='%23fff' stroke-width='3.4' stroke-linecap='round' stroke-linejoin='round'%3E%3Cpath d='M5 12.5l4.5 4.5L19 7.5'/%3E%3C/svg%3E"); }
.group input:checked { background-color: var(--green-500); }
fieldset p { margin-top: 12px; color: var(--text-4); font-size: 13px; line-height: 1.6; word-break: keep-all; }

.bottom { display: flex; gap: 10px; padding: 16px 32px 24px; border-top: 1px solid var(--line-light); }
.bottom .btn { flex: 1; height: 52px; border-radius: 14px; font-size: 16px; }
.bottom .btn-primary { flex: 2; }

@media (max-width: 720px) {
  h2 { padding-inline: 20px; }
  .body { padding: 20px 16px; }
  .profile { flex-wrap: wrap; gap: 14px; padding: 16px 14px; }
  .nickname-edit { flex-basis: 100%; }
  .nickname { flex-direction: column; align-items: flex-start; gap: 8px; }
  .group { grid-template-columns: 1fr 1fr; }
  .bottom { padding: 14px 16px 16px; }
}
</style>
