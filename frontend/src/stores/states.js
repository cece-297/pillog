// 건강 상태는 저장(PUT) API만 있고 조회 API가 없어서, 마지막으로 저장한 값을 브라우저에 같이 적어둠
const key = (memberId) => `pillog.states.${memberId}`

// 이 브라우저에서 저장한 적이 없으면 null
export function loadStates(memberId) {
  return JSON.parse(localStorage.getItem(key(memberId)))
}

export function saveStates(memberId, states) {
  localStorage.setItem(key(memberId), JSON.stringify(states))
}
