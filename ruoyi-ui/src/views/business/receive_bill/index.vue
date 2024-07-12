<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="100px" size="small">
      <el-form-item label="收款公司id" prop="companyId" v-show="false">
        <el-input
          v-model="queryParams.companyId"
          placeholder="请输入收款公司id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款账户" prop="companyName">
        <div @click="selectCollectionClick('1')">
          <el-input
            v-model="queryParams.companyName"
            placeholder="请选择收款账户"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>

      </el-form-item>
      <el-form-item label="总金额" prop="totalAmount">
        <el-input
          v-model="queryParams.totalAmount"
          clearable
          placeholder="请输入总金额"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="已收款金额" prop="receiveAmount">
        <el-input
          v-model="queryParams.receiveAmount"
          clearable
          placeholder="请输入已收款金额"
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
          v-hasPermi="['business:receive_bill:add']"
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
          v-hasPermi="['business:receive_bill:edit']"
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
          v-hasPermi="['business:receive_bill:remove']"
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
      <!--          v-hasPermi="['business:receive_bill:export']"-->
      <!--        >导出</el-button>-->
      <!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="receive_billList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="No." prop="receiveBillId"/>
      <el-table-column label="收款账户" align="center" prop="receiveAccount" width="200"/>
      <el-table-column label="付款公司名称" align="center" prop="companyName" width="200"/>

      <el-table-column align="center" label="付款人银行账户" prop="payingBank" width="200"/>
      <el-table-column label="收款单状态" align="center" prop="receiveStatus">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_receive_status" :value="scope.row.receiveStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="总金额" align="center" prop="totalAmount"/>
      <el-table-column label="已收款金额" align="center" prop="receiveAmount"/>
      <el-table-column label="制单人" align="center" prop="documenter"/>
      <el-table-column label="收款分类" align="center" prop="receiveType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_collection_classification" :value="scope.row.receiveType"/>
        </template>
      </el-table-column>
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
      <el-table-column align="center" label="收款截止日期" prop="endDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.endDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="180">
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
            v-hasPermi="['business:receive_bill:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:receive_bill:remove']"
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

    <!-- 添加或修改收款单对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="75vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="收款账户" prop="receiveAccount">
              <div @click="selectCollectionClick('0')">
                <el-input
                  v-model="form.receiveAccount"
                  placeholder="请选择收款账户"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款人" prop="companyName">
              <div @click="selectPaymentClick('0')">
                <el-input
                  v-model="form.companyName"
                  placeholder="请选择付款名称"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="付款人账户" prop="payingBank">
              <el-input v-model="form.payingBank" placeholder="请选择付款人账户"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="已收款金额" prop="receiveAmount">
              <el-input v-model="form.receiveAmount" placeholder="请输入已收款金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收款分类" prop="receiveType">
              <el-select v-model="form.receiveType"
                         placeholder="请选择收款分类">
                <el-option
                  v-for="dict in dict.type.jiayuhua_collection_classification"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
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
            <el-form-item label="开票日期" prop="billDate">
              <el-date-picker v-model="form.billDate"
                              clearable
                              placeholder="请选择开票日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="截止日期" prop="endDate">
              <el-date-picker v-model="form.endDate"
                              clearable
                              placeholder="请选择收款截止日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="制单人" prop="documenter">
              <el-input v-model="form.documenter" placeholder="请输入制单人"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>

          <el-col :span="6">
            <el-form-item label="收款单状态" prop="receiveStatus">
              <el-select v-model="form.receiveStatus" clearable>
                <el-option
                  v-for="dict in dict.type.	jiayuhua_receive_status"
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
        <el-row :gutter="20">
          <el-col>
            <el-form-item label="备注">
              <editor v-model="form.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
        </el-row>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择收款账户" :visible.sync="dialog.selectCollection" width="60vw" append-to-body>
      <ReceiveAccount
        :singleSelect="true"
        @onSingleSelect="selectCollectionList"
      ></ReceiveAccount>
    </el-dialog>

    <el-dialog title="选择客户" :visible.sync="dialog.selectPayment" width="60vw" append-to-body>
      <company ModifyButtonStatus="1"
               :singleSelect="true"
               @onSingleSelect="selectPaymentList"/>
    </el-dialog>
    <!-- 添加或修改账户明细对话框 -->
    <el-dialog :visible.sync="dialog.paymentWindow" title="账户流水" width="75vw">
      <counterPayment ref="CounterPaymentRef"
                      @close="onClose"
                      :counterPaymentData="accountDetailList"></counterPayment>
    </el-dialog>

  </div>
