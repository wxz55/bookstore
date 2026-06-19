<template>
  <el-card shadow="never" v-loading="loading">
    <template #header>
      <div class="card-header">
        <span>经营日报</span>
        <el-button type="primary" :icon="Refresh" @click="loadReport">刷新</el-button>
      </div>
    </template>

    <el-row v-if="report" :gutter="24">
      <el-col :span="8">
        <el-statistic title="日期" :value="report.date" />
      </el-col>
      <el-col :span="8">
        <el-statistic title="总销售额" :precision="2" prefix="¥">
          <template #default>
            <span class="stat-value">¥{{ report.totalSales.toFixed(2) }}</span>
          </template>
        </el-statistic>
      </el-col>
      <el-col :span="8">
        <el-statistic title="订单数" :value="report.orderCount">
          <template #suffix>单</template>
        </el-statistic>
      </el-col>
    </el-row>

    <el-empty v-else-if="!loading" description="暂无数据" />
  </el-card>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { Refresh } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { getDailyReport } from '@/api/report'
import type { DailyReport } from '@/types'

const loading = ref(false)
const report = ref<DailyReport | null>(null)

async function loadReport() {
  loading.value = true
  try {
    report.value = await getDailyReport()
  } catch (e) {
    ElMessage.error(e instanceof Error ? e.message : '加载失败')
  } finally {
    loading.value = false
  }
}

onMounted(loadReport)
</script>

<style scoped>
.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.stat-value {
  font-size: 28px;
  font-weight: 600;
  color: #409eff;
}
</style>
