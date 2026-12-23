import { reactive, watch } from 'vue'
import { auth } from './auth'

// 지난 대화 조회 API가 없어서 화면에만 들고 있음 (새로고침하면 사라짐)
export const chat = reactive({ rooms: [], current: null })

// sessionId는 첫 답변이 올 때 백엔드가 정해줌
export function newRoom() {
  chat.rooms.unshift({ sessionId: null, title: '새 대화', messages: [], sending: false })
  chat.current = chat.rooms[0]
}

watch(() => auth.memberId, () => {
  chat.rooms = []
  chat.current = null
})
