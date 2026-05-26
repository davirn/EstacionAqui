import { Clock, MapPin } from 'lucide-react'
import type { ParkingLot } from '@/types'
import { useNavigate } from 'react-router-dom'
import { clsx } from 'clsx'

interface Props { lot: ParkingLot; selected?: boolean; onClick?: () => void }

export default function ParkingLotCard({ lot, selected, onClick }: Props) {
  const navigate = useNavigate()
  const color = lot.availableSpots === 0 ? 'text-red-500' : lot.availableSpots <= 5 ? 'text-yellow-500' : 'text-green-500'
  return (
    <div onClick={onClick} className={clsx('p-4 cursor-pointer transition-colors hover:bg-blue-50', selected && 'bg-blue-50 border-l-4 border-blue-600')}>
      <div className="flex items-start justify-between gap-3">
        <div className="flex-1 min-w-0">
          <h3 className="font-semibold text-gray-900 truncate mb-1">{lot.name}</h3>
          <div className="flex items-center gap-1 text-gray-500 text-sm mb-2">
            <MapPin size={13} /><span className="truncate">{lot.address}</span>
            {lot.distanceKm && <span className="text-blue-600 shrink-0">• {lot.distanceKm.toFixed(1)} km</span>}
          </div>
          <div className="flex items-center gap-4 text-xs text-gray-500">
            {lot.openTime && <span className="flex items-center gap-1"><Clock size={12}/>{lot.openTime} - {lot.closeTime}</span>}
            <span className={clsx('font-medium', color)}>{lot.availableSpots} vagas</span>
          </div>
        </div>
        <div className="flex flex-col items-end gap-2 shrink-0">
          <div className="text-right">
            <p className="text-lg font-bold text-blue-600">R$ {lot.pricePerHour.toFixed(2)}</p>
            <p className="text-xs text-gray-400">/hora</p>
          </div>
          {lot.acceptsReservation && (
            <button onClick={(e) => { e.stopPropagation(); navigate(`/estacionamento/${lot.id}`) }}
              className="text-xs bg-blue-600 hover:bg-blue-700 text-white px-3 py-1.5 rounded-lg font-medium transition-colors">
              Reservar
            </button>
          )}
        </div>
      </div>
    </div>
  )
}
