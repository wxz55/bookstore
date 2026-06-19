import request from './request'
import type { LoginDTO } from '@/types'

export function login(data: LoginDTO) {
  return request.post<unknown, { token: string }>('/auth/login', data)
}

export function logout() {
  return request.post<unknown, null>('/auth/logout')
}
