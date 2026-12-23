import { request, toQuery } from './http'

const base = (productId) => `/api/products/${productId}/reviews`

export const getReviews = (productId, sort) => request('GET', base(productId) + toQuery({ sort }))
export const getMyReviews = () => request('GET', '/members/me/reviews')
export const getReviewStatistic = (productId) => request('GET', `${base(productId)}/statistic`)
export const postReview = (productId, review) => request('POST', base(productId), review)
export const updateReview = (productId, reviewId, review) => request('PUT', `${base(productId)}/${reviewId}`, review)
export const deleteReview = (productId, reviewId) => request('DELETE', `${base(productId)}/${reviewId}`)
