<template>
  <el-card shadow="never">
    <template #header>
      <div class="card-header">
        <span>图书管理</span>
        <el-button type="primary" :icon="Refresh" @click="loadBooks">刷新</el-button>
      </div>
    </template>

    <el-table v-loading="loading" :data="books" stripe border>
      <el-table-column prop="isbn" label="ISBN" width="140" />
      <el-table-column prop="title" label="书名" min-width="160" />
      <el-table-column prop="author" label="作者" width="120" />
      <el-table-column prop="price" label="售价" width="90">
        <template #default="{ row }">¥{{ row.price?.toFixed(2) }}</template>
      </el-table-column>
      <el-table-column prop="rentPrice" label="租价/天" width="90">
        <template #default="{ row }">¥{{ row.rentPrice?.toFixed(2) }}</template>
      </el-table-column>
      <el-table-column prop="totalStock" label="总库存" width="90" />
      <el-table-column prop="rentableStock" label="可租库存" width="100" />
      <el-table-column prop="lockedStock" label="锁定库存" width="100" />
      <el-table-column label="操作" width="100" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" link @click="openInbound(row)">入库</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>

  <el-dialog v-model="dialogVisible" title="图书入库" width="400px">
    <el-form label-width="80px">
      <el-form-item label="书名">
        <span>{{ currentBook?.title }}</span>
      </el-form-item>
      <el-form-item label="入库数量">
        <el-input-number v-model="quantity" :min="1" :max="9999" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" :loading="submitting" @click="handleInbound">
        确认入库
      </el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { Refresh } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { getBooks, inboundStock } from '@/api/book'
import type { Book } from '@/types'

const loading = ref(false)
const submitting = ref(false)
const books = ref<Book[]>([])
const dialogVisible = ref(false)
const currentBook = ref<Book | null>(null)
const quantity = ref(1)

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

function openInbound(book: Book) {
  currentBook.value = book
  quantity.value = 1
  dialogVisible.value = true
}

async function handleInbound() {
  if (!currentBook.value) return
  submitting.value = true
  try {
    await inboundStock(currentBook.value.id, quantity.value)
    ElMessage.success('入库成功')
    dialogVisible.value = false
    await loadBooks()
  } catch (e) {
    ElMessage.error(e instanceof Error ? e.message : '入库失败')
  } finally {
    submitting.value = false
  }
}

onMounted(loadBooks)
</script>

<style scoped>
.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}
</style>
