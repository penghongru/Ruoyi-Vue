<template>
  <div class="dashboard-box-info">
    <div class="dashboard-header">
      贝腾压缩空气动力系统管理平台
      <div class="f12 pos-a" style="right: 10px; top: 8px;">
        {{ nowData }}
        {{ nowTime }}
      </div>
    </div>
    <div class="dashboard-main p-l-lg p-r-lg">
      <el-row :gutter="20">
        <el-col :span="5">
          <div class="dashboard-div" style="height: 530px;">
            <div class="dashboard-div-title">
              BI能耗监控
            </div>
            <el-row class="t-c m-t-lg" :gutter="20">
              <el-col :span="8">
                <div class="button1">
                  <div class="f12">
                    运行
                  </div>
                  <div class="f16 m-t-xs label">
                    100
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="button2">
                  <div class="f12">
                    停止
                  </div>
                  <div class="f16 m-t-xs label" style="color: rgb(243, 134, 111);">
                    50
                  </div>
                </div>
              </el-col>
              <el-col :span="8">
                <div class="button1">
                  <div class="f12">
                    数据异常
                  </div>
                  <div class="f16 m-t-xs label" style="color: rgb(194 194 194);">
                    50
                  </div>
                </div>
              </el-col>
            </el-row>
            <div class="p-l-lg p-r-lg">
              <el-row class="t-c m-t-lg">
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
                    昨日：{{ energyConsumptionData.yesterday.gasUse }} m³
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
                    昨日：{{ energyConsumptionData.yesterday.carbonEmission }} m³
                  </div>
                  <div class="f12">
                    比昨日：{{ contrast('carbonEmission') }}
                  </div>
                </el-col>
              </el-row>
            </div>
          </div>

          <div class="dashboard-div" style="height: 460px;">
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
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    上海市
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    深圳市
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    云南省
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    内蒙古自治区
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    北京市
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    上海市
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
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
          </div>
          <el-row :gutter="20">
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
          <div class="dashboard-div" style="height: 200px;">
            <div class="dashboard-div-title">
              最新消息
            </div>
            <div class="p-l-lg p-r-lg">
              <el-row class="t-c m-t-lg" :gutter="20">
                <el-col :span="8">
                  <div class="quan">
                    <div class="f12">
                      耗材更换
                    </div>
                    <div class="f16 m-t-xs label">
                      100
                    </div>
                  </div>
                </el-col>
                <el-col :span="8">
                  <div class="quan">
                    <div class="f12">
                      报警提醒
                    </div>
                    <div class="f16 m-t-xs label" style="color: rgb(243, 134, 111);">
                      50
                    </div>
                  </div>
                </el-col>
                <el-col :span="8">
                  <div class="quan">
                    <div class="f12">
                      客户反馈
                    </div>
                    <div class="f16 m-t-xs label" style="color: rgb(194 194 194);">
                      50
                    </div>
                  </div>
                </el-col>
              </el-row>
            </div>
          </div>
          <div class="dashboard-div" style="height: 210px;">
            <div class="dashboard-div-title">
              售后数据
            </div>
            <div class="p-l-lg p-r-lg">
              <el-row class="t-c m-t-lg" :gutter="20">
                <el-col :span="12">
                  <div class="button1">
                    <div class="f18">
                      0
                    </div>
                    <div class="f12 m-t-xs label">
                      待处理工单
                    </div>
                  </div>
                </el-col>
                <el-col :span="12">
                  <div class="button2">
                    <div class="f18" style="color: rgb(194 194 194);">
                      0
                    </div>
                    <div class="f12 m-t-xs label">
                      已处理工单
                    </div>
                  </div>
                </el-col>
              </el-row>
              <el-row class="t-c m-t-lg" :gutter="20">
                <el-col :span="12">
                  <div class="button2">
                    <div class="f18">
                      0
                    </div>
                    <div class="f12 m-t-xs label">
                      配件工单
                    </div>
                  </div>
                </el-col>
                <el-col :span="12">
                  <div class="button1">
                    <div class="f18" style="color: rgb(243, 134, 111);">
                      0
                    </div>
                    <div class="f12 m-t-xs label">
                      未及时响应
                    </div>
                  </div>
                </el-col>
              </el-row>
            </div>
          </div>
          <div class="dashboard-div" style="height: 580px;">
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
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    机械
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    电子
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    食品
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    汽车制造
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    其他
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                </tr>
                <tr style="border-bottom: 1px solid #48382778;">
                  <td style="height: 42px;">
                    化工
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
                  </td>
                  <td>
                    -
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
import { energyConsumption, energyAnalysisSeason, energyCostTrend } from '@/api/dashboard'
import { listMonitorDevice } from '@/api/business/device'
import PieChart from '../dashboard/PieChart.vue'

export default {
  name: "Index",
  components: {
    PieChart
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
      pieChart: {
        pie1: {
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
                data: [
                    { value: 10, name: '>10℃', itemStyle: { color: '#6be445' } },
                    { value: 8, name: '0-10℃', itemStyle: { color: '#1bbf3b' } },
                    { value: 12, name: '-20-0℃', itemStyle: { color: '#b32a1c' } },
                    { value: 35, name: '-40-20℃', itemStyle: { color: '#ff5e2e' } },
                    { value: 35, name: '-70--40℃', itemStyle: { color: '#ff8c3c' } },
                ]
            }]
        },
        pie2: {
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
                data: [
                    { value: 30, name: '模芯干燥机', itemStyle: { color: '#4ecbff' } },
                    { value: 25, name: '干过滤机', itemStyle: { color: '#00e396' } },
                    { value: 20, name: '干燥净化一体', itemStyle: { color: '#ffb84e' } },
                    { value: 15, name: '其他', itemStyle: { color: '#ff3c3c' } },
                ]
            }]
        },
        pie3: {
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
                data: [
                    { value: 20, name: '电厂', itemStyle: { color: '#4ecbff' } },
                    { value: 18, name: '食品', itemStyle: { color: '#00e396' } },
                    { value: 16, name: '汽车制造', itemStyle: { color: '#ffb84e' } },
                    { value: 14, name: '电子', itemStyle: { color: '#ff6e4e' } },
                    { value: 12, name: '机械', itemStyle: { color: '#ff3c3c' } },
                    { value: 20, name: '其他', itemStyle: { color: '#4ecbff55' } },
                ]
            }]
        }
      },
      deviceList: []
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
    // this.getMonitorDeviceList();
  }
};
</script>
