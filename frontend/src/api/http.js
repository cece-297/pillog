import { auth, saveTokens, logout } from '../stores/auth'

export class ApiError extends Error {
  constructor(status, code, message) {
    super(message)
    this.status = status
    this.code = code
  }
}

const REFRESH_BEFORE_MS = 30 * 1000

async function send(method, path, body, token) {
  const headers = {}
  if (body !== undefined) headers['Content-Type'] = 'application/json'
  if (token) headers.Authorization = `Bearer ${token}`

  let response
  try {
    response = await fetch(path, {
      method,
      headers,
      body: body === undefined ? undefined : JSON.stringify(body),
    })
  } catch {
    throw new ApiError(0, 'NETWORK_ERROR', '서버에 연결할 수 없어요. 잠시 후 다시 시도해 주세요.')
  }

  const text = await response.text() // 리뷰 삭제처럼 본문이 빈 응답도 있어서 text로 먼저 받음
  let data = null
  try {
    data = text ? JSON.parse(text) : null
  } catch {
    // JSON이 아닌 응답은 아래에서 상태 코드로만 처리함
  }

  if (response.ok) return data

  // 500 메시지에는 서버 내부 내용이 섞여 있어서 화면에는 안 보여줌
  if (response.status >= 500 || !data?.message) {
    console.error(method, path, response.status, text)
    throw new ApiError(response.status, data?.code, '서버에서 문제가 생겼어요. 잠시 후 다시 시도해 주세요.')
  }
  throw new ApiError(response.status, data.code, data.message)
}

let refreshing = null

// 요청 여러 개가 동시에 만료돼도 재발급은 한 번만 함
function refreshTokens() {
  refreshing ??= send('POST', '/auth/refresh', { refreshToken: auth.refreshToken })
    .then(saveTokens)
    .catch((e) => {
      // 리프레시 토큰이 유효하지 않으면 400이 옴 -> 로그아웃. 서버가 잠깐 꺼진 거면 로그인은 유지함
      if (e.status >= 400 && e.status < 500) {
        logout()
        throw new ApiError(401, 'LOGIN_EXPIRED', '로그인이 만료됐어요. 다시 로그인해 주세요.')
      }
      throw e
    })
    .finally(() => {
      refreshing = null
    })
  return refreshing
}

export async function request(method, path, body) {
  if (!auth.accessToken) return send(method, path, body)

  // 만료된 토큰으로 제품을 조회하면 에러 없이 비회원 결과(주의 정보 없음)가 와서, 보내기 전에 미리 재발급함
  if (auth.accessExpiresAt - Date.now() < REFRESH_BEFORE_MS) await refreshTokens()

  try {
    return await send(method, path, body, auth.accessToken)
  } catch (e) {
    if (e.status !== 401) throw e
    await refreshTokens()
    return send(method, path, body, auth.accessToken)
  }
}

// { keyword: '비타민', shapes: [1, 2] } -> ?keyword=비타민&shapes=1&shapes=2 (빈 값은 뺌)
export function toQuery(params) {
  const query = new URLSearchParams()
  for (const [key, value] of Object.entries(params)) {
    for (const item of [value].flat()) {
      if (item !== null && item !== undefined && item !== '') query.append(key, item)
    }
  }
  const text = query.toString()
  return text ? `?${text}` : ''
}
