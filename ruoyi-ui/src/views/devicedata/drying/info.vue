<template>
  <div>
    <el-row>
      <el-col :span="12">
        <div class="p-20">
          <div class="box-bg p-20">
            <el-row :gutter="15">
              <el-col :span="8">
                <el-row :gutter="10" class="t-c f12 pull-center-all">
                  <el-col :span="12">
                    <div class="w100">
                      <div class="b-black-2 p-l p-r" style="width: 75%; border-radius: 4px 4px 0 0;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div class="b-black-2 h-200 def-br p-5">
                        <div style="width: 75%; border-radius: 4px 4px 0 0; height: 100%; background-color: #aee4ff;">

                        </div>
                      </div>
                      <div class="b-black-2 p-l p-r" style="width: 75%; border-radius: 0 0 4px 4px;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div style="width: 8px; height: 10px; background-color: #000;"></div>
                      <div class="p-l-lg p-r-lg">
                        <img src="@/assets/images/ge.png" class="w100" />
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="12">
                    <div class="w100">
                      <div class="b-black-2 p-l p-r" style="width: 75%; border-radius: 4px 4px 0 0;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div class="b-black-2 h-200 def-br p-5">
                        <div style="width: 75%; border-radius: 4px 4px 0 0; height: 100%; background-color: #ff8324;">

                        </div>
                      </div>
                      <div class="b-black-2 p-l p-r" style="width: 75%; border-radius: 0 0 4px 4px;">
                        <img src="@/assets/images/plus.png" class="w100 m-t-xs" />
                      </div>
                      <div style="width: 8px; height: 10px; background-color: #000;"></div>
                      <div class="p-l-lg p-r-lg">
                        <img src="@/assets/images/ge.png" class="w100" />
                      </div>
                    </div>
                  </el-col>
                </el-row>
              </el-col>
              <el-col :span="16" class="f12">
                <el-row :gutter="10" class="t-c">
                  <el-col :span="6">
                    <div>A组</div>
                    <div class="b-black-1">
                      0.78
                    </div>
                  </el-col>
                  <el-col :span="6">
                    <div>A1组</div>
                    <div class="b-black-1">
                      0
                    </div>
                  </el-col>
                  <el-col :span="6">
                    <div>工作压力</div>
                    <div class="b-black-1">
                      0
                    </div>
                  </el-col>
                  <el-col :span="6">
                    <div>B组</div>
                    <div class="b-black-1">
                      0
                    </div>
                  </el-col>
                </el-row>

                <div class="m-t b-all-das def-br p-15">
                  <el-row>
                    <el-col :span="5">
                      进气温度
                    </el-col>
                    <el-col :span="4">
                      <div class="t-c b-black-1" style="width: 90%;">
                        33
                      </div>
                    </el-col>
                    <el-col :span="3">
                      °C
                    </el-col>
                    <el-col :span="5">
                      压力露点
                    </el-col>
                    <el-col :span="4">
                      <div class="t-c b-black-1" style="width: 90%;">
                        -12.4
                      </div>
                    </el-col>
                    <el-col :span="3">
                      °Ctd
                    </el-col>
                  </el-row>

                  <el-row class="m-t">
                    <el-col :span="5">
                      冷媒高压
                    </el-col>
                    <el-col :span="4">
                      <div class="t-c b-black-1" style="width: 90%;">
                        8
                      </div>
                    </el-col>
                    <el-col :span="3">
                      bar
                    </el-col>
                    <el-col :span="5">
                      瞬时流量
                    </el-col>
                    <el-col :span="4">
                      <div class="t-c b-black-1" style="width: 90%;">
                        --
                      </div>
                    </el-col>
                    <el-col :span="3">
                      m³/min
                    </el-col>
                  </el-row>

                  <el-row class="m-t">
                    <el-col :span="5">
                      冷媒低压
                    </el-col>
                    <el-col :span="4">
                      <div class="t-c b-black-1" style="width: 90%;">
                        8
                      </div>
                    </el-col>
                    <el-col :span="3">
                      bar
                    </el-col>
                    <el-col :span="5">
                      累计流量
                    </el-col>
                    <el-col :span="4">
                      <div class="t-c b-black-1" style="width: 90%;">
                        --
                      </div>
                    </el-col>
                    <el-col :span="3">
                      m³/min
                    </el-col>
                  </el-row>
                </div>

                <el-row :gutter="10" class="m-t">
                  <el-col :span="13">
                    <div>
                      <div class="pull-right t-c b-black-1" style="width: 50px;">
                        5493
                      </div>
                      模芯更换时间
                      <div class="m-t-xs">
                        <el-progress :percentage="90" status="exception" :show-text="false"></el-progress>
                      </div>
                    </div>

                    <div class="m-t">
                      <div class="pull-right t-c b-black-1" style="width: 50px;">
                        4253
                      </div>
                      滤芯、油分更换时间
                      <div class="m-t-xs">
                        <el-progress :percentage="50" status="exception" :show-text="false"></el-progress>
                      </div>
                    </div>

                    <div class="m-t">
                      <div class="pull-right t-c b-black-1" style="width: 50px;">
                        4253
                      </div>
                      消音器更换时间
                      <div class="m-t-xs">
                        <el-progress :percentage="50" status="exception" :show-text="false"></el-progress>
                      </div>
                    </div>
                  </el-col>
                  <el-col :span="11">
                    <el-row :gutter="0">
                      <el-col :span="11">
                        <div class="p-r-xs">
                          压差 bar
                          <div class="m-t-xs t-c small-br b-black-1">
                            --
                          </div>
                        </div>
                      </el-col>
                      <el-col :span="11">
                        <div class="p-l-xs">
                          再生气耗
                          <div class="m-t-xs t-c small-br b-black-1">
                            --
                          </div>
                        </div>
                      </el-col>
                      <el-col :span="2">
                        <div style="margin-top: 27px; margin-left: 3px;">
                          %
                        </div>
                      </el-col>
                    </el-row>

                    <div class="m-t small-br" style="overflow: hidden;">
                      <el-row>
                        <el-col :span="11">
                          <div class="t-c b-success p-10 c-white l-h-16 f14">
                            自动<br />运行
                          </div>
                        </el-col>
                        <el-col :span="13">
                          <div class="t-c b-black-1 p-10 f18" style="height: 52px; line-height: 32px;">
                            351
                          </div>
                        </el-col>
                      </el-row>
                    </div>
                  </el-col>
                </el-row>

                <div class="m-t">
                  <el-button size="mini" type="info">设置</el-button>
                  <el-button size="mini" type="primary" class="pull-right">启/停</el-button>
                </div>
              </el-col>
            </el-row>
          </div>
        </div>
      </el-col>
      <el-col :span="12">
        <div class="p-20">
          <LineChart :chart-data="chartData" height="375px" />
        </div>
      </el-col>
    </el-row>
  </div>
