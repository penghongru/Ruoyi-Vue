<template>
  <div>
    <div class="dashboard-button pointer df-c">
      <div @click="handleClick">
        <el-badge :value="badgeTotal">
          报警提醒
        </el-badge>
      </div>

      <div @click="open = true" v-hasPermi="['home:data:drilling']" class="m-l-lg">数据钻取</div>
    </div>

    <el-dialog title="多数据源钻取分析" :visible.sync="open" width="80vw" append-to-body @close="handleDialogClose">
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
            <el-button size="mini" type="primary" @click="exportTable" class="pull-right m-l" :disabled="loading">导出表格</el-button>
            <el-button size="mini" type="primary" @click="exportPicture" class="pull-right" :disabled="loading">导出图片</el-button>
            <el-button size="mini" type="primary" @click="indexDataAnalysis" class="pull-right" :loading="loading">
              {{ loading ? '查询中...' : '查询' }}
            </el-button>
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
              <el-option v-for="item in groupOptions" :key="item.value" :value="item.value" :label="item.label">{{ item.label }}</el-option>
            </el-select>
          </div>

          <!-- 图表区域，带加载状态 -->
          <div class="chart-container m-t-lg2" style="position: relative; height: 70vh;">
            <LineChart ref="lineChart" :chart-data="chartData" height="70vh" v-if="isShow" />

            <!-- 加载状态覆盖层 -->
            <div v-if="loading" class="loading-overlay">
              <div class="loading-content">
                <i class="el-icon-loading loading-icon"></i>
                <p class="loading-text">正在获取数据钻取结果...</p>
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </el-dialog>
  </div>
</template>

<script>
import { listFault_bill } from "@/api/business/fault_bill";
import { indexDataAnalysis, energyConsumption, energyAnalysisSeason, energyCostTrend, getScaleConfig } from '@/api/dashboard'
import LineChart from '../dashboard/LineChart.vue'

// 数据项映射关系（按新顺序）
// 总水量 -> waterUse
// 总电量 -> electricityUse
// 总气量 -> gasUse
// 碳排放 -> carbonEmission
// 压力露点 -> airPress
// 排气温度 -> exhaustTemperature
// 排气压力 -> airSupplier
// 末端压力 -> terminalPressure
// 产值 -> production
// 材料损耗率 -> materialLossRate
// 不良率 -> defectRate
// 单位生产能耗 -> unitEnergyCost
// 故障停机时间 -> deviceStopTime
// 水费 -> waterFee
// 电费 -> electricityFee
// 总能耗费用 -> energyCost

