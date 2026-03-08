<template>
  <view class="daily-page">
    <view class="form-container">
      <!-- 基础信息 -->
      <view class="section">
        <view class="section-title">基础信息</view>
        
        <view class="form-item">
          <text class="label">填报日期</text>
          <picker mode="date" :value="form.reportDate" @change="onDateChange">
            <view class="picker">{{ form.reportDate || '请选择日期' }}</view>
          </picker>
        </view>
        
        <view class="form-item">
          <text class="label">客服中心</text>
          <picker mode="selector" :range="centerList" range-key="centerName" @change="onCenterChange">
            <view class="picker">{{ selectedCenterName || '请选择客服中心' }}</view>
          </picker>
        </view>
      </view>

      <!-- 人数配置 -->
      <view class="section">
        <view class="section-title">人数配置</view>
        
        <view class="form-item">
          <text class="label">编制人数</text>
          <input class="input" type="number" v-model="form.establishmentCount" placeholder="请输入" />
        </view>
        
        <view class="form-item">
          <text class="label">借调人数</text>
          <input class="input" type="number" v-model="form.borrowedCount" placeholder="请输入" />
        </view>
        
        <view class="form-item">
          <text class="label">实际人数</text>
          <input class="input" type="number" v-model="form.actualCount" placeholder="请输入" />
        </view>
      </view>

      <!-- 当天人数 -->
      <view class="section">
        <view class="section-title">当天人数</view>
        
        <view class="form-row">
          <view class="form-item half">
            <text class="label">上班人数</text>
            <input class="input" type="number" v-model="form.workCount" placeholder="请输入" />
          </view>
          
          <view class="form-item half">
            <text class="label">外出人数</text>
            <input class="input" type="number" v-model="form.outCount" placeholder="请输入" />
          </view>
        </view>
        
        <view class="form-row">
          <view class="form-item half">
            <text class="label">前台人数</text>
            <input class="input" type="number" v-model="form.frontCount" placeholder="请输入" />
          </view>
          
          <view class="form-item half">
            <text class="label">后台人数</text>
            <input class="input" type="number" v-model="form.backCount" placeholder="请输入" />
          </view>
        </view>
        
        <view class="form-item">
          <text class="label">驻点人数</text>
          <input class="input" type="number" v-model="form.stationCount" placeholder="请输入" />
        </view>
      </view>

      <!-- 到店客流量 -->
      <view class="section">
        <view class="section-title">到店客流量</view>
        
        <view class="form-row">
          <view class="form-item half">
            <text class="label">上午</text>
            <input class="input" type="number" v-model="form.morningTraffic" placeholder="请输入" />
          </view>
          
          <view class="form-item half">
            <text class="label">午间</text>
            <input class="input" type="number" v-model="form.noonTraffic" placeholder="请输入" />
          </view>
        </view>
        
        <view class="form-item">
          <text class="label">下午</text>
          <input class="input" type="number" v-model="form.afternoonTraffic" placeholder="请输入" />
        </view>
      </view>

      <!-- 备注 -->
      <view class="section">
        <view class="section-title">备注</view>
        
        <textarea 
          class="textarea" 
          v-model="form.remark" 
          placeholder="请输入备注信息"
          maxlength="500"
        />
      </view>

      <!-- 按钮 -->
      <view class="btn-group">
        <button class="btn save" @click="handleSave">保存草稿</button>
        <button class="btn submit" @click="handleSubmit">提交审核</button>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'

const centerList = ref([
  { id: 1, centerName: '合肥客服中心' },
  { id: 2, centerName: '芜湖客服中心' }
])

const selectedCenterName = ref('')

const form = reactive({
  reportDate: '',
  centerId: null,
  establishmentCount: '',
  borrowedCount: '',
  actualCount: '',
  workCount: '',
  outCount: '',
  frontCount: '',
  backCount: '',
  stationCount: '',
  morningTraffic: '',
  noonTraffic: '',
  afternoonTraffic: '',
  remark: ''
})

const onDateChange = (e: any) => {
  form.reportDate = e.detail.value
}

const onCenterChange = (e: any) => {
  const index = e.detail.value
  const center = centerList.value[index]
  form.centerId = center.id
  selectedCenterName.value = center.centerName
}

const handleSave = () => {
  uni.showToast({ title: '保存成功', icon: 'success' })
}

const handleSubmit = () => {
  uni.showModal({
    title: '提示',
    content: '确定提交审核吗？',
    success: (res) => {
      if (res.confirm) {
        uni.showToast({ title: '提交成功', icon: 'success' })
      }
    }
  })
}
</script>

<style lang="scss">
.daily-page {
  min-height: 100vh;
  background: #f5f5f5;
  padding: 20rpx;
  
  .form-container {
    .section {
      background: #fff;
      border-radius: 16rpx;
      padding: 30rpx;
      margin-bottom: 20rpx;
      
      .section-title {
        font-size: 32rpx;
        font-weight: bold;
        color: #333;
        margin-bottom: 24rpx;
        padding-bottom: 16rpx;
        border-bottom: 1rpx solid #eee;
      }
      
      .form-row {
        display: flex;
        gap: 20rpx;
      }
      
      .form-item {
        margin-bottom: 24rpx;
        
        &.half {
          flex: 1;
        }
        
        .label {
          display: block;
          font-size: 28rpx;
          color: #666;
          margin-bottom: 12rpx;
        }
        
        .input {
          width: 100%;
          height: 80rpx;
          background: #f5f5f5;
          border-radius: 10rpx;
          padding: 0 24rpx;
          font-size: 28rpx;
          box-sizing: border-box;
        }
        
        .picker {
          width: 100%;
          height: 80rpx;
          background: #f5f5f5;
          border-radius: 10rpx;
          padding: 0 24rpx;
          font-size: 28rpx;
          line-height: 80rpx;
          color: #333;
          box-sizing: border-box;
        }
      }
      
      .textarea {
        width: 100%;
        height: 200rpx;
        background: #f5f5f5;
        border-radius: 10rpx;
        padding: 24rpx;
        font-size: 28rpx;
        box-sizing: border-box;
      }
    }
    
    .btn-group {
      display: flex;
      gap: 20rpx;
      padding: 20rpx 0;
      
      .btn {
        flex: 1;
        height: 88rpx;
        border-radius: 10rpx;
        font-size: 32rpx;
        
        &.save {
          background: #fff;
          color: #667eea;
          border: 2rpx solid #667eea;
        }
        
        &.submit {
          background: #667eea;
          color: #fff;
        }
      }
    }
  }
}
</style>