</template>
<script>
import LineChart from '../../dashboard/LineChart.vue'

export default {
  name: "DryingInfo",
  components: {
    LineChart
  },
  data() {
    return {
      chartData: {}
    }
  },
  methods: {
    refChartData () {
      this.chartData = {
        grid: {
          left: 10,
          right: 10,
          bottom: 50,
          top: 30,
          containLabel: true
        },
        xAxis: {
          data: ['10:24:00', '10:24:00'], // 时间轴数据
          boundaryGap: false,
          axisTick: {
            show: false
          }
        },
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b} : {c} ({d}%)'
        },
        yAxis: {
          axisTick: {
            show: false
          }
        },
        legend: {
          orient: 'horizontal', // 水平排列
          bottom: '0', // 距离底部 5%
          data: ['气量(万m³)', '电量(kw.h)', '进气温度(℃)', '压差(bar)', '压力露点(℃td)', '瞬时流量(m³/min)', '工作压力(bar)', '再生气耗(%)']
        },
        series: [
          {
            name: '气量(万m³)',
            type: 'line',
            symbol: 'triangle', // 三角形标记
            data: [1, 1]
          },
          {
            name: '电量(kw.h)',
            type: 'line',
            symbol: 'diamond', // 菱形标记
            data: [1, 1]
          },
          {
            name: '进气温度(℃)',
            type: 'line',
            symbol: 'circle', // 圆形标记
            data: [33, 33] // 示例数据，按图中进气温度值
          },
          {
            name: '压差(bar)',
            type: 'line',
            symbol: 'diamond', // 菱形标记
            data: [1, 1]
          },
          {
            name: '压力露点(℃td)',
            type: 'line',
            symbol: 'triangle', // 三角形标记
            data: [-80, -80] // 示例数据
          },
          {
            name: '瞬时流量(m³/min)',
            type: 'line',
            symbol: 'rect', // 矩形标记
            data: [1, 1]
          },
          {
            name: '工作压力(bar)',
            type: 'line',
            symbol: 'roundRect', // 圆角矩形标记
            data: [7, 7] // 示例数据
          },
          {
            name: '再生气耗(%)',
            type: 'line',
            symbol: 'rect', // 矩形标记
            data: [1, 1]
          }
        ]
      };

      // 完整使用时需补充各系列的 data 数据，最终结合 ECharts 实例：
      // const chart = echarts.init(document.getElementById('chart'));
      // chart.setOption(chartData);
    }
  },
  created() {
    this.refChartData()
  }
}
</script>