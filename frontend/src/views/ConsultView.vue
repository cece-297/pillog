<script setup>
import { nextTick, onBeforeUnmount, ref, watch } from 'vue'
import { sendChat } from '../api/chat'
import { auth } from '../stores/auth'
import { chat, newRoom } from '../stores/chat'
import { priceText } from '../format'
import ChatCaution from '../components/ChatCaution.vue'
import CompareToggle from '../components/CompareToggle.vue'
import PilliCharacter from '../components/PilliCharacter.vue'
import ProductDetailModal from '../components/ProductDetailModal.vue'
import StarRating from '../components/StarRating.vue'

const EXAMPLES = ['피로할 때 좋은 영양제 추천해줘', '비타민 C 제품 비교해서 추천해줘', '액상 제형만 보여줘']
const WAKE_MS = 1800 // 필리가 깨는 애니메이션 길이

// 백엔드 SafetyWarningDto.type -> 주의 종류 번호
const WARNING_TYPES = { CONDITION: 1, INTERACTION: 2, DUPLICATE: 3 }

if (!chat.current) newRoom()

const input = ref('')
const scroller = ref(null)
const selected = ref(null)
const phase = ref(chat.current.messages.length ? 'awake' : 'sleep')
let wakeTimer

function wakeUp() {
  if (phase.value !== 'sleep') return
  phase.value = 'wake'
  wakeTimer = setTimeout(() => { phase.value = 'awake' }, WAKE_MS)
}

function changeRoom(room) {
  clearTimeout(wakeTimer)
  if (room) chat.current = room
  else if (chat.current.messages.length) newRoom() // 빈 대화가 이미 열려 있으면 또 만들지 않음
  phase.value = chat.current.messages.length ? 'awake' : 'sleep'
}

// 경고는 "[주의 이름] 설명" 모양의 글자로 옴
function parseWarning({ type, message }) {
  const [, name, content] = message.match(/^\[(.+?)\] (.*)$/s) ?? [null, '주의', message]
  return { type: WARNING_TYPES[type], name, content }
}

// text: 직접 쓴 말, option: 필리가 준 선택지
async function send({ text = '', option = null }) {
  const room = chat.current // 답을 기다리는 동안 다른 대화로 옮겨도 원래 대화에 답이 붙게 함
  if (room.sending || (!text.trim() && !option)) return

  if (!room.messages.length) room.title = text.trim()
  room.messages.push({ from: 'me', text: option ?? text.trim() })
  room.sending = true
  input.value = ''
  wakeUp()

  try {
    const answer = await sendChat({
      sessionId: room.sessionId,
      message: text.trim(),
      selectedOptions: option ? [option] : [],
    })
    room.sessionId = answer.sessionId
    room.messages.push({ from: 'pilli', ...answer, warnings: answer.warnings.map(parseWarning) })
  } catch (e) {
    room.messages.push({ from: 'pilli', reply: e.message, error: true })
  } finally {
    room.sending = false
  }
}

function onEnter(event) {
  if (!event.isComposing) send({ text: input.value }) // 한글 조합 중 엔터로 두 번 보내지는 것 방지
}

const isLast = (index) => index === chat.current?.messages.length - 1

watch(() => [chat.current, chat.current?.messages.length], async () => {
  await nextTick()
  scroller.value?.lastElementChild.scrollIntoView() // 긴 답변도 첫 줄부터 보이게 함
}, { immediate: true })

onBeforeUnmount(() => clearTimeout(wakeTimer))
</script>

