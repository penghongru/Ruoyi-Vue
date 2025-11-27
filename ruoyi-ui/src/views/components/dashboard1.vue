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
          <div class="dashboard-div" style="height: 460px;">
            <div class="p-l-lg p-r-lg p-t">
              <div style="display: flex; justify-content: space-between;">
                <div>
                  {{ nowData }}
                </div>
                <div class="fs-12">
                  {{ nowTime }}
                </div>
              </div>
              <div class="dashboard-div-big-title m-t">
                <div class="line-1">
                  当日总能耗
                </div>
                <div class="line-2">
                  {{ formatValue(energyConsumptionData.productionCost.today) }}元
                </div>
              </div>

              <el-row class="t-c">
                <el-col :span="12">
                  <div class="kuang">
                    <div class="f12">
                      实时用水
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ formatValue(energyConsumptionData.water.today) }} 吨
                    </div>
                  </div>
                  <div class="f12 m-t-xs">
                    昨日：{{ formatValue(energyConsumptionData.water.yesterday) }} 吨
                  </div>
                  <div class="f12">
                    比昨日：{{ energyConsumptionData.water.diff }} ({{ energyConsumptionData.water.percent }})
                  </div>
                </el-col>
                <el-col :span="12">
                  <div class="kuang">
                    <div class="f12">
                      实时用电
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ formatValue(energyConsumptionData.electricity.today) }} KWH
                    </div>
                  </div>
                  <div class="f12 m-t-xs">
                    昨日：{{ formatValue(energyConsumptionData.electricity.yesterday) }} KWH
                  </div>
                  <div class="f12">
                    比昨日：{{ energyConsumptionData.electricity.diff }} ({{ energyConsumptionData.electricity.percent }})
                  </div>
                </el-col>
              </el-row>
              <el-row class="t-c m-t">
                <el-col :span="12">
                  <div class="kuang">
                    <div class="f12">
                      实时用气
                    </div>
                    <div class="f14 m-t-xs">
                      {{ formatValue(energyConsumptionData.gas.today) }} m³
                    </div>
                  </div>
                  <div class="f12 m-t-xs">
                    昨日：{{ formatValue(energyConsumptionData.gas.yesterday) }} m³
                  </div>
                  <div class="f12">
                    比昨日：{{ energyConsumptionData.gas.diff }} ({{ energyConsumptionData.gas.percent }})
                  </div>
                </el-col>
                <el-col :span="12">
                  <div class="kuang">
                    <div class="f12">
                      碳排放
                    </div>
                    <div class="f14 m-t-xs">
                      {{ formatValue(energyConsumptionData.carbon.today) }} kgCO₂
                    </div>
                  </div>
                  <div class="f12 m-t-xs">
                    昨日：{{ formatValue(energyConsumptionData.carbon.yesterday) }} kgCO₂
                  </div>
                  <div class="f12">
                    比昨日：{{ energyConsumptionData.carbon.diff }} ({{ energyConsumptionData.carbon.percent }})
                  </div>
                </el-col>
              </el-row>
            </div>
          </div>
        </el-col>
        <el-col :span="12">
          <div class="dashboard-div df-c" style="height: 200px;">

            <div class="w100 m-t" style="padding-left: 20px; padding-right: 20px;">
              <el-row class="m-t-lg w100" :gutter="10" style="margin: auto;">
                <el-col :span="6">
                  <div class="main-k" style="max-width: 195px; height: 170px; width: 100%;">
                    <div class="mk-title">
                      实时用水
                    </div>
                    <div class="p-5 t-l m-t-lg" style="color: rgb(194 194 194);">
                      <el-carousel height="105px" :interval="5000" direction="vertical">
                        <el-carousel-item v-for="(list, idx) in realtimeStatisticsData['实时用水']" :key="'rs-ys-' + idx">
                          <el-row v-for="(v, t) in list" :key="t" :class="'' + (t === '设备名称' ? 'm-b-xs t-c' : 'm-t-xs')" v-if="t !== '@type'">
                            <el-col :span="14" v-if="t !== '设备名称'">
                              <!-- <span class="dian-h"></span> -->
                              <span class="f12">{{ t }}</span>
                            </el-col>
                            <el-col :span="t === '设备名称' ? 24 : 10">
                              {{ v }}
                            </el-col>
                          </el-row>
                        </el-carousel-item>
                      </el-carousel>
                    </div>
                  </div>
                </el-col>

                <el-col :span="6">
                  <div class="main-k" style="max-width: 195px; height: 170px; width: 100%;">
                    <div class="mk-title">
                      实时用气
                    </div>
                    <div class="p-15 t-l f" style="color: rgb(194 194 194);">

                      <el-carousel height="105px" :interval="5000" direction="vertical">
                        <el-carousel-item v-for="(list, idx) in realtimeStatisticsData['实时用气']" :key="'rs-ld-' + idx">
                          <div class="p-5 t-c">{{ list['设备名称'] }}</div>

                          <el-row v-for="(v, t) in list" :key="t" :class="'' + (t === '设备名称' ? 'm-b-xs t-c' : 'm-t-xs')" v-if="t !== '@type' && t !== '设备名称'">
                            <el-col :span="14" v-if="t !== '设备名称'">
                              <!-- <span class="dian-h"></span> -->
                              <span class="f12">{{ t }}</span>
                            </el-col>
                            <el-col :span="t === '设备名称' ? 24 : 10">
                              {{ v }}
                            </el-col>
                          </el-row>
                        </el-carousel-item>
                      </el-carousel>

                    </div>
                  </div>
                </el-col>

                <el-col :span="6">
                  <div class="main-k" style="max-width: 195px; height: 170px; width: 100%;">
                    <div class="mk-title">
                      实时用电
                    </div>
                    <div class="p-5 t-l m-t-xs" style="color: rgb(194 194 194);">
                      <el-carousel height="105px" :interval="5000" direction="vertical">
                        <el-carousel-item v-for="(list, idx) in realtimeStatisticsData['实时用电']" :key="'rs-dy-' + idx">
                          <el-row v-for="(v, t) in list" :key="t" :class="'' + (t === '设备名称' ? 'm-b-xs t-c' : 'm-t-xs')" v-if="t !== '@type'">
                            <el-col :span="14" v-if="t !== '设备名称'">
                              <!-- <span class="dian-h"></span> -->
                              <span class="f12">{{ t }}</span>
                            </el-col>
                            <el-col :span="t === '设备名称' ? 24 : 10">
                              {{ v }}
                            </el-col>
                          </el-row>
                        </el-carousel-item>
                      </el-carousel>
                    </div>
                  </div>
                </el-col>

                <el-col :span="6">
                  <div class="main-k" style="max-width: 195px; height: 170px; width: 100%;">
                    <div class="mk-title">
                      实时露点
                    </div>
                    <div class="p-5 t-l m-t" style="color: rgb(194 194 194);">
                      <el-carousel height="105px" :interval="5000" direction="vertical">
                        <el-carousel-item v-for="(list, idx) in realtimeStatisticsData['实时露点']" :key="'rs-ld-' + idx">
                          <el-row v-for="(v, t) in list" :key="t" :class="'' + (t === '设备名称' ? 'm-b-xs t-c' : 'm-t-xs')" v-if="t !== '@type'">
                            <el-col :span="14" v-if="t !== '设备名称'">
                              <!-- <span class="dian-h"></span> -->
                              <span class="f12">{{ t }}</span>
                            </el-col>
                            <el-col :span="t === '设备名称' ? 24 : 10">
                              {{ v }}
                            </el-col>
                          </el-row>
                        </el-carousel-item>
                      </el-carousel>
                    </div>
                  </div>
                </el-col>
              </el-row>
            </div>

            <!-- <div class="item p-10" v-for="(device, idx) in deviceList" :key="'device-' + idx" style="width: 210px; height: 200px;">
              <div class="button1 f14">
                {{ device.name }}
              </div>

              <DeviceItem :device="device" />
            </div> -->
          </div>
          <div class="dashboard-div" style="height: 250px;">
            <div class="dashboard-div-title">
              系统流程图
            </div>

            <Monitor />
          </div>
        </el-col>
        <el-col :span="6">
          <div class="dashboard-div" style="height: 225px;">
            <div class="dashboard-div-title">
              <div class="df-sb">
                <div>综合能耗分析</div>
                <div class="f12 fw-500 df-l t-c">
                  <div class="w-30 pointer" @click="changeTime('day')" :class="{'c-success': timeType === 'day'}">日</div>
                  <div>/</div>
                  <div class="w-30 pointer" @click="changeTime('week')" :class="{'c-success': timeType === 'week'}">周</div>
                  <div>/</div>
                  <div class="w-30 pointer" @click="changeTime('month')" :class="{'c-success': timeType === 'month'}">月</div>
                  <div>/</div>
                  <div class="w-30 pointer" @click="changeTime('season')" :class="{'c-success': timeType === 'season'}">季</div>
                  <div>/</div>
                  <div class="w-30 pointer" @click="changeTime('year')" :class="{'c-success': timeType === 'year'}">年</div>
                </div>
              </div>
            </div>
            <div class="p-l p-r p-t">
              <table class="w100 t-c f12" style="border-collapse: collapse; border-spacing: 0;">
                <tr class="item">
                  <th style="height: 45px;"></th>
                  <th>
                    产值
                    <div style="font-size: 80%;">(万元)</div>
                  </th>
                  <th>
                    压力露点
                    <div style="font-size: 80%;">(°C)</div>
                  </th>
                  <th>
                    电耗
                    <div style="font-size: 80%;">(kw·h)</div>
                  </th>
                  <th>
                    气耗
                    <div style="font-size: 80%;">(m³)</div>
                  </th>
                  <th>
                    水耗
                    <div style="font-size: 80%;">(T)</div>
                  </th>
                  <th>单位产<br />值能耗</th>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;" v-if="energyAnalysisSeasonData.current">
                  <td style="height: 42px;">数值</td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.current.production) }}
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.current.dewPoint) }}
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.current.electricity) }}
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.current.gas) }}
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.current.water) }}
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.current.unitCost) }}
                  </td>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;" v-if="energyAnalysisSeasonData.m2m">
                  <td style="height: 42px;">环比<br />(百分比)</td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.m2m.production) }}
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.m2m.dewPoint) }}%
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.m2m.electricity) }}%
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.m2m.gas) }}%
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.m2m.water) }}%
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.m2m.unitCost) }}%
                  </td>
                </tr>
                <tr v-if="energyAnalysisSeasonData.y2y">
                  <td style="height: 42px;">同比<br />(百分比)</td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.y2y.production) }}
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.y2y.dewPoint) }}%
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.y2y.electricity) }}%
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.y2y.gas) }}%
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.y2y.water) }}%
                  </td>
                  <td>
                    {{ formatValue(energyAnalysisSeasonData.y2y.unitCost) }}%
                  </td>
                </tr>
              </table>
              <!-- {{ energyAnalysisSeasonData }} -->
            </div>
          </div>
          <div class="dashboard-div" style="height: 225px;">
            <div class="dashboard-div-title">
              综合用电分析
            </div>
            <div class="p-l p-r p-t-lg">
              <el-row :gutter="20" class="t-c m-t-lg">
                <el-col :span="8">
                  <div class="quan">
                    <div class="f12">
                      生活用电
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ formatValue(energyElectricityCostCategoryData.lifeUse) }} KWH
                    </div>
                  </div>
                </el-col>
                <el-col :span="8">
                  <div class="quan">
                    <div class="f12">
                      办公用电
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ formatValue(energyElectricityCostCategoryData.officeUse) }} KWH
                    </div>
                  </div>
                </el-col>
                <el-col :span="8">
                  <div class="quan">
                    <div class="f12">
                      生产用电
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ formatValue(energyElectricityCostCategoryData.productionUse) }} KWH
                    </div>
                  </div>
                </el-col>
              </el-row>
            </div>
          </div>
        </el-col>
      </el-row>
      <el-row :gutter="10">
        <el-col :span="7">
          <div class="dashboard-div pos-r" :style="{ height: bottomHeight + 'px' }">
            <div class="dashboard-div-title">
              材料损耗率/良品率/压力露点
            </div>
            <div class="pos-a f14" style="top: 30px; right: 10px;">
              {{ energyMaterialCostAnalysisObj.todayMaterialLossRate }}%
              <span style="background-color: #259e53; padding: 1px 3px; color: #fff;">{{ energyMaterialCostAnalysisObj.materialLossRate }}%</span>
            </div>
            <div class="p-10 m-t-lg">
              <LineChart :chart-data="energyMaterialCostAnalysisData" :height="(bottomHeight - 80) + 'px'" />
            </div>
          </div>
        </el-col>
        <el-col :span="10">
          <div class="dashboard-div pos-r" :style="{ height: bottomHeight + 'px' }">
            <div class="dashboard-div-title">
              单位生产能耗/压力露点
            </div>
            <div class="pos-a f14" style="top: 30px; right: 10px;">
              {{ energyUseRateAnalysisObj.todayProduction }}%
              <span style="background-color: #fa5151; padding: 1px 3px; color: #fff;">{{ energyUseRateAnalysisObj.m2mProduction }}%</span>
            </div>
            <div class="p-10 m-t-lg">
              <LineChart :chart-data="energyUseRateAnalysisData" :height="(bottomHeight - 80) + 'px'" />
            </div>
          </div>
        </el-col>
        <el-col :span="7">
          <div class="dashboard-div pos-r" :style="{ height: bottomHeight + 'px' }">
            <div class="dashboard-div-title">
              故障停机时间/压力露点
            </div>
            <div class="pos-a f14" style="top: 30px; right: 10px;">
              {{ deviceRunningAnalysisObj.todayDeviceRunRate }}分钟
              <span style="background-color: #fa5151; padding: 1px 3px; color: #fff;">{{ deviceRunningAnalysisObj.m2mDeviceRunRate }}%</span>
            </div>
            <div class="p-10 m-t-lg">
              <LineChart :chart-data="deviceRunningAnalysisData" :height="(bottomHeight - 80) + 'px'" />
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
import { listCustomer_info_config } from "@/api/basic/customer_info_config";
import { energyConsumptionV2, energyAnalysisSeasonV2, energyElectricityCostCategoryV2, energyMaterialCostAnalysisV2, energyUseRateAnalysisV2, deviceRunningAnalysisV2, energyCostTrend, realtimeStatistics, getScaleConfig } from '@/api/dashboard'
import { listMonitorDevice } from '@/api/business/device'
import DataDrilling from './dataDrilling.vue'
import DeviceItem from './deviceItem.vue'
import Monitor from './monitor.vue'
import LineChart from '../dashboard/LineChart.vue'

