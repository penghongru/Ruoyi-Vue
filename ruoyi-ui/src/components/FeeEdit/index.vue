<template xmlns:el-table="http://www.w3.org/1999/html">
  <el-table :data="feeInfo">
    <el-table-column type="expand">
      <template slot-scope="scope">
        <el-table :data="scope.row.stepFeeList">
          <el-table-column align="center" label="阶梯费用名称" prop="stepName"/>
          <el-table-column align="center" label="阶梯开始" prop="stepStart"/>
          <el-table-column align="center" label="阶梯结束" prop="stepEnd"/>
          <el-table-column align="center" label="阶梯费用值" prop="stepFee"/>
        </el-table>
      </template>
    </el-table-column>
    <el-table-column align="center" label="费用名称" prop="feeName"/>
    <el-table-column align="center" label="费用类型" prop="feeName"/>
    <el-table-column align="center" label="费用值" prop="feeValue"/>
    <el-table-column align="center" label="结算单位" prop="originName"/>
  </el-table>
</template>
<script>


export default {
  name: "FeeEdit",
  props: {
    feeInfo: {
      type: Array,
      default: [],
    }
  },
  data() {
    return {};
  },
  created() {
  },
  watch: {},
  methods: {
    setFeeInfo(info) {
      this.feeInfo = info;
    },
    getFeeInfo() {
      return this.feeInfo;
    }
  }
};

</script>
<style scoped lang="scss">

</style>
