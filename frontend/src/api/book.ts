import request from './request'
import type { Book } from '@/types'

export function getBooks() {
  return request.get<unknown, Book[]>('/books')
}

export function getStockAlerts() {
  return request.get<unknown, Book[]>('/books/alert')
}

export function inboundStock(bookId: number, quantity: number) {
  return request.put<unknown, string>('/books/stock/in', null, {
    params: { bookId, quantity },
  })
}
