<template>
  <div>
    <div @click="open = true" class="dashboard-button pointer">
      数据钻取
    </div>

    <el-dialog title="多数据源钻取分析" :visible.sync="open" width="80vw" append-to-body>
      <el-row :gutter="20" class="m-t">
        <el-col :span="5">
          <el-checkbox-group v-model="lables" size="mini" class="m-t">
            <div class="w100" v-for="(item, idx) in list" :key="idx" style="display: flex ; justify-content: space-between; align-items: center; height: 40px;">
              <el-checkbox :label="item.name">
                {{ item.name }}
              </el-checkbox>

              <el-radio-group v-model="list[idx].show_type" size="mini">
                <el-radio-button label="线"></el-radio-button>
                <el-radio-button label="柱"></el-radio-button>
              </el-radio-group>
            </div>
          </el-checkbox-group>
        </el-col>
        <el-col :span="19">
          <div>
            <el-button size="mini" type="primary" @click="exportTable" class="pull-right m-l">导出表格</el-button>
            <el-button size="mini" type="primary" @click="exportPicture" class="pull-right">导出图片</el-button>
            <el-button size="mini" type="primary" @click="indexDataAnalysis" class="pull-right">查询</el-button>
            <el-date-picker
              v-model="daterange"
              type="daterange"
              size="mini"
              class="pull-right"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              @change="onDateRangeChange">
            </el-date-picker>
            <el-radio-group v-model="dayType" size="mini" class="pull-right m-r" @change="onQuickTimeChange">
              <el-radio-button label="今天"></el-radio-button>
              <el-radio-button label="昨天"></el-radio-button>
              <el-radio-button label="过去七天"></el-radio-button>
              <el-radio-button label="过去30天"></el-radio-button>
            </el-radio-group>
            <el-select v-model="groupOption" size="mini" class="pull-right m-r" style="width: 100px;">
              <el-option value="day" label="天">天</el-option>
              <el-option value="hour" label="小时">小时</el-option>
            </el-select>
          </div>

          <LineChart ref="lineChart" :chart-data="chartData" height="70vh" class="m-t-lg2" />
        </el-col>
      </el-row>
    </el-dialog>
  </div>
</template>

<script>
import { indexDataAnalysis, energyConsumption, energyAnalysisSeason, energyCostTrend } from '@/api/dashboard'
import LineChart from '../dashboard/LineChart.vue'

// 用水量 -> waterUse
// 用电量 -> electricityUse
// 用气量 -> gasUse
// 压力露点 -> airPress
// 供气压力 -> airWork,airSupplier
// 产值 -> production
// 总用水量 -> totalWaterUse
// 总用电量 -> totalElectricityUse
// 总能耗费用 -> energyCost
// 碳排放量 -> carbonEmission
// 单位产值能耗 -> unitEnergyCost
// 材料损耗率-> materialLossRate
// 损耗分析 -> materialLossAnalysis
// 报警数据 -> alarmTrend
// 水费 -> waterFee
// 电费 -> electricityFee
// 非计划停机时间 -> deviceStopTime

