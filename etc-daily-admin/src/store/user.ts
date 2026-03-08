import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import type { UserInfo, LoginForm } from '@/types/user'
import { login, getUserInfo } from '@/api/auth'

export const useUserStore = defineStore('user', () => {
  // State
  const token = ref<string>(localStorage.getItem('token') || '')
  const userInfo = ref<UserInfo | null>(null)
  
  // Getters
  const isLoggedIn = computed(() => !!token.value)
  const username = computed(() => userInfo.value?.username || '')
  const realName = computed(() => userInfo.value?.realName || '')
  const avatar = computed(() => userInfo.value?.avatar || '')
  const roles = computed(() => userInfo.value?.roles || [])
  const permissions = computed(() => userInfo.value?.permissions || [])
  
  // Actions
  const setToken = (newToken: string) => {
    token.value = newToken
    localStorage.setItem('token', newToken)
  }
  
  const clearToken = () => {
    token.value = ''
    userInfo.value = null
    localStorage.removeItem('token')
  }
  
  const loginAction = async (form: LoginForm) => {
    const res = await login(form)
    setToken(res.token)
    userInfo.value = res.userInfo
    return res
  }
  
  const fetchUserInfo = async () => {
    const res = await getUserInfo()
    userInfo.value = res
    return res
  }
  
  const logout = () => {
    clearToken()
  }
  
  const hasPermission = (permission: string) => {
    return permissions.value.includes(permission)
  }
  
  const hasRole = (role: string) => {
    return roles.value.includes(role)
  }
  
  return {
    token,
    userInfo,
    isLoggedIn,
    username,
    realName,
    avatar,
    roles,
    permissions,
    setToken,
    clearToken,
    loginAction,
    fetchUserInfo,
    logout,
    hasPermission,
    hasRole
  }
})
