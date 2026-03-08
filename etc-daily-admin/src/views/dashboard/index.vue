<template>
  <div class="dashboard">
    <!-- 统计卡片 -->
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-icon" style="background: #409EFF;">
            <el-icon><Document /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ statistics.todayReportCount }}</div>
            <div class="stat-label">今日填报</div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-icon" style="background: #67C23A;">
            <el-icon><Check /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ statistics.approvedCount }}</div>
            <div class="stat-label">已通过</div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-icon" style="background: #E6A23C;">
            <el-icon><Timer /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ statistics.pendingCount }}</div>
            <div class="stat-label">待审核</div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-icon" style="background: #F56C6C;">
            <el-icon><OfficeBuilding /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ statistics.centerCount }}</div>
            <div class="stat-label">客服中心</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 快捷操作 -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card title="快捷操作">
          <div class="quick-actions">
            <el-button type="primary" @click="$router.push('/report/daily')">
              <el-icon><Edit /></el-icon>
              日报填报
            </el-button>
            
            <el-button type="success" @click="$router.push('/report/audit')">
              <el-icon><Stamp /></el-icon>
              日报审核
            </el-button>
            
            <el-button type="warning" @click="$router.push('/statistics/daily')">
              <el-icon><TrendCharts /></el-icon>
              数据统计
            </el-button>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="12">
        <el-card title="系统公告">
          <el-timeline>
            <el-timeline-item
              v-for="(notice, index) in notices"
              :key="index"
              :timestamp="notice.time"
            >
              {{ notice.content }}
            </el-timeline-item>
          </el-timeline>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'

const statistics = ref({
  todayReportCount: 12,
  approvedCount: 156,
  pendingCount: 8,
  centerCount: 16
})

const notices = ref([
  { time: '2024-01-15', content: '系统升级完成，新增数据导出功能' },
  { time: '2024-01-10', content: '请各位填报员及时提交日报数据' },
  { time: '2024-01-05', content: '新增月度统计报表功能' }
])

onMounted(() => {
  // 加载统计数据
})
</script>

<style scoped lang="scss">
.stat-card {
  display: flex;
  align-items: center;
  
  :deep(.el-card__body) {
    display: flex;
    align-items: center;
    width: 100%;
  }
  
  .stat-icon {
    width: 60px;
    height: 60px;
    border-radius: 8px;
    display: flex;
    align-items: center;
    justify-content: center;
    margin-right: 16px;
    
    .el-icon {
      font-size: 32px;
      color: #fff;
    }
  }
  
  .stat-info {
    .stat-value {
      font-size: 28px;
      font-weight: bold;
      color: #303133;
    }
    
    .stat-label {
      font-size: 14px;
      color: #909399;
      margin-top: 4px;
    }
  }
}

.quick-actions {
  display: flex;
  gap: 16px;
  
  .el-button {
    flex: 1;
    height: 60px;
    
    .el-icon {
      margin-right: 8px;
    }
  }
}
</style>
