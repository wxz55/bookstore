<template>
  <el-card shadow="never">
    <template #header>
      <div class="card-header">
        <span>库存预警（总库存 &lt; 10）</span>
        <el-button type="primary" :icon="Refresh" @click="loadAlerts">刷新</el-button>
      </div>
    </template>

    <el-empty v-if="!loading && alerts.length === 0" description="暂无预警" />

    <el-table v-else v-loading="loading" :data="alerts" stripe border>
      <el-table-column prop="isbn" label="ISBN" width="140" />
      <el-table-column prop="title" label="书名" min-width="160" />
      <el-table-column prop="author" label="作者" width="120" />
      <el-table-column prop="price" label="售价" width="90">
        <template #default="{ row }">¥{{ row.price?.toFixed(2) }}</template>
      </el-table-column>
      <el-table-column prop="totalStock" label="总库存" width="100">
        <template #default="{ row }">
          <el-tag type="danger">{{ row.totalStock }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="rentableStock" label="可租库存" width="100">
        <template #default="{ row }">
          <el-tag type="warning">{{ row.rentableStock }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="lockedStock" label="锁定库存" width="100" />
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { Refresh } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { getStockAlerts } from '@/api/book'
import type { Book } from '@/types'

const loading = ref(false)
const alerts = ref<Book[]>([])

async function loadAlerts() {
  loading.value = true
  try {
    alerts.value = await getStockAlerts()
  } catch (e) {
    ElMessage.error(e instanceof Error ? e.message : '加载失败')
  } finally {
    loading.value = false
  }
}

onMounted(loadAlerts)
</script>

<style scoped>
.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}
</style>
