export type UserRole = 'DRIVER' | 'OPERATOR' | 'ADMIN'
export type SpotStatus = 'AVAILABLE' | 'OCCUPIED' | 'RESERVED' | 'MAINTENANCE'
export type SpotType = 'STANDARD' | 'DISABLED' | 'ELECTRIC' | 'MOTORCYCLE' | 'VIP' | 'LARGE'
export type ReservationStatus = 'PENDING' | 'CONFIRMED' | 'CHECKED_IN' | 'CHECKED_OUT' | 'CANCELLED' | 'EXPIRED'
export type PaymentMethod = 'CREDIT_CARD' | 'DEBIT_CARD' | 'PIX' | 'DIGITAL_WALLET' | 'CASH'

export interface User { id: string; name: string; email: string; phone?: string; role: UserRole; emailVerified: boolean }
export interface AuthResponse { accessToken: string; refreshToken: string; tokenType: string; expiresIn: number; user: User }
export interface LoginRequest { email: string; password: string }
export interface RegisterRequest { name: string; email: string; password: string; phone?: string; cpf?: string }

export interface ParkingLot {
  id: string; name: string; address: string; city: string; state: string;
  latitude: number; longitude: number; pricePerHour: number; pricePerDay?: number;
  openTime?: string; closeTime?: string; totalSpots: number; availableSpots: number;
  status: string; description?: string; phoneContact?: string;
  acceptsReservation: boolean; distanceKm?: number;
}

export interface ParkingSpot { id: string; code: string; type: SpotType; status: SpotStatus; floorLevel: number; covered: boolean }

export interface Reservation {
  id: string; spotId: string; spotCode: string; parkingLotName: string;
  parkingLotAddress: string; startTime: string; endTime?: string;
  checkinTime?: string; checkoutTime?: string; estimatedPrice: number;
  finalPrice?: number; status: ReservationStatus; qrCode?: string; createdAt: string;
}

export interface Vehicle { id: string; plate: string; model: string; brand: string; color?: string; type: string; defaultVehicle: boolean }
export interface Page<T> { content: T[]; totalElements: number; totalPages: number; size: number; number: number }
export interface ApiError { status: number; message: string; timestamp: string; errors?: Record<string, string> }
