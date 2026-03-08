<template>
  <view class="user-page">
    <view class="user-header">
      <image class="avatar" src="/static/avatar.png" mode="aspectFill" />
      <text class="name">张三</text>
      <text class="role">填报员</text>
    </view>
    
    <view class="menu-list">
      <view class="menu-item" @click="goToMyReport">
        <text class="icon">📄</text>
        <text class="text">我的日报</text>
        <text class="arrow">></text>
      </view>
      
      <view class="menu-item" @click="goToSettings">
        <text class="icon">⚙️</text>
        <text class="text">设置</text>
        <text class="arrow">></text>
      </view>
      
      <view class="menu-item" @click="goToAbout">
        <text class="icon">ℹ️</text>
        <text class="text">关于</text>
        <text class="arrow">></text>
      </view>
    </view>
    
    <button class="logout-btn" @click="handleLogout">退出登录</button>
  </view>
</template>

<script setup lang="ts">
const goToMyReport = () => {
  uni.navigateTo({ url: '/pages/report/list' })
}

const goToSettings = () => {
  uni.showToast({ title: '功能开发中', icon: 'none' })
}

const goToAbout = () => {
  uni.showToast({ title: '功能开发中', icon: 'none' })
}

const handleLogout = () => {
  uni.showModal({
    title: '提示',
    content: '确定退出登录吗？',
    success: (res) => {
      if (res.confirm) {
        uni.reLaunch({ url: '/pages/login/index' })
      }
    }
  })
}
</script>

<style lang="scss">
.user-page {
  min-height: 100vh;
  background: #f5f5f5;
  
  .user-header {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    padding: 60rpx 40rpx;
    display: flex;
    flex-direction: column;
    align-items: center;
    
    .avatar {
      width: 140rpx;
      height: 140rpx;
      border-radius: 50%;
      border: 4rpx solid rgba(255, 255, 255, 0.3);
      margin-bottom: 20rpx;
    }
    
    .name {
      font-size: 36rpx;
      font-weight: bold;
      color: #fff;
      margin-bottom: 10rpx;
    }
    
    .role {
      font-size: 26rpx;
      color: rgba(255, 255, 255, 0.8);
    }
  }
  
  .menu-list {
    background: #fff;
    margin: 20rpx;
    border-radius: 16rpx;
    
    .menu-item {
      display: flex;
      align-items: center;
      padding: 30rpx;
      border-bottom: 1rpx solid #f5f5f5;
      
      &:last-child {
        border-bottom: none;
      }
      
      .icon {
        font-size: 36rpx;
        margin-right: 20rpx;
      }
      
      .text {
        flex: 1;
        font-size: 30rpx;
        color: #333;
      }
      
      .arrow {
        font-size: 28rpx;
        color: #999;
      }
    }
  }
  
  .logout-btn {
    margin: 40rpx 20rpx;
    height: 88rpx;
    line-height: 88rpx;
    background: #fff;
    color: #f44336;
    font-size: 32rpx;
    border-radius: 10rpx;
    
    &::after {
      border: none;
    }
  }
}
</style>
