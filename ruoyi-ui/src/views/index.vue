<template>
  <div class="app-container">
    <div class="app-container">
      <el-row :gutter="20">
        <el-col :span="3">
          <el-card shadow="hover" class="card-statistics" style="background-color: #20B2AA">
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
                  总量: 236
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: 57
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: 2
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
                  采购单
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  总量: 236
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: 57
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: 2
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
                  陆运
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  总量: 236
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: 57
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: 2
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
                  海运
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  总量: 236
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: 57
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: 2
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
                  总量: 236
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  本月新增: 57
                </div>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <div class="card-statistics-content">
                  今日新增: 2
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
        <el-col :span="12" style="margin-top: 40px">
          <profit-bar-chart :year="selectYear" style="height: 50vh"/>
        </el-col>
        <el-col :span="12" style="margin-top: 20px">
          <el-calendar/>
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

export default {
  components: {RaddarChart, PieChart, PanelGroup, LineChart, ProfitBarChart},

  data() {
    return {
      selectYear: Number(new Date().getFullYear()),
    };
  },
  mounted() {

  },
  methods: {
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

