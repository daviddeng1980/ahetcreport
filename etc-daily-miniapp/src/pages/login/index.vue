<template>
  <view class="login-page">
    <view class="login-header">
      <image class="logo" src="/static/logo.png" mode="aspectFit" />
      <text class="title">安徽ETC客服中心</text>
      <text class="subtitle">每日工作量数据填报系统</text>
    </view>
    
    <view class="login-form">
      <view class="form-item">
        <text class="label">用户名</text>
        <input 
          class="input" 
          type="text" 
          v-model="form.username" 
          placeholder="请输入用户名"
        />
      </view>
      
      <view class="form-item">
        <text class="label">密码</text>
        <input 
          class="input" 
          type="password" 
          v-model="form.password" 
          placeholder="请输入密码"
        />
      </view>
      
      <button class="login-btn" @click="handleLogin">登录</button>
    </view>
  </view>
</template>

<script setup lang="ts">
import { reactive } from 'vue'

const form = reactive({
  username: '',
  password: ''
})

const handleLogin = () => {
  if (!form.username) {
    uni.showToast({ title: '请输入用户名', icon: 'none' })
    return
  }
  if (!form.password) {
    uni.showToast({ title: '请输入密码', icon: 'none' })
    return
  }
  
  // 登录逻辑
  uni.switchTab({ url: '/pages/index/index' })
}
</script>

<style lang="scss">
.login-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 60rpx 40rpx;
  
  .login-header {
    display: flex;
    flex-direction: column;
    align-items: center;
    margin-bottom: 80rpx;
    
    .logo {
      width: 160rpx;
      height: 160rpx;
      margin-bottom: 30rpx;
    }
    
    .title {
      font-size: 40rpx;
      font-weight: bold;
      color: #fff;
      margin-bottom: 10rpx;
    }
    
    .subtitle {
      font-size: 28rpx;
      color: rgba(255, 255, 255, 0.8);
    }
  }
  
  .login-form {
    background: #fff;
    border-radius: 20rpx;
    padding: 60rpx 40rpx;
    
    .form-item {
      margin-bottom: 40rpx;
      
      .label {
        display: block;
        font-size: 28rpx;
        color: #333;
        margin-bottom: 16rpx;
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
    }
    
    .login-btn {
      width: 100%;
      height: 88rpx;
      background: #667eea;
      color: #fff;
      font-size: 32rpx;
      border-radius: 10rpx;
      margin-top: 20rpx;
      
      &:active {
        opacity: 0.8;
      }
    }
  }
}
</style>
