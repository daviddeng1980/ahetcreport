import { get, post } from '@/utils/request'

export const login = (data: { username: string; password: string }) => {
  return post('/auth/login', data)
}

export const getUserInfo = () => {
  return get('/auth/info')
}
