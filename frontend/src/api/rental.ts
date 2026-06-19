import request from './request'
import type { RentalRecord } from '@/types'

export function getRentals(status?: number) {
  return request.get<unknown, RentalRecord[]>('/rentals', {
    params: status !== undefined ? { status } : undefined,
  })
}

export function borrowBook(bookId: number, memberCardNo: string) {
  return request.post<unknown, string>('/rentals/borrow', null, {
    params: { bookId, memberCardNo },
  })
}

export function returnBook(id: number) {
  return request.put<unknown, string>(`/rentals/return/${id}`)
}
