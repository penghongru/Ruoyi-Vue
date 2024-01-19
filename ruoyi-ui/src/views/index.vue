<template>
  <div class="app-container home">
    <el-row :gutter="20">
      <el-col :span="3">
        <el-card style="background-color: #20B2AA;height: 10vh" shadow="always">
          <el-row :gutter="20">
            <el-col :span="24">
              <div style="font-weight: bold;font-size: 18px;color: white">总金额: {{statisticInfo.totalAmount}} ¥</div>
            </el-col>
            <el-col :span="24" style="margin-top: 5px">
              <div style="font-weight: bold;font-size: 18px;color: white">总收款: {{statisticInfo.totalReceive}} ¥</div>
            </el-col>
            <el-col :span="24" style="margin-top: 5px">
              <div style="font-weight: bold;font-size: 18px;color: white">总未收款: {{statisticInfo.totalUnReceive}} ¥</div>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import {indexStatistic} from "@/api/common/statistic";

export default {
  name: "Index",
  data() {
    return {
      statisticInfo:{},
    };
  },
  created() {
    this.getStatisticInfo();
  },
  methods: {
    getStatisticInfo() {
      indexStatistic().then(res => {
        this.statisticInfo = res.data;
      })
    },
  }
};
</script>

<style scoped lang="scss">
</style>

