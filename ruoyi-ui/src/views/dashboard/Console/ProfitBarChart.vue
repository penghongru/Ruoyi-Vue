<template>
  <div :class="className" :style="{height:height,width:width}" />
</template>

<script>
import * as echarts from 'echarts'
require('echarts/theme/macarons') // echarts theme
import resize from '../mixins/resize'

const animationDuration = 6000

export default {
  mixins: [resize],
  props: {
    className: {
      type: String,
      default: 'chart'
    },
    width: {
      type: String,
      default: '100%'
    },
    height: {
      type: String,
      default: '300px'
    },
    year: {
      type: Number,
      default: Number(new Date().getFullYear()),
    }
  },
  data() {
    return {
      chart: null
    }
  },
  mounted() {
    this.$nextTick(() => {
      this.initChart()
    })
  },
  beforeDestroy() {
    if (!this.chart) {
      return
    }
    this.chart.dispose()
    this.chart = null
  },
  methods: {
    initChart() {
      this.chart = echarts.init(this.$el, 'macarons')
      this.chart.setOption({
        tooltip: {
          trigger: 'axis',
          axisPointer: { // 坐标轴指示器，坐标轴触发有效
            type: 'shadow' // 默认为直线，可选为：'line' | 'shadow'
          }
        },
        grid: {
          top: 10,
          left: '2%',
          right: '2%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: [{
          type: 'category',
          data: ['一月','二月','三月','四月','五月','六月','七月','八月','九月','十月','十一月','十二月'],
          axisTick: {
            alignWithLabel: true
          }
        }],
        yAxis: [{
          type: 'value',
          axisTick: {
            show: false
          }
        }],
        legend: {
          data: ['销售货款','采购货款','销售费用','管理费用','利润'],
        },
        series: [{
          name: '销售货款',
          type: 'bar',
          barWidth: '15%',
          data: [70009, 50002, 20000, 33004, 30090, 30030, 22000, 6800, 5530, 8947, 13547, 25634],
          animationDuration: 200
        },{
          name: '采购货款',
          type: 'bar',
          barWidth: '15%',
          data: [30009, 30002, 10000, 3004, 10090, 20030, 12000, 800, 3530, 6947, 83547, 5634],
          animationDuration: 200
        },{
          name: '销售费用',
          type: 'bar',
          barWidth: '15%',
          data: [200, 600, 700, 800, 100, 1000, 600, 700, 800, 200, 600, 500],
          animationDuration: 200
        },{
          name: '管理费用',
          type: 'bar',
          barWidth: '15%',
          data: [100, 50, 60, 120, 220, 660, 330, 110, 140, 250, 360, 400],
          animationDuration: 200
        },{
          name: '利润',
          type: 'bar',
          barWidth: '15%',
          data: [20000, 10002, 8900, 15600, 17800, 19800, 12560, 4700, 3500, 6700, 8200, 20410],
          animationDuration: 200
        }]
      })
    }
  }
}
</script>
