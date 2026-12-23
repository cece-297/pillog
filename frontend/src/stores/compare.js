import { reactive, watch } from 'vue'
import { auth } from './auth'
import { showToast } from './toast'

const KEY = 'pillog.compare'
const MAX = 4

// 담은 ProductCard 목록
export const compare = reactive({ items: JSON.parse(localStorage.getItem(KEY)) ?? [] })

watch(compare, () => localStorage.setItem(KEY, JSON.stringify(compare.items)))

// 카드에 회원별 주의 정보가 들어 있어서 로그인한 사람이 바뀌면 비움
watch(() => auth.memberId, () => { compare.items = [] })

export function isCompared(productId) {
  return compare.items.some((item) => item.productId === productId)
}

export function removeCompare(productId) {
  compare.items = compare.items.filter((item) => item.productId !== productId)
}

export function toggleCompare(card) {
  if (isCompared(card.productId)) {
    removeCompare(card.productId)
  } else if (compare.items.length >= MAX) {
    showToast(`비교는 최대 ${MAX}개까지 담을 수 있어요.`)
  } else {
    compare.items.push(card)
  }
}
