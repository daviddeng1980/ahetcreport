<template>
  <view class="index-page">
    <!-- 用户信息 -->
    <view class="user-card">
      <view class="user-info">
        <image class="avatar" src="/static/avatar.png" mode="aspectFill" />
        <view class="info">
          <text class="name">张三</text>
          <text class="role">填报员</text>
        </view>
      </view>
      
      <view class="stats">
        <view class="stat-item">
          <text class="num">12</text>
          <text class="label">本月填报</text>
        </view>
        
        <view class="stat-item">
          <text class="num">8</text>
          <text class="label">已通过</text>
        </view>
        
        <view class="stat-item">
          <text class="num">2</text>
          <text class="label">待审核</text>
        </view>
      </view>
    </view>

    <!-- 快捷入口 -->
    <view class="quick-menu">
      <view class="menu-title">快捷入口</view>
      
      <view class="menu-grid">
        <view class="menu-item" @click="goToReport">
          <view class="icon edit"></view>
          <text class="text">日报填报</text>
        </view>
        
        <view class="menu-item" @click="goToList">
          <view class="icon list"></view>
          <text class="text">我的日报</text>
        </view>
        
        <view class="menu-item" @click="goToStatistics">
          <view class="icon chart"></view>
          <text class="text">统计报表</text>
        </view>
        
        <view class="menu-item" @click="goToCenter">
          <view class="icon center"></view>
          <text class="text">客服中心</text>
        </view>
      </view>
    </view>

    <!-- 最近填报 -->
    <view class="recent-list">
      <view class="list-title">最近填报</view>
      
      <view class="list-content">
        <view class="empty">暂无数据</view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
const goToReport = () => {
  uni.switchTab({ url: '/pages/report/daily' })
}

const goToList = () => {
  uni.navigateTo({ url: '/pages/report/list' })
}

const goToStatistics = () => {
  uni.switchTab({ url: '/pages/statistics/index' })
}

const goToCenter = () => {
  uni.navigateTo({ url: '/pages/center/list' })
}
</script>

<style lang="scss">
.index-page {
  min-height: 100vh;
  background: #f5f5f5;
  padding: 20rpx;
  
  .user-card {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    border-radius: 20rpx;
    padding: 40rpx;
    margin-bottom: 20rpx;
    
    .user-info {
      display: flex;
      align-items: center;
      margin-bottom: 30rpx;
      
      .avatar {
        width: 100rpx;
        height: 100rpx;
        border-radius: 50%;
        margin-right: 20rpx;
        border: 4rpx solid rgba(255, 255, 255, 0.3);
      }
      
      .info {
        .name {
          display: block;
          font-size: 36rpx;
          font-weight: bold;
          color: #fff;
          margin-bottom: 8rpx;
        }
        
        .role {
          font-size: 24rpx;
          color: rgba(255, 255, 255, 0.8);
        }
      }
    }
    
    .stats {
      display: flex;
      justify-content: space-around;
      padding-top: 30rpx;
      border-top: 1rpx solid rgba(255, 255, 255, 0.2);
      
      .stat-item {
        text-align: center;
        
        .num {
          display: block;
          font-size: 40rpx;
          font-weight: bold;
          color: #fff;
          margin-bottom: 8rpx;
        }
        
        .label {
          font-size: 24rpx;
          color: rgba(255, 255, 255, 0.8);
        }
      }
    }
  }
  
  .quick-menu {
    background: #fff;
    border-radius: 20rpx;
    padding: 30rpx;
    margin-bottom: 20rpx;
    
    .menu-title {
      font-size: 32rpx;
      font-weight: bold;
      color: #333;
      margin-bottom: 30rpx;
    }
    
    .menu-grid {
      display: flex;
      flex-wrap: wrap;
      
      .menu-item {
        width: 25%;
        display: flex;
        flex-direction: column;
        align-items: center;
        
        .icon {
          width: 80rpx;
          height: 80rpx;
          border-radius: 20rpx;
          margin-bottom: 16rpx;
          
          &.edit {
            background: #e3f2fd;
          }
          
          &.list {
            background: #e8f5e9;
          }
          
          &.chart {
            background: #fff3e0;
          }
          
          &.center {
            background: #f3e5f5;
          }
        }
        
        .text {
          font-size: 24rpx;
          color: #666;
        }
      }
    }
  }
  
  .recent-list {
    background: #fff;
    border-radius: 20rpx;
    padding: 30rpx;
    
    .list-title {
      font-size: 32rpx;
      font-weight: bold;
      color: #333;
      margin-bottom: 20rpx;
    }
    
    .list-content {
      .empty {
        text-align: center;
        padding: 60rpx 0;
        color: #999;
        font-size: 28rpx;
      }
    }
  }
}
</style>
