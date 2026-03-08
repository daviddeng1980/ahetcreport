import request from '@/utils/request'

export const getReportPage = (params: any) => {
  return request.get('/report/page', { params })
}

export const getReportById = (id: number) => {
  return request.get(`/report/${id}`)
}

export const getReportByDate = (date: string, centerId: number) => {
  return request.get('/report/by-date', { params: { date, centerId } })
}

export const saveReport = (data: any) => {
  return request.post('/report', data)
}

export const updateReport = (id: number, data: any) => {
  return request.put(`/report/${id}`, data)
}

export const submitReport = (id: number) => {
  return request.post(`/report/${id}/submit`)
}

export const auditReport = (data: any) => {
  return request.post('/report/audit', data)
}

export const deleteReport = (id: number) => {
  return request.delete(`/report/${id}`)
}

export const getMonthlyStatistics = (year: number) => {
  return request.get('/report/statistics/monthly', { params: { year } })
}

export const getCenterComparison = (year: number, month: number) => {
  return request.get('/report/statistics/center-comparison', { params: { year, month } })
}
