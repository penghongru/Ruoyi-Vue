<template>
  <div>
    <el-row>
      <el-col :span="12">
        <div class="p-20">
          <div class="box-bg p-20">
            <el-row class="df-l">
              <el-col style="width: 160px; margin-right: 10px;">
                <el-row :gutter="10" class="t-c f12 pull-center-all">
                  <el-col :span="12">
                    <div class="w100">
                      <div class="b-black-2 p-l p-r p-t-xs" style="width: 65%; border-radius: 4px 4px 0 0;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div class="b-black-2 h-200 def-br p-5">
                        <DryingRun ref="dryingRun1" :is-bg="dryingRunObj.isBg1" />
                      </div>
                      <div class="b-black-2 p-l p-r p-b-xs" style="width: 65%; border-radius: 0 0 4px 4px;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div style="width: 8px; height: 10px; background-color: #000;"></div>
                      <div class="p-l-lg p-r-lg">
                        <img src="@/assets/images/ge.png" style="width: 26px;" />
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="12">
                    <div class="w100">
                      <div class="b-black-2 p-l p-r p-t-xs" style="width: 65%; border-radius: 4px 4px 0 0;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div class="b-black-2 h-200 def-br p-5">
                        <DryingRun ref="dryingRun2" :is-bg="dryingRunObj.isBg2" />
                      </div>
                      <div class="b-black-2 p-l p-r p-b-xs" style="width: 65%; border-radius: 0 0 4px 4px;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div style="width: 8px; height: 10px; background-color: #000;"></div>
                      <div class="p-l-lg p-r-lg">
                        <img src="@/assets/images/ge.png" style="width: 26px;" />
                      </div>
                    </div>
                  </el-col>
                </el-row>
              </el-col>
              <el-col :span="16" class="f12">
                <Mi01 v-if="modelKey === '01'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
                <Mi02 v-if="modelKey === '02'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
                <Mi03 v-if="modelKey === '03'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
                <Mi04 v-if="modelKey === '04'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
                <Mi05 v-if="modelKey === '05'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
                <Mi06 v-if="modelKey === '06'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
                <Mi07 v-if="modelKey === '07'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
                <Mi08 v-if="modelKey === '08'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
                <Mi09 v-if="modelKey === '09'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
                <Mi10 v-if="modelKey === '10'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
                <Mi11 v-if="modelKey === '11'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
                <Mi12 v-if="modelKey === '12'" :device="device" :device-obj="deviceObj" :obj="obj" @confirmOpenClose="confirmOpenClose" />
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

    <el-dialog :title="title" :visible.sync="open" append-to-body width="520px">
      <div class="m-t">
        请输入远程操控密码
      </div>
      <div class="m-t-xs">
        <el-input v-model="password" placeholder="请输入远程操控密码" />
      </div>
      <div class="dialog-footer m-t">
        <el-button @click="open = false">取 消</el-button>
        <el-button type="primary" @click="submitForm" :loading="post">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import { getProduct } from "@/api/business/product";
import { getDeviceHistory, startDevice, stopDevice } from '@/api/business/device'
import { listConfig } from '@/api/system/config'
import LineChart from '../../dashboard/LineChart.vue'
import DryingRun from './drying-run.vue'
import Mi01 from './mi/01.vue'
import Mi02 from './mi/02.vue'
import Mi03 from './mi/03.vue'
import Mi04 from './mi/04.vue'
import Mi05 from './mi/05.vue'
import Mi06 from './mi/06.vue'
import Mi07 from './mi/07.vue'
import Mi08 from './mi/08.vue'
import Mi09 from './mi/09.vue'
import Mi10 from './mi/10.vue'
import Mi11 from './mi/11.vue'
import Mi12 from './mi/12.vue'
import dryingBg from '@/assets/images/drying-bg.png'

export default {
  name: "DryingInfo",
  components: {
    LineChart,
    DryingRun,
    Mi01,
    Mi02,
    Mi03,
    Mi04,
    Mi05,
    Mi06,
    Mi07,
    Mi08,
    Mi09,
    Mi10,
    Mi11,
    Mi12,
  },
  props: {
    device: {
      type: Object
    },
    deviceObj: {
      type: Array
    },
    // 设备启停状态
    deviceRunStatus: {
      type: String,
      default: null
    }
  },
  data() {
    return {
      obj: {
        A001011: null
      },
      modelKey: '',
      dryingBg: dryingBg,
      chartData: {},
      list: [],
      lineY: 0,
      title: '',
      open: false,
      post: false,
      password: '',
      configPwd: '',
      dryingRunObj: {
        isBg1: false,
        isBg2: true
      }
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
    },
    'obj.A001011': function () {
      console.log(this.obj.A001011)
      if (this.obj.A001011 > 300) {
        this.runLine1Up()
      } else if (this.obj.A001011 < 50) {
        this.runLine2Up()
      }
    }
  },
  methods: {
    runLine1Up() {
      this.$refs.dryingRun1.moveDown()
      this.$refs.dryingRun2.moveUp()
    },
    runLine2Up() {
      this.$refs.dryingRun1.moveUp()
      this.$refs.dryingRun2.moveDown()
    },
    getDeviceHistory() {
      getDeviceHistory(this.device.id).then(response => {
        this.list = response.data
        this.refChartData()
      })
    },
    submitForm () {
      if (!this.password) {
        this.$message.error('请输入密码')
        return
      }
      if (this.password !== this.configPwd) {
        this.$message.error('密码错误')
        return
      }

      this.post = true

      // 根据真实的设备启停状态决定操作
      if (this.deviceRunStatus === '停止') {
        // 当前是停止状态 → 执行启动
        startDevice(this.device.id).then(response => {
          this.$message.success('启动成功')
          this.getDeviceHistory()
          this.post = false
          this.open = false
          this.password = ''

          // 刷新设备启停状态
          this.$emit('refresh-run-status')
        }).catch(() => {
          this.post = false
        })
      } else if (this.deviceRunStatus === '运行') {
        // 当前是运行状态 → 执行停止
        stopDevice(this.device.id).then(response => {
          this.$message.success('停止成功')
          this.getDeviceHistory()
          this.post = false
          this.open = false
          this.password = ''

          // 刷新设备启停状态
          this.$emit('refresh-run-status')
        }).catch(() => {
          this.post = false
        })
      } else {
        this.$message.error('设备状态未知,无法操作')
        this.post = false
      }
    },
    confirmOpenClose() {
      // 使用真实的设备启停状态
      if (!this.deviceRunStatus) {
        this.$message.warning('设备状态未知,请稍后再试')
        return
      }

      // 根据真实状态设置弹窗标题
      if (this.deviceRunStatus === '运行') {
        this.title = '确定要停止设备吗?'
      } else if (this.deviceRunStatus === '停止') {
        this.title = '确定要启动设备吗?'
      } else {
        this.$message.warning('设备状态异常,无法操作')
        return
      }

      this.open = true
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
          this.modelKey = '01'
          for (var idx in this.product.models) {
            if (this.product.models[idx].code === this.device.model) {
              this.modelKey = this.product.models[idx].type
            }
          }
        })
      }
    },
    listConfig () {
      listConfig({ configKey: 'remote_control_password' }).then(response => {
        if (response.rows && response.rows[0]) {
          this.configPwd = response.rows[0].configValue
        }
      })
    }
  },
  created() {
    this.getProduct()
    this.listConfig()
  }
}
</script>

<style>
.x-axis {
  transform: rotateX(180deg);
}
</style>
