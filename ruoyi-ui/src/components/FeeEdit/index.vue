<template xmlns:el-table="http://www.w3.org/1999/html">
  <div class="app-container">
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAddFeeInfo"
        >新增费用
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDeleteFeeInfo"
        >删除费用
        </el-button>
      </el-col>
    </el-row>
    <el-table :data="feeInfoList" height="40vh" @selection-change="handleFeeInfoSelectionChange">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column type="expand">
        <template v-slot="scope">
          <div style="padding: 20px;background-color: #f5efef">
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button
                  icon="el-icon-plus"
                  plain
                  size="mini"
                  type="primary"
                  @click="handleAddStepFeeInfo(scope.row)"
                >新增阶梯
                </el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button
                  icon="el-icon-delete"
                  plain
                  size="mini"
                  type="danger"
                  @click="handleDeleteStepFeeInfo(scope.row)"
                >删除阶梯
                </el-button>
              </el-col>
            </el-row>
            <el-table :data="scope.row.stepList" height="25vh" @selection-change="handleStepFeeInfoSelectionChange">
              <el-table-column align="center" type="selection" width="55"/>
              <el-table-column align="center" label="阶梯开始" prop="start">
                <template v-slot="scope">
                  <el-input-number v-model="scope.row.start"></el-input-number>
                </template>
              </el-table-column>
              <el-table-column align="center" label="阶梯结束" prop="end">
                <template v-slot="scope">
                  <el-input-number v-model="scope.row.end"></el-input-number>
                </template>
              </el-table-column>
              <el-table-column align="center" label="阶梯费用值" prop="value">
                <template v-slot="scope">
                  <el-input-number v-model="scope.row.value"></el-input-number>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </template>
      </el-table-column>
      <el-table-column align="center" label="费用名称" prop="feeName">
        <template v-slot="scope">
          <el-input v-model="scope.row.feeName" placeholder="请输入费用名称"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="费用类型" prop="feeType">
        <template v-slot="scope">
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
      <el-table-column align="center" label="费用所属" prop="ownershipExpenses" v-if="OwnershipExpensesShow">
        <template v-slot="scope">
          <el-select v-model="scope.row.ownershipExpenses" placeholder="请选择费用所属" clearable>
            <el-option
              v-for="dict in dict.type.jiayuhua_ownership_expenses"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column align="center" label="计算单位" prop="sumType">
        <template v-slot="scope">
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
      <el-table-column align="center" label="阶梯参数" prop="diff">
        <template v-slot="scope">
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
      <el-table-column align="center" label="结算单位" prop="originName">
        <template v-slot="scope">
          <div @click="onCompanySelectClick(scope.row)">
            {{ scope.row.originName === null ? '请选择结算单位' : scope.row.originName }}
          </div>
        </template>
      </el-table-column>
    </el-table>
    <el-dialog title="选择结算单位" :visible.sync="dialog.selectCompany.open" width="80vw" append-to-body>
      <company :single-select="true" @onSingleSelect="onCompanySelected"/>
    </el-dialog>
  </div>
</template>
<script>


import Company from "@/components/Company/index.vue";
import log from "@/views/monitor/job/log.vue";
import {isNull} from "@/utils/validate";


export default {
  name: "FeeEdit",
  components: {Company},
  props: {
    feeTemplate: {
      type: Object,
      default: null,
    },
    OwnershipExpensesShow: {
      type: Boolean,
      default: false,
    }
  },
  dicts: ['jiayuhua_ownership_expenses'],
  data() {
    return {
      feeInfoList: [],
      dialog: {
        selectCompany: {
          open: false,
          currentFeeInfo: null,
        }
      },
      selection: {
        selectFeeInfo: [],
        selectStepFeeInfo: [],
      }
    };
  },
  created() {
  },
  watch: {
    // feeInfoList: {
    //   handler(newVal, oldVal) {
    //     console.log('newVal', newVal)
    //     console.log('oldVal', oldVal)
    //   },
    //   deep: true
    // }
  },
  methods: {
    handleFeeInfoSelectionChange(selection) {
      this.selection.selectFeeInfo = selection;
    },
    handleStepFeeInfoSelectionChange(selection) {
      this.selection.selectStepFeeInfo = selection;
    },
    handleDeleteStepFeeInfo(row) {
      for (let i = 0; i < this.selection.selectStepFeeInfo.length; i++) {
        let temp = this.selection.selectStepFeeInfo[i];
        let index = this.getStepFeeInfoIndex(temp, row.stepList)
        row.stepList.splice(index, 1)
      }
    },
    getStepFeeInfoIndex(stepFeeInfo, stepFeeInfos) {
      for (let i = 0; i < stepFeeInfos.length; i++) {
        let temp = stepFeeInfos[i];
        if (temp.start === stepFeeInfo.start && temp.end === stepFeeInfo.end && temp.value === stepFeeInfo.value) {
          return i;
        }
      }
    },
    handleDeleteFeeInfo() {
      for (let i = 0; i < this.selection.selectFeeInfo.length; i++) {
        let temp = this.selection.selectFeeInfo[i];
        let index = this.getFeeInfoIndex(temp);
        this.feeInfoList.splice(index, 1)
      }

    },
    getFeeInfoIndex(feeInfo) {
      for (let i = 0; i < this.feeInfoList.length; i++) {
        let temp = this.feeInfoList[i];
        if (temp.feeName === feeInfo.feeName) {
          return i;
        }
      }
    },
    handleAddStepFeeInfo(row) {
      row.stepList.push({
        "start": 0,
        "end": 0,
        "value": 0
      })
    },
    handleAddFeeInfo() {
      this.feeInfoList.push(
        {
          "feeName": "",
          "sumType": "",
          "feeType": "",
          "ownershipExpenses": "",
          "diff": "",
          "originName": null,
          "originId": null,
          "stepList": [
            {
              "start": 0,
              "end": 0,
              "value": 0
            }
          ]
        })


    },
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
    },

    //验证参数
    validationFeeInfoParameter() {

      for (let i = 0; i < this.feeInfoList.length; i++) {
        let feeInfoList = this.feeInfoList[i]
        if (isNull(feeInfoList.feeName)) {
          return {
            success: false,
            msg: '费用名称不能为空!'
          }
        }
        if (isNull(feeInfoList.feeType)) {
          return {
            success: false,
            msg: '费用类型不能为空!'
          }
        }
        if (isNull(feeInfoList.originName)) {
          return {
            success: false,
            msg: '结算单位不能为空!'
          }
        }
        if (feeInfoList.stepList.length === 0) {
          return {
            success: false,
            msg: '阶梯参数不能为空!'
          }
        }
        if (feeInfoList.feeType === '按数量计费' && isNull(feeInfoList.diff)) {
          return {
            success: false,
            msg: '费用类型为按数量计费,阶梯参数不能为空!'
          }
        }

      }

      return {
        success: true,
        msg: '校验通过'
      }

    },

  }
};

</script>
<style scoped lang="scss">

</style>
