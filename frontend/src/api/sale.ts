import request from './request'
import type { SaleDTO } from '@/types'

export function checkout(data: SaleDTO) {
  return request.post<unknown, string>('/sales/checkout', data)
}
