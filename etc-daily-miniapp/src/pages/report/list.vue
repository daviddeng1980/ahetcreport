<template>
  <view class="list-page">
    <view class="filter-bar">
      <picker mode="date" fields="month" :value="filter.month" @change="onMonthChange">
        <view class="month-picker">
          <text>{{ filter.month }}</text>
          <text class="arrow">▼</text>
        </view>
      </picker>
    </view>
    
    <view class="report-list">
      <view class="report-item" v-for="item in reportList" :key="item.id" @click="goToDetail(item)">
        <view class="item-header">
          <text class="date">{{ item.reportDate }}</text>
          <text class="status" :class="'status-' + item.status">{{ item.statusName }}</text>
        </view>
        
        <view class="item-body">
          <view class="info-row">
            <text class="label">客服中心：</text>
            <text class="value">{{ item.centerName }}</text>
          </view>
          
          <view class="info-row">
            <text class="label">上班人数：</text>
            <text class="value">{{ item.workCount }}人</text>
          </view>
          
          <view class="info-row">
            <text class="label">总客流量：</text>
            <text class="value">{{ item.totalTraffic }}人</text>
          </view>
        </view>
      </view>
      
      <view class="empty" v-if="reportList.length === 0">
        <text>暂无数据</text>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'

const filter = reactive({
  month: '2024-01'
})

const reportList = ref([
  {
    id: 1,
    reportDate: '2024-01-15',
    centerName: '合肥客服中心',
    workCount: 12,
    totalTraffic: 156,
    status: 3,
    statusName: '已通过'
  },
  {
    id: 2,
    reportDate: '2024-01-14',
    centerName: '合肥客服中心',
    workCount: 10,
    totalTraffic: 128,
    status: 1,
    statusName: '待审核'
  }
])

const onMonthChange = (e: any) => {
  filter.month = e.detail.value
}

const goToDetail = (item: any) => {
  uni.navigateTo({
    url: `/pages/report/detail?id=${item.id}`
  })
}
</script>

<style lang="scss">
.list-page {
  min-height: 100vh;
  background: #f5f5f5;
  
  .filter-bar {
    background: #fff;
    padding: 20rpx 30rpx;
    margin-bottom: 20rpx;
    
    .month-picker {
      display: flex;
      align-items: center;
      font-size: 32rpx;
      color: #333;
      
      .arrow {
        margin-left: 10rpx;
        font-size: 24rpx;
        color: #999;
      }
    }
  }
  
  .report-list {
    padding: 0 20rpx;
    
    .report-item {
      background: #fff;
      border-radius: 16rpx;
      padding: 30rpx;
      margin-bottom: 20rpx;
      
      .item-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 20rpx;
        padding-bottom: 20rpx;
        border-bottom: 1rpx solid #eee;
        
        .date {
          font-size: 32rpx;
          font-weight: bold;
          color: #333;
        }
        
        .status {
          font-size: 24rpx;
          padding: 6rpx 16rpx;
          border-radius: 8rpx;
          
          &.status-0 {
            background: #f5f5f5;
            color: #999;
          }
          
          &.status-1 {
            background: #fff3e0;
            color: #ff9800;
          }
          
          &.status-3 {
            background: #e8f5e9;
            color: #4caf50;
          }
          
          &.status-4 {
            background: #ffebee;
            color: #f44336;
          }
        }
      }
      
      .item-body {
        .info-row {
          display: flex;
          margin-bottom: 12rpx;
          
          .label {
            font-size: 28rpx;
            color: #999;
            width: 140rpx;
          }
          
          .value {
            font-size: 28rpx;
            color: #333;
          }
        }
      }
    }
    
    .empty {
      text-align: center;
      padding: 100rpx 0;
      color: #999;
      font-size: 28rpx;
    }
  }
}
</style>
