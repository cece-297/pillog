<script setup>
import { computed, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { deleteTaking, getTakingList, updateTaking } from '../api/members'
import { auth, logout } from '../stores/auth'
import { settings } from '../stores/settings'
import { loadStates } from '../stores/states'
import { showToast } from '../stores/toast'
import { STATE_GROUPS } from '../constants'
import CautionBadge from '../components/CautionBadge.vue'
import HealthModal from '../components/HealthModal.vue'
import MemberAvatar from '../components/MemberAvatar.vue'
import ProductDetailModal from '../components/ProductDetailModal.vue'
import ProductImage from '../components/ProductImage.vue'
import ToggleSwitch from '../components/ToggleSwitch.vue'

const route = useRoute()
const router = useRouter()

const list = ref(null) // { takingProducts, stoppedProducts }
const error = ref('')
const tab = ref('taking')
const deleteMode = ref(false)
const busyId = ref(null) // 요청을 보내는 중인 제품
const selected = ref(null)
const healthOpen = ref(route.query.health === '1')
const states = ref(loadStates(auth.memberId) ?? [])

const stateNames = computed(() => STATE_GROUPS.flat().filter((state) => states.value.includes(state.id)).map((state) => state.name))
const shown = computed(() => (tab.value === 'taking' ? list.value.takingProducts : list.value.stoppedProducts))

async function load() {
  try {
    list.value = await getTakingList()
  } catch (e) {
    error.value = e.message
  }
}
load()

// 상태를 바꾸면 날짜와 주의가 같이 바뀌어서 목록을 다시 불러옴
async function change(product, apiCall, message) {
  busyId.value = product.productId
  try {
    await apiCall()
    await load()
    showToast(message)
  } catch (e) {
    showToast(e.message)
  } finally {
    busyId.value = null
  }
}

function toggle(product) {
  const isTaking = !product.isTaking
  change(product, () => updateTaking(product.productId, isTaking), isTaking ? '복용 중으로 바꿨어요.' : '복용 중단으로 바꿨어요.')
}

function remove(product) {
  change(product, () => deleteTaking(product.productId), '내 영양제에서 삭제했어요.')
}

function closeHealth() {
  healthOpen.value = false
  if (route.query.health) router.replace('/mypage')
}

function onHealthSaved() {
  states.value = loadStates(auth.memberId)
  load() // 건강 상태에 따라 주의가 달라짐
}
</script>

<template>
  <main class="page">
    <section class="panel profile" aria-label="프로필">
      <MemberAvatar :size="96" />
      <div class="profile-text">
        <h1>{{ auth.nickname }}<span>님</span></h1>
        <div class="states"><span v-for="name in stateNames" :key="name">{{ name }}</span></div>
      </div>
      <div class="profile-buttons">
        <button type="button" class="btn btn-soft" @click="healthOpen = true">건강 상태 수정</button>
        <button type="button" class="btn btn-outline" @click="logout">로그아웃</button>
      </div>
    </section>

    <section class="panel" aria-labelledby="taking-title">
      <div class="head">
        <h2 id="taking-title">내 영양제</h2>
        <RouterLink to="/explore" class="btn btn-primary">+ 추가</RouterLink>
        <button type="button" class="btn btn-outline" :aria-pressed="deleteMode" @click="deleteMode = !deleteMode">{{ deleteMode ? '완료' : '삭제' }}</button>
      </div>

      <p v-if="error" class="notice">{{ error }}</p>
      <p v-else-if="!list" class="notice">불러오는 중이에요…</p>
      <template v-else>
        <div role="tablist" class="tabs">
          <button type="button" role="tab" :aria-selected="tab === 'taking'" @click="tab = 'taking'">복용 중 <span>{{ list.takingProducts.length }}</span></button>
          <button type="button" role="tab" :aria-selected="tab === 'stopped'" @click="tab = 'stopped'">복용 중단 <span>{{ list.stoppedProducts.length }}</span></button>
        </div>
        <p v-if="!shown.length" class="notice">{{ tab === 'taking' ? '복용 중인 영양제가 없어요.' : '복용을 중단한 영양제가 없어요.' }}</p>
        <ul>
          <li v-for="product in shown" :key="product.productId" :class="{ stopped: !product.isTaking }">
            <ProductImage :src="product.image" :size="56" />
            <div class="product">
              <p class="brand">{{ product.brandName }}</p>
              <div class="name">
                <button type="button" @click="selected = product">{{ product.productName }}</button>
                <CautionBadge v-if="product.cautions" :cautions="product.cautions" />
              </div>
              <p class="nutrients">{{ product.nutrients }}</p>
            </div>
            <div class="control">
              <button v-if="deleteMode" type="button" class="delete" :disabled="busyId === product.productId" :aria-label="`${product.productName} 삭제`" @click="remove(product)">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M4 7h16M10 11v6M14 11v6M6 7l1 13h10l1-13M9 7V4h6v3" /></svg>삭제
              </button>
              <div v-else class="switch">
                <b v-if="!product.isTaking">중단</b>
                <ToggleSwitch :model-value="product.isTaking" :disabled="busyId === product.productId" :label="`${product.productName} 복용 중`" @update:model-value="toggle(product)" />
              </div>
              <span>{{ product.isTaking ? `${product.startAt} 시작` : `${product.startAt} ~ ${product.endAt ?? ''}` }}</span>
            </div>
          </li>
        </ul>
      </template>
    </section>

    <section class="panel" aria-labelledby="settings-title">
      <h2 id="settings-title">설정</h2>
      <div class="setting">
        <div>
          <strong>애니메이션</strong> <span class="state" :class="{ on: settings.animation }">{{ settings.animation ? '켜짐' : '꺼짐' }}</span>
          <p>필리가 눈을 깜빡이고 고개를 돌리거나 때론 잠을 자요.</p>
        </div>
        <ToggleSwitch v-model="settings.animation" label="애니메이션" />
      </div>
    </section>

    <HealthModal v-if="healthOpen" @close="closeHealth" @saved="onHealthSaved" />
    <ProductDetailModal v-if="selected" :card="selected" @close="selected = null" />
  </main>
</template>

<style scoped>
.page { display: flex; flex-direction: column; gap: 24px; }
.panel { padding: 28px; }
.profile { display: flex; flex-wrap: wrap; align-items: center; gap: 20px 28px; }
.profile-text { flex: 1 1 200px; }
.profile-buttons { display: flex; gap: 8px; }
h1 { font-size: 22px; font-weight: 800; letter-spacing: -0.4px; }
h1 span { color: var(--text-3); font-weight: 500; }
.states { display: flex; flex-wrap: wrap; gap: 6px; margin-top: 10px; }
.states span { padding: 5px 10px; border-radius: 8px; background: #fef2f2; color: #b91c1c; font-size: 14px; font-weight: 700; }

.head { display: flex; align-items: center; gap: 8px; margin-bottom: 16px; }
h2 { margin-right: auto; font-size: 20px; font-weight: 800; }
.tabs { display: flex; gap: 20px; border-bottom: 1px solid #eef0f3; }
.tabs button { height: 44px; margin-bottom: -1px; border-bottom: 2px solid transparent; color: var(--text-4); font-size: 16px; font-weight: 500; }
.tabs button[aria-selected='true'] { border-color: var(--text); color: var(--text); font-weight: 700; }
.tabs span { font-size: 13px; font-weight: 700; }
.tabs [aria-selected='true'] span { color: var(--green-700); }

li { display: flex; flex-wrap: wrap; align-items: center; gap: 12px 16px; padding: 18px 4px; border-bottom: 1px solid var(--line-light); color: var(--text-3); font-size: 14px; }
.stopped .image, .stopped .product { opacity: 0.65; }
.product { flex: 1 1 200px; min-width: 0; }
.brand { font-size: 13px; }
.name { display: flex; flex-direction: column; align-items: flex-start; gap: 4px; color: var(--text); font-size: 17px; }
.name button { font-weight: 700; text-align: left; }
.nutrients { margin-top: 4px; line-height: 1.5; }
.control { display: flex; flex-direction: column; align-items: flex-end; gap: 14px; margin-left: auto; font-size: 13px; }
.switch { display: flex; align-items: center; gap: 8px; }
.switch b { color: var(--text-5); }
.delete { display: flex; align-items: center; gap: 4px; height: 32px; padding: 0 12px; border-radius: 8px; background: #fef2f2; color: #dc2626; font-weight: 700; }

.setting { display: flex; align-items: center; justify-content: space-between; gap: 24px; margin-top: 16px; padding-top: 18px; border-top: 1px solid #eef0f3; }
.state { margin-left: 4px; color: var(--text-5); font-size: 13px; font-weight: 700; }
.state.on { color: var(--green-700); }
.setting p { margin-top: 6px; color: var(--text-3); font-size: 14px; line-height: 1.6; }

@media (max-width: 720px) {
  .panel { padding: 20px; }
}
</style>
