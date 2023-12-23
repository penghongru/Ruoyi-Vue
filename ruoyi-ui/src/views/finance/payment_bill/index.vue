<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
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
      <el-form-item label="付款单类型" prop="paymentType">
        <el-select v-model="queryParams.paymentType" placeholder="请选择付款单类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_payment_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item v-if="queryParams.paymentType === '采购费用'" label="采购订单" prop="sourceId">
        <purchase-order-select v-model="queryParams.sourceId"/>
      </el-form-item>
      <el-form-item v-if="queryParams.paymentType === '入库费用'" label="采购订单" prop="sourceId">
        <store-storage-select v-model="queryParams.sourceId"/>
      </el-form-item>
      <el-form-item v-if="queryParams.paymentType === '出库费用'" label="采购订单" prop="sourceId">
        <store-outbound-select v-model="queryParams.sourceId"/>
      </el-form-item>
      <el-form-item v-if="queryParams.paymentType === '陆运费用'" label="采购订单" prop="sourceId">
        <land-transport-select v-model="queryParams.sourceId"/>
      </el-form-item>
      <el-form-item v-if="queryParams.paymentType === '海运费用'" label="采购订单" prop="sourceId">
        <sea-transport-select v-model="queryParams.sourceId"/>
      </el-form-item>
      <el-form-item label="发票状态" prop="billStatus">
        <el-select v-model="queryParams.billStatus" placeholder="请选择发票状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_bill_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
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
        >新增
        </el-button>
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
        >修改
        </el-button>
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
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['finance:payment_bill:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="payment_billList" @row-click="handleInfoDisplay"
              @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="日期" align="center" prop="paymentDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.paymentDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="付款单类型" align="center" prop="paymentType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_payment_type" :value="scope.row.paymentType"/>
        </template>
      </el-table-column>
      <el-table-column label="收款单位" align="center" prop="sourceId">
        <template slot-scope="scope">
          <div v-if="scope.row.paymentType === '采购费用'">
            {{ scope.row.purchaseOrderInfo.supplierInfo.name }}
          </div>
          <div v-if="scope.row.paymentType === '入库费用'">
            {{ scope.row.storeStorageInfo.storeUnitInfo.name }}
          </div>
          <div v-if="scope.row.paymentType === '出库费用'">
            {{ scope.row.storeOutboundInfo.storeUnitInfo.name }}
          </div>
          <div v-if="scope.row.paymentType === '陆运费用'">
            {{ scope.row.landTransportInfo.fleetInfo.name }}
          </div>
          <div v-if="scope.row.paymentType === '海运费用'">
            {{ scope.row.seaTransportInfo.shipCompanyInfo.name }}
          </div>
        </template>
      </el-table-column>
      <el-table-column label="已付金额" align="center" prop="paymentValue"/>
      <el-table-column label="发票状态" align="center" prop="billStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_bill_status" :value="scope.row.billStatus"/>
        </template>
      </el-table-column>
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
      <el-table-column label="备注" align="center" prop="remark"/>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />


    <!-- 付款单信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="付款单信息" :column="4" border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="日期">
          {{ parseTime(form.paymentDate, '{y}-{m}-{d}') }}
        </el-descriptions-item>
        <el-descriptions-item label="付款单类型">
          {{ form.paymentType }}
        </el-descriptions-item>
        <el-descriptions-item v-if="form.paymentType === '采购费用'" label="收款单位">
          {{ checkParam(form.purchaseOrderInfo) || checkParam(form.purchaseOrderInfo.supplierInfo) ? '' : form.purchaseOrderInfo.supplierInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item v-if="form.paymentType === '入库费用'" label="收款单位">
          {{ checkParam(form.storeStorageInfo) || checkParam(form.storeStorageInfo.storeUnitInfo) ? '' : form.storeStorageInfo.storeUnitInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item v-if="form.paymentType === '出库费用'" label="收款单位">
          {{ checkParam(form.storeOutboundInfo) || checkParam(form.storeOutboundInfo.storeUnitInfo) ? '' : form.storeOutboundInfo.storeUnitInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item v-if="form.paymentType === '陆运费用'" label="收款单位">
          {{ checkParam(form.landTransportInfo) || checkParam(form.landTransportInfo.fleetInfo) ? '' : form.landTransportInfo.fleetInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item v-if="form.paymentType === '海运费用'" label="收款单位">
          {{ checkParam(form.seaTransportInfo) || checkParam(form.seaTransportInfo.shipCompanyInfo) ? '' : form.seaTransportInfo.shipCompanyInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item label="已付金额">
          {{ form.paymentValue }}
        </el-descriptions-item>
        <el-descriptions-item label="发票状态">
          {{ form.billStatus }}
        </el-descriptions-item>
        <el-descriptions-item label="发票日期">
          {{ parseTime(form.billDate, '{y}-{m}-{d}') }}
        </el-descriptions-item>
        <el-descriptions-item label="费用日期">
          {{ parseTime(form.feeDate, '{y}-{m}-{d}') }}
        </el-descriptions-item>
        <el-descriptions-item label="备注">
          {{ form.remark }}
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改付款单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="日期" prop="paymentDate">
              <el-date-picker clearable
                              v-model="form.paymentDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款单类型" prop="paymentType">
              <el-select v-model="form.paymentType" placeholder="请选择付款单类型">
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
            <el-form-item v-if="form.paymentType === '采购费用'" label="采购订单" prop="sourceId">
              <purchase-order-select v-model="form.sourceId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item v-if="form.paymentType === '入库费用'" label="采购订单" prop="sourceId">
              <store-storage-select v-model="form.sourceId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item v-if="form.paymentType === '出库费用'" label="采购订单" prop="sourceId">
              <store-outbound-select v-model="form.sourceId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item v-if="form.paymentType === '陆运费用'" label="采购订单" prop="sourceId">
              <land-transport-select v-model="form.sourceId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item v-if="form.paymentType === '海运费用'" label="采购订单" prop="sourceId">
              <sea-transport-select v-model="form.sourceId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="已付金额" prop="paymentValue">
              <el-input v-model="form.paymentValue" placeholder="请输入已付金额"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="发票状态" prop="billStatus">
              <el-select v-model="form.billStatus" placeholder="请选择发票状态">
                <el-option
                  v-for="dict in dict.type.jiayuhua_bill_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="发票日期" prop="billDate">
              <el-date-picker clearable
                              v-model="form.billDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择发票日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="费用日期" prop="feeDate">
              <el-date-picker clearable
                              v-model="form.feeDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择费用日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listPayment_bill,
  getPayment_bill,
  delPayment_bill,
  addPayment_bill,
  updatePayment_bill
} from "@/api/finance/payment_bill";
import PurchaseOrderSelect from "@/components/PurchaseOrder/PurchaseOrderSelect.vue";
import StoreStorageSelect from "@/components/StoreStorage/StoreStorageSelect.vue";
import StoreOutboundSelect from "@/components/StoreOutbound/StoreOutboundSelect.vue";
import LandTransportSelect from "@/components/LandTransport/LandTransportSelect.vue";
import SeaTransportSelect from "@/components/SeaTransport/SeaTransportSelect.vue";
import {checkParam} from "../../../utils/ruoyi";

export default {
  components: {SeaTransportSelect, LandTransportSelect, StoreOutboundSelect, StoreStorageSelect, PurchaseOrderSelect},
  props: {
    paymentDate: null,
    paymentType: null,
    sourceId: null,
    paymentValue: null,
    billStatus: null,
    billDate: null,
    feeDate: null,
  },
  watch: {
    paymentDate: {
      handler(newValue) {
        this.queryParams.paymentDate = newValue;
        this.getList();
      }
    },
    paymentType: {
      handler(newValue) {
        this.queryParams.paymentType = newValue;
        this.getList();
      }
    },
    sourceId: {
      handler(newValue) {
        this.queryParams.sourceId = newValue;
        this.getList();
      }
    },
    paymentValue: {
      handler(newValue) {
        this.queryParams.paymentValue = newValue;
        this.getList();
      }
    },
    billStatus: {
      handler(newValue) {
        this.queryParams.billStatus = newValue;
        this.getList();
      }
    },
    billDate: {
      handler(newValue) {
        this.queryParams.billDate = newValue;
        this.getList();
      }
    },
    feeDate: {
      handler(newValue) {
        this.queryParams.feeDate = newValue;
        this.getList();
      }
    },
  },
  name: "Payment_bill-table",
  dicts: ['jiayuhua_payment_type', 'jiayuhua_bill_status'],
  data() {
    return {
      // 信息弹窗
      infoDisplay: {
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
        paymentDate: this.paymentDate,
        paymentType: this.paymentType,
        sourceId: this.sourceId,
        paymentValue: this.paymentValue,
        billStatus: this.billStatus,
        billDate: this.billDate,
        feeDate: this.feeDate,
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
    checkParam,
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
        id: this.id,
        paymentDate: this.paymentDate,
        paymentType: this.paymentType,
        sourceId: this.sourceId,
        paymentValue: this.paymentValue,
        billStatus: this.billStatus,
        billDate: this.billDate,
        feeDate: this.feeDate,
        remark: this.remark,
        createBy: this.createBy,
        createTime: this.createTime,
        updateBy: this.updateBy,
        updateTime: this.updateTime,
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
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加付款单";
    },
    /** 行点击按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getPayment_bill(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改付款单";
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
              getPayment_bill(this.form.id).then(response => {
                this.form = response.data;
              });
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
      this.$modal.confirm('是否确认删除付款单编号为"' + ids + '"的数据项？').then(function () {
        return delPayment_bill(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {
      });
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
