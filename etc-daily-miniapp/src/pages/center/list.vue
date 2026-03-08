<template>
  <view class="center-page">
    <view class="center-list">
      <view class="center-item" v-for="item in centerList" :key="item.id">
        <view class="item-header">
          <text class="name">{{ item.centerName }}</text>
          <text class="code">{{ item.centerCode }}</text>
        </view>
        
        <view class="item-body">
          <view class="info-row">
            <text class="label">地址：</text>
            <text class="value">{{ item.address }}</text>
          </view>
          
          <view class="info-row">
            <text class="label">联系人：</text>
            <text class="value">{{ item.contactPerson }} {{ item.contactPhone }}</text>
          </view>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'

const centerList = ref([
  {
    id: 1,
    centerCode: 'HF001',
    centerName: '合肥客服中心',
    address: '合肥市蜀山区xxx路xxx号',
    contactPerson: '张三',
    contactPhone: '0551-12345678'
  },
  {
    id: 2,
    centerCode: 'WH001',
    centerName: '芜湖客服中心',
    address: '芜湖市镜湖区xxx路xxx号',
    contactPerson: '李四',
    contactPhone: '0553-12345678'
  }
])
</script>

<style lang="scss">
.center-page {
  min-height: 100vh;
  background: #f5f5f5;
  padding: 20rpx;
  
  .center-list {
    .center-item {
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
        
        .name {
          font-size: 32rpx;
          font-weight: bold;
          color: #333;
        }
        
        .code {
          font-size: 24rpx;
          color: #999;
        }
      }
      
      .item-body {
        .info-row {
          display: flex;
          margin-bottom: 12rpx;
          
          .label {
            font-size: 26rpx;
            color: #999;
            width: 120rpx;
          }
          
          .value {
            flex: 1;
            font-size: 26rpx;
            color: #333;
          }
        }
      }
    }
  }
}
</style>
