<template>
  <div class="app-container home">
    <el-card>
      <el-row :gutter="20">
        <el-col :span="4">
          <div>
            <el-statistic
              :value="statistics.orderIncrease"
              title="今日新增订单"
            >
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div>
            <el-statistic title="今日新增采购单" :value="statistics.purchaseIncrease">
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div>
            <el-statistic
              :value="statistics.outboundIncrease"
              title="今日新增出库单">
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div>
            <el-statistic
              :value="statistics.storageIncrease"
              title="今日新增入库单">
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div>
            <el-statistic
              :value="statistics.packageIncrease"
              title="今日新增装箱单">
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div>
            <el-statistic
              :value="statistics.returnedIncrease"
              title="今日新增退货单">
            </el-statistic>
          </div>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script>
import {indexStatistics} from "@/api/business";

export default {
  name: "Index",
  data() {
    return {
      statistics: {
        "orderIncrease": 0,
        "purchaseIncrease": 0,
        "storageIncrease": 0,
        "outboundIncrease": 0,
        "packageIncrease": 0,
        "returnedIncrease": 0
      }

    };
  },
  created() {
    this.getInfo();
  },
  methods: {
    getInfo() {
      indexStatistics().then(response => {
        console.log(response)
        this.statistics = response.data;
      })
    },
  }
};
</script>

<style scoped lang="scss">
.home {
  blockquote {
    padding: 10px 20px;
    margin: 0 0 20px;
    font-size: 17.5px;
    border-left: 5px solid #eee;
  }

  hr {
    margin-top: 20px;
    margin-bottom: 20px;
    border: 0;
    border-top: 1px solid #eee;
  }

  .col-item {
    margin-bottom: 20px;
  }

  ul {
    padding: 0;
    margin: 0;
  }

  font-family: "open sans", "Helvetica Neue", Helvetica, Arial, sans-serif;
  font-size: 13px;
  color: #676a6c;
  overflow-x: hidden;

  ul {
    list-style-type: none;
  }

  h4 {
    margin-top: 0px;
  }

  h2 {
    margin-top: 10px;
    font-size: 26px;
    font-weight: 100;
  }

  p {
    margin-top: 10px;

    b {
      font-weight: 700;
    }
  }

  .update-log {
    ol {
      display: block;
      list-style-type: decimal;
      margin-block-start: 1em;
      margin-block-end: 1em;
      margin-inline-start: 0;
      margin-inline-end: 0;
      padding-inline-start: 40px;
    }
  }
}
</style>

