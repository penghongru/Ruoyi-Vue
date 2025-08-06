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
          <!-- {{ list }} -->
        </div>
      </el-col>
    </el-row>
  </div>
</template>
<script>
import { getProduct } from "@/api/business/product";
import { getDeviceHistory } from '@/api/business/device'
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
      chartData: {},
      list: []
    }
  },
  watch: {
    device: function () {
      var modelArr = this.device.model.split('-')
      this.modelKey = modelArr[1]
      if (this.device && this.device.id) {
        this.getProduct()
      }
    },
    deviceObj: {
      handler: function (newVal, oldVal) {
        // 当deviceObj发生变化时，更新图表数据
        if (newVal && newVal.length > 0) {
          this.getProduct()
        }
      },
      deep: true, // 深度监听数组变化
      immediate: true // 立即执行一次
    }
  },
  methods: {
    getDeviceHistory() {
      getDeviceHistory(this.device.id).then(response => {
        this.list = response.data
        this.refChartData()
      })
    },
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

      var xAxisData = []
      var legendData = []
      var seriesList = []
      for (var idx in this.list) {
        if (this.isShow(this.list[idx].code)) {
          legendData.push(this.list[idx].name)
          var series = {}
          series.name = this.list[idx].name
          series.type = 'line'
          series.data = []
          xAxisData = []
          for (var i in this.list[idx].history) {
            series.data.push(this.list[idx].history[i].value)
            xAxisData.push(this.list[idx].history[i].loadDate)
          }
          seriesList.push(series)
        }
      }

      this.chartData = {
        grid: {
          left: 10,
          right: 10,
          bottom: 50,
          top: 30,
          containLabel: true
        },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'cross'
          }
        },
        xAxis: {
          data: xAxisData, // 时间轴数据
          boundaryGap: false,
          axisTick: {
            show: false
          }
        },
        // tooltip: {
        //   trigger: 'item',
        //   formatter: '{a} <br/>{b} : {c}'
        // },
        yAxis: {
          axisTick: {
            show: false
          }
        },
        legend: {
          orient: 'horizontal', // 水平排列
          bottom: '0', // 距离底部 5%
          data: legendData
        },
        series: seriesList
      };

      // 完整使用时需补充各系列的 data 数据，最终结合 ECharts 实例：
      // const chart = echarts.init(document.getElementById('chart'));
      // chart.setOption(chartData);
    },
    isShow (code) {
      // properties
      for (var idx in this.product.properties) {
        if (this.product.properties[idx].code === code) {
          return this.product.properties[idx].isChart === '1'
        }
      }
      return false
    },
    getProduct () {
      if (this.device && this.device.productId) {
        getProduct(this.device.productId).then(response => {
          this.product = response.data
          this.getDeviceHistory()
        })
      }
    }
  },
  created() {
    this.getProduct()
    // this.refChartData()
    var modelArr = this.device.model.split('-')
    this.modelKey = modelArr[1]
  }
}
</script>