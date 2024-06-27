<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="100px" size="small">
      <el-form-item label="付款账户" prop="companyName">
        <div @click="selectPaymentClick('1')">
          <el-input
            v-model="queryParams.companyName"
            placeholder="请选择付款账户"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="付款账户id" prop="companyId" v-show="false">
        <el-input
          v-model="queryParams.companyId"
          clearable
          placeholder="请输入付款账户id"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="付款账户" prop="paymentAccountName" v-show="false">
        <el-input
          v-model="queryParams.paymentAccountName"
          placeholder="请输入付款账户"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="付款类型" prop="paymentType">
        <el-select v-model="queryParams.paymentType" clearable placeholder="请选择付款类型">
          <el-option
            v-for="dict in dict.type.jiayuhua_payment_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="来源名称" prop="originName">
        <el-input
          v-model="queryParams.originName"
          clearable
          placeholder="请输入来源名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发票状态" prop="billStatus">
        <el-select v-model="queryParams.billStatus" clearable placeholder="请选择发票状态">
          <el-option
            v-for="dict in dict.type.jiayuhua_bill_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>


      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:payment_bill:add']"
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
          v-hasPermi="['business:payment_bill:edit']"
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
          v-hasPermi="['business:payment_bill:remove']"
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
      <!--          v-hasPermi="['business:payment_bill:export']"-->
      <!--        >导出</el-button>-->
      <!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="payment_billList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55" fixed="left"/>
      <el-table-column align="center" fixed="left" label="No." prop="paymentBillId"/>
      <el-table-column align="center" label="付款公司名称" prop="companyName" fixed="left" width="220"/>
      <el-table-column label="付款单状态" align="center" prop="paymentStatus" fixed="left" width="100">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_payment_status" :value="scope.row.paymentStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="付款账户" align="center" prop="paymentAccountName" width="220"/>
      <el-table-column label="付款方式" align="center" prop="paymentMethod" width="100">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_payment_method" :value="scope.row.paymentMethod"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="付款类型" prop="paymentType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_payment_type" :value="scope.row.paymentType"/>
        </template>
      </el-table-column>
      <el-table-column label="收款人" align="center" prop="receiveAccountOwner" width="220"/>
      <el-table-column label="收款账户" align="center" prop="receiveAccount" width="220"/>
      <el-table-column label="制单人" align="center" prop="documenter"/>
      <el-table-column label="来源名称" align="center" prop="originName" width="200"/>
      <el-table-column align="center" label="总金额" prop="totalAmount"/>
      <el-table-column align="center" label="已付款金额" prop="receiveAmount" width="100"/>
      <el-table-column align="center" label="发票状态" prop="billStatus">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_bill_status" :value="scope.row.billStatus"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="开票日期" prop="billDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.billDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="付款截止日期" prop="endDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.endDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>

      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" fixed="right" class-name="small-padding fixed-width" label="操作" width="180">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:account_detail:edit']"
            icon="el-icon-s-data"
            size="mini"
            type="text"
            @click="handleStatementPayment(scope.row)"
          >流水
          </el-button>
          <el-button
            v-hasPermi="['business:payment_bill:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:payment_bill:remove']"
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

    <!-- 添加或修改付款单对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="75vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="10">
          <el-col :span="6">
            <el-form-item label="付款账户" prop="companyName">
              <div @click="selectPaymentClick('0')">
                <el-input
                  v-model="form.companyName"
                  placeholder="请选择付款账户"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款账号" prop="paymentAccountName">
              <el-input v-model="form.paymentAccountName" placeholder="请输入付款账号" :readonly="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item
              label="付款类型"
              prop="paymentType">
              <el-select v-model="form.paymentType"
                         placeholder="请选择付款类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_payment_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款方式" prop="paymentMethod">
              <el-select v-model="form.paymentMethod"
                         placeholder="请选择付款方式">
                <el-option
                  v-for="dict in dict.type.jiayuhua_payment_method"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>

            </el-form-item>
          </el-col>

        </el-row>
        <el-row :gutter="10">
          <el-col :span="6">
            <el-form-item label="收款人" prop="receiveAccountOwner">
              <div @click="selectCorporationClick('0')">
                <el-input
                  v-model="form.receiveAccountOwner"
                  placeholder="请选择收款人"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收款账户" prop="receiveAccount">
              <el-input v-model="form.receiveAccount" placeholder="请输入账户" :readonly="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="制单人" prop="documenter">
              <el-input v-model="form.documenter" placeholder="请输入制单人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款单状态" prop="paymentStatus">
              <el-select v-model="form.paymentStatus" clearable>
                <el-option
                  v-for="dict in dict.type.	jiayuhua_payment_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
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
            <el-form-item label="	已付款金额" prop="receiveAmount">
              <el-input v-model="form.receiveAmount" placeholder="请输入已付款金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开票日期" prop="billDate">
              <el-date-picker clearable
                              v-model="form.billDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择开票日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款截止日期" prop="endDate">
              <el-date-picker clearable
                              v-model="form.endDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择付款截止日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="发票状态" prop="billStatus">
              <el-radio-group v-model="form.billStatus">
                <el-radio
                  v-for="dict in dict.type.jiayuhua_bill_status"
                  :key="dict.value"
                  :label="dict.value"
                >{{ dict.label }}
                </el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="22">
            <el-form-item label="备注">
              <el-input
                v-model="form.remark"
                :rows="3"
                type="textarea"
                placeholder="请输入内容"
              ></el-input>
            </el-form-item>
          </el-col>
        </el-row>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择客户" :visible.sync="dialog.selectCorporation" width="60vw" append-to-body>
      <company ModifyButtonStatus="1"
               :singleSelect="true"
               @onSingleSelect="selectCorporation"/>
    </el-dialog>
    <el-dialog title="选择付款公司" :visible.sync="dialog.selectPayment" width="78vw" append-to-body>
      <ReceiveAccount
        :singleSelect="true"
        @onSingleSelect="selectPaymentList"
      ></ReceiveAccount>
    </el-dialog>

    <!--    <el-dialog title="账户流水" :visible.sync="dialog.paymentWindow" width="60vw" append-to-body>-->
    <!--      <Account_detail-->
    <!--        :ControlsButtonStatus="'1'"-->
    <!--        :VisitLogStatus="'1'"-->
    <!--        :QueryButtonStatus="'0'"-->
    <!--        :ModifyButtonStatus="'1'"-->
    <!--        :accountDetailDate='accountDetailList'-->
    <!--      ></Account_detail>-->
    <!--    </el-dialog>-->

    <!-- 添加或修改账户明细对话框 -->
    <el-dialog title="账户流水" :visible.sync="dialog.paymentWindow" append-to-body width="75vw">
      <counterPayment ref="CounterPaymentRef"
                      @close="onClose"
                      :counterPaymentData="accountDetailList"></counterPayment>
    </el-dialog>

  </div>
