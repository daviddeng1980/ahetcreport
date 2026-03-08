<template>
  <div class="page-container">
    <div class="page-header">
      <h2>日报统计</h2>
    </div>
    
    <el-card>
      <div ref="chartRef" style="height: 400px;"></div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import * as echarts from 'echarts'

const chartRef = ref<HTMLDivElement>()

onMounted(() => {
  if (chartRef.value) {
    const chart = echarts.init(chartRef.value)
    
    const option = {
      title: {
        text: '月度日报统计'
      },
      tooltip: {},
      xAxis: {
        data: ['1月', '2月', '3月', '4月', '5月', '6月']
      },
      yAxis: {},
      series: [{
        name: '填报数量',
        type: 'bar',
        data: [120, 132, 101, 134, 90, 230]
      }]
    }
    
    chart.setOption(option)
  }
})
</script>
