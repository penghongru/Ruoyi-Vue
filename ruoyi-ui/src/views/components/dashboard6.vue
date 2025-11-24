<template>
  <div class="dashboard-box-info">
    <data-drilling></data-drilling>

    <img :src="customerInfo.logo" class="pos-a" style="top: 0px; left: 20px; width: 60px; z-index: 99;" />
    <div class="dashboard-header">
        {{ customerInfo.systemName }}
    </div>
    <div class="dashboard-main p-l-lg p-r-lg">
      <el-row :gutter="10">
        <el-col :span="6">
          <div class="dashboard-div dashboard-div2" style="height: 460px;">
            <div class="dashboard-div-title2">
              <div class="df-sb">
                <div>总能耗费用</div>
              </div>
            </div>
            <div class="p-10 df-c m-t">
              <div class="f30 df-c">
                <div v-for="(item, idx) in energyConsumptionData.productionCost.today" :key="'i-' + idx" style="border-radius: 4px; border: 1px solid #3f88f0; margin: 0 2px; width: 28px; text-align: center;">
                  {{ item }}
                </div>
                <!-- {{ energyConsumptionData.productionCost.today }} -->
              </div>
              <div class="f14 m-l-xs p-t-lg">元</div>
            </div>
            <div class="m-t-lg w100 df-c pos-r">
              <Meter :chart-data="energyConsumptionMeterData.electricity" v-if="energyConsumptionMeterData.electricity.series" />
              <div class="pos-a f11" style="top: 108px;">实时用电</div>
              <div class="pos-a f11" style="top: 120px;">
                昨日：{{ formatValue(energyConsumptionData.electricity.yesterday) }} KWH
              </div>
            </div>

            <div class="df-c m-ts">
              <div class="w100 df-c pos-r">
                <Meter :chart-data="energyConsumptionMeterData.water" v-if="energyConsumptionMeterData.water.series" />
                <div class="pos-a f12" style="top: 55px;">实时用水</div>
                <div class="pos-a f12" style="top: 120px;">
                  昨日：{{ formatValue(energyConsumptionData.water.yesterday) }} 吨
                </div>
              </div>

              <div class="w100 df-c pos-r">
                <Meter :chart-data="energyConsumptionMeterData.carbon" v-if="energyConsumptionMeterData.carbon.series" />
                <div class="pos-a f12" style="top: 55px;">实时碳排放</div>
                <div class="pos-a f12" style="top: 120px;">
                  昨日：{{ formatValue(energyConsumptionData.carbon.yesterday) }} kgCO₂
                </div>
              </div>
            </div>

          </div>
        </el-col>
        <el-col :span="12">
          <div class="dashboard-div dashboard-div2" style="height: 200px;">
            <div class="dashboard-div-title2">
              <div class="df-sb">
                <div>空压系统数据</div>
              </div>
            </div>

            <el-row :gutter="10">
              <el-col :span="14">
                <div class="w100 df-c m-t-lg f12">
                  <div class="w100 df-c m-t-lg">
                    <div class="w100 t-c">
                      <div class="df-c" style="height: 33px;">电压（v）</div>
                      <div class="m-t f30">
                        {{ totalData.voltage }}
                      </div>
                    </div>
                    <div class="w100 t-c">
                      <div class="df-c" style="height: 33px;">瞬时流量<br/>（Nm³/h）</div>
                      <div class="m-t f30">
                        {{ totalData.instantFlow }}
                      </div>
                    </div>
                    <div class="w100 t-c">
                      <div class="df-c" style="height: 33px;">排气温度<br/>（℃）</div>
                      <div class="m-t f30">
                        {{ totalData.exhaustTemperature }}
                      </div>
                    </div>
                    <div class="w100 t-c">
                      <div class="df-c" style="height: 33px;">排气压力<br/>（Mpa）</div>
                      <div class="m-t f30">
                        {{ totalData.exhaustPressure }}
                      </div>
                    </div>
                    <div class="w100 t-c">
                      <div class="df-c" style="height: 33px;">末端压力<br/>（Mpa）</div>
                      <div class="m-t f30">
                        {{ totalData.terminalPressure }}
                      </div>
                    </div>
                  </div>
                </div>
              </el-col>
              <el-col :span="10">
                <div class="pos-r m-t-lg p-r-lg m-l">
                  <img src="@/assets/dashboard/dash-bg.png" class="w100" style="height: 120px;" />
                  <div class="df-c f12 pos-a" style="top: 0px; left: 10px; width: 90%; height: 120px; line-height: 25px; overflow: hidden; font-weight: 500;">
                    <div class="w100 t-c">
                      <div class="df-c" style="height: 33px; line-height: 16px;">总电耗（kW·h）</div>
                      <div class="m-t f30">
                        0
                      </div>
                    </div>
                    <div class="w100 t-c">
                      <div class="df-c" style="height: 33px; line-height: 16px;">总气量（m³）</div>
                      <div class="m-t f30">
                        0
                      </div>
                    </div>
                    <div class="w100 t-c">
                      <div class="df-c" style="height: 33px; line-height: 16px;">气电比（wk·h/m³）</div>
                      <div class="m-t f30">
                        0
                      </div>
                    </div>
                  </div>
                </div>
              </el-col>
            </el-row>


          </div>
          <div class="dashboard-div dashboard-div2" style="height: 250px;">
            <div class="dashboard-div-title2">
              系统流程图
            </div>

            <Monitor />
          </div>
        </el-col>
        <el-col :span="6">
          <div class="dashboard-div dashboard-div2" style="height: 200px;">
            <div class="dashboard-div-title2">
              <div class="df-sb" style="font-size: 14px; color: #fa5151;">
                <div>报警提醒</div>
              </div>
            </div>
            <div class="p-l-lg p-r-lg pos-r">
              <img src="@/assets/dashboard/bi.png" class="w100" style="height: 148px;" />

              <div class="pos-a f14" style="top: 0px; left: 0px; padding: 0px 10px; color: rgb(231 53 53); height: 140px; line-height: 25px; overflow: hidden; font-weight: 500;">
                <ul>
                  <li v-for="(faultBill, idx) in faultBillList" :key="'fb-' + idx">
                    {{ faultBill.description }}
                  </li>
                </ul>
              </div>
              <!-- {{ energyAnalysisSeasonData }} -->
            </div>
          </div>
          <div class="dashboard-div dashboard-div2" style="height: 250px;">
            <div class="dashboard-div-title2 pos-r" style="font-size: 14px;">
              总气量/末端压力/压力露点
              <div @click="setMore('panelRangeDailyData')" class="home-more m-t-xs">查看更多></div>
            </div>
            <div>
              <LineChart :chart-data="panelRangeDailyData" height="200px" />
            </div>
          </div>
        </el-col>
      </el-row>
      <el-row :gutter="10">
        <el-col :span="7">
          <div class="dashboard-div dashboard-div2 pos-r" :style="{ height: bottomHeight + 'px' }">
            <div class="dashboard-div-title2 pos-r">
              材料损耗率/良品率/压力露点
              <div @click="setMore('energyMaterialCostAnalysisData')" class="home-more m-t-lg">查看更多></div>
            </div>
            <!-- <div class="pos-a f14" style="top: 30px; right: 10px;">
              {{ energyMaterialCostAnalysisObj.todayMaterialLossRate }}%
              <span style="background-color: #259e53; padding: 1px 3px; color: #fff;">{{ energyMaterialCostAnalysisObj.materialLossRate }}%</span>
            </div> -->
            <div class="p-10 m-t-lg">
              <LineChart :chart-data="energyMaterialCostAnalysisData" :height="(bottomHeight - 80) + 'px'" />
            </div>
          </div>
        </el-col>
        <el-col :span="10">
          <div class="dashboard-div dashboard-div2 pos-r" :style="{ height: bottomHeight + 'px' }">
            <div class="dashboard-div-title2 pos-r">
              单位生产能耗/产值/压力露点
              <div @click="setMore('energyUseRateAnalysisData')" class="home-more m-t-lg">查看更多></div>
            </div>
            <!-- <div class="pos-a f14" style="top: 30px; right: 10px;">
              {{ energyUseRateAnalysisObj.todayProduction }}%
              <span style="background-color: #fa5151; padding: 1px 3px; color: #fff;">{{ energyUseRateAnalysisObj.m2mProduction }}%</span>
            </div> -->
            <div class="p-10 m-t-lg">
              <LineChart :chart-data="energyUseRateAnalysisData" :height="(bottomHeight - 80) + 'px'" />
            </div>
          </div>
        </el-col>
        <el-col :span="7">
          <div class="dashboard-div dashboard-div2 pos-r" :style="{ height: bottomHeight + 'px' }">
            <div class="dashboard-div-title2 pos-r">
              故障停机时间/压力露点
              <div @click="setMore('deviceRunningAnalysisData')" class="home-more m-t-lg">查看更多></div>
            </div>
            <!-- <div class="pos-a f14" style="top: 30px; right: 10px;">
              {{ deviceRunningAnalysisObj.todayDeviceRunRate }}分钟
              <span style="background-color: #fa5151; padding: 1px 3px; color: #fff;">{{ deviceRunningAnalysisObj.m2mDeviceRunRate }}%</span>
            </div> -->
            <div class="p-10 m-t-lg">
              <LineChart :chart-data="deviceRunningAnalysisData" :height="(bottomHeight - 80) + 'px'" />
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <el-dialog :title="moreObj.title" :visible.sync="moreObj.isOpen" width="520px" append-to-body>
      <!-- {{ datePickerObj }}
      {{ moreObj.key }} -->
      <div v-if="datePickerObj[moreObj.key]" class="m-t-lg df-l">
        <div style="width: 100px;">开始时间</div>

        <div>
          <el-date-picker
            v-model="datePickerObj[moreObj.key].startDate"
            type="date"
            style="width: 320px;">
          </el-date-picker>
        </div>
      </div>
      <div v-if="datePickerObj[moreObj.key]" class="m-t-lg df-l">
        <div style="width: 100px;">结束时间</div>

        <div>
          <el-date-picker
            v-model="datePickerObj[moreObj.key].endDate"
            type="date"
            style="width: 320px;">
          </el-date-picker>
        </div>
      </div>

      <div class="m-t-lg" style="margin-left: 100px;">
        <el-button @click="confirmMoreData">
          确认
        </el-button>
      </div>

    </el-dialog>
  </div>
