<template>
  <div class="app-container">
    <div class="app-container">
      <el-row :gutter="20">
        <el-col :span="3">
          <el-card shadow="hover" class="card-statistics" style="background-color: #20B2AA">
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-title">
                  采购单
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  总量: {{ consoleInfo.purchaseOrderCountTotal }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: {{ consoleInfo.purchaseOrderMonthCreate }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: {{ consoleInfo.purchaseOrderDayCreate }}
                </div>
              </el-col>
            </el-row>
          </el-card>
        </el-col>
        <el-col :span="3">
          <el-card shadow="hover" class="card-statistics" style="background-color: #36a3f7">
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-title">
                  入库单
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  总量: {{ consoleInfo.StorageCountTotal }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: {{ consoleInfo.StorageMonthCreate }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: {{ consoleInfo.StorageDayCreate }}
                </div>
              </el-col>
            </el-row>
          </el-card>
        </el-col>
        <el-col :span="3">
          <el-card shadow="hover" class="card-statistics" style="background-color: #888a8e">
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-title">
                  出库单
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  总量: {{ consoleInfo.OutboundCountTotal }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: {{ consoleInfo.OutboundMonthCreate }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: {{ consoleInfo.OutboundDayCreate }}
                </div>
              </el-col>
            </el-row>
          </el-card>
        </el-col>
        <el-col :span="3">
          <el-card shadow="hover" class="card-statistics" style="background-color: #1f2d3d">
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-title">
                  陆运
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  总量: {{ consoleInfo.LandTransportCountTotal }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: {{ consoleInfo.LandTransportMonthCreate }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: {{ consoleInfo.LandTransportDayCreate }}
                </div>
              </el-col>
            </el-row>
          </el-card>
        </el-col>
        <el-col :span="3">
          <el-card shadow="hover" class="card-statistics" style="background-color: #515a6e">
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-title">
                  集装箱
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  总量: {{ consoleInfo.ContainerCountTotal }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: {{ consoleInfo.ContainerMonthCreate }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: {{ consoleInfo.ContainerDayCreate }}
                </div>
              </el-col>
            </el-row>
          </el-card>
        </el-col>
        <el-col :span="3">
          <el-card shadow="hover" class="card-statistics" style="background-color: #7ec0c4">
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-title">
                  海运
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  总量: {{ consoleInfo.SeaTransportCountTotal }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: {{ consoleInfo.SeaTransportMonthCreate }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: {{ consoleInfo.SeaTransportDayCreate }}
                </div>
              </el-col>
            </el-row>
          </el-card>
        </el-col>
        <el-col :span="3">
          <el-card shadow="hover" class="card-statistics" style="background-color: #72a0e1">
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-title">
                  销售订单
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  总量: {{ consoleInfo.SalesOrderCountTotal }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: {{ consoleInfo.SalesOrderMonthCreate }}
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: {{ consoleInfo.SalesOrderDayCreate }}
                </div>
              </el-col>
            </el-row>
          </el-card>
        </el-col>
      </el-row>
    </div>
    <div class="app-container">
      <el-row :gutter="20">
        <el-col :span="6">
          <div style="display: flex;flex-direction: row;align-items: center;padding: 10px">
            <div style="font-size: 14px;margin-right: 10px;font-weight: bold">
              利润统计年份:
            </div>
            <el-input-number v-model="selectYear" @change="handleYearChange" :min="2020" :max="3020" label="统计年份"></el-input-number>
          </div>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="24" style="margin-top: 40px">
          <profit-bar-chart :year="selectYear" style="height: 50vh"/>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
import ProfitBarChart from "@/views/dashboard/Console/ProfitBarChart.vue";
import LineChart from "@/views/dashboard/LineChart.vue";
import PanelGroup from "@/views/dashboard/PanelGroup.vue";
import PieChart from "@/views/dashboard/PieChart.vue";
import RaddarChart from "@/views/dashboard/RaddarChart.vue";
import {consoleInfo} from "@/api/basic/console";

export default {
  components: {RaddarChart, PieChart, PanelGroup, LineChart, ProfitBarChart},

  data() {
    return {
      consoleInfo: {},
      selectYear: Number(new Date().getFullYear()),
    };
  },
  created() {
    this.getConsoleInfo();
  },
  mounted() {

  },
  methods: {
    getConsoleInfo() {
      consoleInfo().then(res => {
        this.consoleInfo = res.data;
      })
    },
    handleYearChange(value) {
      this.selectYear = Number(value);
      console.log(this.selectYear)
        // todo 根据选择年份查询该年份的利润数据
    },
  }
};
</script>

<style scoped lang="scss">
.card-statistics {
  border-radius: 10px;
  display: flex;
  flex-direction: column;
}

.card-statistics-title {
  font-weight: bold;
  font-size: 20px;
  color: white;
  margin-bottom: 10px;
}
.card-statistics-content {
  font-weight: bold;
  font-size: 14px;
  color: white;
  margin-top: 5px;
}

.card-panel {
  height: 108px;
  cursor: pointer;
  font-size: 12px;
  position: relative;
  overflow: hidden;
  color: #666;
  background: #fff;
  box-shadow: 4px 4px 40px rgba(0, 0, 0, .05);
  border-color: rgba(0, 0, 0, .05);

  &:hover {
    .card-panel-icon-wrapper {
      color: #fff;
    }

    .icon-people {
      background: #40c9c6;
    }

    .icon-message {
      background: #36a3f7;
    }

    .icon-money {
      background: #f4516c;
    }

    .icon-shopping {
      background: #34bfa3
    }
  }

  .icon-people {
    color: #40c9c6;
  }

  .icon-message {
    color: #36a3f7;
  }

  .icon-money {
    color: #f4516c;
  }

  .icon-shopping {
    color: #34bfa3
  }

  .card-panel-icon-wrapper {
    float: left;
    margin: 14px 0 0 14px;
    padding: 16px;
    transition: all 0.38s ease-out;
    border-radius: 6px;
  }

  .card-panel-icon {
    float: left;
    font-size: 48px;
  }

  .card-panel-description {
    float: right;
    font-weight: bold;
    margin: 26px;
    margin-left: 0px;

    .card-panel-text {
      line-height: 18px;
      color: rgba(0, 0, 0, 0.45);
      font-size: 16px;
      margin-bottom: 12px;
    }

    .card-panel-num {
      font-size: 20px;
    }
  }
}
</style>

