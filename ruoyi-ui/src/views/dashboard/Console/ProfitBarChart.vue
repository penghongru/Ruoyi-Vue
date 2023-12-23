<template>
  <div :class="className" :style="{height:height,width:width}" />
</template>

<script>
import * as echarts from 'echarts'
require('echarts/theme/macarons') // echarts theme
import resize from '../mixins/resize'
import {consoleProfit} from "@/api/basic/console";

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
      chart: null,
      options: {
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
          data: ['收款','付款','利润'],
        },
        series: [{
          name: '收款',
          type: 'bar',
          barWidth: '15%',
          data: [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
          animationDuration: 200
        },{
          name: '付款',
          type: 'bar',
          barWidth: '15%',
          data: [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
          animationDuration: 200
        },{
          name: '利润',
          type: 'bar',
          barWidth: '15%',
          data: [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
          animationDuration: 200
        }]
      },
    }
  },
  watch: {
    year : {
      handler(val) {
        this.year = val;
        this.getConsoleProfit();
      }
    }
  },
  created() {
    this.getConsoleProfit()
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
    getConsoleProfit() {
      consoleProfit(this.year).then(res => {
        this.options.series[0].data = res.data.receive;
        this.options.series[1].data = res.data.payment;
        this.options.series[2].data = res.data.profit;
        this.chart.setOption(this.options)
      })
    },
    initChart() {
      this.chart = echarts.init(this.$el, 'macarons')
      this.chart.setOption(this.options)
    }
  }
}
</script>
