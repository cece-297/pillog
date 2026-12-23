import { request, toQuery } from './http'

export const searchProducts = (condition) => request('GET', `/api/products${toQuery(condition)}`)
export const getProduct = (productId) => request('GET', `/api/products/${productId}`)
