<template>
  <div class="dashboard-box-info">
    <div class="dashboard-header">
      贝腾压缩空气动力系统管理平台
      <div class="f12 pos-a" style="right: 10px; top: 25px;">
        {{ nowData }}
        {{ nowTime }}
      </div>
    </div>
    <div class="dashboard-main p-l-lg p-r-lg">
      <el-row :gutter="10">
        <el-col :span="5">
          <div class="dashboard-div" style="height: 450px;">
            <div class="dashboard-div-title">
              BI能耗监控
            </div>
            <div class="p-l-lg p-r-lg">
              <el-row class="t-c m-t-lg df-c" :gutter="10">
                <el-col :span="8">
                  <div class="d-card button2" style="width: 100%;">
                    <div class="dc-title p-t-xs"> 
                      运行
                    </div>
                    <div class="dc-number m-t-xs" style="color: rgb(194 194 194);">
                      {{ deviceStatusObj.online_count }}
                    </div>
                  </div>
                </el-col>
                <el-col :span="8">
                  <div class="d-card button2" style="width: 100%;">
                    <div class="dc-title p-t-xs">
                      停止
                    </div>
                    <div class="dc-number m-t-xs" style="color: rgb(243, 134, 111);">
                      {{ deviceStatusObj.offline_count }}
                    </div>
                  </div>
                </el-col>
                <el-col :span="8">
                  <div class="d-card button2" style="width: 100%;">
                    <div class="dc-title p-t-xs">
                      数据异常
                    </div>
                    <div class="dc-number m-t-xs" style="color: rgb(194 194 194);">
                      {{ deviceStatusObj.error_count }}
                    </div>
                  </div>
                </el-col>
              </el-row>
              
              <el-row class="t-c m-t-lg">
                <el-col :span="12">
                  <div class="quan">
                    <div class="f12">
                      实时用水
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ toFixed(energyConsumptionData.today.waterUse, 3) }} m³
                    </div>
                  </div>
                  <div class="f12 m-t-xs">
                    昨日：{{ toFixed(energyConsumptionData.yesterday.waterUse, 3) }} m³
                  </div>
                  <div class="f12">
                    比昨日：{{ contrast('waterUse') }}
                  </div>
                </el-col>
                <el-col :span="12">
                  <div class="quan">
                    <div class="f12">
                      实时用电
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ toFixed(energyConsumptionData.today.electricityUse, 3) }} m³
                    </div>
                  </div>
                  <div class="f12 m-t-xs">
                    昨日：{{ toFixed(energyConsumptionData.yesterday.electricityUse, 3) }} m³
                  </div>
                  <div class="f12">
                    比昨日：{{ contrast('electricityUse') }}
                  </div>
                </el-col>
              </el-row>
              <el-row class="t-c m-t">
                <el-col :span="12">
                  <div class="quan">
                    <div class="f12">
                      实时用气
                    </div>
                    <div class="f14 m-t-xs">
                      {{ toFixed(energyConsumptionData.today.gasUse, 3) }} m³
                    </div>
                  </div>
                  <div class="f12 m-t-xs">
                    昨日：{{ toFixed(energyConsumptionData.yesterday.gasUse, 3) }} m³
                  </div>
                  <div class="f12">
                    比昨日：{{ contrast('gasUse') }}
                  </div>
                </el-col>
                <el-col :span="12">
                  <div class="quan">
                    <div class="f12">
                      碳排放
                    </div>
                    <div class="f14 m-t-xs">
                      昨日：{{ toFixed(energyConsumptionData.yesterday.carbonEmission, 3) }} m³
                    </div>
                  </div>
                  <div class="f12 m-t-xs">
                    昨日：{{ toFixed(energyConsumptionData.yesterday.carbonEmission, 3) }} m³
                  </div>
                  <div class="f12">
                    比昨日：{{ contrast('carbonEmission') }}
                  </div>
                </el-col>
              </el-row>
            </div>
          </div>

          <div class="dashboard-div" style="height: 540px;">
            <div class="dashboard-div-title">
              用能数据
            </div>
            <div class="p-10">
              <table class="w100 t-c f12" style="border-collapse: collapse; border-spacing: 0;">
                <tr class="item">
                  <th style="height: 45px;">类别</th>
                  <th>总用水</th>
                  <th>总用电</th>
                  <th>总用气</th>
                  <th>碳排放</th>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;" v-for="(item, city) in areaEnergyCostList" :key="'aec-' + city">
                  <td style="height: 42px;">
                    {{ city }}
                  </td>
                  <td>
                    {{ toFixed(item.waterUse, 3) }}
                  </td>
                  <td>
                    {{ toFixed(item.electricityUse, 3) }}
                  </td>
                  <td>
                    {{ toFixed(item.gasUse, 3) }}
                  </td>
                  <td>
                    {{ toFixed(item.carbonEmission, 3) }}
                  </td>
                </tr>
              </table>
            </div>
          </div>
        </el-col>
        <el-col :span="14">
          <div class="dashboard-div" style="height: 650px;">
            <div class="dashboard-div-title">
              动力系统监控
            </div>

            <MapMonitor :device-status-obj="deviceStatusObj"></MapMonitor>
          </div>
          <el-row :gutter="10">
            <el-col :span="8">
              <div class="dashboard-div" style="height: 340px;">
                <div class="dashboard-div-title">
                  压缩空气质量达标状况
                </div>
                <div class="p-l p-r p-t">
                  <PieChart :chart-data="pieChart.pie1" />
                </div>
              </div>
            </el-col>
            <el-col :span="16">
              <div class="dashboard-div" style="height: 340px;">
                <div class="dashboard-div-title">
                  设备分布比例
                </div>
                <div class="p-l p-r p-t">
                  <el-row :gutter="10">
                    <el-col :span="12">
                      <PieChart :chart-data="pieChart.pie2" />
                    </el-col>
                    <el-col :span="12">
                      <PieChart :chart-data="pieChart.pie3" />
                    </el-col>
                  </el-row>
                </div>
              </div>
            </el-col>
          </el-row>
        </el-col>
        <el-col :span="5">
          <div class="dashboard-div" style="height: 240px;">
            <div class="dashboard-div-title">
              最新消息
            </div>
            <div class="p-l-lg p-r-lg">
              <el-row class="t-c m-t-lg" :gutter="20">
                <el-col :span="12" v-for="(number, name) in billStatusObj.partApprovalStatusStatistic" :key="'pass-' + name" class="m-b-lg" v-show="name !== '@type'">
                  <div class="quan">
                    <div class="f12">
                      {{ name }}
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ number }}
                    </div>
                  </div>
                </el-col>
              </el-row>
            </div>
          </div>
          <div class="dashboard-div" style="height: 300px;">
            <div class="dashboard-div-title">
              售后数据
            </div>
            <div class="p-l-lg p-r-lg">
              <el-row class="t-c m-t-lg" :gutter="20" v-if="billStatusObj.repairStatusStatistic">
                <el-col :span="12" v-for="(number, name) in billStatusObj.repairStatusStatistic" :key="'rss-' + name" class="m-b-lg" v-show="name !== '@type'">
                  <div class="button2">
                    <div class="f18">
                      {{ number }}
                    </div>
                    <div class="f12 m-t-xs label">
                      {{ name }}
                    </div>
                  </div>
                </el-col>
              </el-row>
            </div>
          </div>
          <div class="dashboard-div" style="height: 440px;">
            <div class="dashboard-div-title">
              质量数据
            </div>
            <div class="p-10">
              <table class="w100 t-c f12" style="border-collapse: collapse; border-spacing: 0;">
                <tr class="item">
                  <th style="height: 45px;">行业</th>
                  <th>压力露点</th>
                  <th>能源利用率</th>
                  <th>材料损耗率</th>
                  <th>非停时间</th>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;" v-for="(item, type) in industryEnergyUseList" :key="'ie-' + type">
                  <td style="height: 42px;">
                    {{ type }}
                  </td>
                  <td>
                    {{ toFixed(item.dewPoint, 3) }}
                  </td>
                  <td>
                    {{ toFixed(item.energyEfficiency, 3) }}
                  </td>
                  <td>
                    {{ toFixed(item.materialLossRate, 3) }}
                  </td>
                  <td>
                    {{ toFixed(item.deviceStopTime, 3) }}
                  </td>
                </tr>
              </table>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
