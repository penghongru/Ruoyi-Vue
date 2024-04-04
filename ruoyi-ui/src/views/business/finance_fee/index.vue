<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="100px" size="small">
      <el-form-item label="费用名称" prop="title">
        <el-input
          v-model="queryParams.title"
          clearable
          placeholder="请输入费用名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="费用类型" prop="financeFeeType">
        <el-select v-model="queryParams.financeFeeType" clearable placeholder="请选择费用类型">
          <el-option
            v-for="dict in dict.type.jiayuhua_finance_fee_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="我司账户" prop="account" v-show="false">
        <el-input
          v-model="queryParams.account"
          clearable
          placeholder="请输入我司账户"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="我司账户名称" prop="accountName">
        <el-input
          v-model="queryParams.accountName"
          clearable
          placeholder="请输入我司账户名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row v-if="!singleSelect" :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:finance_fee:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:finance_fee:edit']"
          :disabled="single"
          icon="el-icon-edit"
          plain
          size="mini"
          type="success"
          @click="handleUpdate"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:finance_fee:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >删除
        </el-button>
      </el-col>
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--          type="warning"-->
      <!--          plain-->
      <!--          icon="el-icon-download"-->
      <!--          size="mini"-->
      <!--          @click="handleExport"-->
      <!--          v-hasPermi="['business:finance_fee:export']"-->
      <!--        >导出</el-button>-->
      <!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="finance_feeList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="费用名称" prop="title"/>
      <el-table-column align="center" label="费用类型" prop="financeFeeType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.financeFeeType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="我司账户" prop="account"/>
      <el-table-column align="center" label="我司账户名称" prop="accountName"/>
      <el-table-column align="center" label="总金额" prop="totalAmount"/>
      <el-table-column align="center" label="实付金额" prop="paymentAmount"/>
      <el-table-column align="center" label="费用日期" prop="feeDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.feeDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column v-if="!singleSelect" align="center" class-name="small-padding fixed-width" label="操作">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:finance_fee:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:finance_fee:remove']"
            icon="el-icon-delete"
            size="mini"
            type="text"
            @click="handleDelete(scope.row)"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :limit.sync="queryParams.pageSize"
      :page.sync="queryParams.pageNum"
      :total="total"
      @pagination="getList"
    />

    <!-- 添加或修改财务费用对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="75vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="费用名称" prop="title">
              <el-input v-model="form.title" placeholder="请输入费用名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="费用类型" prop="financeFeeType">
              <el-select v-model="form.financeFeeType" placeholder="请选择费用类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_finance_fee_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="我司账户" prop="account">
              <div @click="selectAccount">
                <el-input v-model="form.account" placeholder="请选择我司账户" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="我司账户名称" prop="accountName" @click="selectAccount">
              <div @click="selectAccount">
                <el-input v-model="form.accountName" placeholder="请选择我司账户" readonly/>
              </div>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="总金额" prop="totalAmount">
              <el-input v-model="form.totalAmount" placeholder="请输入总金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="实付金额" prop="paymentAmount">
              <el-input v-model="form.paymentAmount" placeholder="请输入实付金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="费用日期" prop="feeDate">
              <el-date-picker v-model="form.feeDate"
                              clearable
                              placeholder="请选择费用日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="备注">
          <editor v-model="form.remark" :min-height="192"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 我司收款账户选择对话框 -->
    <el-dialog :visible.sync="accountSelect.open" append-to-body title="选择我司收款账户" width="60vw">
      <receive_account :single-select="true" @onSingleSelect="onAccountSelect"/>
    </el-dialog>
  </div>
</template>

<script>
import {
  addFinance_fee,
  delFinance_fee,
  getFinance_fee,
  listFinance_fee,
  updateFinance_fee
} from "@/api/business/finance_fee";
import Receive_account from "@/views/business/receive_account/index.vue";

export default {
  name: "Finance_fee",
  components: {Receive_account},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['jiayuhua_finance_fee_type'],
  data() {
    return {
      accountSelect: {
        open: false,
      },
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 财务费用表格数据
      finance_feeList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      daterangeFeeDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        title: null,
        financeFeeType: null,
        account: null,
        accountName: null,
        totalAmount: null,
        paymentAmount: null,
        feeDate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    selectAccount() {
      this.accountSelect.open = true;
    },
    onAccountSelect(row) {
      this.form.account = row.account;
      this.form.accountName = row.accountName;
      this.accountSelect.open = false;
    },
    /** 查询财务费用列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeFeeDate && '' != this.daterangeFeeDate) {
        this.queryParams.params["beginFeeDate"] = this.daterangeFeeDate[0];
        this.queryParams.params["endFeeDate"] = this.daterangeFeeDate[1];
      }
      listFinance_fee(this.queryParams).then(response => {
        this.finance_feeList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        financeFeeId: null,
        title: null,
        financeFeeType: null,
        account: null,
        accountName: null,
        totalAmount: null,
        paymentAmount: null,
        feeDate: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.daterangeFeeDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.financeFeeId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加财务费用";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const financeFeeId = row.financeFeeId || this.ids
      getFinance_fee(financeFeeId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改财务费用";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.financeFeeId != null) {
            updateFinance_fee(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addFinance_fee(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const financeFeeIds = row.financeFeeId || this.ids;
      this.$modal.confirm('是否确认删除财务费用编号为"' + financeFeeIds + '"的数据项？').then(function () {
        return delFinance_fee(financeFeeIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/finance_fee/export', {
        ...this.queryParams
      }, `finance_fee_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
