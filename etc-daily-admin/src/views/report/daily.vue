<template>
  <div class="page-container">
    <div class="page-header">
      <h2>日报填报</h2>
    </div>
    
    <el-card>
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="120px"
      >
        <!-- 基础信息 -->
        <el-divider content-position="left">基础信息</el-divider>
        
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="填报日期" prop="reportDate">
              <el-date-picker
                v-model="form.reportDate"
                type="date"
                placeholder="选择日期"
                style="width: 100%"
                value-format="YYYY-MM-DD"
              />
            </el-form-item>
          </el-col>
          
          <el-col :span="8">
            <el-form-item label="客服中心" prop="centerId">
              <el-select v-model="form.centerId" placeholder="选择客服中心" style="width: 100%">
                <el-option
                  v-for="center in centerList"
                  :key="center.id"
                  :label="center.centerName"
                  :value="center.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 人数配置 -->
        <el-divider content-position="left">人数配置</el-divider>
        
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="编制人数" prop="establishmentCount">
              <el-input-number v-model="form.establishmentCount" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          
          <el-col :span="8">
            <el-form-item label="借调人数" prop="borrowedCount">
              <el-input-number v-model="form.borrowedCount" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          
          <el-col :span="8">
            <el-form-item label="实际人数" prop="actualCount">
              <el-input-number v-model="form.actualCount" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 当天人数 -->
        <el-divider content-position="left">当天人数</el-divider>
        
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="上班人数" prop="workCount">
              <el-input-number v-model="form.workCount" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          
          <el-col :span="8">
            <el-form-item label="外出人数" prop="outCount">
              <el-input-number v-model="form.outCount" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          
          <el-col :span="8">
            <el-form-item label="前台人数" prop="frontCount">
              <el-input-number v-model="form.frontCount" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="后台人数" prop="backCount">
              <el-input-number v-model="form.backCount" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          
          <el-col :span="8">
            <el-form-item label="驻点人数" prop="stationCount">
              <el-input-number v-model="form.stationCount" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 到店客流量 -->
        <el-divider content-position="left">到店客流量</el-divider>
        
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="上午客流量" prop="morningTraffic">
              <el-input-number v-model="form.morningTraffic" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          
          <el-col :span="8">
            <el-form-item label="午间客流量" prop="noonTraffic">
              <el-input-number v-model="form.noonTraffic" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          
          <el-col :span="8">
            <el-form-item label="下午客流量" prop="afternoonTraffic">
              <el-input-number v-model="form.afternoonTraffic" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 备注 -->
        <el-divider content-position="left">备注</el-divider>
        
        <el-form-item label="备注" prop="remark">
          <el-input
            v-model="form.remark"
            type="textarea"
            :rows="4"
            placeholder="请输入备注信息"
          />
        </el-form-item>

        <!-- 按钮 -->
        <el-form-item>
          <el-button type="primary" @click="handleSave">保存草稿</el-button>
          <el-button type="success" @click="handleSubmit">提交审核</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'
import { getCenterList } from '@/api/center'
import { saveReport, submitReport } from '@/api/report'

const formRef = ref<FormInstance>()
const centerList = ref([])

const form = reactive({
  reportDate: '',
  centerId: null,
  establishmentCount: 0,
  borrowedCount: 0,
  actualCount: 0,
  workCount: 0,
  outCount: 0,
  frontCount: 0,
  backCount: 0,
  stationCount: 0,
  morningTraffic: 0,
  noonTraffic: 0,
  afternoonTraffic: 0,
  remark: ''
})

const rules: FormRules = {
  reportDate: [{ required: true, message: '请选择填报日期', trigger: 'change' }],
  centerId: [{ required: true, message: '请选择客服中心', trigger: 'change' }]
}

const loadCenters = async () => {
  const res = await getCenterList()
  centerList.value = res
}

const handleSave = async () => {
  await formRef.value?.validate(async (valid) => {
    if (valid) {
      await saveReport(form)
      ElMessage.success('保存成功')
    }
  })
}

const handleSubmit = async () => {
  await formRef.value?.validate(async (valid) => {
    if (valid) {
      const res = await saveReport(form)
      await submitReport(res)
      ElMessage.success('提交成功')
    }
  })
}

const handleReset = () => {
  formRef.value?.resetFields()
}

onMounted(() => {
  loadCenters()
})
</script>

<style scoped lang="scss">
.page-container {
  .page-header {
    margin-bottom: 20px;
    
    h2 {
      margin: 0;
      font-size: 20px;
      color: #303133;
    }
  }
}
</style>
