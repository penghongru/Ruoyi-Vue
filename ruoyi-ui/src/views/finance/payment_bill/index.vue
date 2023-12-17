<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="日期">
        <el-date-picker
          v-model="daterangePaymentDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="采购单id" prop="purchaseOrderId">
        <el-input
          v-model="queryParams.purchaseOrderId"
          placeholder="请输入采购单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商船订单id" prop="shipOrderId">
        <el-input
          v-model="queryParams.shipOrderId"
          placeholder="请输入商船订单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="我司账户id" prop="accountId">
        <el-input
          v-model="queryParams.accountId"
          placeholder="请输入我司账户id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="结算年" prop="settleYear">
        <el-input
          v-model="queryParams.settleYear"
          placeholder="请输入结算年"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="结算月" prop="settleMonth">
        <el-input
          v-model="queryParams.settleMonth"
          placeholder="请输入结算月"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="付款金额" prop="paymentValue">
        <el-input
          v-model="queryParams.paymentValue"
          placeholder="请输入付款金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发票日期">
        <el-date-picker
          v-model="daterangeBillDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="费用日期">
        <el-date-picker
          v-model="daterangeFeeDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['finance:payment_bill:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['finance:payment_bill:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['finance:payment_bill:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['finance:payment_bill:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="payment_billList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="日期" align="center" prop="paymentDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.paymentDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="采购单id" align="center" prop="purchaseOrderId" />
      <el-table-column label="商船订单id" align="center" prop="shipOrderId" />
      <el-table-column label="我司账户id" align="center" prop="accountId" />
      <el-table-column label="结算年" align="center" prop="settleYear" />
      <el-table-column label="结算月" align="center" prop="settleMonth" />
      <el-table-column label="付款金额" align="center" prop="paymentValue" />
      <el-table-column label="发票状态" align="center" prop="billStatus" />
      <el-table-column label="发票日期" align="center" prop="billDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.billDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="费用日期" align="center" prop="feeDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.feeDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['finance:payment_bill:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['finance:payment_bill:remove']"
          >删除</el-button>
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

    <!-- 添加或修改付款单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="日期" prop="paymentDate">
          <el-date-picker clearable
            v-model="form.paymentDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="采购单id" prop="purchaseOrderId">
          <el-input v-model="form.purchaseOrderId" placeholder="请输入采购单id" />
        </el-form-item>
        <el-form-item label="商船订单id" prop="shipOrderId">
          <el-input v-model="form.shipOrderId" placeholder="请输入商船订单id" />
        </el-form-item>
        <el-form-item label="我司账户id" prop="accountId">
          <el-input v-model="form.accountId" placeholder="请输入我司账户id" />
        </el-form-item>
        <el-form-item label="结算年" prop="settleYear">
          <el-input v-model="form.settleYear" placeholder="请输入结算年" />
        </el-form-item>
        <el-form-item label="结算月" prop="settleMonth">
          <el-input v-model="form.settleMonth" placeholder="请输入结算月" />
        </el-form-item>
        <el-form-item label="付款金额" prop="paymentValue">
          <el-input v-model="form.paymentValue" placeholder="请输入付款金额" />
        </el-form-item>
        <el-form-item label="发票日期" prop="billDate">
          <el-date-picker clearable
            v-model="form.billDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择发票日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="费用日期" prop="feeDate">
          <el-date-picker clearable
            v-model="form.feeDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择费用日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPayment_bill, getPayment_bill, delPayment_bill, addPayment_bill, updatePayment_bill } from "@/api/finance/payment_bill";

export default {
  name: "Payment_bill",
  data() {
    return {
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
      // 付款单表格数据
      payment_billList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      daterangePaymentDate: [],
      // 备注时间范围
      daterangeBillDate: [],
      // 备注时间范围
      daterangeFeeDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        paymentDate: null,
        purchaseOrderId: null,
        shipOrderId: null,
        accountId: null,
        settleYear: null,
        settleMonth: null,
        paymentValue: null,
        billStatus: null,
        billDate: null,
        feeDate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询付款单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangePaymentDate && '' != this.daterangePaymentDate) {
        this.queryParams.params["beginPaymentDate"] = this.daterangePaymentDate[0];
        this.queryParams.params["endPaymentDate"] = this.daterangePaymentDate[1];
      }
      if (null != this.daterangeBillDate && '' != this.daterangeBillDate) {
        this.queryParams.params["beginBillDate"] = this.daterangeBillDate[0];
        this.queryParams.params["endBillDate"] = this.daterangeBillDate[1];
      }
      if (null != this.daterangeFeeDate && '' != this.daterangeFeeDate) {
        this.queryParams.params["beginFeeDate"] = this.daterangeFeeDate[0];
        this.queryParams.params["endFeeDate"] = this.daterangeFeeDate[1];
      }
      listPayment_bill(this.queryParams).then(response => {
        this.payment_billList = response.rows;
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
        id: null,
        paymentDate: null,
        purchaseOrderId: null,
        shipOrderId: null,
        accountId: null,
        settleYear: null,
        settleMonth: null,
        paymentValue: null,
        billStatus: null,
        billDate: null,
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
      this.daterangePaymentDate = [];
      this.daterangeBillDate = [];
      this.daterangeFeeDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加付款单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getPayment_bill(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改付款单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updatePayment_bill(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPayment_bill(this.form).then(response => {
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
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除付款单编号为"' + ids + '"的数据项？').then(function() {
        return delPayment_bill(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('finance/payment_bill/export', {
        ...this.queryParams
      }, `payment_bill_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
