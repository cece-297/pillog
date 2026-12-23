import { reactive, watch } from 'vue'
import { addWish, deleteWish, getWishList } from '../api/wishlist'
import { auth } from './auth'
import { showToast } from './toast'

// 찜한 ProductCard 목록. 아직 안 불러왔으면 null
export const wish = reactive({ items: null, error: '' })

// 로그인한 사람이 바뀌면 비움
watch(() => auth.memberId, () => Object.assign(wish, { items: null, error: '' }))

export async function loadWishList() {
  const { memberId } = auth
  if (memberId === null) return
  try {
    const items = await getWishList()
    if (memberId === auth.memberId) Object.assign(wish, { items, error: '' })
  } catch (e) {
    wish.error = e.message
  }
}

export function isWished(productId) {
  return wish.items?.some((item) => item.productId === productId) ?? false
}

export async function toggleWish(productId) {
  if (auth.memberId === null) {
    showToast('로그인하면 찜할 수 있어요.')
    return
  }
  const wished = isWished(productId)
  try {
    await (wished ? deleteWish(productId) : addWish(productId))
    await loadWishList()
    showToast(wished ? '찜을 해제했어요.' : '찜 목록에 추가했어요.')
  } catch (e) {
    showToast(e.message)
  }
}
