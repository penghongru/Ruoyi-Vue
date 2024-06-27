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
    <el-dialog :visible.sync="open" append-to-body width="75vw">
      <div slot="title" class="dialog-title">
        <el-row>
          <span class="dialog-title-text" style="padding-right: 70%">{{ assetInfoDetailTitle }}</span>
          <el-button
            v-hasPermi="['business:payment_bill:add']"
            :disabled="ButtonState.paymentSlip"
            icon="el-icon-plus"
            plain
            size="mini"
            type="primary"
            @click="addPayment"
          >创建付款单
          </el-button>
          <el-button
            v-hasPermi="['business:receive_account:add']"
            :disabled="ButtonState.receiptSlip"
            icon="el-icon-plus"
            plain
            size="mini"
            type="success"
            @click="addReceipt"
          >创建收款单
          </el-button>

        </el-row>
      </div>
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
    <!-- 添加或修改收款单对话框 -->
    <el-dialog :visible.sync="dialog.receipt" append-to-body title="创建收款单" width="75vw">
      <el-form ref="receiptForm" :model="receiptForm" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="收款账户" prop="receiveAccount">
              <el-input
                v-model="receiptForm.receiveAccount"
                clearable
                placeholder="请选择收款账户"
                readonly
                @keyup.enter.native="handleQuery"
              />

            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款人" prop="companyName">
              <div @click="selectReceiptClick('0')">
                <el-input
                  v-model="receiptForm.companyName"
                  clearable
                  placeholder="请选择付款账户名称"
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="已收款金额" prop="receiveAmount">
              <el-input v-model="receiptForm.receiveAmount" placeholder="请输入已收款金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收款分类" prop="receiveType">
              <el-select v-model="receiptForm.receiveType"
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
              <el-input v-model="receiptForm.totalAmount" placeholder="请输入总金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开票日期" prop="billDate">
              <el-date-picker v-model="receiptForm.billDate"
                              clearable
                              placeholder="请选择开票日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="截止日期" prop="endDate">
              <el-date-picker v-model="receiptForm.endDate"
                              clearable
                              placeholder="请选择收款截止日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="制单人" prop="documenter">
              <el-input v-model="receiptForm.documenter" placeholder="请输入制单人"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>

          <el-col :span="6">
            <el-form-item label="收款单状态" prop="receiveStatus">
              <el-select v-model="receiptForm.receiveStatus" clearable>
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
              <el-radio-group v-model="receiptForm.billStatus">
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
              <editor v-model="receiptForm.remark" :min-height="192"/>
            </el-form-item>
          </el-col>
        </el-row>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitReceiptForm">确 定</el-button>
        <el-button @click="cancelReceipt">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 添加或修改付款单对话框 -->
    <el-dialog :visible.sync="dialog.paymentOrder" append-to-body title="创建付款单" width="75vw">
      <el-form ref="paymentForm" :model="paymentForm" label-width="100px">
        <el-row :gutter="10">
          <el-col :span="6">
            <el-form-item label="付款账户" prop="companyName">
              <el-input
                v-model="paymentForm.companyName"
                :readonly="true"
                placeholder="请选择付款账户"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款账号" prop="paymentAccountName">
              <el-input v-model="paymentForm.paymentAccountName" :readonly="true" placeholder="请输入付款账号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item
              label="付款类型"
              prop="paymentType">
              <el-select v-model="paymentForm.paymentType"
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
              <el-select v-model="paymentForm.paymentMethod"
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
                  v-model="paymentForm.receiveAccountOwner"
                  clearable
                  placeholder="请选择收款人"
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收款账户" prop="receiveAccount">
              <el-input v-model="paymentForm.receiveAccount" :readonly="true" placeholder="请输入账户"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="制单人" prop="documenter">
              <el-input v-model="paymentForm.documenter" placeholder="请输入制单人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款单状态" prop="paymentStatus">
              <el-select v-model="paymentForm.paymentStatus" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_payment_status"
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
              <el-input v-model="paymentForm.totalAmount" placeholder="请输入总金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="	已付款金额" prop="receiveAmount">
              <el-input v-model="paymentForm.receiveAmount" placeholder="请输入已付款金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开票日期" prop="billDate">
              <el-date-picker v-model="paymentForm.billDate"
                              clearable
                              placeholder="请选择开票日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款截止日期" prop="endDate">
              <el-date-picker v-model="paymentForm.endDate"
                              clearable
                              placeholder="请选择付款截止日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="发票状态" prop="billStatus">
              <el-radio-group v-model="paymentForm.billStatus">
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
                v-model="paymentForm.remark"
                :rows="3"
                placeholder="请输入内容"
                type="textarea"
              ></el-input>
            </el-form-item>
          </el-col>
        </el-row>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitPaymentForm">确 定</el-button>
        <el-button @click="cancelPaymentForm">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 我司收款账户选择对话框 -->
    <el-dialog :visible.sync="accountSelect.open" append-to-body title="选择我司收款账户" width="60vw">
      <receive_account :single-select="true" @onSingleSelect="onAccountSelect"/>
    </el-dialog>

    <el-dialog :visible.sync="dialog.selectCorporation" append-to-body title="选择客户" width="60vw">
      <company :singleSelect="true"
               ModifyButtonStatus="1"
               @onSingleSelect="selectCorporation"/>
    </el-dialog>
    <el-dialog :visible.sync="dialog.selectPayment" append-to-body title="选择付款公司" width="78vw">
      <ReceiveAccount
        :singleSelect="true"
        @onSingleSelect="selectPaymentList"
      ></ReceiveAccount>
    </el-dialog>
    <el-dialog :visible.sync="dialog.selectCollection" append-to-body title="选择收款账户" width="60vw">
      <Collection
        :singleSelect="true"
        @onSingleSelect="selectCollectionList"
      ></Collection>
    </el-dialog>

    <el-dialog :visible.sync="dialog.selectReceivingCustomer" append-to-body title="选择客户" width="60vw">
      <ReceivingCustomer :singleSelect="true"
                         ModifyButtonStatus="1"
                         @onSingleSelect="selectReceivingCustomerList"/>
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
import ReceivingCustomer from "@/components/Company/index.vue";
import Collection from "@/views/business/receive_account/index.vue";
import Company from "@/components/Company/index.vue";
import ReceiveAccount from "@/views/business/receive_account/index.vue";
import {addPayment_bill} from "@/api/business/payment_bill";
import {addReceive_bill} from "@/api/business/receive_bill";

