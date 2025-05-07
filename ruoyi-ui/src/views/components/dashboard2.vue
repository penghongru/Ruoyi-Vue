<template>
  <div class="dashboard-box-info">
    <div class="dashboard-header">
      XXX综合能耗及质量管控驾驶舱
    </div>
    <div class="dashboard-main p-l-lg p-r-lg">
      <el-row :gutter="20">
        <el-col :span="6">
          <div class="dashboard-div" style="height: 460px;">
            <div class="p-l-lg p-r-lg">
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
                  {{ energyConsumptionData.today.energyCost }}万元
                </div>
              </div>
            
              <el-row class="t-c">
                <el-col :span="12">
                  <div class="quan">
                    <div class="f12">
                      实时用水
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ energyConsumptionData.today.waterUse }} m³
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
                      {{ energyConsumptionData.today.electricityUse }} m³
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
                      {{ energyConsumptionData.today.gasUse }} m³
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
                      {{ toFixed(energyConsumptionData.today.carbonEmission, 3) }} m³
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
        </el-col>
        <el-col :span="12">
          <el-row :gutter="20" class="m-t">
            <el-col :span="12">
              <div class="dashboard-div" style="height: 230px;">
                <div class="dashboard-div-title">
                  综合能耗分析
                </div>
                <div class="p-l p-r p-t">
                  <table class="w100 t-c f12" style="border-collapse: collapse; border-spacing: 0;">
                    <tr class="item">
                      <th style="height: 45px;"></th>
                      <th>产值</th>
                      <th>压力<br />露点</th>
                      <th>电</th>
                      <th>气</th>
                      <th>水</th>
                      <th>单位产<br />值能耗</th>
                    </tr>
                    <tr style="border-bottom: 1px solid #48382778;">
                      <td style="height: 42px;">数值<br />(万元)</td>
                      <td>
                        {{ energyAnalysisSeasonData.current.production }}
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.current.dewPoint, 3) }}
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.current.electricityUse, 3) }}
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.current.gasUse, 3) }}
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.current.waterUse, 3) }}
                      </td>
                      <td>
                        {{ energyAnalysisSeasonData.current.unitEnergyCost }}
                      </td>
                    </tr>
                    <tr style="border-bottom: 1px solid #48382778;">
                      <td style="height: 42px;">环比<br />(百分比)</td>
                      <td>
                        {{ energyAnalysisSeasonData.m2m.production }}
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.m2m.dewPoint, 2) }}%
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.m2m.electricityUse, 2) }}%
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.m2m.gasUse, 2) }}%
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.m2m.waterUse, 2) }}%
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.m2m.unitEnergyCost, 2) }}%
                      </td>
                    </tr>
                    <tr>
                      <td style="height: 42px;">同比<br />(百分比)</td>
                      <td>
                        {{ energyAnalysisSeasonData.y2y.production }}
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.y2y.dewPoint, 2) }}%
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.y2y.electricityUse, 2) }}%
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.y2y.gasUse, 2) }}%
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.y2y.waterUse, 2) }}%
                      </td>
                      <td>
                        {{ toFixed(energyAnalysisSeasonData.y2y.unitEnergyCost, 2) }}%
                      </td>
                    </tr>
                  </table>
                </div>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="dashboard-div" style="height: 230px; overflow: hidden;">
                <div class="dashboard-div-title">
                  气电量表
                </div>
                <div class="p-l p-r p-t">
                  <table class="w100 t-c f12" style="border-collapse: collapse; border-spacing: 0;">
                    <tr class="item">
                      <th style="height: 45px;">时间</th>
                      <th>总用气</th>
                      <th>空压用电</th>
                      <th>再生能耗</th>
                      <th>单位能耗</th>
                    </tr>
                    <tr style="border-bottom: 1px solid #48382778;" v-for="(item, date) in energyCostTbaleData" :key="'table-' + date">
                      <td style="height: 32px;">
                        {{ date.substr(5) }}
                      </td>
                      <td>
                        -
                        {{ toFixed(item.dewPoint, 3) }}
                      </td>
                      <td>
                        {{ toFixed(item.electricityUse, 3) }}
                      </td>
                      <td>
                        -
                      </td>
                      <td>
                        {{ toFixed(item.unitEnergyCost, 3) }}
                      </td>
                    </tr>
                  </table>
                </div>
              </div>

            </el-col>
          </el-row>

          <div class="dashboard-div" style="height: 230px;">
            <div class="dashboard-div-title">
              系统流程图
            </div>

          </div>
        </el-col>
        <el-col :span="6">

          <div class="dashboard-div" style="height: 230px;">
            <div class="dashboard-div-title">
              单位能耗(kw.h/m³)
            </div>
            <div class="p-l-lg p-r-lg p-t-lg">
              <LineChart :chart-data="energyCostTrendData.line4" height="160px" />
            </div>
          </div>
          <div class="dashboard-div" style="height: 230px;">
            <div class="dashboard-div-title">
              综合用电分析
            </div>
            <div class="p-l-lg p-r-lg p-t-lg">

              <el-row class="t-c m-t-lg">
                <el-col :span="8">
                  <div class="quan">
                    <div class="f12">
                      生活用电
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ energyAnalysisSeasonData.electricityAnalysis.lifeUse }} m³
                    </div>
                  </div>
                </el-col>
                <el-col :span="8">
                  <div class="quan">
                    <div class="f12">
                      办公用电
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ energyAnalysisSeasonData.electricityAnalysis.officeUse }} m³
                    </div>
                  </div>
                </el-col>
                <el-col :span="8">
                  <div class="quan">
                    <div class="f12">
                      生产用电
                    </div>
                    <div class="f16 m-t-xs label">
                      {{ energyAnalysisSeasonData.electricityAnalysis.productionUse }} m³
                    </div>
                  </div>
                </el-col>
              </el-row>
            </div>
          </div>
        </el-col>
      </el-row>
      <el-row :gutter="20" class="m-t">
        <el-col :span="7">
          <div class="dashboard-div" style="height: 460px;">
            <div class="dashboard-div-title">
              材料损耗率
            </div>
            <div class="p-10 m-t-lg">
              <LineChart :chart-data="energyCostTrendData.line1" />
            </div>
          </div>
        </el-col>
        <el-col :span="10">
          <div class="dashboard-div" style="height: 460px;">
            <div class="dashboard-div-title">
              能源利用率 (总用能/总产值)
            </div>
            <div class="p-10 m-t-lg">
              <LineChart :chart-data="energyCostTrendData.line2" />
            </div>
          </div>
        </el-col>
        <el-col :span="7">
          <div class="dashboard-div" style="height: 460px;">
            <div class="dashboard-div-title">
              非计划停机时间
            </div>
            <div class="p-10 m-t-lg">
              <LineChart :chart-data="energyCostTrendData.line3" />
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
import { energyConsumption, energyAnalysisSeason, energyCostTrend, energyCostTbale } from '@/api/dashboard'
import LineChart from '../dashboard/LineChart.vue'

export default {
  name: "Index",
  components: {
    LineChart
  },
  data() {
    return {
      nowData: null,
      nowTime: null,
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
      energyCostTbaleData: {
      }
    };
  },
  methods: {
    toFixed(value, number) {
      if (!value) {
        return value;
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
            grid: { left: 40, right: 20, top: 30, bottom: 30 },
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
    energyCostTbale () {
      energyCostTbale().then(res => {
        this.energyCostTbaleData = res.data;
      })
    }
  },
  created() {
    this.runNowTime();
    this.energyConsumption();
    this.energyAnalysisSeason();
    this.energyCostTrend();
    this.energyCostTbale();
  }
};
</script>
