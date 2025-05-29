<template>
  <div>
    <div @click="open = true" class="dashboard-button pointer">
      数据钻取
    </div>

    <el-dialog title="数据钻取" :visible.sync="open" width="80vw" append-to-body>
      <el-checkbox-group v-model="lables" size="mini" @change="refLineChart" class="m-t">
        <el-checkbox label="用水"></el-checkbox>
        <el-checkbox label="用电"></el-checkbox>
        <el-checkbox label="用气"></el-checkbox>
        <el-checkbox label="产值"></el-checkbox>
        <el-checkbox label="压力露点"></el-checkbox>
        <el-checkbox label="单位产值能耗"></el-checkbox>
        <el-checkbox label="设备利用率"></el-checkbox>
        <el-checkbox label="能源利用率"></el-checkbox>
        <el-checkbox label="损耗率"></el-checkbox>
      </el-checkbox-group>

      <LineChart :chart-data="chartData" height="70vh" class="m-t-lg" />
    </el-dialog>
  </div>
</template>

<script>
import { energyConsumption, energyAnalysisSeason, energyCostTrend } from '@/api/dashboard'
import LineChart from '../dashboard/LineChart.vue'

export default {
  name: 'DataDrilling',
  components: {
    LineChart
  },
  data() {
    return {
      open: false,
      lables: [],
      colorList: [
        "#F0F8FF", "#E8F5FF", "#D0E8FF", "#AEC6FF", "#87CEFF", "#64B0FF", "#4096FF",
        "#C0D6FF", "#99B6FF", "#6699FF", "#337AB7", "#1A5C99", "#003F72",
        "#B3D1FF", "#7FA7FF", "#4C7FFF", "#1A52CC", "#003399", "#001A4D",
        "#E6F0FF", "#B3D1FF", "#66A3FF", "#3366CC", "#FF9966", "#FFCC66",
        "#E0F5FF", "#A8E0FF", "#66CCFF", "#33B5E5", "#00A080", "#007F6F",
        "#D0E5FF", "#99CCFF", "#3399FF", "#FF6666", "#FF3333", "#CC0000",
        "#D8E4F3", "#B5C8E0", "#8FAAB8", "#698AA3", "#436680", "#21405C"
      ],
      energyCostTrendData: {},
      energyConsumptionData: {},
      energyAnalysisSeasonData: {},
      chartData: {}
    };
  },
  methods: {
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
      })
    },
    inArray (need, array) {
      for (var i = 0; i < array.length; i++) {
        if (need === array[i]) {
          return true
        }
      }
      return false
    },
    refLineChart () {
      var xAxis = []
        var serieGasUse = []
        var serieProduction = []
        var serieMaterialCost = []
        var serieDewPoint = []
        var serieElectricityUse = []
        var serieWaterUse = []
        var serieEnergyCost = []
        var serieDeviceStopTime = []
        // 损耗率
        var serieLossRate = []
        // 能源利用率
        var serieEnergyUtilization = []
        // 设备利用率
        var serieDeviceUtilization = []

        var series = []
        for (var date in this.energyCostTrendData) {
          xAxis.push(date.substr(5))
          serieGasUse.push(this.energyCostTrendData[date].gasUse)
          serieProduction.push(this.energyCostTrendData[date].production)
          serieMaterialCost.push(this.energyCostTrendData[date].materialCost)
          serieDewPoint.push(this.energyCostTrendData[date].dewPoint)
          serieElectricityUse.push(this.energyCostTrendData[date].electricityUse)
          serieWaterUse.push(this.energyCostTrendData[date].waterUse)
          serieEnergyCost.push(this.energyCostTrendData[date].energyCost)
          serieDeviceStopTime.push(this.energyCostTrendData[date].deviceStopTime)

          serieLossRate.push(this.energyCostTrendData[date].materialCost / this.energyCostTrendData[date].production)
          serieEnergyUtilization.push((this.energyCostTrendData[date].energyCost + this.energyCostTrendData[date].waterUse + this.energyCostTrendData[date].gasUse) / this.energyCostTrendData[date].production)
          serieDeviceUtilization.push(this.energyCostTrendData[date].production / this.energyCostTrendData[date].dewPoint)
        }

        if (this.inArray('用水', this.lables)) {
          series.push({ name: '用水', type: 'bar', data: serieWaterUse, barWidth: 14, itemStyle: { color: this.colorList[0] } })
        }

        if (this.inArray('用电', this.lables)) {
          series.push({ name: '用电', type: 'bar', data: serieElectricityUse, barWidth: 14, itemStyle: { color: this.colorList[1] } })
        }

        if (this.inArray('用气', this.lables)) {
          series.push({ name: '用气', type: 'bar', data: serieGasUse, barWidth: 14, itemStyle: { color: this.colorList[2] } })
        }

        if (this.inArray('产值', this.lables)) {
          series.push({ name: '产值', type: 'bar', data: serieProduction, barWidth: 14, itemStyle: { color: this.colorList[3] } })
        }

        if (this.inArray('压力露点', this.lables)) {
          series.push({ name: '压力露点', type: 'bar', data: serieDewPoint, barWidth: 14, itemStyle: { color: this.colorList[4] } })
        }

        if (this.inArray('单位产值能耗', this.lables)) {
          series.push({ name: '单位产值能耗', type: 'line', data: serieDeviceUtilization, symbol: 'circle', symbolSize: 8, lineStyle: { color: this.colorList[5] }, itemStyle: { color: this.colorList[5] } })
        }

        if (this.inArray('设备利用率', this.lables)) {
          series.push({ name: '设备利用率', type: 'line', data: serieDeviceUtilization, symbol: 'circle', symbolSize: 8, lineStyle: { color: this.colorList[6] }, itemStyle: { color: this.colorList[6] } })
        }

        this.chartData = {
            tooltip: { trigger: 'axis' },
            legend: {
                data: this.lables,
                // textStyle: { color: '#b8d9ff' }
            },
            grid: { left: 50, right: 30, top: 40, bottom: 30 },
            xAxis: {
                type: 'category',
                data: xAxis,
                // axisLine: { lineStyle: { color: '#1ed6ff' } },
                // axisLabel: { color: '#b8d9ff' }
            },
            yAxis: {
                type: 'value',
                // axisLine: { lineStyle: { color: '#1ed6ff' } },
                // axisLabel: { color: '#b8d9ff' }
            },
            series: series
        }
    }
  },
  created() {
    this.energyConsumption();
    this.energyAnalysisSeason();
    this.energyCostTrend();
  }
};
</script>