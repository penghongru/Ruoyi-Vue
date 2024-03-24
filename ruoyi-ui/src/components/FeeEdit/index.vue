<template xmlns:el-table="http://www.w3.org/1999/html">
  <div class="app-container">
    <el-table :data="feeInfoList">
      <el-table-column type="expand">
        <template slot-scope="scope">
          <el-table :data="scope.row.stepList">
            <el-table-column align="center" label="阶梯参数" prop="diff">
              <template slot-scope="scope">
                <el-select v-model="scope.row.diff" placeholder="请选择阶梯类型">
                  <el-option
                    v-for="item in feeTemplate.diffType"
                    :key="item"
                    :label="item"
                    :value="item">
                  </el-option>
                </el-select>
              </template>
            </el-table-column>
            <el-table-column align="center" label="阶梯开始" prop="start">
              <template slot-scope="scope">
                <el-input-number v-model="scope.row.start"></el-input-number>
              </template>
            </el-table-column>
            <el-table-column align="center" label="阶梯结束" prop="end">
              <template slot-scope="scope">
                <el-input-number v-model="scope.row.end"></el-input-number>
              </template>
            </el-table-column>
            <el-table-column align="center" label="阶梯费用值" prop="value">
              <template slot-scope="scope">
                <el-input-number v-model="scope.row.value"></el-input-number>
              </template>
            </el-table-column>
          </el-table>
        </template>
      </el-table-column>
      <el-table-column align="center" label="费用名称" prop="feeName">
        <template slot-scope="scope">
          <el-input v-model="scope.row.feeName" placeholder="请输入费用名称"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="费用类型" prop="feeType">
        <template slot-scope="scope">
          <el-select v-model="scope.row.feeType" placeholder="请选择费用类型">
            <el-option
              v-for="item in feeTemplate.feeTypes"
              :key="item"
              :label="item"
              :value="item">
            </el-option>
          </el-select>
        </template>
      </el-table-column>
      <el-table-column align="center" label="计算单位" prop="sumType">
        <template slot-scope="scope">
          <el-select v-model="scope.row.sumType" placeholder="请选择计算单位" multiple>
            <el-option
              v-for="item in feeTemplate.sumTypes"
              :key="item"
              :label="item"
              :value="item">
            </el-option>
          </el-select>
        </template>
      </el-table-column>
      <el-table-column align="center" label="结算单位" prop="originName">
        <template slot-scope="scope">
          <div @click="onCompanySelectClick(scope.row)">
            {{ scope.row.originName === null ? '请选择结算单位': scope.row.originName}}
          </div>
        </template>
      </el-table-column>
    </el-table>
    <el-dialog title="选择结算单位" :visible.sync="dialog.selectCompany.open" width="60vw" append-to-body>
      <company :single-select="true" @onSingleSelect="onCompanySelected"/>
    </el-dialog>
  </div>
</template>
<script>


import Company from "@/components/Company/index.vue";

export default {
  name: "FeeEdit",
  components: {Company},
  props: {
    feeTemplate: {
      type: Object,
      default: null,
    },
  },
  data() {
    return {
      feeInfoList: [],
      dialog: {
        selectCompany: {
          open: false,
          currentFeeInfo: null,
        }
      }
    };
  },
  created() {
  },
  watch: {},
  methods: {
    onCompanySelectClick(row) {
      this.dialog.selectCompany.currentFeeInfo = row;
      this.dialog.selectCompany.open = true;
    },
    onCompanySelected(data) {
      this.dialog.selectCompany.currentFeeInfo.originName = data.companyName;
      this.dialog.selectCompany.currentFeeInfo.originId = data.companyId;
      this.dialog.selectCompany.open = false;
    },
    setFeeInfoList(data) {
      this.feeInfoList = data;
    },
    getFeeInfo() {
      return this.feeInfoList;
    }
  }
};

</script>
<style scoped lang="scss">

</style>
