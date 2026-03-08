import request from '@/utils/request'

export const getCenterPage = (params: any) => {
  return request.get('/center/page', { params })
}

export const getCenterList = (city?: string) => {
  return request.get('/center/list', { params: { city } })
}

export const getCenterById = (id: number) => {
  return request.get(`/center/${id}`)
}

export const createCenter = (data: any) => {
  return request.post('/center', data)
}

export const updateCenter = (id: number, data: any) => {
  return request.put(`/center/${id}`, data)
}

export const deleteCenter = (id: number) => {
  return request.delete(`/center/${id}`)
}

export const updateCenterStatus = (id: number, status: number) => {
  return request.put(`/center/${id}/status`, null, { params: { status } })
}
