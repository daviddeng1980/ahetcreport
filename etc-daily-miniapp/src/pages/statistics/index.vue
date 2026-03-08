<template>
  <view class="statistics-page">
    <view class="stats-card">
      <view class="card-title">月度统计</view>
      
      <view class="stats-grid">
        <view class="stats-item">
          <text class="num">156</text>
          <text class="label">本月填报</text>
        </view>
        
        <view class="stats-item">
          <text class="num">142</text>
          <text class="label">已通过</text>
        </view>
        
        <view class="stats-item">
          <text class="num">14</text>
          <text class="label">待审核</text>
        </view>
        
        <view class="stats-item">
          <text class="num">98.5%</text>
          <text class="label">通过率</text>
        </view>
      </view>
    </view>
    
    <view class="chart-card">
      <view class="card-title">填报趋势</view>
      
      <view class="chart-placeholder">
        <text>图表区域</text>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
</script>

<style lang="scss">
.statistics-page {
  min-height: 100vh;
  background: #f5f5f5;
  padding: 20rpx;
  
  .stats-card {
    background: #fff;
    border-radius: 16rpx;
    padding: 30rpx;
    margin-bottom: 20rpx;
    
    .card-title {
      font-size: 32rpx;
      font-weight: bold;
      color: #333;
      margin-bottom: 24rpx;
    }
    
    .stats-grid {
      display: flex;
      flex-wrap: wrap;
      
      .stats-item {
        width: 50%;
        text-align: center;
        padding: 20rpx 0;
        
        .num {
          display: block;
          font-size: 40rpx;
          font-weight: bold;
          color: #667eea;
          margin-bottom: 8rpx;
        }
        
        .label {
          font-size: 26rpx;
          color: #999;
        }
      }
    }
  }
  
  .chart-card {
    background: #fff;
    border-radius: 16rpx;
    padding: 30rpx;
    
    .card-title {
      font-size: 32rpx;
      font-weight: bold;
      color: #333;
      margin-bottom: 24rpx;
    }
    
    .chart-placeholder {
      height: 400rpx;
      background: #f5f5f5;
      border-radius: 10rpx;
      display: flex;
      align-items: center;
      justify-content: center;
      
      text {
        color: #999;
        font-size: 28rpx;
      }
    }
  }
}
</style>
