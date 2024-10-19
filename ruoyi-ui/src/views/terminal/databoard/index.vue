<template>
  <div class="app-container home">
    <el-row :gutter="10">
      <el-col :span="6">
        <el-card class="box-card">
          <div slot="header" class="clearfix">
            <span class="ml-10">实时库存量</span>
          </div>


        </el-card>
      </el-col>
      <el-col :span="9">
        <el-card class="box-card">
          <div slot="header" class="clearfix">
            <span class="ml-10">产废量（吨）</span>
          </div>
        </el-card>

      </el-col>
      <el-col :span="9">
        <el-card class="box-card">
          <div slot="header" class="clearfix">
            <span class="ml-10">实时库存量</span>
          </div>
        </el-card>

      </el-col>
    </el-row>
  </div>
</template>

<script>
import { dashboardStorage, dashboardChartData } from "@/api/business/databoard";

export default {
  name: "Index",
  data() {
    return {
      storageData: {}
    };
  },
  created() {
    this.dashboardStorage()
    this.dashboardChartData()
  },
  methods: {
    dashboardStorage() {
      dashboardStorage().then(response => {
        this.storageData = response.rows
      })
    },
    dashboardChartData() {
      dashboardChartData(0).then(response => {
        this.storageData = response.rows
      })
    }
  }
};
</script>


<style scoped>
</style>
