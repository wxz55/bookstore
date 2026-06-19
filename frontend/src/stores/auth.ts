import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { login as loginApi, logout as logoutApi } from '@/api/auth'
import type { LoginDTO } from '@/types'

export const useAuthStore = defineStore('auth', () => {
  const token = ref<string | null>(localStorage.getItem('token'))

  const isLoggedIn = computed(() => !!token.value)

  async function login(data: LoginDTO) {
    const result = await loginApi(data)
    token.value = result.token
    localStorage.setItem('token', result.token)
  }

  async function logout() {
    try {
      await logoutApi()
    } finally {
      token.value = null
      localStorage.removeItem('token')
    }
  }

  return { token, isLoggedIn, login, logout }
})
