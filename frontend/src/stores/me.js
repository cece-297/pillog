import { reactive, watch } from 'vue'
import { getMyInfo, updateMyInfo } from '../api/members'
import { auth, saveNickname } from './auth'

// 서버에 저장된 내 정보. 아직 안 불러왔으면 null
export const me = reactive({ info: null })

function apply(memberId, info) {
  if (memberId !== auth.memberId) return // 응답을 기다리는 사이에 로그아웃함
  me.info = info
  saveNickname(info.nickname)
}

export async function loadMe() {
  const { memberId } = auth
  apply(memberId, await getMyInfo())
}

export async function saveMe(changes) {
  const { memberId } = auth
  apply(memberId, await updateMyInfo(changes))
}

// 로그인하거나 새로고침하면 불러옴. 실패하면 저장해 둔 닉네임을 그대로 보여줌
watch(() => auth.memberId, (memberId) => {
  me.info = null
  if (memberId !== null) loadMe().catch(() => {})
}, { immediate: true })
