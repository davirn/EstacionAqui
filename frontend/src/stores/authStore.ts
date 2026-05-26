import { create } from 'zustand'
import { persist, createJSONStorage } from 'zustand/middleware'
import type { User } from '@/types'
import { authService } from '@/services'

interface AuthState {
  user: User | null; accessToken: string | null; isAuthenticated: boolean; isLoading: boolean;
  login: (email: string, password: string) => Promise<void>;
  register: (data: { name: string; email: string; password: string; phone?: string }) => Promise<void>;
  logout: () => void;
}

export const useAuthStore = create<AuthState>()(
  persist(
    (set) => ({
      user: null, accessToken: null, isAuthenticated: false, isLoading: false,
      login: async (email, password) => {
        set({ isLoading: true })
        try {
          const data = await authService.login({ email, password })
          localStorage.setItem('accessToken', data.accessToken)
          localStorage.setItem('refreshToken', data.refreshToken)
          set({ user: data.user, accessToken: data.accessToken, isAuthenticated: true })
        } finally { set({ isLoading: false }) }
      },
      register: async (form) => {
        set({ isLoading: true })
        try {
          const data = await authService.register({ ...form })
          localStorage.setItem('accessToken', data.accessToken)
          localStorage.setItem('refreshToken', data.refreshToken)
          set({ user: data.user, accessToken: data.accessToken, isAuthenticated: true })
        } finally { set({ isLoading: false }) }
      },
      logout: () => { authService.logout(); set({ user: null, accessToken: null, isAuthenticated: false }) },
    }),
    { name: 'estacionaqui-auth', storage: createJSONStorage(() => localStorage),
      partialize: (s) => ({ user: s.user, accessToken: s.accessToken, isAuthenticated: s.isAuthenticated }) }
  )
)
