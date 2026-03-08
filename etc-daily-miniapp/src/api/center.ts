import { get, post, put, del } from '@/utils/request'

export const getCenterList = () => {
  return get('/center/list')
}

export const getCenterById = (id: number) => {
  return get(`/center/${id}`)
}
