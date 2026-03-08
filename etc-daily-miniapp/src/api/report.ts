import { get, post, put, del } from '@/utils/request'

export const getReportPage = (params: any) => {
  return get('/report/page', params)
}

export const getReportById = (id: number) => {
  return get(`/report/${id}`)
}

export const saveReport = (data: any) => {
  return post('/report', data)
}

export const submitReport = (id: number) => {
  return post(`/report/${id}/submit`)
}
