import api from './api'
import type { AuthResponse, LoginRequest, RegisterRequest, ParkingLot, ParkingSpot, Page, Reservation } from '@/types'

export const authService = {
  login: (data: LoginRequest) => api.post<AuthResponse>('/auth/login', data).then(r => r.data),
  register: (data: RegisterRequest) => api.post<AuthResponse>('/auth/register', data).then(r => r.data),
  forgotPassword: (email: string) => api.post('/auth/forgot-password', null, { params: { email } }),
  logout: () => { localStorage.removeItem('accessToken'); localStorage.removeItem('refreshToken') },
}

export const parkingLotService = {
  findAll: (params?: { latitude?: number; longitude?: number; radiusKm?: number; page?: number; size?: number }) =>
    api.get<Page<ParkingLot>>('/parking-lots', { params }).then(r => r.data),
  findById: (id: string) => api.get<ParkingLot>(`/parking-lots/${id}`).then(r => r.data),
  getSpots: (id: string) => api.get<ParkingSpot[]>(`/parking-lots/${id}/spots`).then(r => r.data),
}

export const reservationService = {
  create: (data: object) => api.post<Reservation>('/reservations', data).then(r => r.data),
  findAll: (params?: object) => api.get<Page<Reservation>>('/reservations', { params }).then(r => r.data),
  findById: (id: string) => api.get<Reservation>(`/reservations/${id}`).then(r => r.data),
  cancel: (id: string, reason?: string) => api.patch<Reservation>(`/reservations/${id}/cancel`, null, { params: { reason } }).then(r => r.data),
  checkin: (id: string) => api.patch<Reservation>(`/reservations/${id}/checkin`).then(r => r.data),
  checkout: (id: string) => api.patch<Reservation>(`/reservations/${id}/checkout`).then(r => r.data),
}
