<script>
import {listFinance_agreement} from "@/api/purchase/finance_agreement";
import FinanceUnitSelect from "@/components/FinanceUnit/FinanceUnitSelect.vue";

export default {
  dicts: ['jiayuhua_finance_fee_type'],
  components: {FinanceUnitSelect},
  props: {
    selectFinanceAgreement: {
      type: Array,
      default: function () {
        return [];
      },
    }
  },
  created() {
    this.getList();
  },
  mounted() {
  },
  data() {
    return {
      // 遮罩层
      loading: true,
      // 总条数
      total: 0,
      finance_agreementList: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        protocolNum: null,
        agreementNum: null,
        financeCompanyId: this.value,
        paymentOrderExpires: null,
        agreementStartDate: null,
        agreementEndDate: null,
        interest: null,
        interestType: null,
        rent: null,
        rentType: null,
        profit: null,
        profitType: null,
        store: null,
        storeType: null,
      },
    }
  },
  methods: {
    // 多选框选中数据
    handleSelectionChange(selection) {
      while (this.selectFinanceAgreement.length > 0) {
        this.selectFinanceAgreement.shift();
      }
      selection.forEach(agreement => {
        this.selectFinanceAgreement.push(agreement)
      })
    },
    getList() {
      this.loading = true;
      listFinance_agreement(this.queryParams).then(response => {
        this.finance_agreementList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    handleAdd() {
      this.$emit('addResponse')
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
  }

}

</script>

<template>
  <div class="app-container">
    <el-row :gutter="20" style="margin-bottom: 20px">
      <el-col :span="1" :offset="23">
        <el-button type="success" @click="handleAdd">添加</el-button>
      </el-col>
    </el-row>
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="68px">
      <el-form-item label="合同号" prop="agreementNum">
        <el-input
          v-model="queryParams.agreementNum"
          placeholder="请输入合同号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="融资公司" prop="financeCompanyId">
        <finance-unit-select v-model="queryParams.financeCompanyId"/>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>
    <el-table ref="dataTable" v-loading="loading" :data="finance_agreementList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="协议号" align="center" prop="protocolNum"/>
      <el-table-column label="合同号" align="center" prop="agreementNum"/>
      <el-table-column label="融资公司" align="center" prop="financeUnitInfo.name"/>
      <el-table-column label="付款委托到期时间" align="center" prop="paymentOrderExpires" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.paymentOrderExpires, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="协议开始时间" align="center" prop="agreementStartDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.agreementStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="协议结束时间" align="center" prop="agreementEndDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.agreementEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="利息" align="center" prop="interest"/>
      <el-table-column label="利息类型" align="center" prop="interestType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.interestType"/>
        </template>
      </el-table-column>
      <el-table-column label="租金" align="center" prop="rent"/>
      <el-table-column label="租金类型" align="center" prop="rentType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.rentType"/>
        </template>
      </el-table-column>
      <el-table-column label="利润" align="center" prop="profit"/>
      <el-table-column label="利润类型" align="center" prop="profitType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.profitType"/>
        </template>
      </el-table-column>
      <el-table-column label="仓储费" align="center" prop="store"/>
      <el-table-column label="仓储费用" align="center" prop="storeType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.storeType"/>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
  </div>
</template>

<style scoped lang="scss">

</style>
