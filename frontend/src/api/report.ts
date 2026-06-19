import request from './request'
import type { DailyReport } from '@/types'

export function getDailyReport() {
  return request.get<unknown, DailyReport>('/reports/daily')
}
