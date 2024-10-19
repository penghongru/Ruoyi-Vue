<template>
  <div class="app-container home">
    <el-row :gutter="15">
      <el-col :span="6">
        <el-card class="box-card">
          <div slot="header" class="clearfix">
            <span class="ml-10">实时库存量</span>
          </div>

          <PieChart :chart-data="storageChartData" height="300px" />

          <table class="w100 mt-15" style="border-collapse: collapse; border-spacing: 0; font-size: 14px;">
            <tr>
              <th style="padding: 10px; background: #155286; border-radius: 50px 0 0 50px;">危废名称</th>
              <th style="padding: 10px; background: #155286; border-radius: 0 50px 50px 0;">贮存量</th>
            </tr>
            <tr v-for="(item, idx) in storageData">
              <td style="padding: 10px 15px; border-bottom: 1px solid #155286;">{{ item.waste_name }}</td>
              <td style="padding: 10px 15px; border-bottom: 1px solid #155286; text-align: right;">{{ item.weight }}kg</td>
            </tr>
          </table>
        </el-card>
      </el-col>
      <el-col :span="9">
        <el-card class="box-card-ban">
          <div slot="header" class="clearfix">
            <div style="position: absolute; top: 12px; right: 20px; width: 100px;">
              <el-select size="mini" v-model="timeType">
                <el-option v-for="(str, key) in timeTypeArray" :value="key" :label="str">
                  {{ str }}
                </el-option>
              </el-select>
            </div>

            <span class="ml-10">产废量（吨）</span>
            <span class="ml-10" style="color: #89b3f2db;">总量：{{ chartArr.generate.total }}kg</span>
          </div>

          <BarChart :chart-data="chartChartData.generate" height="calc((100vh - 180px) / 2 - 55px)" />
        </el-card>

        <el-card class="box-card-ban mt-15">
          <div slot="header" class="clearfix">
            <div style="position: absolute; top: 12px; right: 20px; width: 100px;">
              <el-select size="mini" v-model="timeType">
                <el-option v-for="(str, key) in timeTypeArray" :value="key" :label="str">
                  {{ str }}
                </el-option>
              </el-select>
            </div>
            <span class="ml-10">入库量（吨）</span>
            <span class="ml-10" style="color: #89b3f2db;">总量：{{ chartArr.warehouse.total }}kg</span>
          </div>

          <BarChart :chart-data="chartChartData.warehouse" height="calc((100vh - 180px) / 2 - 55px)" />
        </el-card>
      </el-col>
      <el-col :span="9">
        <el-card class="box-card-ban">
          <div slot="header" class="clearfix">
            <div style="position: absolute; top: 12px; right: 20px; width: 100px;">
              <el-select size="mini" v-model="timeType">
                <el-option v-for="(str, key) in timeTypeArray" :value="key" :label="str">
                  {{ str }}
                </el-option>
              </el-select>
            </div>
            <span class="ml-10">贮存量</span>
            <span class="ml-10" style="color: #89b3f2db;">总量：{{ chartArr.storage.total }}kg</span>
          </div>

          <BarChart :chart-data="chartChartData.storage" height="calc((100vh - 180px) / 2 - 55px)" />
        </el-card>

        <el-card class="box-card-ban mt-15">
          <div slot="header" class="clearfix">
            <div style="position: absolute; top: 12px; right: 20px; width: 100px;">
              <el-select size="mini" v-model="timeType">
                <el-option v-for="(str, key) in timeTypeArray" :value="key" :label="str">
                  {{ str }}
                </el-option>
              </el-select>
            </div>
            <span class="ml-10">出库量（吨）</span>
            <span class="ml-10" style="color: #89b3f2db;">总量：{{ chartArr.outbound.total }}kg</span>
          </div>

          <BarChart :chart-data="chartChartData.outbound" height="calc((100vh - 180px) / 2 - 55px)" />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { dashboardStorage, dashboardChartData } from "@/api/business/databoard";
import PieChart from '../../dashboard/PieChart.vue'
import BarChart from '../../dashboard/BarChart.vue'
import LineChart from '../../dashboard/LineChart.vue'

export default {
  name: "Index",
  components: {
    PieChart,
    BarChart,
    LineChart
  },
  data() {
    return {
      storageData: [],
      storageChartData: {},
      timeType: '2',
      timeTypeArray: {
        '0': '日',
        '1': '周',
        '2': '月',
        '3': '年'
      },
      chartArr: {
        generate: {},
        outbound: {},
        storage: {},
        warehouse: {}
      },
      chartChartData: {
        generate: {},
        outbound: {},
        storage: {},
        warehouse: {}
      }
    };
  },
  watch: {
    'timeType': function () {
      this.dashboardChartData()
    }
  },
  created() {
    this.dashboardStorage()
    this.dashboardChartData()
  },
  methods: {
    dashboardStorage() {
      dashboardStorage().then(response => {
        this.storageData = response.data

        var legendData = []
        var seriesData = []
        for (var idx in response.data) {
          legendData.push(response.data[idx].waste_name)
          seriesData.push({ value: response.data[idx].weight, name: response.data[idx].waste_name })
        }

        this.storageChartData = {
          tooltip: {
            trigger: 'item',
            formatter: '{a} <br/>{b} : {c} ({d}%)'
          },
          legend: {
            left: 'center',
            bottom: '10',
            data: legendData
          },
          series: [
            {
              name: '',
              type: 'pie',
              radius: [0, 100],
              data: seriesData,
              animationEasing: 'cubicInOut',
              animationDuration: 2600
            }
          ]
        }
      })
    },
    dashboardChartData() {
      dashboardChartData(this.timeType).then(response => {
        this.chartArr = response.data

        var chartChartData = {}
        for (var key in this.chartArr) {
          var list = this.chartArr[key].list

          var legendData = []
          var seriesData = []
          for (var idx in list) {
            legendData.push(list[idx].waste_name)
            seriesData.push(list[idx].weight)
          }

          chartChartData[key] = {
            tooltip: {
              trigger: 'axis',
              axisPointer: { // 坐标轴指示器，坐标轴触发有效
                type: 'shadow'
              }
            },
            grid: {
              top: 10,
              left: '2%',
              right: '2%',
              bottom: '3%',
              containLabel: true
            },
            xAxis: [{
              type: 'category',
              data: legendData,
              axisTick: {
                alignWithLabel: true
              }
            }],
            yAxis: [{
              type: 'value',
              axisTick: {
                show: false
              }
            }],
            series: {
              data: seriesData,
              type: 'bar'
            }
          }
        }

        this.chartChartData = chartChartData
      })
    }
  }
};
</script>


<style scoped>
</style>