</template>

<script>
import {
  addReceive_bill,
  delReceive_bill,
  getReceive_bill,
  listReceive_bill,
  updateReceive_bill
} from "@/api/business/receive_bill";
import ReceiveAccount from "@/views/business/receive_account/index.vue";
import Company from "@/components/Company/index.vue";
import counterPayment from "@/components/CounterPayment/index.vue";

export default {
  name: "Receive_bill",
  components: {counterPayment, Company, ReceiveAccount},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['jiayuhua_bill_status', 'jiayuhua_collection_classification', 'jiayuhua_receive_status'],
  data() {
    return {

      dialog: {
        selectCollection: false,
        selectPayment: false,
        paymentWindow: false,
      },
      select: {
        input: false,
        query: false,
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
      // 收款单表格数据
      receive_billList: [],
      accountDetailList: {},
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
        originId: null,
        originName: null,
        companyId: null,
        companyName: null,
        receiveAccountId: null,
        receiveAccount: null,
        totalAmount: null,
        receiveAmount: null,
        billStatus: null,
        billDate: null,
        receiveType: null,
        documenter: null,
        documenterId: null,
        endDate: null,
        receiveStatus: null,
        payingBank: null,//付款人银行账户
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
    /** 查询收款单列表 */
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
      listReceive_bill(this.queryParams).then(response => {
        this.receive_billList = response.rows;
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
        receiveBillId: null,
        originId: null,
        originName: null,
        companyId: null,
        companyName: null,
        receiveAccountId: null,
        receiveAccount: null,
        totalAmount: null,
        receiveAmount: null,
        billStatus: null,
        billDate: null,
        receiveType: null,
        documenter: null,
        documenterId: null,
        endDate: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        receiveStatus: null,
        payingBank: null,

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
      this.ids = selection.map(item => item.receiveBillId)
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
      this.title = "添加收款单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const receiveBillId = row.receiveBillId || this.ids
      getReceive_bill(receiveBillId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改收款单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.receiveBillId != null) {
            updateReceive_bill(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addReceive_bill(this.form).then(response => {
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
      const receiveBillIds = row.receiveBillId || this.ids;
      this.$modal.confirm('是否确认删除收款单编号为"' + receiveBillIds + '"的数据项？').then(function () {
        return delReceive_bill(receiveBillIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/receive_bill/export', {
        ...this.queryParams
      }, `receive_bill_${new Date().getTime()}.xlsx`)
    },
    selectCollectionClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectCollection = true;
    },

    selectPaymentClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectPayment = true;
    },

    selectCollectionList(row) {
      if (this.select.input) {
        this.form.receiveAccount = row.accountName;
        this.form.receiveAccountId = row.receiveAccountId
      }
      if (this.select.query) {
        this.queryParams.receiveAccount = row.accountName;
        this.queryParams.receiveAccountId = row.receiveAccountId
      }
      this.dialog.selectCollection = false;
      this.select.input = false;
      this.select.query = false;
    },

    selectPaymentList(row) {
      console.log('row', row)
      if (this.select.input) {
        this.form.companyId = row.companyId;
        this.form.companyName = row.companyName;
        this.form.payingBank = row.bankAccount;
      }
      if (this.select.query) {
        this.queryParams.companyId = row.companyId;
        this.queryParams.companyName = row.companyName;
        this.queryParams.payingBank = row.bankAccount;
      }
      this.dialog.selectPayment = false;
      this.select.input = false;
      this.select.query = false;
    },
    handleStatementPayment(row) {
      const accountDetailData = {
        paymentAccount: row.companyName, //付款账户
        companyId: row.companyId,
        paymentName: row.paymentAccountName, //付款账户名称
        receiveAccount: row.receiveAccount,  //收款账户
        receiveName: row.receiveAccountOwner,  //收款账户名称
        billId: row.receiveBillId, //付款id
        detailType: '0'
      }

      this.accountDetailList = accountDetailData
      this.dialog.paymentWindow = true
    },
    onClose(row) {
      this.dialog.paymentWindow = row
    },

  },

};
</script>
