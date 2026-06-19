import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '@/stores/auth'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/login',
      name: 'Login',
      component: () => import('@/views/LoginView.vue'),
      meta: { public: true },
    },
    {
      path: '/',
      component: () => import('@/layouts/MainLayout.vue'),
      redirect: '/books',
      children: [
        {
          path: 'books',
          name: 'Books',
          component: () => import('@/views/BookListView.vue'),
          meta: { title: '图书管理' },
        },
        {
          path: 'books/alert',
          name: 'StockAlert',
          component: () => import('@/views/StockAlertView.vue'),
          meta: { title: '库存预警' },
        },
        {
          path: 'sales/checkout',
          name: 'Checkout',
          component: () => import('@/views/CheckoutView.vue'),
          meta: { title: '收银结算' },
        },
        {
          path: 'rentals',
          name: 'Rentals',
          component: () => import('@/views/RentalView.vue'),
          meta: { title: '图书租赁' },
        },
        {
          path: 'reports/daily',
          name: 'DailyReport',
          component: () => import('@/views/DailyReportView.vue'),
          meta: { title: '经营日报' },
        },
      ],
    },
  ],
})

router.beforeEach((to) => {
  const authStore = useAuthStore()
  if (!to.meta.public && !authStore.isLoggedIn) {
    return '/login'
  }
  if (to.path === '/login' && authStore.isLoggedIn) {
    return '/'
  }
})

export default router
