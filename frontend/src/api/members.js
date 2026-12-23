import { request } from './http'

const TAKING = '/members/me/takingList'

export const getTakingList = () => request('GET', TAKING)
export const addTaking = (productId) => request('POST', `${TAKING}/${productId}`, { isTaking: true })
export const updateTaking = (productId, isTaking) => request('PATCH', `${TAKING}/${productId}`, { isTaking })
export const deleteTaking = (productId) => request('DELETE', `${TAKING}/${productId}`)

export const getMyInfo = () => request('GET', '/members/me')
// 건강 상태(states)는 기존 상태를 전부 지우고 보낸 목록으로 바꿈
export const updateMyInfo = (info) => request('PATCH', '/members/me', info)