export default {
  name: 'DataDrilling',
  components: {
    LineChart
  },
  data() {
    return {
      open: false,
      lables: [],
      dayType: '过去七天',
      daterange: [],
      groupOption: 'day',
      isManualDateChange: false, // 标识是否为手动修改时间范围
      list: [
        {
          is_show: false,
          name: '用水量',
          key: 'waterUse',
          show_type: '线',
        },
        {
          is_show: false,
          name: '用电量',
          key: 'electricityUse',
          show_type: '线',
        },
        {
          is_show: false,
          name: '用气量',
          key: 'gasUse',
          show_type: '线',
        },
        {
          is_show: false,
          name: '压力露点',
          key: 'airPress',
          show_type: '线',
        },
        // {
        //   is_show: false,
        //   name: '供气压力',
        //   key: 'airWork',
        //   show_type: '线',
        // },
        {
          is_show: false,
          name: '供气压力',
          key: 'airSupplier',
          show_type: '线',
        },
        {
          is_show: false,
          name: '产值',
          key: 'production',
          show_type: '线',
        },
        {
          is_show: false,
          name: '总用水量',
          key: 'totalWaterUse',
          show_type: '线',
        },
        {
          is_show: false,
          name: '总用电量',
          key: 'totalElectricityUse',
          show_type: '线',
        },
        {
          is_show: false,
          name: '总能耗费用',
          key: 'energyCost',
          show_type: '线',
        },
        {
          is_show: false,
          name: '碳排放量',
          key: 'carbonEmission',
          show_type: '线',
        },
        {
          is_show: false,
          name: '单位产值能耗',
          key: 'unitEnergyCost',
          show_type: '线',
        },
        {
          is_show: false,
          name: '材料损耗率',
          key: 'materialLossRate',
          show_type: '线',
        },
        {
          is_show: false,
          name: '损耗分析',
          key:'materialLossAnalysis',
          show_type: '线',
        },
        {
          is_show: false,
          name: '报警数据',
          key:'alarmTrend',
          show_type: '线',
        },
        {
          is_show: false,
          name: '水费',
          key:'waterFee',
          show_type: '线',
        },
        {
          is_show: false,
          name: '电费',
          key:'electricityFee',
          show_type: '线',
        },
        {
          is_show: false,
          name: '非计划停机时间',
          key:'deviceStopTime',
          show_type: '线',
        }
      ],
      indexDataAnalysisData: {},
      energyCostTrendData: {},
      energyConsumptionData: {},
      energyAnalysisSeasonData: {},
      chartData: {}
    };
  },
  methods: {
    exportTable () {
      this.$refs.lineChart.exportTable()
    },
    exportPicture () {
      this.$refs.lineChart.exportPicture()
    },
    /**
     * 快捷时间选项变化处理
     * 当用户点击快捷时间选项时，自动计算对应的时间范围并更新时间选择器
     */
    onQuickTimeChange(value) {
      this.isManualDateChange = false; // 标记为非手动修改
      this.refDayType(); // 根据快捷选项计算时间范围
    },
    /**
     * 时间范围选择器变化处理
     * 当用户手动修改时间范围时，清除快捷时间选项的选中状态
     */
    onDateRangeChange(value) {
      if (value && value.length === 2) {
        this.isManualDateChange = true; // 标记为手动修改
        this.dayType = ''; // 清除快捷时间选项的选中状态
        // 将Date对象转换为字符串格式
        this.daterange = [
          this.getDayStr(value[0]),
          this.getDayStr(value[1])
        ];
      }
    },
    getDayStr (date) {
      if (!date) return '';
      var toDay = date.getDate();
      var toMonth = date.getMonth() + 1;
      var toYear = date.getFullYear();
      // 确保月份和日期为两位数
      var monthStr = toMonth < 10 ? '0' + toMonth : toMonth;
      var dayStr = toDay < 10 ? '0' + toDay : toDay;
      return toYear + '-' + monthStr + '-' + dayStr;
    },
    refDayType () {
      // 如果是手动修改时间范围，则不执行快捷时间计算
      if (this.isManualDateChange) {
        return;
      }

      var toDate = new Date();

      switch (this.dayType) {
        case '今天':
          this.daterange = [this.getDayStr(toDate), this.getDayStr(toDate)];
          break;
        case '昨天':
          var yesterday = new Date();
          yesterday.setDate(yesterday.getDate() - 1);
          this.daterange = [this.getDayStr(yesterday), this.getDayStr(yesterday)];
          break;
        case '过去七天':
          var sevenDaysAgo = new Date();
          sevenDaysAgo.setDate(sevenDaysAgo.getDate() - 7);
          this.daterange = [this.getDayStr(sevenDaysAgo), this.getDayStr(toDate)];
          break;
        case '过去30天':
          var thirtyDaysAgo = new Date();
          thirtyDaysAgo.setDate(thirtyDaysAgo.getDate() - 30);
          this.daterange = [this.getDayStr(thirtyDaysAgo), this.getDayStr(toDate)];
          break;
      }
    },
    indexDataAnalysis () {
      // 确保时间范围已设置
      this.refDayType();

      // 验证必要参数
      if (this.lables.length === 0) {
        this.$message.warning('请至少选择一个数据标识');
        this.refLineChart();
        return false;
      }

      if (!this.daterange || this.daterange.length !== 2) {
        this.$message.warning('请选择时间范围');
        return false;
      }

      // 构建请求参数
      var postData = {};
      postData.timeStart = this.daterange[0]; // 开始时间
      postData.timeEnd = this.daterange[1];   // 结束时间
      postData.groupOption = this.groupOption;
      postData.dataFlags = this.lables.join(',');

      // 发送请求
      indexDataAnalysis(postData).then(res => {
        this.indexDataAnalysisData = res.data;
        this.refLineChart();
      }).catch(error => {
        console.error('数据钻取请求失败:', error);
        this.$message.error('数据获取失败，请重试');
      });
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
    getItemByKey (key) {
      for (var idx in this.list) {
        if (this.list[idx].key === key) {
          return this.list[idx]
        }
      }
    },
    refLineChart () {
      console.log(this.lables)
      var xAxis = []
      var series = []
      for (var key in this.indexDataAnalysisData) {
        if (this.indexDataAnalysisData[key].length > 0) {
          for (var i = 0; i < this.indexDataAnalysisData[key].length; i++) {
            var date = this.indexDataAnalysisData[key][i].time
            if (!xAxis.includes(date)) {
              xAxis.push(date)
            }
          }
        }
      }

      var idx = 0;
      for (var key in this.indexDataAnalysisData) {
        idx++;
        var item = this.getItemByKey(key)
        if (this.indexDataAnalysisData[key].length > 0) {
          var list = []
          for (var i = 0; i < this.indexDataAnalysisData[key].length; i++) {
            var value = this.indexDataAnalysisData[key][i].value ? this.indexDataAnalysisData[key][i].value : (this.indexDataAnalysisData[key][i].data ? this.indexDataAnalysisData[key][i].data[0].value : 0)
            list.push(value)
          }
          var serie = { name: item.name, type: item.show_type === '线' ? 'line' : 'bar', data: list, barWidth: 14 }
          series.push(serie)
        } else {
          var list = []
          for (var i = 0; i < xAxis.length; i++) {
            list.push(0)
          }
          var serie = { name: item.name, type: item.show_type === '线' ? 'line' : 'bar', data: list, barWidth: 14 }
          series.push(serie)
        }
      }
      console.log(series)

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
    // 初始化时间范围，但不自动发送请求
    this.refDayType();
    // 初始化空的图表
    this.refLineChart();
    // this.energyConsumption();
    // this.energyAnalysisSeason();
    // this.energyCostTrend();
  }
};
</script>
