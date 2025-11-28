<template>
  <div class="p-10" style="color: #fff;">
    <div class="f16">
      设备状态
    </div>

    <div class="df-c w100 m-t">
      <div class="f14 w100">干燥机</div>
      <div class="m-l w100 t-c p-10 br-5" style="background-color: rgb(100 220 19);">
        <div class="f14">运行</div>
        <div class="f16">{{ materialDeviceStatusData.dryer.running }}</div>
      </div>
      <div class="m-l w100 t-c p-10 br-5" style="background-color: rgb(193 31 3);">
        <div class="f14">停机</div>
        <div class="f16">{{ materialDeviceStatusData.dryer.shutdown }}</div>
      </div>
      <div class="m-l w100 t-c p-10 br-5" style="background-color: rgb(114 115 116);">
        <div class="f14">离线</div>
        <div class="f16">{{ materialDeviceStatusData.dryer.offline }}</div>
      </div>
      <div class="m-l w100 t-c p-10 br-5" style="background-color: rgb(0 80 161);">
        <div class="f14">保养</div>
        <div class="f16">{{ materialDeviceStatusData.dryer.maintain }}</div>
      </div>
      <div class="m-l w100 t-c p-10 br-5" style="background-color: rgb(239 119 5);">
        <div class="f14">故障</div>
        <div class="f16">{{ materialDeviceStatusData.dryer.fault }}</div>
      </div>
    </div>
    <div class="df-c w100 m-t">
      <div class="f14 w100">空压机</div>
      <div class="m-l w100 t-c p-10 br-5" style="background-color: rgb(100 220 19);">
        <div class="f14">运行</div>
        <div class="f16">{{ materialDeviceStatusData.compressor.running }}</div>
      </div>
      <div class="m-l w100 t-c p-10 br-5" style="background-color: rgb(193 31 3);">
        <div class="f14">停机</div>
        <div class="f16">{{ materialDeviceStatusData.compressor.shutdown }}</div>
      </div>
      <div class="m-l w100 t-c p-10 br-5" style="background-color: rgb(114 115 116);">
        <div class="f14">离线</div>
        <div class="f16">{{ materialDeviceStatusData.compressor.offline }}</div>
      </div>
      <div class="m-l w100 t-c p-10 br-5" style="background-color: rgb(0 80 161);">
        <div class="f14">保养</div>
        <div class="f16">{{ materialDeviceStatusData.compressor.maintain }}</div>
      </div>
      <div class="m-l w100 t-c p-10 br-5" style="background-color: rgb(239 119 5);">
        <div class="f14">故障</div>
        <div class="f16">{{ materialDeviceStatusData.compressor.fault }}</div>
      </div>
    </div>

    <div class="f16 m-t-lg">
      设备状态
    </div>
    <div class="df-c">
      <el-row :gutter="20" class="t-c m-t">
        <el-col :span="8">
          <div class="quan2">
            <div class="f30 label">
              {{ materialDeviceStatusData.outAirCompress }}
            </div>
            <div class="f12 m-t-xs">
              排气压力（bar）
            </div>
          </div>
        </el-col>
        <el-col :span="8">
          <div class="quan2">
            <div class="f30 label">
              {{ materialDeviceStatusData.dewPoint }}
            </div>
            <div class="f12 m-t-xs">
              压力露点（`C）
            </div>
          </div>
        </el-col>
        <el-col :span="8">
          <div class="quan2">
            <div class="f30 label">
              {{ materialDeviceStatusData.realtimeFlow }}
            </div>
            <div class="f12 m-t-xs">
              瞬时流量（m/h）
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <div class="f16 m-t-lg">
      气电比(kw.h/m³)
    </div>
    <div class="m-t">
      <LineChart :chart-data="energyUnitCostTrendData" :height="(bottomHeight - 120) + 'px'" />
    </div>

    <div class="f16 m-t-lg">
      设备管理
    </div>
    <div class="m-t">
      <table class="w100 t-c f12" style="border-collapse: collapse; border-spacing: 0;">
        <tr class="item">
          <th style="height: 45px;"></th>
          <th>
            设备名称
          </th>
          <th>
            设备型号
          </th>
          <th>
            时间
          </th>
          <th>
            提醒类型
          </th>
          <th>
            处理状态
          </th>
        </tr>
        <tr>
          <td>
          </td>
          <td>
          </td>
          <td>
          </td>
          <td>
          </td>
          <td>
          </td>
          <td>
          </td>
        </tr>
        <tr>
          <td>
          </td>
          <td>
          </td>
          <td>
          </td>
          <td>
          </td>
          <td>
          </td>
          <td>
          </td>
        </tr>
      </table>
    </div>
  </div>
</template>
<script>
import { energyUnitCostTrendV2, materialDeviceStatus } from '@/api/dashboard'
import LineChart from '../../../dashboard/LineChart.vue'
export default {
  components: {
    LineChart
  },
  props: {
    list: {
      type: Array,
      default: () => []
    }
  },
  data () {
    return {
      energyUnitCostTrendData: {},
      materialDeviceStatusData: {},
      bottomHeight: 300
    }
  },
  methods: {
    materialDeviceStatus () {
      var postData = []
      for (var idx in this.list) {
        if (this.list[idx].type === 'device') {
          postData.push(this.list[idx].id)
        }
      }
      materialDeviceStatus(postData).then(res => {
        // console.log(res)
        this.materialDeviceStatusData = res.data
        this.$emit('upRefTime')
      })
    },
    getEnergyUnitCostTrend () {
      energyUnitCostTrendV2().then(res => {
        this.$emit('upRefTime')
        // 目标值与首页保持一致，硬编码为0.85
        const targetValue = 0.85
        const targetData = res.data.xAxis.map(() => targetValue)
        this.energyUnitCostTrendData = {
            grid: { left: 40, right: 20, top: 30, bottom: 30 },
            tooltip: {
                trigger: 'axis',
                formatter: '{b}: {c} kw.h/m³'
            },
            xAxis: {
                type: 'category',
                data: res.data.xAxis,
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' }
            },
            yAxis: {
                type: 'value',
                name: 'kw.h/m³',
                nameTextStyle: { color: '#b8d9ff' },
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' },
                splitLine: { lineStyle: { color: '#1ed6ff22' } }
            },
            series: [
                {
                    name: '气电比',
                    type: 'bar',
                    data: res.data.unitCost,
                    barWidth: 14,
                    itemStyle: { color: '#6ec6ff' }
                },
                {
                    name: '目标值',
                    type: 'line',
                    data: targetData,
                    symbol: 'circle',
                    symbolSize: 8,
                    lineStyle: { color: '#fff' },
                    itemStyle: { color: '#fff' },
                    markLine: {
                        data: [{ yAxis: targetValue, name: '目标值' }],
                        lineStyle: { color: '#3fd67f', type: 'dashed' },
                        label: { show: true, position: 'end', formatter: '目标值', color: '#3fd67f' }
                    }
                }
            ]
        }
      })
    }
  },
  mounted () {
    this.materialDeviceStatus()
    this.getEnergyUnitCostTrend()
  }
}
</script>
