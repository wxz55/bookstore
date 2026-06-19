<template>
  <el-card shadow="never">
    <el-tabs v-model="activeTab">
      <el-tab-pane label="借阅" name="borrow">
        <el-form :model="borrowForm" label-width="100px" class="borrow-form">
          <el-form-item label="选择图书">
            <el-select
              v-model="borrowForm.bookId"
              placeholder="请选择可借阅图书"
              filterable
              style="width: 360px"
            >
              <el-option
                v-for="book in rentableBooks"
                :key="book.id"
                :label="`${book.title}（可租: ${book.rentableStock}）`"
                :value="book.id"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="会员卡号">
            <el-input
              v-model="borrowForm.memberCardNo"
              placeholder="请输入会员卡号"
              style="width: 360px"
            />
          </el-form-item>
          <el-form-item>
            <el-button
              type="primary"
              :loading="borrowing"
              @click="handleBorrow"
            >
              确认借阅
            </el-button>
          </el-form-item>
        </el-form>
      </el-tab-pane>

      <el-tab-pane label="归还" name="return">
        <div class="toolbar">
          <el-button type="primary" :icon="Refresh" @click="loadActiveRentals">
            刷新
          </el-button>
        </div>
        <el-table v-loading="loading" :data="activeRentals" stripe border>
          <el-table-column prop="id" label="记录ID" width="90" />
          <el-table-column label="书名" min-width="160">
            <template #default="{ row }">
              {{ getBookTitle(row.bookId) }}
            </template>
          </el-table-column>
          <el-table-column prop="memberCardNo" label="会员卡号" width="140" />
          <el-table-column prop="borrowDate" label="借阅日期" width="120" />
          <el-table-column label="状态" width="100">
            <template #default>
              <el-tag type="warning">借出中</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="100" fixed="right">
            <template #default="{ row }">
              <el-button type="primary" link @click="handleReturn(row.id)">
                归还
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>
    </el-tabs>
  </el-card>
</template>

<script setup lang="ts">
import { computed, onMounted, reactive, ref } from 'vue'
import { Refresh } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getBooks } from '@/api/book'
import { borrowBook, getRentals, returnBook } from '@/api/rental'
import type { Book, RentalRecord } from '@/types'

const activeTab = ref('borrow')
const loading = ref(false)
const borrowing = ref(false)
const books = ref<Book[]>([])
const activeRentals = ref<RentalRecord[]>([])

const borrowForm = reactive({
  bookId: undefined as number | undefined,
  memberCardNo: '',
})

const rentableBooks = computed(() =>
  books.value.filter((b) => b.rentableStock > 0)
)

const bookMap = computed(() => {
  const map = new Map<number, Book>()
  books.value.forEach((b) => map.set(b.id, b))
  return map
})

function getBookTitle(bookId: number) {
  return bookMap.value.get(bookId)?.title ?? `图书 #${bookId}`
}

async function loadBooks() {
  try {
    books.value = await getBooks()
  } catch (e) {
    ElMessage.error(e instanceof Error ? e.message : '加载图书失败')
  }
}

async function loadActiveRentals() {
  loading.value = true
  try {
    activeRentals.value = await getRentals(0)
  } catch (e) {
    ElMessage.error(e instanceof Error ? e.message : '加载租赁记录失败')
  } finally {
    loading.value = false
  }
}

async function handleBorrow() {
  if (!borrowForm.bookId) {
    ElMessage.warning('请选择图书')
    return
  }
  if (!borrowForm.memberCardNo.trim()) {
    ElMessage.warning('请输入会员卡号')
    return
  }

  borrowing.value = true
  try {
    await borrowBook(borrowForm.bookId, borrowForm.memberCardNo.trim())
    ElMessage.success('借阅成功')
    borrowForm.bookId = undefined
    borrowForm.memberCardNo = ''
    await loadBooks()
    await loadActiveRentals()
    activeTab.value = 'return'
  } catch (e) {
    ElMessage.error(e instanceof Error ? e.message : '借阅失败')
  } finally {
    borrowing.value = false
  }
}

async function handleReturn(id: number) {
  await ElMessageBox.confirm('确认归还该图书？', '提示', { type: 'warning' })
  try {
    await returnBook(id)
    ElMessage.success('归还成功')
    await loadBooks()
    await loadActiveRentals()
  } catch (e) {
    ElMessage.error(e instanceof Error ? e.message : '归还失败')
  }
}

onMounted(async () => {
  await loadBooks()
  await loadActiveRentals()
})
</script>

<style scoped>
.borrow-form {
  max-width: 560px;
  padding-top: 16px;
}

.toolbar {
  margin-bottom: 16px;
}
</style>
