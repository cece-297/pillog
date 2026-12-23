import { reactive } from 'vue'

const KEY = 'pillog.auth'
const LOGGED_OUT = {
  accessToken: null,
  refreshToken: null,
  accessExpiresAt: 0,
  memberId: null,
  nickname: '',
  picture: '',
}

export const auth = reactive({ ...LOGGED_OUT, ...JSON.parse(localStorage.getItem(KEY)) })

function save() {
  localStorage.setItem(KEY, JSON.stringify(auth))
}

// JWT 가운데 부분(내용)만 꺼냄. 서명 검증은 백엔드가 함
function decodeJwt(token) {
  const base64 = token.split('.')[1].replace(/-/g, '+').replace(/_/g, '/')
  const bytes = Uint8Array.from(atob(base64), (c) => c.charCodeAt(0))
  return JSON.parse(new TextDecoder().decode(bytes))
}

export function saveTokens({ accessToken, refreshToken, memberId }) {
  const { exp } = decodeJwt(accessToken)
  Object.assign(auth, { accessToken, refreshToken, memberId, accessExpiresAt: exp * 1000 })
  save()
}

// 로그인 직후에는 구글 토큰의 이름과 사진을 쓰고, 닉네임은 내 정보를 불러오면 서버 값으로 바뀜 (stores/me.js)
export function saveProfile(googleIdToken) {
  const { name, email, picture } = decodeJwt(googleIdToken)
  auth.nickname = name || email.split('@')[0]
  auth.picture = picture ?? ''
  save()
}

export function saveNickname(nickname) {
  auth.nickname = nickname
  save()
}

export function logout() {
  Object.assign(auth, LOGGED_OUT)
  localStorage.removeItem(KEY)
}
