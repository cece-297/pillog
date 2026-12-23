import { request } from './http'

export const getWishList = () => request('GET', '/members/me/wishlist')
export const addWish = (productId) => request('POST', `/api/products/${productId}/wishlist`)
export const deleteWish = (productId) => request('DELETE', `/api/products/${productId}/wishlist`)
