<template>
  <div>
    <el-dialog :title="title" :visible.sync="open" append-to-body width="90%">
      <div class="b-all p-10 def-br df-l">
        <div class="m-l-lg">
          日期：
          <el-date-picker
            v-model="date"
            type="date"
            placeholder="选择日期"
            format="yyyy-MM-dd"
            value-format="yyyy-MM-dd"
            size="mini">
          </el-date-picker>
        </div>
        <div class="m-l-lg">
          <el-button type="primary" size="mini" @click="handleSearch">查询</el-button>
        </div>
      </div>

      <div v-if="loading" style="height: 75vh;" class="df-c">
        <i class="el-icon-loading" size="60"></i>
      </div>
      <div class="m-t" v-else :gutter="10" style="height: 75vh; overflow: auto;">
        <LineChart :chart-data="chartData" height="75vh" />
      </div>
    </el-dialog>
  </div>
</template>
<script>
import { getDeviceHistoryByPropertyId } from '@/api/business/device'
import LineChart from '../../dashboard/LineChart.vue'

export default {
  name: "DeviceHistory",
  components: {
    LineChart,
  },
  props: {
  },
  data() {
    return {
      open: false,
      loading: false,
      deviceId: '',
      propertyId: '',
      title: '',
      date: '',
      chartData: {},
      list: []
    }
  },
  watch: {
  },
  methods: {
    doLine () {
      let xAxis = [];
      let data = [];
      for (let i = 1; i < this.list.length; i++) {
        // let now = new Date((base += oneDay));
        xAxis.push(this.list[i].time);
        data.push(parseFloat(this.list[i].value));
      }
      console.log(data)

      this.chartData = {
        tooltip: {
          trigger: 'axis',
          position: function (pt) {
            return [pt[0], '0px'];
          }
        },
        xAxis: {
            type: 'category',
            data: xAxis,
            axisLine: { lineStyle: { color: '#1ed6ff' } },
            axisLabel: { color: '#b8d9ff' },
            splitLine: { show: false }
        },
        yAxis: {
          type: 'value',
          boundaryGap: [0, '100%']
        },
        dataZoom: [
          {
            type: 'inside',
            start: 0,
            end: 100
          },
          {
            start: 0,
            end: 100
          }
        ],
        series: [
          {
            name: '',
            type: 'line',
            data: data,
            markPoint: {
              data: [
                { type: 'max', name: '最高值', label: { color: '#fff', fontSize: 12 }, itemStyle: { color: '#ff4141' } },
                { type: 'min', name: '最低值', label: { color: '#fff', fontSize: 12 }, itemStyle: { color: '#d11919' } }
              ]
            },
            markLine: {
              data: [{ yAxis: 60, name: '同行标准' }],
              lineStyle: { color: '#3fd67f', type: 'dashed' },
              label: { show: true, position: 'end', formatter: '同行标准', color: '#ebecec' }
            }
          }
        ]
      };
    },
    setNowDay () {
      this.date = new Date().toISOString().substring(0, 10)
    },
    init () {
      this.setNowDay()
    },
    handleShow(title, deviceId, propertyId) {
      this.title = title
      this.deviceId = deviceId
      this.propertyId = propertyId
      this.open = true
      this.handleSearch()
    },
    handleSearch () {
      this.loading = true
      getDeviceHistoryByPropertyId(this.deviceId, this.propertyId, { startTime: this.date }).then(response => {
        this.loading = false
        this.list = response.data.data
        this.doLine()
      })
    }
  },
  created() {
    this.init()
  }
}
</script>