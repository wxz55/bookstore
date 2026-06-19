<template>
  <el-row :gutter="16">
    <el-col :span="14">
      <el-card shadow="never">
        <template #header>
          <span>可选图书</span>
        </template>
        <el-table v-loading="loading" :data="availableBooks" stripe border max-height="520">
          <el-table-column prop="title" label="书名" min-width="140" />
          <el-table-column prop="author" label="作者" width="100" />
          <el-table-column prop="price" label="单价" width="90">
            <template #default="{ row }">¥{{ row.price?.toFixed(2) }}</template>
          </el-table-column>
          <el-table-column prop="totalStock" label="库存" width="80" />
          <el-table-column label="操作" width="100">
            <template #default="{ row }">
              <el-button type="primary" link @click="addToCart(row)">加入购物车</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </el-col>

    <el-col :span="10">
      <el-card shadow="never">
        <template #header>
          <span>购物车</span>
        </template>

        <el-table :data="cart" stripe border empty-text="购物车为空">
          <el-table-column prop="book.title" label="书名" min-width="120" />
          <el-table-column label="单价" width="90">
            <template #default="{ row }">¥{{ row.book.price?.toFixed(2) }}</template>
          </el-table-column>
          <el-table-column prop="quantity" label="数量" width="70" />
          <el-table-column label="小计" width="90">
            <template #default="{ row }">
              ¥{{ (row.book.price * row.quantity).toFixed(2) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" width="70">
            <template #default="{ $index }">
              <el-button type="danger" link @click="removeFromCart($index)">移除</el-button>
            </template>
          </el-table-column>
        </el-table>

        <div class="checkout-footer">
          <div class="total">合计：¥{{ totalAmount.toFixed(2) }}</div>
          <el-form label-width="80px" class="pay-form">
            <el-form-item label="支付方式">
              <el-select v-model="paymentMethod" placeholder="请选择">
                <el-option label="现金" value="CASH" />
                <el-option label="微信" value="WECHAT" />
                <el-option label="支付宝" value="ALIPAY" />
              </el-select>
            </el-form-item>
          </el-form>
          <el-button
            type="primary"
            size="large"
            :loading="submitting"
            :disabled="cart.length === 0"
            @click="handleCheckout"
          >
            结算
          </el-button>
        </div>
      </el-card>
    </el-col>
  </el-row>
</template>

<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getBooks } from '@/api/book'
import { checkout } from '@/api/sale'
import type { Book, CartItem } from '@/types'

const loading = ref(false)
const submitting = ref(false)
const books = ref<Book[]>([])
const cart = ref<CartItem[]>([])
const paymentMethod = ref('CASH')

const availableBooks = computed(() =>
  books.value.filter((b) => b.totalStock > 0)
)

const totalAmount = computed(() =>
  cart.value.reduce((sum, item) => sum + item.book.price * item.quantity, 0)
)

async function loadBooks() {
  loading.value = true
  try {
    books.value = await getBooks()
  } catch (e) {
    ElMessage.error(e instanceof Error ? e.message : '加载失败')
  } finally {
    loading.value = false
  }
}

function addToCart(book: Book) {
  const existing = cart.value.find((item) => item.book.id === book.id)
  if (existing) {
    ElMessage.warning('每种图书仅支持购买 1 本')
    return
  }
  cart.value.push({ book, quantity: 1 })
}

function removeFromCart(index: number) {
  cart.value.splice(index, 1)
}

async function handleCheckout() {
  if (cart.value.length === 0) return

  submitting.value = true
  try {
    const orderId = await checkout({
      bookIds: cart.value.map((item) => item.book.id),
      paymentMethod: paymentMethod.value,
    })
    await ElMessageBox.alert(`订单号：${orderId}`, '结算成功', { type: 'success' })
    cart.value = []
    await loadBooks()
  } catch (e) {
    ElMessage.error(e instanceof Error ? e.message : '结算失败')
  } finally {
    submitting.value = false
  }
}

onMounted(loadBooks)
</script>

<style scoped>
.checkout-footer {
  margin-top: 16px;
  padding-top: 16px;
  border-top: 1px solid #ebeef5;
}

.total {
  font-size: 18px;
  font-weight: 600;
  color: #f56c6c;
  margin-bottom: 16px;
}

.pay-form {
  margin-bottom: 16px;
}
</style>
