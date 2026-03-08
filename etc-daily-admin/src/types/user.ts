export interface LoginForm {
  username: string
  password: string
}

export interface UserInfo {
  id: number
  username: string
  realName: string
  avatar: string
  roles: string[]
  menus: Menu[]
  permissions: string[]
}

export interface Menu {
  id: number
  parentId: number
  menuName: string
  menuType: number
  icon: string
  path: string
  component: string
  permission: string
  sortOrder: number
  children?: Menu[]
}

export interface LoginResult {
  token: string
  tokenType: string
  expiresIn: number
  userInfo: UserInfo
}