export default {
  name: "Finance_fee",
  components: {ReceiveAccount, Company, Collection, ReceivingCustomer, Receive_account},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['jiayuhua_finance_fee_type', 'jiayuhua_payment_type',
    'jiayuhua_payment_method', 'jiayuhua_payment_status',
    'jiayuhua_bill_status', 'jiayuhua_collection_classification',
    'jiayuhua_receive_status',
  ],
  data() {
    return {
      accountSelect: {
        open: false,
      },

      dialog: {
        paymentOrder: false,
        selectCorporation: false,
        selectPayment: false,
        receipt: false,
        selectCollection: false,
        selectReceivingCustomer: false,
      },

      //按钮状态
      ButtonState: {
        paymentSlip: true,
        receiptSlip: true,
      },
      assetInfoDetailTitle: null,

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
      paymentForm: {},
      receiptForm: {},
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
    // 表单重置
    receiptFormReset() {
      this.receiptForm = {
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
      };
      this.resetForm("receiptForm");
    },
    // 表单重置
    paymentReset() {
      this.paymentForm = {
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
      this.resetForm("paymentForm");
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
      this.ButtonState.paymentSlip = true;
      this.ButtonState.receiptSlip = true;
      this.assetInfoDetailTitle = '添加财务费用'

    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      this.paymentReset();
      this.receiptFormReset();
      const financeFeeId = row.financeFeeId || this.ids
      getFinance_fee(financeFeeId).then(response => {
        this.form = response.data;
        this.open = true;
        this.ButtonState.paymentSlip = false;
        this.ButtonState.receiptSlip = false;
        this.assetInfoDetailTitle = '修改财务费用'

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
    },
    //创建付款单
    addPayment() {
      this.dialog.paymentOrder = true
      this.paymentForm.totalAmount = this.form.totalAmount
      this.paymentForm.receiveAmount = this.form.paymentAmount
      this.paymentForm.billDate = this.form.feeDate
      this.paymentForm.companyName = this.form.accountName
      this.paymentForm.paymentAccountName = this.form.account
      this.paymentForm.paymentType = '10'
    },

    //创建收款单
    addReceipt() {
      this.dialog.receipt = true
      this.receiptForm.totalAmount = this.form.totalAmount
      this.receiptForm.receiveAmount = this.form.paymentAmount
      this.receiptForm.billDate = this.form.feeDate
      this.receiptForm.receiveAccount = this.form.account

      this.receiptForm.receiveType = '10'

    },
    selectPaymentClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectPayment = true;
    },
    selectCorporationClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectCorporation = true;
    },
    submitPaymentForm() {
      this.$refs["paymentForm"].validate(valid => {
        if (valid) {
          addPayment_bill(this.paymentForm).then(response => {
            this.$modal.msgSuccess("新增成功");
            this.dialog.paymentOrder = false;
            this.open = false
          });
        }

      });
    },
    cancelPaymentForm() {
      this.dialog.paymentOrder = false;
      this.paymentReset();
    },
    selectCorporation(row) {
      if (this.select.input) {
        this.paymentForm.receiveAccount = row.bankAccount;
        this.paymentForm.receiveAccountOwner = row.companyName
      }
      if (this.select.query) {
        this.queryParams.receiveAccount = row.bankAccount;
        this.queryParams.receiveAccountOwner = row.companyName
      }
      this.dialog.selectCorporation = false;
      this.select.input = false;
      this.select.query = false;
    },
    selectPaymentList(row) {
      if (this.select.input) {

        this.paymentForm.companyName = row.accountName;
        this.paymentForm.paymentAccountName = row.account

      }
      if (this.select.query) {
        this.queryParams.companyName = row.accountName;
        this.queryParams.paymentAccountName = row.account
      }
      this.dialog.selectPayment = false;
      this.select.input = false;
      this.select.query = false;
    },

    selectCollectionList(row) {
      if (this.select.input) {
        this.receiptForm.receiveAccount = row.accountName;
        this.receiptForm.receiveAccountId = row.receiveAccountId
      }
      if (this.select.query) {
        this.queryParams.receiveAccount = row.accountName;
        this.queryParams.receiveAccountId = row.receiveAccountId
      }
      this.dialog.selectCollection = false;
      this.select.input = false;
      this.select.query = false;
    },

    selectReceivingCustomerList(row) {
      if (this.select.input) {
        this.receiptForm.companyId = row.companyId;
        this.receiptForm.companyName = row.companyName;

      }
      if (this.select.query) {
        this.queryParams.companyId = row.companyId;
        this.queryParams.companyName = row.companyName;

      }
      this.dialog.selectReceivingCustomer = false;
      this.select.input = false;
      this.select.query = false;
    },

    selectReceiptClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectReceivingCustomer = true;
    },

    submitReceiptForm() {
      this.$refs["receiptForm"].validate(valid => {
        if (valid) {
          addReceive_bill(this.receiptForm).then(response => {
            this.$modal.msgSuccess("新增成功");
            this.dialog.receipt = false;
            this.open = false
          });
        }
      });
    },

    cancelReceipt() {
      this.dialog.receipt = false
      this.receiptFormReset()
    },


  }
};
</script>