<template>
  <div v-if="chat.current" class="consult">
    <aside aria-label="필리와 대화 목록">
      <div class="pilli-box">
        <span class="pilli-circle"><PilliCharacter :phase="phase" class="pilli-small" /></span>
        <strong>필리</strong>
        <span class="job">영양제 상담사</span>
        <p>
          <svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="#059669" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M3.85 8.62a4 4 0 0 1 4.78-4.77 4 4 0 0 1 6.74 0 4 4 0 0 1 4.78 4.78 4 4 0 0 1 0 6.74 4 4 0 0 1-4.77 4.78 4 4 0 0 1-6.75 0 4 4 0 0 1-4.78-4.77 4 4 0 0 1 0-6.76Z" /><path d="m9 12 2 2 4-4" /></svg>
          <span>필리가 <b>복용 중인 영양제</b>와 <b>건강 상태</b>를 함께 확인하며 답해요.</span>
        </p>
      </div>
      <button type="button" class="btn btn-outline new-room" @click="changeRoom()">
        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="#059669" stroke-width="2.6" stroke-linecap="round" aria-hidden="true"><path d="M12 5v14M5 12h14" /></svg>새 대화
      </button>
      <nav aria-label="대화 목록">
        <p>대화 목록</p>
        <button v-for="(room, i) in chat.rooms" :key="i" type="button" :aria-current="room === chat.current" @click="changeRoom(room)">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M21 12a8 8 0 0 1-11.6 7.1L4 20l1-4.6A8 8 0 1 1 21 12z" /></svg>
          <span>{{ room.title }}</span>
        </button>
      </nav>
    </aside>

    <main>
      <div ref="scroller" class="messages" aria-live="polite">
        <div class="bubble pilli-says">안녕하세요, {{ auth.nickname }}님! 저는 영양제 친구 <b>필리</b>예요. 증상이나 궁금한 성분을 편하게 말씀해 주세요.</div>

        <template v-for="(message, i) in chat.current.messages" :key="i">
          <div v-if="message.from === 'me'" class="bubble mine">{{ message.text }}</div>
          <div v-else class="bubble pilli-says" :class="{ error: message.error }">
            <p class="reply">{{ message.reply }}</p>
            <div v-if="message.options?.length" class="options">
              <button v-for="option in message.options" :key="option" type="button" :disabled="!isLast(i) || chat.current.sending" @click="send({ option })">{{ option }}</button>
            </div>
            <ChatCaution v-for="warning in message.warnings" :key="warning.name + warning.content" v-bind="warning" />
            <div v-if="message.recommendProducts?.length" class="products">
              <div v-for="(card, order) in message.recommendProducts" :key="card.productId" class="product">
                <div class="row"><span class="tag">추천 {{ order + 1 }}</span><StarRating :rating="card.rating" :review-cnt="card.reviewCnt" /></div>
                <p class="brand">{{ card.brandName }}</p>
                <button type="button" class="name" @click="selected = card">{{ card.productName }}</button>
                <p class="nutrients">{{ card.nutrients }}</p>
                <div class="row bottom"><b>{{ priceText(card.price) }}</b><CompareToggle :card="card" /></div>
              </div>
            </div>
            <p v-if="message.references?.length" class="references">근거 자료 <span v-for="reference in message.references" :key="reference">{{ reference }}</span></p>
          </div>
        </template>

        <div v-if="chat.current.sending" class="bubble pilli-says waiting">필리가 답을 찾고 있어요…</div>
      </div>

      <div class="composer">
        <div v-if="!chat.current.messages.length" class="options">
          <button v-for="example in EXAMPLES" :key="example" type="button" @click="send({ text: example })">{{ example }}</button>
        </div>
        <form @submit.prevent>
          <input v-model="input" type="text" aria-label="필리에게 메시지" placeholder="증상이나 성분을 자유롭게 입력해 보세요" @keydown.enter="onEnter">
          <button type="button" aria-label="보내기" :disabled="!input.trim() || chat.current.sending" @click="send({ text: input })">
            <svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="#fff" stroke-width="2.4" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M12 19V5M5 12l7-7 7 7" /></svg>
          </button>
        </form>
        <p>필리의 답변은 참고용 정보이며 의학적 진단을 대신하지 않아요.</p>
      </div>
    </main>

    <ProductDetailModal v-if="selected" :card="selected" @close="selected = null" />
  </div>
</template>

