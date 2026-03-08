<template>
  <view class="detail-page">
    <view class="detail-card">
      <view class="detail-header">
        <text class="title">日报详情</text>
        <text class="status status-3">已通过</text>
      </view>
      
      <view class="detail-section">
        <view class="section-title">基础信息</view>
        
        <view class="info-item">
          <text class="label">填报日期</text>
          <text class="value">2024-01-15</text>
        </view>
        
        <view class="info-item">
          <text class="label">客服中心</text>
          <text class="value">合肥客服中心</text>
        </view>
      </view>
      
      <view class="detail-section">
        <view class="section-title">人数配置</view>
        
        <view class="info-grid">
          <view class="info-item">
            <text class="label">编制人数</text>
            <text class="value">15</text>
          </view>
          
          <view class="info-item">
            <text class="label">借调人数</text>
            <text class="value">2</text>
          </view>
          
          <view class="info-item">
            <text class="label">实际人数</text>
            <text class="value">17</text>
          </view>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
</script>

<style lang="scss">
.detail-page {
  min-height: 100vh;
  background: #f5f5f5;
  padding: 20rpx;
  
  .detail-card {
    background: #fff;
    border-radius: 16rpx;
    padding: 30rpx;
    
    .detail-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 30rpx;
      padding-bottom: 20rpx;
      border-bottom: 1rpx solid #eee;
      
      .title {
        font-size: 36rpx;
        font-weight: bold;
        color: #333;
      }
      
      .status {
        font-size: 24rpx;
        padding: 6rpx 16rpx;
        border-radius: 8rpx;
        
        &.status-3 {
          background: #e8f5e9;
          color: #4caf50;
        }
      }
    }
    
    .detail-section {
      margin-bottom: 30rpx;
      
      .section-title {
        font-size: 30rpx;
        font-weight: bold;
        color: #333;
        margin-bottom: 20rpx;
      }
      
      .info-grid {
        display: flex;
        flex-wrap: wrap;
        
        .info-item {
          width: 33.33%;
        }
      }
      
      .info-item {
        margin-bottom: 16rpx;
        
        .label {
          display: block;
          font-size: 24rpx;
          color: #999;
          margin-bottom: 8rpx;
        }
        
        .value {
          font-size: 32rpx;
          color: #333;
          font-weight: 500;
        }
      }
    }
  }
}
</style>