export default {
  name: "Index",
  components: {
    DataDrilling,
    DeviceItem,
    Monitor,
    LineChart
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
      // 缩放配置
      scaleConfig: {
        materialLossRateScale: 1,
        defectRateScale: 10,
        unitEnergyCostScale: 1,
        productionValueScale: 1,
        totalGasScale: 1,
        deviceStopTimeScale: 60
      }
    };
  },
  methods: {
    // 加载缩放配置
    loadScaleConfig() {
      getScaleConfig().then(res => {
        if (res.code === 200 && res.data) {
          this.scaleConfig = {
            materialLossRateScale: res.data.materialLossRateScale || 1,
            defectRateScale: res.data.defectRateScale || 10,
            unitEnergyCostScale: res.data.unitEnergyCostScale || 1,
            productionValueScale: res.data.productionValueScale || 1,
            totalGasScale: res.data.totalGasScale || 1,
            deviceStopTimeScale: res.data.deviceStopTimeScale || 60
          }
        }
      }).catch(err => {
        console.error('获取缩放配置失败', err)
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

      energyMaterialCostAnalysisV2().then(res => {
        this.energyMaterialCostAnalysisObj.todayMaterialLossRate = res.data.todayMaterialLossRate;
        this.energyMaterialCostAnalysisObj.materialLossRate = res.data.MaterialLossRate;

        if (!this.customerInfo.energyUseStand) {
          this.customerInfo.energyUseStand = 0
        }
        var energyUseStand = [this.customerInfo.energyUseStand, this.customerInfo.energyUseStand, this.customerInfo.energyUseStand, this.customerInfo.energyUseStand, this.customerInfo.energyUseStand, this.customerInfo.energyUseStand, this.customerInfo.energyUseStand]

        // 使用配置的缩放比例显示单位
        var materialLossRateLabel = `材料损耗率(1=${this.scaleConfig.materialLossRateScale}‰)`

        this.energyMaterialCostAnalysisData = {
            tooltip: { trigger: 'axis' },
            legend: {
                data: ['总用能/产值', materialLossRateLabel, '良品率', '压力露点'],
                textStyle: { color: '#b8d9ff' }
            },
            grid: { left: 60, right: 20, top: 40, bottom: 30 },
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
                // { name: '总用能/产值', type: 'bar', data: res.data.productions, barWidth: 14, itemStyle: { color: '#A8D0F5' } },
                { name: '压力露点', type: 'bar', data: res.data.dewPoints, barWidth: 14, itemStyle: { color: '#66A3FF' } },
                { name: '良品率', type: 'bar', data: res.data.fqcRates, barWidth: 14, itemStyle: { color: '#66A3FF' } },
                { name: materialLossRateLabel, type: 'line', data: res.data.materialLossRates, symbol: 'circle', symbolSize: 8, lineStyle: { color: '#fff' }, itemStyle: { color: '#fff' } },

                {
                  name: '能源利用率标准',
                  type: 'line',
                  data: energyUseStand,
                  // 标准线配置
                  markLine: {
                    symbol: 'none', // 去除线两端的箭头
                    data: [
                      {
                        name: '能源利用率标准',
                        yAxis: 100, // 基于 y 轴的固定值
                        lineStyle: {
                          color: '#3fd67f', // 线颜色
                          type: 'dashed' // 线样式：虚线
                        },
                        label: {
                          show: true, // 显示标签
                          formatter: '标准值: 100' // 标签文本
                        }
                      },
                    ]
                  }
                }
            ]
        };
      })

      if (!this.customerInfo.metrialCostStand) {
        this.customerInfo.metrialCostStand = 0
      }
      var metrialCostStand = [this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand, this.customerInfo.metrialCostStand]

      energyUseRateAnalysisV2().then(res => {
        this.energyUseRateAnalysisObj.todayProduction = res.data.todayProduction;
        this.energyUseRateAnalysisObj.m2mProduction = res.data.m2mProduction;

        // 使用配置的缩放比例显示单位
        var unitEnergyCostLabel = `单位生产能耗(1=${this.scaleConfig.unitEnergyCostScale}kW·h/万元)`

        this.energyUseRateAnalysisData = {
            tooltip: { trigger: 'axis' },
            legend: {
                data: ['用水', '用电', '用气', '能源利用率', unitEnergyCostLabel, '压力露点'],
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
                // { name: '用水', type: 'bar', data: res.data.waters, barWidth: 12, itemStyle: { color: '#C0D0E0' } },
                // { name: '用电', type: 'bar', data: res.data.electricitys, barWidth: 12, itemStyle: { color: '#87B2D8' } },
                // { name: '用气', type: 'bar', data: res.data.gasses, barWidth: 12, itemStyle: { color: '#4678B4' } },
                { name: '压力露点', type: 'bar', data: res.data.dewPoints, barWidth: 12, itemStyle: { color: '#1E3C78' } },
                // { name: '能源利用率', type: 'bar', data: res.data.lossRates, barWidth: 12, itemStyle: { color: '#0F203E' } },
                {
                    name: unitEnergyCostLabel, type: 'line', data: res.data.productions, symbol: 'circle', symbolSize: 8, lineStyle: { color: '#fff' }, itemStyle: { color: '#fff' },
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
                },

                {
                  name: '材料损耗率标准',
                  type: 'line',
                  data: metrialCostStand,
                  // 标准线配置
                  markLine: {
                    symbol: 'none', // 去除线两端的箭头
                    data: [
                      {
                        name: '材料损耗率标准',
                        yAxis: 100, // 基于 y 轴的固定值
                        lineStyle: {
                          color: '#3fd67f', // 线颜色
                          type: 'dashed' // 线样式：虚线
                        },
                        label: {
                          show: true, // 显示标签
                          formatter: '标准值: 100' // 标签文本
                        }
                      },
                    ]
                  }
                }
            ]
        }
      })

      if (!this.customerInfo.equipmentUtilizationStand) {
        this.customerInfo.equipmentUtilizationStand = 0
      }
      var equipmentUtilizationStand = [this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand, this.customerInfo.equipmentUtilizationStand]

      deviceRunningAnalysisV2().then(res => {
        console.log(res.data);
        this.deviceRunningAnalysisObj.todayDeviceRunRate = res.data.todayDeviceRunRate;
        this.deviceRunningAnalysisObj.m2mDeviceRunRate = res.data.m2mDeviceRunRate;

        // 使用配置的缩放比例显示单位
        var deviceStopTimeLabel = `故障停机时间(1=${this.scaleConfig.deviceStopTimeScale}min)`

        this.deviceRunningAnalysisData = {
            tooltip: {
                trigger: 'axis',
                formatter: function(params) {
                    var result = params[0].name + '<br/>';
                    params.forEach(function(item) {
                        var value = item.value;
                        // 为非计划停机率添加%单位
                        if (item.seriesName.indexOf('故障停机时间') !== -1) {
                            value = (value === null || value === undefined || isNaN(value)) ? '0.0' : value.toFixed(1) + '';
                        }
                        result += item.marker + ' ' + item.seriesName + ': ' + value + '<br/>';
                    });
                    return result;
                }
            },
            legend: {
                data: ['压力露点', '产值', deviceStopTimeLabel],
                textStyle: { color: '#b8d9ff' }
            },
            grid: { left: 60, right: 20, top: 40, bottom: 30 },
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
                { name: '压力露点', type: 'bar', data: res.data.dewPoints, barWidth: 14, itemStyle: { color: '#3366CC' } },
                // { name: '产值', type: 'bar', data: res.data.productions, barWidth: 14, itemStyle: { color: '#66A3FF' } },
                {
                    name: deviceStopTimeLabel, type: 'line', data: res.data.deviceRunRates, symbol: 'circle', symbolSize: 8, lineStyle: { color: '#fff' }, itemStyle: { color: '#fff' },
                    // markLine: {
                    //     data: [{ yAxis: 120, name: '同行标准' }],
                    //     lineStyle: { color: '#FF6666', type: 'dashed' },
                    //     label: { show: true, position: 'end', formatter: '同行标准', color: '#A8D0F5' }
                    // }
                },

                {
                  name: '设备利用率标准',
                  type: 'line',
                  data: equipmentUtilizationStand,
                  // 标准线配置
                  markLine: {
                    symbol: 'none', // 去除线两端的箭头
                    data: [
                      {
                        name: '设备利用率标准',
                        yAxis: 100, // 基于 y 轴的固定值
                        lineStyle: {
                          color: '#3fd67f', // 线颜色
                          type: 'dashed' // 线样式：虚线
                        },
                        label: {
                          show: true, // 显示标签
                          formatter: '标准值: 100' // 标签文本
                        }
                      },
                    ]
                  }
                }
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
      //           { name: '总用能/产值', type: 'bar', data: serieProduction, barWidth: 14, itemStyle: { color: '#A8D0F5' } },
      //           { name: '压力露点', type: 'bar', data: serieDewPoint, barWidth: 14, itemStyle: { color: '#66A3FF' } },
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
      //           { name: '用水', type: 'bar', data: serieWaterUse, barWidth: 12, itemStyle: { color: '#C0D0E0' } },
      //           { name: '用电', type: 'bar', data: serieElectricityUse, barWidth: 12, itemStyle: { color: '#87B2D8' } },
      //           { name: '用气量', type: 'bar', data: serieGasUse, barWidth: 12, itemStyle: { color: '#4678B4' } },
      //           { name: '产值', type: 'bar', data: serieProduction, barWidth: 12, itemStyle: { color: '#1E3C78' } },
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
      //           { name: '压力露点', type: 'bar', data: serieDewPoint, barWidth: 14, itemStyle: { color: '#3366CC' } },
      //           { name: '产值', type: 'bar', data: serieProduction, barWidth: 14, itemStyle: { color: '#66A3FF' } },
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
    this.loadScaleConfig()
    this.listCustomer_info_config();
  }
};
</script>
<style>
.el-carousel__indicator--vertical {
  padding: 4px 0px;
}
</style>