<style scoped>
.consult { display: flex; height: calc(100dvh - 76px); background: linear-gradient(180deg, #70deb95c 0%, #c7fae95c 91%, #fff 100%); }
aside { display: flex; flex: 0 0 360px; flex-direction: column; min-width: 0; border-right: 1px solid #eef0f3; background: #fff; }
.pilli-box { display: flex; flex-direction: column; align-items: center; padding: 32px 24px 24px; border-bottom: 1px solid var(--line-light); }
.pilli-circle { display: flex; align-items: center; justify-content: center; width: 184px; height: 184px; margin-bottom: 12px; border-radius: 50%; background: var(--green-50); }
.pilli-small { width: 114px; height: 169px; }
.pilli-box strong { font-size: 18px; font-weight: 800; }
.job { margin-top: 2px; color: var(--green-700); font-size: 12px; font-weight: 700; }
.pilli-box p { display: flex; gap: 8px; margin-top: 14px; padding: 10px 12px; border-radius: 12px; background: var(--gray-bg); color: var(--text-3); font-size: 13px; line-height: 1.55; word-break: keep-all; }
.pilli-box p svg { flex: none; margin-top: 1px; }
.new-room { flex: none; margin: 24px 16px 4px; color: var(--text); }
nav { flex: 1; min-height: 0; overflow-y: auto; padding: 0 12px 16px; }
nav p { margin: 14px 12px 6px; color: var(--text-5); font-size: 12px; font-weight: 700; }
nav button { display: flex; align-items: center; gap: 10px; width: 100%; margin-bottom: 2px; padding: 10px 12px; border-radius: 10px; color: var(--text-3); font-size: 14px; text-align: left; }
nav button svg { flex: none; color: #b0b8c1; }
nav button span { min-width: 0; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
nav [aria-current='true'] { background: var(--green-50); color: var(--text); font-weight: 700; }
nav [aria-current='true'] svg { color: var(--green-600); }

main { display: flex; flex: 1; flex-direction: column; min-width: 0; }
.messages { display: flex; flex: 1; flex-direction: column; align-items: flex-start; gap: 22px; min-height: 0; overflow-y: auto; padding: 32px max(24px, calc(50% - 376px)) 24px; }
.bubble { position: relative; max-width: min(680px, 90%); padding: 16px 20px; font-size: 16px; line-height: 1.65; overflow-wrap: anywhere; }
.pilli-says { display: flow-root; border-radius: 0 20px 20px 20px; background: #fff; box-shadow: 0 2px 8px rgba(16, 24, 40, 0.11); }
.mine { align-self: flex-end; border-radius: 20px 0 20px 20px; background: var(--green-600); color: #fff; }
/* 말풍선 꼬리 */
.bubble::before { content: ''; position: absolute; top: 0; width: 12px; height: 16px; background: inherit; }
.pilli-says::before { left: -10px; clip-path: path('M12 0 H2 Q-0.5 0 1.2 1.8 Q7 8 12 15 Z'); }
.mine::before { right: -10px; clip-path: path('M0 0 H10 Q12.5 0 10.8 1.8 Q5 8 0 15 Z'); }
.reply { white-space: pre-line; }
.error { color: #b91c1c; }
.waiting { color: var(--text-4); }
.pilli-says > :not(:first-child):not(b) { margin-top: 12px; }

.options { display: flex; flex-wrap: wrap; gap: 8px; }
.options button { padding: 9px 14px; border: 1px solid var(--line); border-radius: 12px; background: #fff; color: var(--text-2); font-size: 14px; text-align: left; }
.options button:hover:enabled { border-color: var(--green-500); background: var(--green-50); }
.products { display: grid; grid-template-columns: repeat(auto-fit, minmax(230px, 1fr)); gap: 10px; }
.product { display: flex; flex-direction: column; gap: 4px; min-width: 0; padding: 14px; border: 1px solid var(--line); border-radius: 16px; font-size: 13px; }
.row { display: flex; align-items: center; justify-content: space-between; gap: 8px; }
.brand { margin-top: 4px; color: var(--text-4); font-size: 12px; }
.name { font-size: 15px; font-weight: 800; line-height: 1.4; text-align: left; }
.nutrients { display: -webkit-box; overflow: hidden; -webkit-box-orient: vertical; -webkit-line-clamp: 2; color: var(--text-3); }
.bottom { margin-top: auto; padding-top: 6px; }
.bottom b { font-size: 16px; }
.references { display: flex; flex-wrap: wrap; align-items: center; gap: 6px; color: var(--text-4); font-size: 13px; }
.references span { padding: 3px 8px; border-radius: 6px; background: var(--gray-bg); }

.composer { display: flex; flex-direction: column; gap: 10px; padding: 12px max(24px, calc(50% - 400px)) 24px; }
.composer form { display: flex; align-items: center; gap: 10px; padding: 8px 8px 8px 20px; border: 1px solid var(--line); border-radius: 20px; background: #fff; box-shadow: 0 3px 12px rgba(16, 24, 40, 0.13); }
.composer form:focus-within { border-color: var(--green-500); }
.composer input { flex: 1; min-width: 0; height: 44px; border: 0; background: none; font-size: 16px; outline: none; }
.composer form button { display: flex; align-items: center; justify-content: center; width: 48px; height: 48px; border-radius: 14px; background: var(--green-600); }
.composer p { color: var(--text-3); font-size: 12px; text-align: center; }

@media (max-width: 900px) {
  .consult { flex-direction: column; }
  aside { flex: none; flex-direction: row; align-items: center; border-right: 0; border-bottom: 1px solid #eef0f3; }
  .pilli-box { display: none; }
  .new-room { margin: 10px; }
  nav p { display: none; }
  nav { display: flex; gap: 4px; padding: 0 10px 0 0; overflow-x: auto; }
  nav button { flex: none; width: auto; max-width: 180px; margin: 0; }
}
</style>
