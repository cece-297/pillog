import { request } from './http'

export const login = (idToken) => request('POST', '/auth/login', { idToken })
