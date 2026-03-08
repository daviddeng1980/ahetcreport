import request from '@/utils/request'
import type { LoginForm, LoginResult, UserInfo } from '@/types/user'

export const login = (data: LoginForm): Promise<LoginResult> => {
  return request.post('/auth/login', data)
}

export const logout = (): Promise<void> => {
  return request.post('/auth/logout')
}

export const getUserInfo = (): Promise<UserInfo> => {
  return request.get('/auth/info')
}
