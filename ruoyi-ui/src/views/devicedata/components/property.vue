<template>
  <div>
    <!-- {{ item }} -->
    <div class="mt-10 f14">
      {{ item.name }} / {{ item.code }}
    </div>

    <LineChart :chart-data="line" height="275px" />
  </div>
</template>

<script>
import { getDeviceHistoryByPropertyId } from '@/api/business/device'
import LineChart from '../../dashboard/LineChart.vue'

export default {
  name: "DeviceHistoryProperty",
  components: {
    LineChart
  },
  props: {
    item: {
      type: Object,
      default: {}
    },
    date: {
      type: String,
      default: ''
    },
    dateType: {
      type: String,
      default: 'day'
    }
  },
  data() {
    return {
      loading: false,
      query: {},
      list: [],
      line: {}
    }
  },
  watch: {
    date(newVal, oldVal) {
      if (newVal && newVal !== oldVal) {
        this.getDeviceHistoryByPropertyId()
      }
    },
    dateType(newVal, oldVal) {
      if (newVal && newVal !== oldVal) {
        this.getDeviceHistoryByPropertyId()
      }
    }
  },
  methods: {
    doLine (data) {
      let list = [];
      let xAxis = []
      // 修复：从索引0开始遍历，不跳过第一个数据点
      for (let i = 0; i < data.length; i++) {
        xAxis.push(data[i].time)
        // 保留所有数据点（包括0值），让图表自动处理Y轴范围
        list.push(data[i].value);
      }
      this.line = {
        legend: {
            data: [this.item.name],
            textStyle: { color: '#b8d9ff' }
        },
        tooltip: { trigger: 'axis' },
        grid: { left: 60, right: 20, top: 80, bottom: 30 },
        dataZoom: [
          {
            show: true,
            realtime: true,
            start: data.length,
            end: data.length + 30,
            xAxisIndex: [0, 1]
          }
        ],
        xAxis: {
            type: 'category',
            data: xAxis,
            axisLine: { onZero: true },
            axisLine: { lineStyle: { color: '#1ed6ff' } },
            axisLabel: { color: '#b8d9ff' }
        },
        yAxis: {
            type: 'value',
            axisLine: { lineStyle: { color: '#1ed6ff' } },
            axisLabel: { color: '#b8d9ff' },
            // 让ECharts自动计算Y轴范围，支持负数显示
            scale: true
        },
        series: [
          {
            name: this.item.name,
            type: 'line',
            symbolSize: 0,
            areaStyle: {},
            data: list
          }
        ]
      };
    },
    getDeviceHistoryByPropertyId () {
      // console.log(this.item.history)
      this.loading = true
      this.query.startTime = this.date
      this.query.dateType = this.dateType
      getDeviceHistoryByPropertyId(this.item.history[0].deviceId, this.item.history[0].propertyId, this.query).then(response => {
        this.loading = false
        // console.log(response.data)
        // this.list = response.data
        this.doLine(response.data.data)
      })
    }
  },
  created() {
    // this.doLine()
    this.getDeviceHistoryByPropertyId()
  }
}
</script>
