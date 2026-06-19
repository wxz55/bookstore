export interface Result<T> {
  code: number
  message: string
  data: T
}

export interface LoginDTO {
  username: string
  password: string
}

export interface Book {
  id: number
  isbn: string
  title: string
  author: string
  price: number
  rentPrice: number
  totalStock: number
  rentableStock: number
  lockedStock: number
}

export interface SaleDTO {
  bookIds: number[]
  paymentMethod: string
}

export interface RentalRecord {
  id: number
  bookId: number
  memberCardNo: string
  borrowDate: string
  returnDate: string | null
  fineAmount: number | null
  status: number
}

export interface DailyReport {
  date: string
  totalSales: number
  orderCount: number
}

export interface CartItem {
  book: Book
  quantity: number
}
