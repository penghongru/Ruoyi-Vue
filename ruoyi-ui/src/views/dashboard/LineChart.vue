<template>
  <div :class="className" :style="{height:height,width:width}" />
</template>

<script>
import * as echarts from 'echarts'
require('echarts/theme/macarons') // echarts theme
import resize from './mixins/resize'

export default {
  mixins: [resize],
  props: {
    className: {
      type: String,
      default: 'chart'
    },
    width: {
      type: String,
      default: '100%'
    },
    height: {
      type: String,
      default: '350px'
    },
    autoResize: {
      type: Boolean,
      default: true
    },
    chartData: {
      type: Object,
      required: true
    }
  },
  data() {
    return {
      chart: null
    }
  },
  watch: {
    chartData: {
      deep: true,
      handler(val) {
        this.chart.setOption(val)
        // this.setOptions(val)
      }
    }
  },
  mounted() {
    this.$nextTick(() => {
      this.initChart()
    })
  },
  beforeDestroy() {
    if (!this.chart) {
      return
    }
    this.chart.dispose()
    this.chart = null
  },
  methods: {
    exportPicture () {
      // 导出图片 this.chart.
      try {
        var type = 'png'
        var pixelRatio = 2

        // 获取图表当前配置
        const { width, height } = this.chart.getOption().grid[0];
        const exportWidth = width * pixelRatio;
        const exportHeight = height * pixelRatio;
        
        // 生成导出图片URL
        const imageUrl = this.chart.getDataURL({
          type,
          pixelRatio,
          backgroundColor: '#fff'
        });
        
        // 创建下载链接
        const link = document.createElement('a');
        link.href = imageUrl;
        link.download = `chart-${new Date().getTime()}.${type}`;
        
        // 触发下载
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
        
        // 可选：显示成功提示
        console.log(`Chart exported as ${type} successfully`);
      } catch (error) {
        console.error('Failed to export chart:', error);
        // 可选：显示错误提示
        alert('导出图表失败，请重试');
      }
    },
    exportTable() {
      var format = 'csv'
      if (!this.chart || !this.chartData) {
        console.error('Chart or data not initialized');
        return;
      }

      try {
        // 从图表数据中提取表格数据
        const xAxisData = this.chartData.xAxis?.data || [];
        const series = this.chartData.series || [];
        
        // 构建表头
        let headers = ['日期'];
        series.forEach(item => headers.push(item.name));
        
        // 构建表格数据
        const rows = xAxisData.map((date, index) => {
          const row = [date];
          series.forEach(seriesItem => {
            row.push(seriesItem.data[index] || '');
          });
          return row;
        });
        
        // 转换为CSV格式字符串
        const csvContent = [
          headers.join(','),
          ...rows.map(row => row.join(','))
        ].join('\n');
        
        // 创建Blob对象
        const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' });
        
        // 创建下载链接
        const link = document.createElement('a');
        const filename = `chart-data-${new Date().getTime()}.${format}`;
        link.href = URL.createObjectURL(blob);
        link.download = filename;
        
        // 触发下载
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
        URL.revokeObjectURL(link.href);
        
        console.log(`Data exported as ${format} successfully`);
      } catch (error) {
        console.error('Failed to export data:', error);
        alert('导出数据失败，请重试');
      }
    },
    initChart() {
      this.chart = echarts.init(this.$el, 'macarons')
      // this.setOptions(this.chartData)
      this.chart.setOption(this.chartData)
    },
    setOptions({ expectedData, actualData } = {}) {
      this.chart.setOption({
        xAxis: {
          data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
          boundaryGap: false,
          axisTick: {
            show: false
          }
        },
        grid: {
          left: 10,
          right: 10,
          bottom: 20,
          top: 30,
          containLabel: true
        },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'cross'
          },
          padding: [5, 10]
        },
        yAxis: {
          axisTick: {
            show: false
          }
        },
        legend: {
          data: ['expected', 'actual']
        },
        series: [{
          name: 'expected', itemStyle: {
            normal: {
              color: '#FF005A',
              lineStyle: {
                color: '#FF005A',
                width: 2
              }
            }
          },
          smooth: true,
          type: 'line',
          data: expectedData,
          animationDuration: 2800,
          animationEasing: 'cubicInOut'
        },
        {
          name: 'actual',
          smooth: true,
          type: 'line',
          itemStyle: {
            normal: {
              color: '#3888fa',
              lineStyle: {
                color: '#3888fa',
                width: 2
              },
              areaStyle: {
                color: '#f3f8ff'
              }
            }
          },
          data: actualData,
          animationDuration: 2800,
          animationEasing: 'quadraticOut'
        }]
      })
    }
  }
}
</script>