</template>

<script>
import {
  addPayment_bill,
  delPayment_bill,
  getPayment_bill,
  listPayment_bill,
  updatePayment_bill
} from "@/api/business/payment_bill";
import Company from "@/components/Company/index.vue";

import ReceiveAccount from "@/views/business/receive_account/index.vue";
import counterPayment from "@/components/CounterPayment/index.vue";

export default {
  name: "Payment_bill",
  components: {
    Company, ReceiveAccount,
    counterPayment,
  },
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['jiayuhua_payment_type', 'jiayuhua_bill_status', 'jiayuhua_payment_method', 'jiayuhua_payment_status'],
  data() {
    return {

      dialog: {
        selectCorporation: false,
        selectPayment: false,
        paymentWindow: false,
      },
      select: {
        input: false,
        query: false,
      },
      // 遮罩层
      loading: true,
      accountDetailList: {},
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
      daterangeBillDate: [],
      // 备注时间范围
      daterangeEndDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        companyId: null,
        companyName: null,
        paymentType: null,
        paymentAccountId: null,
        paymentAccountName: null,
        receiveAccount: null,
        receiveAccountOwner: null,
        paymentMethod: null,
        documenter: null,
        originId: null,
        originName: null,
        totalAmount: null,
        receiveAmount: null,
        paymentStatus: null,
        billStatus: null,
        billDate: null,
        endDate: null,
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
    /** 查询付款单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeBillDate && '' != this.daterangeBillDate) {
        this.queryParams.params["beginBillDate"] = this.daterangeBillDate[0];
        this.queryParams.params["endBillDate"] = this.daterangeBillDate[1];
      }
      if (null != this.daterangeEndDate && '' != this.daterangeEndDate) {
        this.queryParams.params["beginEndDate"] = this.daterangeEndDate[0];
        this.queryParams.params["endEndDate"] = this.daterangeEndDate[1];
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
        paymentBillId: null,
        companyId: null,
        companyName: null,
        paymentType: null,
        paymentAccountId: null,
        paymentAccountName: null,
        receiveAccount: null,
        receiveAccountOwner: null,
        paymentMethod: null,
        documenter: null,
        originId: null,
        originName: null,
        totalAmount: null,
        receiveAmount: null,
        billStatus: null,
        billDate: null,
        endDate: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        paymentStatus: null,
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
      this.daterangeBillDate = [];
      this.daterangeEndDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.paymentBillId)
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
      this.title = "添加付款单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const paymentBillId = row.paymentBillId || this.ids
      getPayment_bill(paymentBillId).then(response => {

        this.form = response.data;
        this.open = true;
        this.title = "修改付款单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.paymentBillId != null) {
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
      const paymentBillIds = row.paymentBillId || this.ids;
      this.$modal.confirm('是否确认删除付款单编号为"' + paymentBillIds + '"的数据项？').then(function () {
        return delPayment_bill(paymentBillIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/payment_bill/export', {
        ...this.queryParams
      }, `payment_bill_${new Date().getTime()}.xlsx`)
    },
    selectCorporationClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectCorporation = true;
    },
    selectCorporation(row) {
      if (this.select.input) {
        this.form.receiveAccount = row.bankAccount;
        this.form.receiveAccountOwner = row.companyName
      }
      if (this.select.query) {
        this.form.receiveAccount = row.bankAccount;
        this.queryParams.receiveAccountOwner = row.companyName
      }
      this.dialog.selectCorporation = false;
      this.select.input = false;
      this.select.query = false;
    },
    selectPaymentList(row) {
      if (this.select.input) {

        this.form.companyName = row.accountName;
        this.form.paymentAccountName = row.account

      }
      if (this.select.query) {
        this.queryParams.companyName = row.accountName;
        this.queryParams.paymentAccountName = row.account
      }
      this.dialog.selectPayment = false;
      this.select.input = false;
      this.select.query = false;
    },

    selectPaymentClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectPayment = true;
    },

    handleStatementPayment(row) {
      const accountDetailData = {
        paymentAccount: row.companyName, //付款账户
        companyId: row.companyId,
        paymentName: row.paymentAccountName, //付款账户名称
        receiveAccount: row.receiveAccount,  //收款账户
        receiveName: row.receiveAccountOwner,  //收款账户名称
        billId: row.paymentBillId, //付款id
        detailType: '1'
      }

      this.accountDetailList = accountDetailData
      this.dialog.paymentWindow = true
    },
    onClose(row) {
      this.dialog.paymentWindow = row
    },

  }
};
</script>