</template>

<script>
import { listCustomer_info_config } from "@/api/basic/customer_info_config";
import { listFault_bill } from "@/api/business/fault_bill";
import { energyConsumptionV2, energyAnalysisSeasonV2, energyElectricityCostCategoryV2, energyMaterialCostAnalysisV2, energyUseRateAnalysisV2, deviceRunningAnalysisV2, panelRangeDaily, panelTodayAvg, realtimeStatistics } from '@/api/dashboard'
import { listMonitorDevice } from '@/api/business/device'
import DataDrilling from './dataDrilling.vue'
import DeviceItem from './deviceItem.vue'
import Monitor from './monitor.vue'
import LineChart from '../dashboard/LineChart.vue'
import Meter from '../dashboard/Meter.vue'
import { color } from "echarts";

export default {
  name: "Index",
  components: {
    DataDrilling,
    DeviceItem,
    Monitor,
    LineChart,
    Meter
  },
  data() {
    return {
      nowData: null,
      nowTime: null,
      timeType: 'day',
      bottomHeight: window.innerHeight - 663,
      energyConsumptionData: {
        electricity: {},
        water: {},
        gas: {},
        carbon: {},
        productionCost: {}
      },
      energyConsumptionMeterData: {
        water: {},
        electricity: {},
        carbon: {}
      },
      energyMaterialCostAnalysisObj: {
        todayMaterialLossRate: 0,
        materialLossRate: 0
      },
      energyAnalysisSeasonData: {
        current: {},
        m2m: {},
        y2y: {},
        electricityAnalysis: {}
      },
      energyUseRateAnalysisObj: {
        todayProduction: 0,
        m2mProduction: 0
      },
      energyElectricityCostCategoryData: {},
      energyCostTrendData: {
        line1: {},
        line2: {},
        line3: {},
      },
      deviceRunningAnalysisObj: {
        todayDeviceRunRate: 0,
        m2mDeviceRunRate: 0
      },
      totalData: {},
      energyMaterialCostAnalysisData: {},
      energyUseRateAnalysisData: {},
      deviceRunningAnalysisData: {},
      realtimeStatisticsData: {
        '实时用水':  [],
        '实时用气':  [],
        '实时用电':  [],
        '实时露点':  []
      },
      customerInfo: {},
      deviceObj: {},
      deviceList: [],
      faultBillList: [],
      panelRangeDailyData: {},
      datePickerObj: {
        panelRangeDailyData: {
          startDate: '',
          endDate: ''
        },
        energyMaterialCostAnalysisData: {
          startDate: '',
          endDate: ''
        },
        energyUseRateAnalysisData: {
          startDate: '',
          endDate: ''
        },
        deviceRunningAnalysisData: {
          startDate: '',
          endDate: ''
        }
      },
      moreObj: {
        isOpen: false,
        title: '',
        key: ''
      }
    };
  },
  methods: {
    // 获取今天的日期
    getToday() {
      const date = new Date();
      return this.formatDate(date);
    },
    // 获取N天前的日期
    getDateBefore(days) {
      const date = new Date();
      date.setDate(date.getDate() - days);
      return this.formatDate(date);
    },
    // 格式化日期为 yyyy-MM-dd
    formatDate(date) {
      const year = date.getFullYear();
      const month = String(date.getMonth() + 1).padStart(2, '0');
      const day = String(date.getDate()).padStart(2, '0');
      return `${year}-${month}-${day}`;
    },
    getDateStrByDate (date) {
      console.log('----->', date)
      date = new Date(date);
      const year = date.getFullYear();
      // getMonth() 返回 0-11，所以需要 +1
      const month = date.getMonth() + 1;
      const day = date.getDate();

      // 使用 String.padStart(2, '0') 确保月份和日期都是两位数
      // 例如：9 -> '09'，12 -> '12'
      return `${year}-${String(month).padStart(2, '0')}-${String(day).padStart(2, '0')}`;
    },
    initDatePickerObj () {
      var now = (new Date()).getTime()

      var startDate = this.getDateStrByDate(now - 7 * 24 * 60 * 60 * 1000)
      var endDate = this.getDateStrByDate(now)
      this.datePickerObj['panelRangeDailyData'].startDate = startDate
      this.datePickerObj['panelRangeDailyData'].endDate = endDate
      
      this.datePickerObj['energyMaterialCostAnalysisData'].startDate = startDate
      this.datePickerObj['energyMaterialCostAnalysisData'].endDate = endDate

      this.datePickerObj['energyUseRateAnalysisData'].startDate = startDate
      this.datePickerObj['energyUseRateAnalysisData'].endDate = endDate

      this.datePickerObj['deviceRunningAnalysisData'].startDate = startDate
      this.datePickerObj['deviceRunningAnalysisData'].endDate = endDate

      

      console.log(this.datePickerObj)
    },
    setMore (key) {
      this.moreObj.isOpen = true
      this.moreObj.key = key
      if (key === 'panelRangeDailyData') {
        this.moreObj.title = '总气量/末端压力/压力露点时间设置'
      } else if (key === 'energyMaterialCostAnalysisData') {
        this.moreObj.title = '材料损耗率/不良率/压力露点时间设置'
      } else if (key === 'energyUseRateAnalysisData') {
        this.moreObj.title = '单位生产能耗/产值/压力露点时间设置'
      } else if (key === 'deviceRunningAnalysisData') {
        this.moreObj.title = '故障停机时间/压力露点时间设置'
      }
      console.log(key)
    },
    confirmMoreData () {
      const key = this.moreObj.key;

      if (key === 'panelRangeDailyData') {
        if (typeof this.datePickerObj[key].startDate === 'object') {
          this.datePickerObj[key].startDate = this.getDateStrByDate(this.datePickerObj[key].startDate.getTime())
        }
        if (typeof this.datePickerObj[key].endDate === 'object') {
          this.datePickerObj[key].endDate = this.getDateStrByDate(this.datePickerObj[key].endDate.getTime())
        }
        this.panelRangeDaily()
      } else if (key === 'energyMaterialCostAnalysisData') {
        if (typeof this.datePickerObj[key].startDate === 'object') {
          this.datePickerObj[key].startDate = this.getDateStrByDate(this.datePickerObj[key].startDate.getTime())
        }
        if (typeof this.datePickerObj[key].endDate === 'object') {
          this.datePickerObj[key].endDate = this.getDateStrByDate(this.datePickerObj[key].endDate.getTime())
        }
        this.loadMaterialCostAnalysis()
      } else if (key === 'energyUseRateAnalysisData') {
        if (typeof this.datePickerObj[key].startDate === 'object') {
          this.datePickerObj[key].startDate = this.getDateStrByDate(this.datePickerObj[key].startDate.getTime())
        }
        if (typeof this.datePickerObj[key].endDate === 'object') {
          this.datePickerObj[key].endDate = this.getDateStrByDate(this.datePickerObj[key].endDate.getTime())
        }
        this.loadEnergyUseRateAnalysis()
      } else if (key === 'deviceRunningAnalysisData') {
        if (typeof this.datePickerObj[key].startDate === 'object') {
          this.datePickerObj[key].startDate = this.getDateStrByDate(this.datePickerObj[key].startDate.getTime())
        }
        if (typeof this.datePickerObj[key].endDate === 'object') {
          this.datePickerObj[key].endDate = this.getDateStrByDate(this.datePickerObj[key].endDate.getTime())
        }
        this.loadDeviceRunningAnalysis()
      }
      this.moreObj.isOpen = false
    },
    panelRangeDaily () {
      // console.log('date', { startDate: this.datePickerObj['panelRangeDailyData'].startDate, endDate: this.datePickerObj['panelRangeDailyData'].endDate })

      const params = {
        startDate: this.datePickerObj.panelRangeDailyData.startDate || this.getDateBefore(6),
        endDate: this.datePickerObj.panelRangeDailyData.endDate || this.getToday()
      };

      panelRangeDaily(params).then(res => {
        if (res.code === 200) {
          // this.totalData = res.data[0]
          var xAxis = []
          var totalGas = []
          var terminalPressure = []
          var dewPoint = []
          for (var idx in res.data) {
            xAxis.push(res.data[idx].date)
            totalGas.push(res.data[idx].totalGas)
            terminalPressure.push(res.data[idx].terminalPressure)
            dewPoint.push(res.data[idx].dewPoint)
          }

          var min = null
          var max = null
          for (var dewPointsIdx in totalGas) {
            if (min > totalGas[dewPointsIdx]) {
              min = totalGas[dewPointsIdx]
            }
            if (max < totalGas[dewPointsIdx]) {
              max = totalGas[dewPointsIdx]
            }
          }
          for (var materialLossRatesIdx in terminalPressure) {
            if (min > terminalPressure[materialLossRatesIdx]) {
              min = terminalPressure[materialLossRatesIdx]
            }
            if (max < terminalPressure[materialLossRatesIdx]) {
              max = terminalPressure[materialLossRatesIdx]
            }
          }
          var productionsWanMin = null
          var productionsWanMax = null
          for (var productionsWanIdx in res.data.dewPoints) {
            if (productionsWanMin > res.data.dewPoints[productionsWanIdx]) {
              productionsWanMin = res.data.dewPoints[productionsWanIdx]
            }
            if (productionsWanMax < res.data.dewPoints[productionsWanIdx]) {
              productionsWanMax = res.data.dewPoints[productionsWanIdx]
            }
          }

          if (min === max) {
            min = min - 10
            max = max + 10
          }

          if (productionsWanMin === productionsWanMax) {
            productionsWanMin = productionsWanMin - 10
            productionsWanMax = max + 10
          }

          this.panelRangeDailyData = {
              tooltip: { trigger: 'axis' },
              legend: {
                  data: ['总气量\n（1=1000m³）', '末端压力\n（1=0.1mpa）', '压力露点\n（1=1℃）'],
                  textStyle: { color: '#b8d9ff' }
              },
              grid: { left: 50, right: 50, top: 35, bottom: 30 },
              xAxis: {
                  type: 'category',
                  data: xAxis,
                  axisLine: { lineStyle: { color: '#1ed6ff' } },
                  axisLabel: { color: '#b8d9ff' }
              },
              yAxis: [
                {
                  type: 'value',
                  min: min,
                  max: max,
                  interval: parseInt((max - min) / 5),
                  axisLabel: {
                    formatter: '{value}'
                  },
                  splitLine: {
                    show: false
                  }
                },
                {
                  type: 'value',
                  min: productionsWanMin,
                  max: productionsWanMax,
                  interval: parseInt((productionsWanMax - productionsWanMin) / 5),
                  axisLabel: {
                    formatter: '{value}'
                  },
                  splitLine: {
                    show: false
                  }
                }
              ],
              series: [
                  { name: '总气量\n（1=1000m³）', type: 'line', data: totalGas, barWidth: 12, itemStyle: { color: '#c2fefe' } },
                  { name: '末端压力\n（1=0.1mpa）', type: 'line', data: terminalPressure, barWidth: 12, itemStyle: { color: '#f78dc6' } },
                  { name: '压力露点\n（1=1℃）', type: 'line', data: dewPoint, barWidth: 12, itemStyle: { color: '#18e989' } },
              ]
          }

        }
      })
    },
    panelTodayAvg () {
      panelTodayAvg().then(res => {
        console.log('avg', res)
        if (res.code === 200) {
          this.totalData = res.data
          console.log(this.totalData)
        }
      })
    },
    listFault_bill () {
      listFault_bill({ status: '进行中' }).then(res => {
        if (res.code === 200) {
          this.faultBillList = res.rows
        }
      })
    },
    listCustomer_info_config () {
      listCustomer_info_config().then(res => {
        if (res.code === 200) {
          this.customerInfo = res.rows.length > 0 ? res.rows[0] : {}
          this.customerInfo.logo = process.env.VUE_APP_BASE_API + this.customerInfo.logo
        }

        this.runNowTime();
        this.energyConsumption();
        this.energyAnalysisSeason();
        this.energyCostTrend();
        this.getMonitorDeviceList();
        this.realtimeStatistics();
        this.energyElectricityCostCategory();
      })
    },
    formatLargeNumber(num) {
      // 中文大数单位体系 (每级相差10^4)
      const units = [
        { value: 1e32, name: '垓' },
        { value: 1e28, name: '秭' },
        { value: 1e24, name: '穰' },
        { value: 1e20, name: '沟' },
        { value: 1e16, name: '涧' },
        { value: 1e12, name: '正' },
        { value: 1e8,  name: '亿' },
        { value: 1e4,  name: '万' },
        { value: 1,    name: '' }
      ];

      // 处理负数
      if (num < 0) {
        return '-' + this.formatLargeNumber(Math.abs(num));
      }

      // 找到最合适的单位
      for (const unit of units) {
        if (num >= unit.value) {
          // 只保留1位小数，进一步缩短长度
          return (num / unit.value).toFixed(1) + unit.name;
        }
      }

      return num.toString();
    },
    // 格式化数值 - 直接使用后端返回的数据,不做小数点格式化
    formatValue(value) {
      if (value === null || value === undefined) {
        return '0';
      }
      if (value.toString().indexOf('e+') !== -1) {
        return this.formatLargeNumber(value);
      }
      if (value > 10000) {
        return this.formatLargeNumber(value);
      }
      return value;
    },
    toFixed(value, number) {
      if (value === null || value === undefined) {
        return '0';
      }
      if (value.toString().indexOf('e+') !== -1) {
        return this.formatLargeNumber(value);
      }
      if (value > 10000) {
        return this.formatLargeNumber(value);
      }
      if (parseInt(value) === value) {
        return value;
      }
      return value.toFixed(number);
    },
    // 格式化百分比数值，添加%单位
    formatPercentage(value) {
      if (value === null || value === undefined) {
        return '0.0%';
      }
      // 确保数值有效
      const numValue = parseFloat(value);
      if (isNaN(numValue)) {
        return '0.0%';
      }
      return numValue.toFixed(1) + '%';
    },
    runNowTime() {
      var date = new Date();
      var year = date.getFullYear();
      var month = date.getMonth() + 1;
      var day = date.getDate();
      var hour = date.getHours();
      var minute = date.getMinutes();
      var second = date.getSeconds();
      if (month < 10) {
        month = "0" + month;
      }
      if (day < 10) {
        day = "0" + day;
      }
      if (hour < 10) {
        hour = "0" + hour;
      }
      if (minute < 10) {
        minute = "0" + minute;
      }
      if (second < 10) {
        second = "0" + second;
      }
      this.nowData = year + "年" + month + "月" + day + "日 ";
      this.nowTime = hour + ":" + minute + ":" + second;
      setTimeout(() => {
        this.runNowTime();
      }, 1000);
    },
    energyConsumption () {
      energyConsumptionV2().then(res => {
        this.energyConsumptionData = res.data;

        if (this.energyConsumptionData.productionCost && this.energyConsumptionData.productionCost.today) {
          this.energyConsumptionData.productionCost.today = this.energyConsumptionData.productionCost.today.toFixed(1)
        } else {
          this.energyConsumptionData.productionCost.today = '0.0'
        }

        this.energyConsumptionData.electricity.today = 120

        this.energyConsumptionMeterData.electricity = {
          series: [
            {
              type: 'gauge',
              startAngle: 200,
              endAngle: -20,
              min: 0,
              max: this.energyConsumptionData.electricity.today < 100 ? 100 : parseInt(this.energyConsumptionData.electricity.today + this.energyConsumptionData.electricity.today / 10),
              axisLine: {
                lineStyle: {
                  width: 6,
                  color: [
                    [0.3, '#67e0e3'],
                    [0.7, '#37a2da'],
                    [1, '#fd666d']
                  ]
                }
              },
              pointer: {
                itemStyle: {
                  color: 'auto'
                }
              },
              axisTick: {
                distance: -20,
                length: 3,
                lineStyle: {
                  color: '#fff',
                  width: 2
                }
              },
              splitLine: {
                distance: -15,
                length: 15,
                lineStyle: {
                  color: '#fff',
                  width: 2
                }
              },
              axisLabel: {
                color: 'inherit',
                distance: 5,
                fontSize: 0
              },
              detail: {
                valueAnimation: true,
                fontSize: 30,
                formatter: '{value}',
                lineStyle: {
                  color: '#fff',
                  width: 1
                },
                color: 'inherit'
              },
              data: [
                {
                  value: this.energyConsumptionData.electricity.today
                }
              ]
            }
          ]
        }

        this.energyConsumptionMeterData.water = {
          series: [
            {
              type: 'gauge',
              axisLine: {
                lineStyle: {
                  width: 6,
                  color: [
                    [0.3, '#67e0e3'],
                    [0.7, '#37a2da'],
                    [1, '#fd666d']
                  ]
                }
              },
              pointer: {
                itemStyle: {
                  color: 'auto'
                }
              },
              axisTick: {
                distance: -20,
                length: 5,
                lineStyle: {
                  color: '#fff',
                  width: 2
                }
              },
              splitLine: {
                distance: -20,
                length: 20,
                lineStyle: {
                  color: '#fff',
                  width: 2
                }
              },
              axisLabel: {
                color: 'inherit',
                distance: 5,
                fontSize: 0
              },
              detail: {
                valueAnimation: true,
                fontSize: 34,
                formatter: '{value}',
                lineStyle: {
                  color: '#fff',
                  width: 1
                },
                color: 'inherit'
              },
              data: [
                {
                  value: this.energyConsumptionData.water.today
                }
              ]
            }
          ]
        }

        this.energyConsumptionMeterData.carbon = {
          series: [
            {
              type: 'gauge',
              axisLine: {
                lineStyle: {
                  width: 6,
                  color: [
                    [0.3, '#67e0e3'],
                    [0.7, '#37a2da'],
                    [1, '#fd666d']
                  ]
                }
              },
              pointer: {
                itemStyle: {
                  color: 'auto'
                }
              },
              axisTick: {
                distance: -20,
                length: 5,
                lineStyle: {
                  color: '#fff',
                  width: 2
                }
              },
              splitLine: {
                distance: -20,
                length: 20,
                lineStyle: {
                  color: '#fff',
                  width: 2
                }
              },
              axisLabel: {
                color: 'inherit',
                distance: 5,
                fontSize: 0
              },
              detail: {
                valueAnimation: true,
                fontSize: 34,
                formatter: '{value}',
                lineStyle: {
                  color: '#fff',
                  width: 1
                },
                color: 'inherit'
              },
              data: [
                {
                  value: this.energyConsumptionData.carbon.today
                }
              ]
            }
          ]
        }


        // energyConsumptionMeterData: {
        //   water: {},
        //   electricity: {},
        //   carbon: {}
        // },
      })
    },
    changeTime (timeType) {
      this.timeType = timeType;
      this.energyAnalysisSeason()
    },
    energyAnalysisSeason () {
      energyAnalysisSeasonV2(this.timeType).then(res => {
        this.energyAnalysisSeasonData = res.data;
      })
    },
    energyElectricityCostCategory () {
      energyElectricityCostCategoryV2().then(res => {
        this.energyElectricityCostCategoryData = res.data;
      })
    },
    energyCostTrend () {
      // 调用三个独立的图表加载方法
      this.panelRangeDaily();
      this.loadMaterialCostAnalysis();
      this.loadEnergyUseRateAnalysis();
      this.loadDeviceRunningAnalysis();
    },
    // 加载材料损耗率/不良率/压力露点图表
    loadMaterialCostAnalysis() {
      // 获取时间范围参数：如果用户设置了就使用用户设置的，否则使用默认的最近7天
      const params = {
        startDate: this.datePickerObj.energyMaterialCostAnalysisData.startDate || this.getDateBefore(6),
        endDate: this.datePickerObj.energyMaterialCostAnalysisData.endDate || this.getToday()
      };

      energyMaterialCostAnalysisV2(params).then(res => {
        this.energyMaterialCostAnalysisObj.todayMaterialLossRate = res.data.todayMaterialLossRate;
        this.energyMaterialCostAnalysisObj.materialLossRate = res.data.MaterialLossRate;

        if (!this.customerInfo.energyUseStand) {
          this.customerInfo.energyUseStand = 0
        }
        var energyUseStand = [this.customerInfo.energyUseStand, this.customerInfo.energyUseStand, this.customerInfo.energyUseStand, this.customerInfo.energyUseStand, this.customerInfo.energyUseStand, this.customerInfo.energyUseStand, this.customerInfo.energyUseStand]

        // res.data.materialLossRates[0] = 1203
        res.data.materialLossRates[1] = 0.0003
        res.data.materialLossRates[2] = 0.005
        res.data.materialLossRates[3] = 0.0099

        var max = null
        for (var dewPointsIdx in res.data.materialLossRates) {
          if (max < res.data.materialLossRates[dewPointsIdx]) {
            max = res.data.materialLossRates[dewPointsIdx]
          }
        }

        var sf1 = ''
        if (max < 100) {
          if (max < 1) {
            if (max >= 0.1) {
              max = 10
              var sf = max / 100
              sf1 = `(1=${sf}‰)`
            } else if (max >= 0.01) {
              max = 1
              var sf = max / 100
              sf1 = `(1=${sf}‰)`
            } else {
              max = 0.1
              var sf = max / 100
              sf1 = `(1=${sf}‰)`
            }
          } else {
            max = 100
            sf1 = `(1=${parseInt(max / 100)}‰)`
          }
        } else if (max > 100) {
          var sf = parseInt(max / 100) + (max % 100 > 0 ? 1 : 0)
          max = 100 * sf
          sf1 = `(1=${sf}‰)`
        } else {
          max = 100
          sf1 = `(1=1‰)`
        }

        console.log(' =====> sf1', sf1)

        this.energyMaterialCostAnalysisData = {
            tooltip: { trigger: 'axis' },
            legend: {
              data: ['总用能/产值', '材料损耗率' + sf1, '不良率(‰)', '压力露点'],
              textStyle: { color: '#b8d9ff' }
            },
            grid: { left: 60, right: 60, top: 40, bottom: 30 },
            xAxis: {
              type: 'category',
              data: res.data.xAxis
            },
            yAxis: [
              {
                type: 'value',
                min: 0,
                max: max,
                interval: parseInt(max / 5),
                axisLabel: {
                  color: '#11e58b00',
                  formatter: '{value}'
                },
                splitLine: {
                  show: false
                }
              },
              {
                type: 'value',
                min: -80,
                max: 20,
                interval: 20,
                axisLabel: {
                  color: '#11e58b',
                  formatter: '{value}'
                },
                splitLine: {
                  show: false
                }
              },
              {
                type: 'value',
                min: 0,
                max: 100,
                interval: 20,
                position: 'left',
                axisLabel: {
                  formatter: '{value}'
                },
                splitLine: {
                  show: false
                }
              }
            ],
            series: [
                // { name: '总用能/产值', type: 'line', data: res.data.productions, barWidth: 14, itemStyle: { color: '#A8D0F5' } },
                { name: '材料损耗率' + sf1, type: 'line', data: res.data.materialLossRates, symbol: 'circle', symbolSize: 8, lineStyle: { color: '#c54ae1' }, itemStyle: { color: '#fff' } },
                { name: '压力露点', type: 'line', data: res.data.dewPoints, barWidth: 14, yAxisIndex: 1, itemStyle: { color: '#11e58b' } },
                { name: '不良率(‰)', type: 'line', data: res.data.defectRates, barWidth: 14, itemStyle: { color: '#fff04c' } },

                // {
                //   name: '能源利用率标准',
                //   type: 'line',
                //   data: energyUseStand,
                //   // 标准线配置
                //   markLine: {
                //     symbol: 'none', // 去除线两端的箭头
                //     data: [
                //       {
                //         name: '能源利用率标准',
                //         yAxis: 100, // 基于 y 轴的固定值
                //         lineStyle: {
                //           color: '#3fd67f', // 线颜色
                //           type: 'dashed' // 线样式：虚线
                //         },
                //         label: {
                //           show: true, // 显示标签
                //           formatter: '标准值: 100' // 标签文本
                //         }
                //       },
                //     ]
                //   }
                // }
            ]
        };
      })

    },
    // 加载单位生产能耗/产值/压力露点图表
    loadEnergyUseRateAnalysis() {
      if (!this.customerInfo.metrialCostStand) {
        this.customerInfo.metrialCostStand = 0
      }
      var metrialCostStand = [this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand]

      // 获取时间范围参数：如果用户设置了就使用用户设置的，否则使用默认的最近7天
      const params = {
        startDate: this.datePickerObj.energyUseRateAnalysisData.startDate || this.getDateBefore(6),
        endDate: this.datePickerObj.energyUseRateAnalysisData.endDate || this.getToday()
      };

      energyUseRateAnalysisV2(params).then(res => {
        this.energyUseRateAnalysisObj.todayProduction = res.data.todayProduction;
        this.energyUseRateAnalysisObj.m2mProduction = res.data.m2mProduction;

        var min = null
        var max = null
        for (var dewPointsIdx in res.data.dewPoints) {
          if (min > res.data.dewPoints[dewPointsIdx]) {
            min = res.data.dewPoints[dewPointsIdx]
          }
          if (max < res.data.dewPoints[dewPointsIdx]) {
            max = res.data.dewPoints[dewPointsIdx]
          }
        }
        for (var productionsIdx in res.data.productions) {
          if (min > res.data.productions[productionsIdx]) {
            min = res.data.productions[productionsIdx]
          }
          if (max < res.data.productions[productionsIdx]) {
            max = res.data.productions[productionsIdx]
          }
        }
        var productionsWanMin = null
        var productionsWanMax = null
        for (var productionsWanIdx in res.data.productionsWan) {
          if (productionsWanMin > res.data.productionsWan[productionsWanIdx]) {
            productionsWanMin = res.data.productionsWan[productionsWanIdx]
          }
          if (productionsWanMax < res.data.productionsWan[productionsWanIdx]) {
            productionsWanMax = res.data.productionsWan[productionsWanIdx]
          }
        }

        if (min === max) {
          min = min - 10
          max = max + 10
        }

        if (productionsWanMin === productionsWanMax) {
          productionsWanMin = productionsWanMin - 10
          productionsWanMax = max + 10
        }
        
        this.energyUseRateAnalysisData = {
            tooltip: { trigger: 'axis' },
            legend: {
                data: ['用水', '用电', '用气', '能源利用率', '单位生产能耗', '产值(万元)', '压力露点'],
                textStyle: { color: '#b8d9ff' }
            },
            grid: { left: 60, right: 60, top: 40, bottom: 30 },
            xAxis: {
                type: 'category',
                data: res.data.xAxis,
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' }
            },
            yAxis: [
              {
                type: 'value',
                min: min,
                max: max,
                interval: parseInt((max - min) / 5),
                axisLabel: {
                  formatter: '{value}'
                },
                splitLine: {
                  show: false
                }
              },
              {
                type: 'value',
                min: -80,
                max: 20,
                interval: 20,
                axisLabel: {
                  color: '#11e58b',
                  formatter: '{value}'
                },
                splitLine: {
                  show: false
                }
              }
            ],
            series: [
                // { name: '用水', type: 'line', data: res.data.waters, barWidth: 12, itemStyle: { color: '#C0D0E0' } },
                // { name: '用电', type: 'line', data: res.data.electricitys, barWidth: 12, itemStyle: { color: '#87B2D8' } },
                // { name: '用气', type: 'line', data: res.data.gasses, barWidth: 12, itemStyle: { color: '#4678B4' } },
                { name: '压力露点', type: 'line', data: res.data.dewPoints, barWidth: 12, yAxisIndex: 1, itemStyle: { color: '#11e58b' } },
                { name: '产值(万元)', type: 'line', data: res.data.productionsWan, barWidth: 12, itemStyle: { color: '#ffa500' } },
                // { name: '能源利用率', type: 'line', data: res.data.lossRates, barWidth: 12, itemStyle: { color: '#0F203E' } },
                {
                    name: '单位生产能耗', type: 'line', data: res.data.productions, symbol: 'circle', symbolSize: 8, lineStyle: { color: '#eb4c56' }, itemStyle: { color: '#fff' },
                    markPoint: {
                        data: [
                            { type: 'max', name: '最高值', label: { color: '#fff', fontSize: 12 }, itemStyle: { color: '#1E3C78' } },
                            { type: 'min', name: '最低值', label: { color: '#fff', fontSize: 12 }, itemStyle: { color: '#0F203E' } }
                        ]
                    },
                    // markLine: {
                    //     data: [{ yAxis: 160, name: '同行标准' }],
                    //     lineStyle: { color: '#3fd67f', type: 'dashed' },
                    //     label: { show: true, position: 'end', formatter: '同行标准', color: '#E0F3FF' }
                    // }
                }

                // {
                //   name: '材料损耗率标准',
                //   type: 'line',
                //   data: metrialCostStand,
                //   // 标准线配置
                //   markLine: {
                //     symbol: 'none', // 去除线两端的箭头
                //     data: [
                //       {
                //         name: '材料损耗率标准',
                //         yAxis: 100, // 基于 y 轴的固定值
                //         lineStyle: {
                //           color: '#0ce6a2', // 线颜色
                //           type: 'dashed' // 线样式：虚线
                //         },
                //         label: {
                //           show: true, // 显示标签
                //           formatter: '标准值: 100' // 标签文本
                //         }
                //       },
                //     ]
                //   }
                // }
            ]
        }
      })

    },
    // 加载故障停机时间/压力露点图表
    loadDeviceRunningAnalysis() {
      if (!this.customerInfo.equipmentUtilizationStand) {
        this.customerInfo.equipmentUtilizationStand = 0
      }
      var equipmentUtilizationStand = [this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand]

      // 获取时间范围参数：如果用户设置了就使用用户设置的，否则使用默认的最近7天
      const params = {
        startDate: this.datePickerObj.deviceRunningAnalysisData.startDate || this.getDateBefore(6),
        endDate: this.datePickerObj.deviceRunningAnalysisData.endDate || this.getToday()
      };

      deviceRunningAnalysisV2(params).then(res => {
        console.log(res.data);
        this.deviceRunningAnalysisObj.todayDeviceRunRate = res.data.todayDeviceRunRate;
        this.deviceRunningAnalysisObj.m2mDeviceRunRate = res.data.m2mDeviceRunRate;

        var min = null
        var max = null
        for (var dewPointsIdx in res.data.deviceRunRates) {
          if (min > res.data.deviceRunRates[dewPointsIdx]) {
            min = res.data.deviceRunRates[dewPointsIdx]
          }
          if (max < res.data.deviceRunRates[dewPointsIdx]) {
            max = res.data.deviceRunRates[dewPointsIdx]
          }
        }
        var productionsWanMin = null
        var productionsWanMax = null
        for (var productionsWanIdx in res.data.dewPoints) {
          if (productionsWanMin > res.data.dewPoints[productionsWanIdx]) {
            productionsWanMin = res.data.dewPoints[productionsWanIdx]
          }
          if (productionsWanMax < res.data.dewPoints[productionsWanIdx]) {
            productionsWanMax = res.data.dewPoints[productionsWanIdx]
          }
        }

        if (min === max) {
          min = min - 10
          max = max + 10
        }

        if (productionsWanMin === productionsWanMax) {
          productionsWanMin = productionsWanMin - 10
          productionsWanMax = max + 10
        }

        this.deviceRunningAnalysisData = {
            tooltip: {
                trigger: 'axis',
                formatter: function(params) {
                    var result = params[0].name + '<br/>';
                    params.forEach(function(item) {
                        var value = item.value;
                        // 为非计划停机率添加%单位
                        if (item.seriesName === '故障停机时间') {
                            value = (value === null || value === undefined || isNaN(value)) ? '0.0' : value.toFixed(1) + '';
                        }
                        result += item.marker + ' ' + item.seriesName + ': ' + value + '<br/>';
                    });
                    return result;
                }
            },
            legend: {
                data: ['故障停机时间', '压力露点', '产值'],
                textStyle: { color: '#b8d9ff' }
            },
            grid: { left: 60, right: 60, top: 40, bottom: 30 },
            xAxis: {
                type: 'category',
                data: res.data.xAxis,
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' }
            },
            yAxis: [
              {
                type: 'value',
                min: min,
                max: max,
                interval: parseInt((max - min) / 5),
                axisLabel: {
                  formatter: '{value}'
                },
                splitLine: {
                  show: false
                }
              },
              {
                type: 'value',
                min: productionsWanMin,
                max: productionsWanMax,
                interval: parseInt((productionsWanMax - productionsWanMin) / 5),
                axisLabel: {
                  formatter: '{value}'
                },
                splitLine: {
                  show: false
                }
              }
            ],
            series: [
                // { name: '产值', type: 'line', data: res.data.productions, barWidth: 14, itemStyle: { color: '#66A3FF' } },
                {
                    name: '故障停机时间', type: 'line', data: res.data.deviceRunRates, symbol: 'circle', symbolSize: 8, lineStyle: { color: '#7b7cfd' }, itemStyle: { color: '#fff' },
                    // markLine: {
                    //     data: [{ yAxis: 120, name: '同行标准' }],
                    //     lineStyle: { color: '#FF6666', type: 'dashed' },
                    //     label: { show: true, position: 'end', formatter: '同行标准', color: '#A8D0F5' }
                    // }
                },
                { name: '压力露点', type: 'line', data: res.data.dewPoints, barWidth: 14, itemStyle: { color: '#11e793' } },

                // {
                //   name: '设备利用率标准',
                //   type: 'line',
                //   data: equipmentUtilizationStand,
                //   // 标准线配置
                //   markLine: {
                //     symbol: 'none', // 去除线两端的箭头
                //     data: [
                //       {
                //         name: '设备利用率标准',
                //         yAxis: 100, // 基于 y 轴的固定值
                //         lineStyle: {
                //           color: '#3fd67f', // 线颜色
                //           type: 'dashed' // 线样式：虚线
                //         },
                //         label: {
                //           show: true, // 显示标签
                //           formatter: '标准值: 100' // 标签文本
                //         }
                //       },
                //     ]
                //   }
                // }
            ]
        };
      })

      // energyCostTrend().then(res => {
      //   this.energyCostTrendData = res.data;
      //   var xAxis = []
      //   var serieGasUse = []
      //   var serieProduction = []
      //   var serieMaterialCost = []
      //   var serieDewPoint = []
      //   var serieElectricityUse = []
      //   var serieWaterUse = []
      //   var serieEnergyCost = []
      //   var serieDeviceStopTime = []
      //   // 损耗率
      //   var serieLossRate = []
      //   // 能源利用率
      //   var serieEnergyUtilization = []
      //   // 设备利用率
      //   var serieDeviceUtilization = []

      //   for (var date in res.data) {
      //     xAxis.push(date.substr(5))
      //     serieGasUse.push(res.data[date].gasUse)
      //     serieProduction.push(res.data[date].production)
      //     serieMaterialCost.push(res.data[date].materialCost)
      //     serieDewPoint.push(res.data[date].dewPoint)
      //     serieElectricityUse.push(res.data[date].electricityUse)
      //     serieWaterUse.push(res.data[date].waterUse)
      //     serieEnergyCost.push(res.data[date].energyCost)
      //     serieDeviceStopTime.push(res.data[date].deviceStopTime)

      //     serieLossRate.push(res.data[date].materialCost / res.data[date].production)
      //     serieEnergyUtilization.push((res.data[date].energyCost + res.data[date].waterUse + res.data[date].gasUse) / res.data[date].production)
      //     serieDeviceUtilization.push(res.data[date].deviceStopPercent)
      //   }

      //   var line1 = {
      //       tooltip: { trigger: 'axis' },
      //       legend: {
      //           data: ['总用能/产值', '压力露点', '损耗率'],
      //           textStyle: { color: '#b8d9ff' }
      //       },
      //       grid: { left: 40, right: 20, top: 40, bottom: 30 },
      //       xAxis: {
      //           type: 'category',
      //           data: xAxis,
      //           axisLine: { lineStyle: { color: '#1ed6ff' } },
      //           axisLabel: { color: '#b8d9ff' }
      //       },
      //       yAxis: {
      //           type: 'value',
      //           axisLine: { lineStyle: { color: '#1ed6ff' } },
      //           axisLabel: { color: '#b8d9ff' }
      //       },
      //       series: [
      //           { name: '总用能/产值', type: 'line', data: serieProduction, barWidth: 14, itemStyle: { color: '#A8D0F5' } },
      //           { name: '压力露点', type: 'line', data: serieDewPoint, barWidth: 14, itemStyle: { color: '#66A3FF' } },
      //           { name: '损耗率', type: 'line', data: serieLossRate, symbol: 'circle', symbolSize: 8, lineStyle: { color: '#fff' }, itemStyle: { color: '#fff' } }
      //       ]
      //   }
      //   var line2 = {
      //       tooltip: { trigger: 'axis' },
      //       legend: {
      //           data: ['用水', '用电', '用气量', '产值', '单位生产能耗'],
      //           textStyle: { color: '#b8d9ff' }
      //       },
      //       grid: { left: 40, right: 20, top: 80, bottom: 30 },
      //       xAxis: {
      //           type: 'category',
      //           data: xAxis,
      //           axisLine: { lineStyle: { color: '#1ed6ff' } },
      //           axisLabel: { color: '#b8d9ff' }
      //       },
      //       yAxis: {
      //           type: 'value',
      //           axisLine: { lineStyle: { color: '#1ed6ff' } },
      //           axisLabel: { color: '#b8d9ff' }
      //       },
      //       series: [
      //           { name: '用水', type: 'line', data: serieWaterUse, barWidth: 12, itemStyle: { color: '#C0D0E0' } },
      //           { name: '用电', type: 'line', data: serieElectricityUse, barWidth: 12, itemStyle: { color: '#87B2D8' } },
      //           { name: '用气量', type: 'line', data: serieGasUse, barWidth: 12, itemStyle: { color: '#4678B4' } },
      //           { name: '产值', type: 'line', data: serieProduction, barWidth: 12, itemStyle: { color: '#1E3C78' } },
      //           {
      //               name: '单位生产能耗', type: 'line', data: serieEnergyUtilization, symbol: 'circle', symbolSize: 8, lineStyle: { color: '#fff' }, itemStyle: { color: '#fff' },
      //               markPoint: {
      //                   data: [
      //                       { type: 'max', name: '最高值', label: { color: '#fff', fontSize: 12 }, itemStyle: { color: '#1E3C78' } },
      //                       { type: 'min', name: '最低值', label: { color: '#fff', fontSize: 12 }, itemStyle: { color: '#0F203E' } }
      //                   ]
      //               },
      //               markLine: {
      //                   data: [{ yAxis: 60, name: '同行标准' }],
      //                   lineStyle: { color: '#3fd67f', type: 'dashed' },
      //                   label: { show: true, position: 'end', formatter: '同行标准', color: '#E0F3FF' }
      //               }
      //           }
      //       ]
      //   }
      //   var line3 = {
      //       tooltip: {
      //           trigger: 'axis',
      //           formatter: function(params) {
      //               var result = params[0].name + '<br/>';
      //               params.forEach(function(item) {
      //                   var value = item.value;
      //                   // 为非计划停机率添加%单位
      //                   if (item.seriesName === '非计划停机率') {
      //                       value = (value === null || value === undefined || isNaN(value)) ? '0.0%' : value.toFixed(1) + '%';
      //                   }
      //                   result += item.marker + ' ' + item.seriesName + ': ' + value + '<br/>';
      //               });
      //               return result;
      //           }
      //       },
      //       legend: {
      //           data: ['压力露点', '产值', '非计划停机率'],
      //           textStyle: { color: '#b8d9ff' }
      //       },
      //       grid: { left: 40, right: 20, top: 40, bottom: 30 },
      //       xAxis: {
      //           type: 'category',
      //           data: xAxis,
      //           axisLine: { lineStyle: { color: '#1ed6ff' } },
      //           axisLabel: { color: '#b8d9ff' }
      //       },
      //       yAxis: {
      //           type: 'value',
      //           axisLine: { lineStyle: { color: '#1ed6ff' } },
      //           axisLabel: { color: '#b8d9ff' }
      //       },
      //       series: [
      //           { name: '压力露点', type: 'line', data: serieDewPoint, barWidth: 14, itemStyle: { color: '#3366CC' } },
      //           { name: '产值', type: 'line', data: serieProduction, barWidth: 14, itemStyle: { color: '#66A3FF' } },
      //           {
      //               name: '非计划停机率', type: 'line', data: serieDeviceUtilization, symbol: 'circle', symbolSize: 8, lineStyle: { color: '#fff' }, itemStyle: { color: '#fff' },
      //               markLine: {
      //                   data: [{ yAxis: 20, name: '同行标准' }],
      //                   lineStyle: { color: '#FF6666', type: 'dashed' },
      //                   label: { show: true, position: 'end', formatter: '同行标准', color: '#A8D0F5' }
      //               }
      //           }
      //       ]
      //   }
      //   this.energyCostTrendData.line1 = line1;
      //   this.energyCostTrendData.line2 = line2;
      //   this.energyCostTrendData.line3 = line3;
      // })
    },
    realtimeStatistics () {
      realtimeStatistics().then(res => {
        var yqList = []
        for (var title in res.data['实时用气']) {
          if (title !== '@type') {
            var list = res.data['实时用气'][title];
            for (var idx in list) {
              // list[idx].title = title
              yqList.push(list[idx])
            }
          }
        }

        res.data['实时用气'] = yqList

        this.realtimeStatisticsData = res.data;
      })
    },
    getMonitorDeviceList () {
      this.active = null;
      var queryParams = {
        gatewayStatus: '运行',
        pageSize: 200,
        pageNum: 1
      }
      listMonitorDevice(queryParams).then(response => {
        this.deviceList = response.rows;
        for (var idx in this.deviceList) {
          for (var key in this.deviceList[idx]) {
            // console.log(key, this.deviceList[idx][key])
          }
        }

      })
    },
  },
  created() {
    this.initDatePickerObj()
    this.listCustomer_info_config();
    // this.panelRangeDaily()
    this.panelTodayAvg()
    this.listFault_bill()
  }
};
</script>
<style>
.el-carousel__indicator--vertical {
  padding: 4px 0px;
}
</style>
