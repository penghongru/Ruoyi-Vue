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
      单位能耗
    </div>
    <div class="m-t">
      <LineChart :chart-data="energyUseRateAnalysisData" :height="(bottomHeight - 120) + 'px'" />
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
import { energyUseRateAnalysisV2, materialDeviceStatus } from '@/api/dashboard'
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
      energyUseRateAnalysisData: {},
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
    getEnergyUseRateAnalysisData () {
      energyUseRateAnalysisV2().then(res => {
        this.$emit('upRefTime')
        this.energyUseRateAnalysisData = {
            tooltip: { trigger: 'axis' },
            legend: {
                data: ['用水', '用电', '用气', '压力露点', '能源利用率', '单位生产能耗'],
                textStyle: { color: '#b8d9ff' }
            },
            grid: { left: 60, right: 20, top: 80, bottom: 30 },
            xAxis: {
                type: 'category',
                data: res.data.xAxis,
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' }
            },
            yAxis: {
                type: 'value',
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' }
            },
            series: [
                { name: '用水', type: 'bar', data: res.data.waters, barWidth: 12, itemStyle: { color: '#C0D0E0' } },
                { name: '用电', type: 'bar', data: res.data.electricitys, barWidth: 12, itemStyle: { color: '#87B2D8' } },
                { name: '用气', type: 'bar', data: res.data.gasses, barWidth: 12, itemStyle: { color: '#4678B4' } },
                { name: '压力露点', type: 'bar', data: res.data.dewPoints, barWidth: 12, itemStyle: { color: '#1E3C78' } },
                { name: '能源利用率', type: 'bar', data: res.data.lossRates, barWidth: 12, itemStyle: { color: '#0F203E' } },
                {
                    name: '单位生产能耗', type: 'line', data: res.data.productions, symbol: 'circle', symbolSize: 8, lineStyle: { color: '#fff' }, itemStyle: { color: '#fff' },
                    markPoint: {
                        data: [
                            { type: 'max', name: '最高值', label: { color: '#fff', fontSize: 12 }, itemStyle: { color: '#1E3C78' } },
                            { type: 'min', name: '最低值', label: { color: '#fff', fontSize: 12 }, itemStyle: { color: '#0F203E' } }
                        ]
                    },
                    markLine: {
                        data: [{ yAxis: 60, name: '同行标准' }],
                        lineStyle: { color: '#3fd67f', type: 'dashed' },
                        label: { show: true, position: 'end', formatter: '同行标准', color: '#E0F3FF' }
                    }
                }
            ]
        }
      })
    }
  },
  mounted () {
    this.materialDeviceStatus()
    this.getEnergyUseRateAnalysisData()
  }
}
</script>
