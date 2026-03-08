<template>
  <div class="page-container">
    <div class="page-header">
      <h2>角色管理</h2>
      <el-button type="primary" @click="handleAdd">新增角色</el-button>
    </div>
    
    <el-card>
      <el-table :data="tableData" v-loading="loading" border>
        <el-table-column prop="roleCode" label="角色编码" width="150" />
        <el-table-column prop="roleName" label="角色名称" width="150" />
        <el-table-column prop="description" label="描述" show-overflow-tooltip />
        
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'">
              {{ row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'

const loading = ref(false)
const tableData = ref([
  { roleCode: 'admin', roleName: '系统管理员', description: '拥有所有权限', status: 1 },
  { roleCode: 'auditor', roleName: '审核员', description: '负责数据审核', status: 1 },
  { roleCode: 'reporter', roleName: '填报员', description: '负责数据填报', status: 1 }
])

const handleAdd = () => {
  // 新增角色
}

const handleEdit = (row: any) => {
  // 编辑角色
}

const handleDelete = (row: any) => {
  // 删除角色
}

onMounted(() => {
  // 加载数据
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
