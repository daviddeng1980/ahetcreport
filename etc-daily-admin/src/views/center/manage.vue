<template>
  <div class="page-container">
    <div class="page-header">
      <h2>客服中心管理</h2>
      <el-button type="primary" @click="handleAdd">新增中心</el-button>
    </div>
    
    <el-card>
      <!-- 搜索栏 -->
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="关键词">
          <el-input v-model="searchForm.keyword" placeholder="中心编码/名称" clearable />
        </el-form-item>
        
        <el-form-item label="城市">
          <el-select v-model="searchForm.city" placeholder="选择城市" clearable>
            <el-option label="合肥市" value="合肥市" />
            <el-option label="芜湖市" value="芜湖市" />
            <el-option label="蚌埠市" value="蚌埠市" />
          </el-select>
        </el-form-item>
        
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 数据表格 -->
      <el-table :data="tableData" v-loading="loading" border>
        <el-table-column prop="centerCode" label="中心编码" width="120" />
        <el-table-column prop="centerName" label="中心名称" width="150" />
        <el-table-column prop="city" label="城市" width="100" />
        <el-table-column prop="district" label="区县" width="100" />
        <el-table-column prop="address" label="详细地址" show-overflow-tooltip />
        <el-table-column prop="contactPerson" label="联系人" width="100" />
        <el-table-column prop="contactPhone" label="联系电话" width="130" />
        
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'">
              {{ row.status === 1 ? '启用' : '停用' }}
            </el-tag>
          </template>
        </el-table-column>
        
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button 
              :type="row.status === 1 ? 'danger' : 'success'" 
              size="small" 
              @click="handleToggleStatus(row)"
            >
              {{ row.status === 1 ? '停用' : '启用' }}
            </el-button>
            <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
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

    <!-- 编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="中心编码" prop="centerCode">
          <el-input v-model="form.centerCode" placeholder="请输入中心编码" />
        </el-form-item>
        
        <el-form-item label="中心名称" prop="centerName">
          <el-input v-model="form.centerName" placeholder="请输入中心名称" />
        </el-form-item>
        
        <el-form-item label="省份" prop="province">
          <el-input v-model="form.province" placeholder="请输入省份" />
        </el-form-item>
        
        <el-form-item label="城市" prop="city">
          <el-input v-model="form.city" placeholder="请输入城市" />
        </el-form-item>
        
        <el-form-item label="区县" prop="district">
          <el-input v-model="form.district" placeholder="请输入区县" />
        </el-form-item>
        
        <el-form-item label="详细地址" prop="address">
          <el-input v-model="form.address" placeholder="请输入详细地址" />
        </el-form-item>
        
        <el-form-item label="联系人" prop="contactPerson">
          <el-input v-model="form.contactPerson" placeholder="请输入联系人" />
        </el-form-item>
        
        <el-form-item label="联系电话" prop="contactPhone">
          <el-input v-model="form.contactPhone" placeholder="请输入联系电话" />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'
import { getCenterPage, createCenter, updateCenter, deleteCenter, updateCenterStatus } from '@/api/center'

const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref<FormInstance>()

const searchForm = reactive({
  keyword: '',
  city: ''
})

const pageInfo = reactive({
  current: 1,
  size: 10,
  total: 0
})

const form = reactive({
  id: null,
  centerCode: '',
  centerName: '',
  province: '安徽省',
  city: '',
  district: '',
  address: '',
  contactPerson: '',
  contactPhone: ''
})

const rules: FormRules = {
  centerCode: [{ required: true, message: '请输入中心编码', trigger: 'blur' }],
  centerName: [{ required: true, message: '请输入中心名称', trigger: 'blur' }]
}

const loadData = async () => {
  loading.value = true
  try {
    const params = {
      current: pageInfo.current,
      size: pageInfo.size,
      keyword: searchForm.keyword,
      city: searchForm.city
    }
    const res = await getCenterPage(params)
    tableData.value = res.records
    pageInfo.total = res.total
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pageInfo.current = 1
  loadData()
}

const handleReset = () => {
  searchForm.keyword = ''
  searchForm.city = ''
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

const handleAdd = () => {
  dialogTitle.value = '新增中心'
  form.id = null
  form.centerCode = ''
  form.centerName = ''
  form.city = ''
  form.district = ''
  form.address = ''
  form.contactPerson = ''
  form.contactPhone = ''
  dialogVisible.value = true
}

const handleEdit = (row: any) => {
  dialogTitle.value = '编辑中心'
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleSubmit = async () => {
  await formRef.value?.validate(async (valid) => {
    if (valid) {
      if (form.id) {
        await updateCenter(form.id, form)
        ElMessage.success('更新成功')
      } else {
        await createCenter(form)
        ElMessage.success('创建成功')
      }
      dialogVisible.value = false
      loadData()
    }
  })
}

const handleToggleStatus = async (row: any) => {
  const newStatus = row.status === 1 ? 0 : 1
  await updateCenterStatus(row.id, newStatus)
  ElMessage.success('操作成功')
  loadData()
}

const handleDelete = (row: any) => {
  ElMessageBox.confirm('确定删除该中心吗？', '提示', {
    type: 'warning'
  }).then(async () => {
    await deleteCenter(row.id)
    ElMessage.success('删除成功')
    loadData()
  })
}

onMounted(() => {
  loadData()
})
</script>

<style scoped lang="scss">
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  
  h2 {
    margin: 0;
    font-size: 20px;
    color: #303133;
  }
}
</style>
