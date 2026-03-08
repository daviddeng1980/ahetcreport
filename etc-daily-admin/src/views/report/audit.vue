<template>
  <div class="page-container">
    <div class="page-header">
      <h2>日报审核</h2>
    </div>
    
    <el-card>
      <!-- 搜索栏 -->
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="客服中心">
          <el-select v-model="searchForm.centerId" placeholder="选择客服中心" clearable>
            <el-option
              v-for="center in centerList"
              :key="center.id"
              :label="center.centerName"
              :value="center.id"
            />
          </el-select>
        </el-form-item>
        
        <el-form-item label="填报日期">
          <el-date-picker
            v-model="searchForm.dateRange"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="选择状态" clearable>
            <el-option label="草稿" :value="0" />
            <el-option label="已提交" :value="1" />
            <el-option label="审核中" :value="2" />
            <el-option label="已通过" :value="3" />
            <el-option label="已驳回" :value="4" />
          </el-select>
        </el-form-item>
        
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 数据表格 -->
      <el-table :data="tableData" v-loading="loading" border>
        <el-table-column prop="reportDate" label="填报日期" width="120" />
        <el-table-column prop="centerName" label="客服中心" width="150" />
        <el-table-column prop="workCount" label="上班人数" width="100" />
        <el-table-column prop="totalTraffic" label="总客流量" width="100" />
        
        <el-table-column prop="statusName" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ row.statusName }}</el-tag>
          </template>
        </el-table-column>
        
        <el-table-column prop="submitByName" label="提交人" width="120" />
        <el-table-column prop="submitTime" label="提交时间" width="180" />
        
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleView(row)">查看</el-button>
            <el-button 
              v-if="row.status === 1"
              type="success" 
              size="small" 
              @click="handleAudit(row, true)"
            >
              通过
            </el-button>
            <el-button 
              v-if="row.status === 1"
              type="danger" 
              size="small" 
              @click="handleAudit(row, false)"
            >
              驳回
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
        v-model:current-page="pageInfo.current"
        v-model:page-size="pageInfo.size"
        :total="pageInfo.total"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next, jumper"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </el-card>

    <!-- 审核对话框 -->
    <el-dialog v-model="auditDialogVisible" title="审核" width="500px">
      <el-form :model="auditForm">
        <el-form-item label="审核结果">
          <el-radio-group v-model="auditForm.approved">
            <el-radio :label="true">通过</el-radio>
            <el-radio :label="false">驳回</el-radio>
          </el-radio-group>
        </el-form-item>
        
        <el-form-item label="审核备注">
          <el-input
            v-model="auditForm.remark"
            type="textarea"
            :rows="3"
            placeholder="请输入审核备注"
          />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="auditDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmAudit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getCenterList } from '@/api/center'
import { getReportPage, auditReport } from '@/api/report'

const loading = ref(false)
const centerList = ref([])
const tableData = ref([])

const searchForm = reactive({
  centerId: null,
  dateRange: [],
  status: null
})

const pageInfo = reactive({
  current: 1,
  size: 10,
  total: 0
})

const auditDialogVisible = ref(false)
const auditForm = reactive({
  reportId: null,
  approved: true,
  remark: ''
})

const loadCenters = async () => {
  const res = await getCenterList()
  centerList.value = res
}

const loadData = async () => {
  loading.value = true
  try {
    const params = {
      current: pageInfo.current,
      size: pageInfo.size,
      centerId: searchForm.centerId,
      startDate: searchForm.dateRange?.[0],
      endDate: searchForm.dateRange?.[1],
      status: searchForm.status
    }
    const res = await getReportPage(params)
    tableData.value = res.records
    pageInfo.total = res.total
  } finally {
    loading.value = false
  }
}

const getStatusType = (status: number) => {
  const types: Record<number, string> = {
    0: 'info',
    1: 'warning',
    2: '',
    3: 'success',
    4: 'danger'
  }
  return types[status] || ''
}

const handleSearch = () => {
  pageInfo.current = 1
  loadData()
}

const handleReset = () => {
  searchForm.centerId = null
  searchForm.dateRange = []
  searchForm.status = null
  handleSearch()
}

const handleSizeChange = (val: number) => {
  pageInfo.size = val
  loadData()
}

const handleCurrentChange = (val: number) => {
  pageInfo.current = val
  loadData()
}

const handleView = (row: any) => {
  // 查看详情
}

const handleAudit = (row: any, approved: boolean) => {
  auditForm.reportId = row.id
  auditForm.approved = approved
  auditForm.remark = ''
  auditDialogVisible.value = true
}

const confirmAudit = async () => {
  await auditReport(auditForm)
  ElMessage.success('审核成功')
  auditDialogVisible.value = false
  loadData()
}

onMounted(() => {
  loadCenters()
  loadData()
})
</script>