import { energyConsumption, energyAnalysisSeason, energyCostTrend, areaEnergyCost, deviceStatus, deviceDistributed, industryEnergyUse, airQuality, billStatus } from '@/api/dashboard'
import { listMonitorDevice } from '@/api/business/device'
import PieChart from '../dashboard/PieChart.vue'
import MapMonitor from './map.vue'

export default {
  name: "Index",
  components: {
    PieChart,
    MapMonitor
  },
  data() {
    return {
      nowData: null,
      nowTime: null,
      colorList: [
        "#F0F8FF", "#E8F5FF", "#D0E8FF", "#AEC6FF", "#87CEFF", "#64B0FF", "#4096FF",
        "#C0D6FF", "#99B6FF", "#6699FF", "#337AB7", "#1A5C99", "#003F72",
        "#B3D1FF", "#7FA7FF", "#4C7FFF", "#1A52CC", "#003399", "#001A4D",
        "#E6F0FF", "#B3D1FF", "#66A3FF", "#3366CC", "#FF9966", "#FFCC66",
        "#E0F5FF", "#A8E0FF", "#66CCFF", "#33B5E5", "#00A080", "#007F6F",
        "#D0E5FF", "#99CCFF", "#3399FF", "#FF6666", "#FF3333", "#CC0000",
        "#D8E4F3", "#B5C8E0", "#8FAAB8", "#698AA3", "#436680", "#21405C"
      ],
      energyConsumptionData: {
        today: {},
        yesterday: {},
      },
      energyAnalysisSeasonData: {
        current: {},
        m2m: {},
        y2y: {},
        electricityAnalysis: {}
      },
      energyCostTrendData: {
        line1: {},
        line2: {},
        line3: {},
        line4: {},
      },
      pieChart: {
        pie1: {},
        pie2: {},
        pie3: {}
      },
      deviceList: [],
      areaEnergyCostList: [],
      industryEnergyUseList: [],
      deviceStatusObj: {},
      billStatusObj: {},
    };
  },
  methods: {
    areaEnergyCost () {
      areaEnergyCost().then(res => {
        this.areaEnergyCostList = res.data;
      })
    },
    industryEnergyUse () {
      industryEnergyUse().then(res => {
        this.industryEnergyUseList = res.data;
      })
    },
    deviceStatus () {
      deviceStatus().then(res => {
        this.deviceStatusObj = res.data;
      })
    },
    billStatus () {
      billStatus().then(res => {
        this.billStatusObj = res.data;
      })
    },
    airQuality () {
      airQuality().then(res => {
        var data = []
        var i = 0
        for (var key in res.data) {
          data.push({
            value: res.data[key],
            name: key,
            itemStyle: {
              color: this.colorList[i],
            }
          })
          i++;
        }
        this.pieChart.pie1 = {
          tooltip: { trigger: 'item' },
          legend: { show: false },
          series: [{
              type: 'pie',
              radius: ['30%', '50%'],
              avoidLabelOverlap: false,
              label: {
                  show: true,
                  position: 'outside',
                  color: function (params) {
                      // 标签颜色与扇区颜色一致
                      return params.color;
                  },
                  fontSize: 12,
                  fontWeight: 'bold',
                  formatter: '{b}'
              },
              labelLine: {
                  show: true,
                  length: 12,
                  length2: 8,
                  lineStyle: {
                    width: 2,
                  }
              },
              data: data
          }]
        }
      })
    },
    deviceDistributed () {
      deviceDistributed().then(res => {
        var idData = []
        var i = 0
        for (var key in res.data.industryDistribute) {
          idData.push({
            value: res.data.industryDistribute[key],
            name: key,
            itemStyle: {
              color: this.colorList[i],
            }
          })
          i++;
        }
        
        var tdData = []
        var i = 0
        for (var key in res.data.typeDistribute) {
          tdData.push({
            value: res.data.typeDistribute[key],
            name: key,
            itemStyle: {
              color: this.colorList[i],
            }
          })
          i++;
        }
        
        this.pieChart.pie2 = {
          tooltip: { trigger: 'item' },
          legend: { show: false },
          series: [{
              type: 'pie',
              radius: ['30%', '50%'],
              avoidLabelOverlap: false,
              label: {
                  show: true,
                  position: 'outside',
                  color: function (params) {
                      // 标签颜色与扇区颜色一致
                      return params.color;
                  },
                  fontSize: 12,
                  fontWeight: 'bold',
                  formatter: '{b}'
              },
              labelLine: {
                  show: true,
                  length: 12,
                  length2: 8,
                  lineStyle: {
                    width: 2,
                  }
              },
              data: idData
          }]
        }
        
        this.pieChart.pie3 = {
          tooltip: { trigger: 'item' },
          legend: { show: false },
          series: [{
              type: 'pie',
              radius: ['30%', '50%'],
              avoidLabelOverlap: false,
              label: {
                  show: true,
                  position: 'outside',
                  color: function (params) {
                      // 标签颜色与扇区颜色一致
                      return params.color;
                  },
                  fontSize: 12,
                  fontWeight: 'bold',
                  formatter: '{b}'
              },
              labelLine: {
                  show: true,
                  length: 12,
                  length2: 8,
                  lineStyle: {
                    width: 2,
                  }
              },
              data: tdData
          }]
        }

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
    toFixed(value, number) {
      if (!value) {
        return value;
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
    contrast (key) {
      const today = this.energyConsumptionData.today[key];
      const yesterday = this.energyConsumptionData.yesterday[key];
      const diff = this.toFixed(today - yesterday, 3);
      if (diff > 0) {
        const percent = (diff / yesterday * 100).toFixed(2);
        return `+${diff} m³ (+${percent}%)`;
      } else if (diff < 0) {
        const percent = (diff / yesterday * 100).toFixed(2);
        return `${diff} m³ (${percent}%)`;
      } else {
        return `0 m³ (0%)`;
      }
    },
    energyConsumption () {
      energyConsumption().then(res => {
        this.energyConsumptionData = res.data;
      })
    },
    energyAnalysisSeason () {
      energyAnalysisSeason().then(res => {
        this.energyAnalysisSeasonData = res.data;
      })
    },
    energyCostTrend () {
      energyCostTrend().then(res => {
        this.energyCostTrendData = res.data;
        var xAxis = []
        var seriesArr = {
          deviceStopTime: [],
          dewPoint: [],
          electricityUse: [],
          energyCost: [],
          materialCost: [],
          production: [],
          waterUse: [],
        }
        for (var date in res.data) {
          xAxis.push(date.substr(5))
          seriesArr.deviceStopTime.push(res.data[date].deviceStopTime)
          seriesArr.dewPoint.push(res.data[date].dewPoint)
          seriesArr.electricityUse.push(res.data[date].electricityUse)
          seriesArr.energyCost.push(res.data[date].energyCost)
          seriesArr.materialCost.push(res.data[date].materialCost)
          seriesArr.production.push(res.data[date].production)
          seriesArr.waterUse.push(res.data[date].waterUse)
        }

        var line1 = {
            tooltip: { trigger: 'axis' },
            legend: {
                data: ['总用能/产值', '压力露点', '损耗率'],
                textStyle: { color: '#b8d9ff' }
            },
            grid: { left: 40, right: 20, top: 40, bottom: 30 },
            xAxis: {
                type: 'category',
                data: xAxis,
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' }
            },
            yAxis: {
                type: 'value',
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' }
            },
            series: [
                { name: '总用能/产值', type: 'bar', data: [40, -30, 50, 60, 40, -50, -60], barWidth: 14, itemStyle: { color: '#6ec6ff' } },
                { name: '压力露点', type: 'bar', data: [30, -20, 40, 50, 30, -40, -50], barWidth: 14, itemStyle: { color: '#3fd6ff' } },
                { name: '损耗率', type: 'line', data: [50, -60, 70, 80, 60, -70, -80], symbol: 'circle', symbolSize: 8, lineStyle: { color: '#fff' }, itemStyle: { color: '#fff' } }
            ]
        }
        var line2 = {
            tooltip: { trigger: 'axis' },
            legend: {
                data: ['用水', '用电', '用气量', '产值', '能源利用率'],
                textStyle: { color: '#b8d9ff' }
            },
            grid: { left: 40, right: 20, top: 80, bottom: 30 },
            xAxis: {
                type: 'category',
                data: xAxis,
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' }
            },
            yAxis: {
                type: 'value',
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' }
            },
            series: [
                { name: '用水', type: 'bar', data: [80, 60, 50, 90, 100, 70, 60], barWidth: 12, itemStyle: { color: '#6ec6ff' } },
                { name: '用电', type: 'bar', data: [60, 50, 40, 80, 90, 60, 50], barWidth: 12, itemStyle: { color: '#ffd700' } },
                { name: '用气量', type: 'bar', data: [40, 30, 20, 60, 70, 40, 30], barWidth: 12, itemStyle: { color: '#00ffae' } },
                { name: '产值', type: 'bar', data: [70, 60, 50, 80, 90, 70, 60], barWidth: 12, itemStyle: { color: '#e066ff' } },
                {
                    name: '能源利用率', type: 'line', data: [90, 80, 60, 100, 80, 70, 60], symbol: 'circle', symbolSize: 8, lineStyle: { color: '#fff' }, itemStyle: { color: '#fff' },
                    markPoint: {
                        data: [
                            { type: 'max', name: '最高值', label: { color: '#fff', fontSize: 12 }, itemStyle: { color: '#1ed6ff' } },
                            { type: 'min', name: '最低值', label: { color: '#fff', fontSize: 12 }, itemStyle: { color: '#ff4d4d' } }
                        ]
                    },
                    markLine: {
                        data: [{ yAxis: 60, name: '同行标准' }],
                        lineStyle: { color: '#3fd67f', type: 'dashed' },
                        label: { show: true, position: 'end', formatter: '同行标准', color: '#3fd67f' }
                    }
                }
            ]
        }
        var line3 = {
            tooltip: { trigger: 'axis' },
            legend: {
                data: ['压力露点', '产值', '设备利用率'],
                textStyle: { color: '#b8d9ff' }
            },
            grid: { left: 40, right: 60, top: 40, bottom: 30 },
            xAxis: {
                type: 'category',
                data: xAxis,
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' }
            },
            yAxis: {
                type: 'value',
                axisLine: { lineStyle: { color: '#1ed6ff' } },
                axisLabel: { color: '#b8d9ff' }
            },
            series: [
                { name: '压力露点', type: 'bar', data: [40, -30, 50, 60, 40, -50, -60], barWidth: 14, itemStyle: { color: '#6ec6ff' } },
                { name: '产值', type: 'bar', data: [30, -20, 40, 50, 30, -40, -50], barWidth: 14, itemStyle: { color: '#3fd6ff' } },
                {
                    name: '设备利用率', type: 'line', data: [50, -60, 70, 80, 60, -70, -80], symbol: 'circle', symbolSize: 8, lineStyle: { color: '#fff' }, itemStyle: { color: '#fff' },
                    markLine: {
                        data: [{ yAxis: 20, name: '同行标准' }],
                        lineStyle: { color: '#3fd67f', type: 'dashed' },
                        label: { show: true, position: 'end', formatter: '同行标准', color: '#3fd67f' }
                    }
                }
            ]
        }
        var line4 = {
            grid: { left: 40, right: 20, top: 20, bottom: 30 },
            tooltip: {
                trigger: 'axis',
                formatter: '{b}: {c} kw.h/m³'
            },
            xAxis: {
                type: 'category',
                data: ['1月', '2月', '3月', '4月', '5月', '6月'],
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
                    name: '单位能耗',
                    type: 'bar',
                    data: [0.85, 0.92, 0.78, 0.88, 0.95, 0.82],
                    barWidth: 14,
                    itemStyle: { color: '#6ec6ff' }
                },
                {
                    name: '目标值',
                    type: 'line',
                    data: [0.85, 0.85, 0.85, 0.85, 0.85, 0.85],
                    symbol: 'circle',
                    symbolSize: 8,
                    lineStyle: { color: '#fff' },
                    itemStyle: { color: '#fff' },
                    markLine: {
                        data: [{ yAxis: 0.85, name: '目标值' }],
                        lineStyle: { color: '#3fd67f', type: 'dashed' },
                        label: { show: true, position: 'end', formatter: '目标值', color: '#3fd67f' }
                    }
                }
            ]
        }
        this.energyCostTrendData.line1 = line1;
        this.energyCostTrendData.line2 = line2;
        this.energyCostTrendData.line3 = line3;
        this.energyCostTrendData.line4 = line4;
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
      })
    },
  },
  created() {
    this.runNowTime();
    this.energyConsumption();
    this.energyAnalysisSeason();
    this.energyCostTrend();
    this.areaEnergyCost()
    this.industryEnergyUse()
    this.deviceStatus()
    this.billStatus()
    this.airQuality()
    this.deviceDistributed()
    // this.getMonitorDeviceList();
  }
};
</script>
