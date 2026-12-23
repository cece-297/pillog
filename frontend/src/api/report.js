import { request } from './http'

export const getReport = () => request('GET', '/api/analysis/report')
