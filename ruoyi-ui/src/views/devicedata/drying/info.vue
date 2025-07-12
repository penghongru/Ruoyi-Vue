<template>
  <div>
    <el-row>
      <el-col :span="12">
        <div class="p-20">
          <div class="box-bg p-20">
            <el-row :gutter="15">
              <el-col :span="8">
                <el-row :gutter="10" class="t-c f12 pull-center-all">
                  <el-col :span="12">
                    <div class="w100">
                      <div class="b-black-2 p-l p-r" style="width: 75%; border-radius: 4px 4px 0 0;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div class="b-black-2 h-200 def-br p-5">
                        <div style="width: 75%; border-radius: 4px 4px 0 0; height: 100%; background-color: #aee4ff;">

                        </div>
                      </div>
                      <div class="b-black-2 p-l p-r" style="width: 75%; border-radius: 0 0 4px 4px;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div style="width: 8px; height: 10px; background-color: #000;"></div>
                      <div class="p-l-lg p-r-lg">
                        <img src="@/assets/images/ge.png" class="w100" />
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="12">
                    <div class="w100">
                      <div class="b-black-2 p-l p-r" style="width: 75%; border-radius: 4px 4px 0 0;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div class="b-black-2 h-200 def-br p-5">
                        <div style="width: 75%; border-radius: 4px 4px 0 0; height: 100%; background-color: #ff8324;">

                        </div>
                      </div>
                      <div class="b-black-2 p-l p-r" style="width: 75%; border-radius: 0 0 4px 4px;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div style="width: 8px; height: 10px; background-color: #000;"></div>
                      <div class="p-l-lg p-r-lg">
                        <img src="@/assets/images/ge.png" class="w100" />
                      </div>
                    </div>
                  </el-col>
                </el-row>
              </el-col>
              <el-col :span="16" class="f12">
                <Mia v-if="modelKey === 'A'" :device="device" :device-obj="deviceObj" @confirmOpenClose="confirmOpenClose" />
                <Mib v-if="modelKey === 'B'" :device="device" :device-obj="deviceObj" @confirmOpenClose="confirmOpenClose" />
                <Mitw v-if="modelKey === 'TW'" :device="device" :device-obj="deviceObj" @confirmOpenClose="confirmOpenClose" />
                <Minfgc v-if="modelKey === 'NFGC'" :device="device" :device-obj="deviceObj" @confirmOpenClose="confirmOpenClose" />
              </el-col>
            </el-row>
          </div>
        </div>
      </el-col>
      <el-col :span="12">
        <div class="p-20">
          <LineChart :chart-data="chartData" height="375px" />
        </div>
      </el-col>
    </el-row>
  </div>
</template>
<script>
import LineChart from '../../dashboard/LineChart.vue'
import Mia from './mi/a.vue'
import Mib from './mi/b.vue'
import Mitw from './mi/tw.vue'
import Minfgc from './mi/nfgc.vue'

export default {
  name: "DryingInfo",
  components: {
    LineChart,
    Mia,
    Mib,
    Mitw,
    Minfgc
  },
  props: {
    device: {
      type: Object
    },
    deviceObj: {
      type: Array
    }
  },
  data() {
    return {
      modelKey: '',
      chartData: {}
    }
  },
  watch: {
    device: function () {
      var modelArr = this.device.model.split('-')
      this.modelKey = modelArr[1]
    },
    deviceObj: {
      handler: function (newVal, oldVal) {
        // 当deviceObj发生变化时，更新图表数据
        if (newVal && newVal.length > 0) {
          this.refChartData()
        }
      },
      deep: true, // 深度监听数组变化
      immediate: true // 立即执行一次
    }
  },
  methods: {
    confirmOpenClose() {
      if (this.device.gatewayStatus === '离线') {
        this.$confirm('确定要关闭设备开关吗').then(_ => {
          
        }).catch(_ => {});
      } else {
        this.$confirm('确定要启动设备开关吗').then(_ => {
          
        }).catch(_ => {});
      }
    },
    refChartData () {
      this.chartData = {
        grid: {
          left: 10,
          right: 10,
          bottom: 50,
          top: 30,
          containLabel: true
        },
        xAxis: {
          data: ['10:24:00', '10:24:00'], // 时间轴数据
          boundaryGap: false,
          axisTick: {
            show: false
          }
        },
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b} : {c} ({d}%)'
        },
        yAxis: {
          axisTick: {
            show: false
          }
        },
        legend: {
          orient: 'horizontal', // 水平排列
          bottom: '0', // 距离底部 5%
          data: ['气量(万m³)', '电量(kw.h)', '进气温度(℃)', '压差(bar)', '压力露点(℃td)', '瞬时流量(m³/min)', '工作压力(bar)', '再生气耗(%)']
        },
        series: [
          {
            name: '气量(万m³)',
            type: 'line',
            symbol: 'triangle', // 三角形标记
            data: [1, 1]
          },
          {
            name: '电量(kw.h)',
            type: 'line',
            symbol: 'diamond', // 菱形标记
            data: [1, 1]
          },
          {
            name: '进气温度(℃)',
            type: 'line',
            symbol: 'circle', // 圆形标记
            data: [33, 33] // 示例数据，按图中进气温度值
          },
          {
            name: '压差(bar)',
            type: 'line',
            symbol: 'diamond', // 菱形标记
            data: [1, 1]
          },
          {
            name: '压力露点(℃td)',
            type: 'line',
            symbol: 'triangle', // 三角形标记
            data: [-80, -80] // 示例数据
          },
          {
            name: '瞬时流量(m³/min)',
            type: 'line',
            symbol: 'rect', // 矩形标记
            data: [1, 1]
          },
          {
            name: '工作压力(bar)',
            type: 'line',
            symbol: 'roundRect', // 圆角矩形标记
            data: [7, 7] // 示例数据
          },
          {
            name: '再生气耗(%)',
            type: 'line',
            symbol: 'rect', // 矩形标记
            data: [1, 1]
          }
        ]
      };

      // 完整使用时需补充各系列的 data 数据，最终结合 ECharts 实例：
      // const chart = echarts.init(document.getElementById('chart'));
      // chart.setOption(chartData);
    }
  },
  created() {
    this.refChartData()
    var modelArr = this.device.model.split('-')
    this.modelKey = modelArr[1]
  }
}
</script>