export default {
  name: 'DataDrilling',
  components: {
    LineChart
  },
  data() {
    return {
      open: false,
      isShow: false,
      badgeTotal: null,
      lables: [],
      dayType: '过去七天',
      daterange: [],
      groupOption: 'day',
      isManualDateChange: false, // 标识是否为手动修改时间范围
      loading: false, // 加载状态
      list: [
        // 1. 总水量（吨）
        {
          is_show: false,
          name: '总水量（吨）',
          key: 'waterUse',
          show_type: '线',
        },
        // 2. 总电量（kW·h）
        {
          is_show: false,
          name: '总电量（kW·h）',
          key: 'electricityUse',
          show_type: '线',
        },
        // 3. 总气量（m³）
        {
          is_show: false,
          name: '总气量（m³）',
          key: 'gasUse',
          show_type: '线',
        },
        // 4. 碳排放（kgCO2e）
        {
          is_show: false,
          name: '碳排放（kgCO2e）',
          key: 'carbonEmission',
          show_type: '线',
        },
        // 5. 压力露点（℃）
        {
          is_show: false,
          name: '压力露点（℃）',
          key: 'airPress',
          show_type: '线',
        },
        // 6. 排气温度（℃）
        {
          is_show: false,
          name: '排气温度（℃）',
          key: 'exhaustTemperature',
          show_type: '线',
        },
        // 7. 排气压力（MPa）
        {
          is_show: false,
          name: '排气压力（MPa）',
          key: 'airSupplier',
          show_type: '线',
        },
        // 8. 末端压力（MPa）
        {
          is_show: false,
          name: '末端压力（MPa）',
          key: 'terminalPressure',
          show_type: '线',
        },
        // 9. 产值（万元）
        {
          is_show: false,
          name: '产值（万元）',
          key: 'production',
          show_type: '线',
        },
        // 10. 材料损耗率（‰）
        {
          is_show: false,
          name: '材料损耗率（‰）',
          key: 'materialLossRate',
          show_type: '线',
        },
        // 11. 不良率（‰）
        {
          is_show: false,
          name: '不良率（‰）',
          key: 'defectRate',
          show_type: '线',
        },
        // 12. 单位生产能耗（kW·h/万元）
        {
          is_show: false,
          name: '单位生产能耗（kW·h/万元）',
          key: 'unitEnergyCost',
          show_type: '线',
        },
        // 13. 故障停机时间（分钟）
        {
          is_show: false,
          name: '故障停机时间（分钟）',
          key: 'deviceStopTime',
          show_type: '线',
        },
        // 14. 水费（元）
        {
          is_show: false,
          name: '水费（元）',
          key: 'waterFee',
          show_type: '线',
        },
        // 15. 电费（元）
        {
          is_show: false,
          name: '电费（元）',
          key: 'electricityFee',
          show_type: '线',
        },
        // 16. 总能耗费用（元）
        {
          is_show: false,
          name: '总能耗费用（元）',
          key: 'energyCost',
          show_type: '线',
        }
      ],
      indexDataAnalysisData: {},
      energyCostTrendData: {},
      energyConsumptionData: {},
      energyAnalysisSeasonData: {},
      chartData: {},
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
  computed: {
    /**
     * 根据时间范围类型动态计算可选的聚合单位
     * - 今天/昨天：可选 15分钟、小时
     * - 过去7天/过去30天：只能选 天
     * - 手动选择时间范围：可选 天、小时
     */
    groupOptions() {
      if (this.dayType === '今天' || this.dayType === '昨天') {
        // 今天/昨天：可选 15分钟、小时
        return [
          { value: 'minute15', label: '15分钟' },
          { value: 'hour', label: '小时' }
        ];
      } else if (this.dayType === '过去七天' || this.dayType === '过去30天') {
        // 过去7天/过去30天：只能选 天
        return [
          { value: 'day', label: '天' }
        ];
      } else {
        // 手动选择时间范围：可选 天、小时
        return [
          { value: 'day', label: '天' },
          { value: 'hour', label: '小时' }
        ];
      }
    }
  },
  created() {
    this.loadScaleConfig()
    this.listFault_bill()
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
          // 更新list中的动态单位标签
          this.updateListLabels()
        }
      }).catch(err => {
        console.error('获取缩放配置失败', err)
      })
    },
    // 更新list中的动态单位标签
    updateListLabels() {
      this.list.forEach(item => {
        switch(item.key) {
          case 'gasUse':
            item.name = `总气量（1=${this.scaleConfig.totalGasScale}m³）`
            break
          case 'production':
            item.name = `产值（1=${this.scaleConfig.productionValueScale}万元）`
            break
          case 'materialLossRate':
            item.name = `材料损耗率（1=${this.scaleConfig.materialLossRateScale}‰）`
            break
          case 'defectRate':
            item.name = `不良率（1=${this.scaleConfig.defectRateScale}‰）`
            break
          case 'unitEnergyCost':
            item.name = `单位生产能耗（1=${this.scaleConfig.unitEnergyCostScale}kW·h/万元）`
            break
          case 'deviceStopTime':
            item.name = `故障停机时间（1=${this.scaleConfig.deviceStopTimeScale}min）`
            break
        }
      })
    },
    listFault_bill () {
      listFault_bill({ status: '进行中' }).then(res => {
        if (res.code === 200) {
          this.badgeTotal = res.total > 0 ? res.total : null
        }
      })
    },
    handleClick () {
      this.$router.push({ path: '/after_sale/fault_bill' })
    },
    exportTable () {
      this.$refs.lineChart.exportTable()
    },
    exportPicture () {
      this.$refs.lineChart.exportPicture()
    },
    /**
     * 快捷时间选项变化处理
     * 当用户点击快捷时间选项时，自动计算对应的时间范围并更新时间选择器
     * 同时根据时间范围自动调整聚合单位
     */
    onQuickTimeChange(value) {
      this.isManualDateChange = false; // 标记为非手动修改
      this.refDayType(); // 根据快捷选项计算时间范围
      this.adjustGroupOption(); // 自动调整聚合单位
    },
    /**
     * 根据时间范围自动调整聚合单位
     * - 今天/昨天：默认设置为 小时
     * - 过去7天/过去30天：强制设置为 天
     */
    adjustGroupOption() {
      if (this.dayType === '今天' || this.dayType === '昨天') {
        // 今天/昨天：如果当前选项不在可选范围内，默认设置为小时
        if (this.groupOption !== 'minute15' && this.groupOption !== 'hour') {
          this.groupOption = 'hour';
        }
      } else if (this.dayType === '过去七天' || this.dayType === '过去30天') {
        // 过去7天/过去30天：强制设置为天
        this.groupOption = 'day';
      } else {
        // 手动选择时间范围：如果当前选项不在可选范围内，默认设置为天
        if (this.groupOption !== 'day' && this.groupOption !== 'hour') {
          this.groupOption = 'day';
        }
      }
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
        // 手动选择时间范围时，调整聚合单位（如果当前选项不可用）
        this.adjustGroupOption();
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
        return false;
      }

      if (!this.daterange || this.daterange.length !== 2) {
        this.$message.warning('请选择时间范围');
        return false;
      }

      // 开始加载状态
      this.loading = true;

      // 重置图表数据
      this.resetChart();

      // 构建请求参数
      var postData = {};
      postData.timeStart = this.daterange[0]; // 开始时间
      postData.timeEnd = this.daterange[1];   // 结束时间
      postData.groupOption = this.groupOption;
      postData.dataFlags = this.lables.join(',');

      this.isShow = false
      // 发送请求
      indexDataAnalysis(postData).then(res => {
        this.indexDataAnalysisData = res.data;
        this.refLineChart();
        this.$message.success('数据获取成功');
      }).catch(error => {
        console.error('数据钻取请求失败:', error);
        this.$message.error('数据获取失败，请重试');
        // 请求失败时也要重置图表，显示空状态
        this.indexDataAnalysisData = {};
        this.refLineChart();
      }).finally(() => {
        // 结束加载状态
        this.isShow = true
        this.loading = false;
      });
    },
    /**
     * 重置图表数据
     * 在开始新的查询前清空之前的数据
     */
    resetChart() {
      this.indexDataAnalysisData = {};
      this.chartData = {
        tooltip: { trigger: 'axis' },
        legend: { data: [] },
        grid: { left: 50, right: 30, top: 40, bottom: 30 },
        xAxis: {
          type: 'category',
          data: []
        },
        yAxis: {
          type: 'value'
        },
        series: []
      };
    },
    /**
     * 弹窗关闭时的处理
     * 清空所有查询条件和数据,恢复初始状态
     */
    handleDialogClose() {
      console.log('=== 数据钻取弹窗关闭事件触发 ===');
      console.log('关闭前状态:', {
        dayType: this.dayType,
        daterange: this.daterange,
        groupOption: this.groupOption,
        lables: this.lables,
        loading: this.loading,
        isShow: this.isShow,
        chartData: this.chartData
      });

      // 重置时间范围为默认值(最近7天)
      this.dayType = '过去七天';
      this.refDayType();

      // 重置分组选项为默认值
      this.groupOption = 'day';

      // 清空选中的数据标签
      this.lables = [];

      // 先隐藏图表组件,强制重新渲染
      this.isShow = false;

      // 清空所有数据缓存
      this.indexDataAnalysisData = {};
      this.energyCostTrendData = {};
      this.energyConsumptionData = {};
      this.energyAnalysisSeasonData = {};

      // 重置图表数据为空状态
      this.resetChart();

      // 重置加载状态
      this.loading = false;

      // 使用 $nextTick 确保数据重置后再显示图表
      this.$nextTick(() => {
        this.isShow = true;
        console.log('图表组件已重新渲染');
      });

      console.log('重置后状态:', {
        dayType: this.dayType,
        daterange: this.daterange,
        groupOption: this.groupOption,
        lables: this.lables,
        loading: this.loading,
        isShow: this.isShow,
        chartData: this.chartData
      });
      console.log('=== 数据钻取弹窗关闭处理完成 ===');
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
      console.log('重新构建图表数据，当前选中标签:', this.lables)

      var xAxis = []
      var series = []

      // 如果没有数据，显示空图表
      if (!this.indexDataAnalysisData || Object.keys(this.indexDataAnalysisData).length === 0) {
        this.chartData = {
          tooltip: { trigger: 'axis' },
          legend: { data: [] },
          grid: { left: 50, right: 30, top: 40, bottom: 30 },
          xAxis: {
            type: 'category',
            data: []
          },
          yAxis: {
            type: 'value'
          },
          series: []
        };
        return;
      }

      // 收集所有时间点
      for (var key in this.indexDataAnalysisData) {
        if (this.indexDataAnalysisData[key] && this.indexDataAnalysisData[key].length > 0) {
          for (var i = 0; i < this.indexDataAnalysisData[key].length; i++) {
            var date = this.indexDataAnalysisData[key][i].time
            if (!xAxis.includes(date)) {
              xAxis.push(date)
            }
          }
        }
      }

      // 对时间轴进行排序
      xAxis.sort();

      // 构建系列数据
      for (var key in this.indexDataAnalysisData) {
        var item = this.getItemByKey(key)
        if (!item) continue; // 如果找不到对应的配置项，跳过

        var list = []
        if (this.indexDataAnalysisData[key] && this.indexDataAnalysisData[key].length > 0) {
          // 创建时间到值的映射
          var timeValueMap = {}
          for (var i = 0; i < this.indexDataAnalysisData[key].length; i++) {
            var dataItem = this.indexDataAnalysisData[key][i]
            var value = dataItem.value !== undefined ? dataItem.value :
                       (dataItem.data && dataItem.data[0] ? dataItem.data[0].value : 0)
            timeValueMap[dataItem.time] = parseFloat(value) || 0
          }

          // 按照xAxis的顺序填充数据
          for (var j = 0; j < xAxis.length; j++) {
            list.push(timeValueMap[xAxis[j]] || 0)
          }
        } else {
          // 如果没有数据，填充0
          for (var k = 0; k < xAxis.length; k++) {
            list.push(0)
          }
        }

        var serie = {
          name: item.name,
          type: item.show_type === '线' ? 'line' : 'bar',
          data: list,
          barWidth: 14,
          smooth: item.show_type === '线' // 线图启用平滑
        }
        series.push(serie)
      }

      console.log('图表系列数据:', series)

      // 更新图表配置
      this.chartData = {
        tooltip: {
          trigger: 'axis',
          formatter: function (params) {
            var result = params[0].name + '<br/>'
            params.forEach(function (item) {
              result += item.marker + ' ' + item.seriesName + ': ' + item.value + '<br/>'
            })
            return result
          }
        },
        legend: {
          data: this.lables,
          type: 'scroll',
          orient: 'horizontal',
          top: 10
        },
        grid: { left: 50, right: 30, top: 50, bottom: 30 },
        xAxis: {
          type: 'category',
          data: xAxis,
          axisLabel: {
            rotate: xAxis.length > 10 ? 45 : 0 // 数据点多时旋转标签
          }
        },
        yAxis: {
          type: 'value',
          axisLabel: {
            formatter: '{value}'
          }
        },
        series: series
      }

      // 强制触发图表更新
      this.$nextTick(() => {
        if (this.$refs.lineChart && this.$refs.lineChart.chart) {
          this.$refs.lineChart.chart.resize();
        }
      });
    }
  },
  created() {
    // 初始化时间范围，但不自动发送请求
    this.refDayType();
    // 初始化空的图表
    this.refLineChart();
    this.listFault_bill()
    // this.energyConsumption();
    // this.energyAnalysisSeason();
    // this.energyCostTrend();
  }
};
</script>

<style scoped>
.chart-container {
  position: relative;
}

.loading-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(255, 255, 255, 0.9);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
  border-radius: 4px;
}

.loading-content {
  text-align: center;
  color: #409EFF;
}

.loading-icon {
  font-size: 32px;
  margin-bottom: 16px;
  animation: rotate 2s linear infinite;
}

.loading-text {
  margin: 0;
  font-size: 14px;
  color: #666;
}

@keyframes rotate {
  from {
    transform: rotate(0deg);
  }
  to {
    transform: rotate(360deg);
  }
}

/* 禁用状态下的按钮样式优化 */
.el-button:disabled {
  opacity: 0.6;
}
</style>
