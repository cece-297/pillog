import { request } from './http'

export const sendChat = (chatRequest) => request('POST', '/chat', chatRequest)
