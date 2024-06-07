<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small"
             v-if="QueryButtonStatus==='1'">
      <el-form-item label="入库单" prop="storageOrderNo">
        <el-input
          v-model="queryParams.storageOrderNo"
          placeholder="请输入入库单编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="仓库名称" prop="companyName">
        <div @click="selectCompanyClick('1')">
          <el-input
            v-model="queryParams.companyName"
            placeholder="请输入仓库名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="入库日期" prop="storageDate">
        <el-date-picker v-model="queryParams.storageDate"
                        clearable
                        placeholder="请选择入库日期"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="损耗" prop="loss">
        <el-input
          v-model="queryParams.loss"
          clearable
          placeholder="请输入损耗"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8" v-if="ModifyButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:storage_order:add']"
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
          v-hasPermi="['business:storage_order:edit']"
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
          v-hasPermi="['business:storage_order:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:storage_order:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table ref="multipleTable" v-loading="loading" :data="storage_orderList"
              @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="No." prop="storageOrderId"/>
      <el-table-column align="center" label="入库单名称" prop="storageOrderNo" width="220"/>
      <el-table-column align="center" label="仓库名称" prop="companyName" width="220"/>
      <el-table-column align="center" label="商品名称" prop="productName"/>
      <el-table-column align="center" label="商品总数量" prop="productTotal"/>
      <el-table-column align="center" label="入库日期" prop="storageDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="入库单状态" prop="orderStatus">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_warehouse_warrant_status" :value="scope.row.orderStatus"/>
        </template>
      </el-table-column>

      <el-table-column align="center" label="损耗" prop="loss"/>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作"
                       v-if="ControlsButtonStatus==='1'">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:storage_order:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:storage_order:remove']"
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

    <!-- 添加或修改入库单对话框 -->
    <el-dialog :visible.sync="open" append-to-body width="80vw">

      <div slot="title" class="dialog-title">
        <el-row>
          <span class="dialog-title-text" style="padding-right: 80%">{{ assetInfoDetailTitle }}</span>
          <el-button
            :disabled="ButtonState.paymentSlip"
            v-hasPermi="['business:payment_bill:add']"
            icon="el-icon-plus"
            plain
            size="mini"
            type="primary"
            @click="addPayment"
          >创建付款单
          </el-button>

        </el-row>
      </div>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">

          <el-col :span="6">
            <el-form-item label="编号" prop="storageOrderNo">
              <el-input v-model="form.storageOrderNo" placeholder="请输入入库单编号"/>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="仓库名称" prop="companyName">
              <div @click="selectCompanyClick('0')">
                <el-input
                  v-model="form.companyName"
                  placeholder="请输入仓库名称"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品" prop="productName">
              <div @click="selectProduct('0')" style="width: 220px">
                <el-input
                  v-model="form.productName"
                  placeholder="请输入商品名称"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>

            </el-form-item>
          </el-col>

        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="损耗" prop="loss">
              <el-input v-model="form.loss" placeholder="请输入损耗"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="入库日期" prop="storageDate">
              <el-date-picker v-model="form.storageDate"
                              clearable
                              placeholder="请选择入库日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item prop="orderStatus" label="入库单状态">
              <el-select v-model="form.orderStatus" clearable placeholder="入库单状态">
                <el-option
                  v-for="dict in dict.type.jiayuhua_warehouse_warrant_status"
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
            <el-form-item label="商品总数量" prop="productTotal">
              <el-input-number
                v-model="form.productTotal"
                :controls="false"
                auto-complete="off"
              ></el-input-number>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="备注" prop="remark">
              <el-input
                v-model="form.remark"
                :rows="3"
                type="textarea"
                placeholder="请输入内容"
              ></el-input>
            </el-form-item>

          </el-col>

        </el-row>

        <template>
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="出库" name="fromStorage">
              <outboundOrder
                :AddButtonStatus="'0'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'0'"
                :originalPage="'0'"
                :outboundOrders='outboundOrderList'
                @selectOutboundData="SelectOutboundOrderList"></outboundOrder>
            </el-tab-pane>
            <el-tab-pane label="集装箱" name="Quality">
              <containerOrder
                ref="containerRef"
                :AddButtonStatus="'1'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'0'"
                :originalPage="'0'"
                :ContainerData='containerList'
                @selectContainerData='SelectContainerList'
              ></containerOrder>
            </el-tab-pane>
            <el-tab-pane label="采购" name="purchase">
              <purchaseOrder
                :AddButtonStatus="'0'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'0'"
                :originalPage="'0'"
                :purchaseOrders='purchaseOrdersList'></purchaseOrder>
            </el-tab-pane>
            <el-tab-pane label="费用信息" name="sumFeeInfos">
              <fee-edit ref="feeInfo" :fee-template="feeTemplate"/>
            </el-tab-pane>
            <el-tab-pane label="费用统计" name="expenseStatistics">
              <CalculateExpense ref="CalculateExpenseRef"></CalculateExpense>
            </el-tab-pane>
          </el-tabs>
        </template>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择仓储" :visible.sync="dialog.selectStorage" width="60vw" append-to-body>
      <storageCompany :singleSelect="true" v-on:StorageCompany='showStorageCompany'/>
    </el-dialog>
    <el-dialog title="选择商品" :visible.sync="dialog.selectProduct" width="60vw" append-to-body>
      <product :onProductType="'1'" :singleSelect="true" @onSingleSelect="onProductSelect"/>
    </el-dialog>


  </div>
</template>

<script>
import {
  addStorage_order,
  delStorage_order,
  getStorage_order,
  listStorage_order,
  updateStorage_order,
  getStorageOrderTemplate
} from "@/api/business/storage_order";
import {
  addPayment_bill,
  delPayment_bill,
  getPayment_bill,
  listPayment_bill,
  updatePayment_bill,
  addPaymentOriginId
} from "@/api/business/payment_bill";
import FeeEdit from "@/components/FeeEdit/index.vue";
import CalculateExpense from "@/components/CalculateExpense/index.vue";

import outboundOrder from "@/views/business/outbound_order/index.vue";
import Finance_agreement from "@/views/business/finance_agreement/index.vue";

export default {

  components: {
    Finance_agreement,
    CalculateExpense,
    FeeEdit,
    outboundOrder,

    purchaseOrder: () => import ("@/views/business/purchase_order"),
    containerOrder: () => import ("@/views/business/container/index.vue"),
    companyStorageOrder: () => import ("@/components/Company/company-storage-order.vue"),
    product: () => import ("@/views/business/product/index.vue"),
    storageCompany: () => import ("@/views/business/storage_company/index.vue")
  },
  name: "Storage_order",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    // 操作按钮状态 0/隐藏, 1/显示
    ControlsButtonStatus: {
      type: String,
      default: '1',
    },
    //增加按钮状态 0/隐藏, 1/显示
    AddButtonStatus: {
      type: String,
      default: '0',
    },
    //修改按钮状态 0/隐藏, 1/显示
    ModifyButtonStatus: {
      type: String,
      default: '1',
    },
    //查询按钮状态 0/隐藏, 1/显示
    QueryButtonStatus: {
      type: String,
      default: '1',
    },
  },
  dicts: ['jiayuhua_warehouse_warrant_status'],
  data() {
    return {

      dialog: {
        selectStorage: false,
        selectStorageAgreement: false,
        selectProduct: false,
      },

      select: {
        input: false,
        query: false,
      },

      //按钮状态
      ButtonState: {
        paymentSlip: true,
      },

      assetInfoDetailTitle: null,
      feeTemplate: null,
      defaultFeeInfoList: null,
      storageOrderCompanyId: 0,
      storageOrderProductId: 0,
      activeName: 'fromStorage',
      // 入库单表格数据
      storage_orderList: [],
      //出库单数据
      outboundOrderList: [],
      //集装箱数据
      containerList: [],
      //采购单数据
      purchaseOrdersList: [],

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

      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        storageOrderNo: null,
        companyId: null,
        companyName: null,
        storageDate: null,
        orderStatus: null,
        feeInfo: null,
        loss: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        storageOrderNo: [{type: 'string', required: true, message: "入库单编号必填", trigger: 'blur'}],
        companyName: [{type: 'string', required: true, message: "仓库名称必填", trigger: 'change'}],
        productName: [{type: 'string', required: true, message: "商品必填", trigger: 'change'}],
        productTotal: [{required: true, message: "商品总数量必填", trigger: 'blur'}],
      }
    };
  },
  created() {
    this.getList();
    this.getTemplate()
  },

  watch: {
    containerList: {
      handler(newVal, oldVal) {
        let productTotal = 0
        for (let i = 0; i < newVal.length; i++) {
          productTotal += newVal[i].productCount
        }
        this.form.productTotal = productTotal
      }
    }

  },
  methods: {
    /** 查询入库单列表 */
    getList() {
      this.loading = true;
      listStorage_order(this.queryParams).then(response => {
        this.storage_orderList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
      this.dataReset()
    },
    // 表单重置
    reset() {
      this.form = {
        storageOrderId: null,
        storageOrderNo: null,
        companyId: null,
        companyName: null,
        storageDate: null,
        orderStatus: '0',
        productCount: null,
        productTotal: null,
        productId: null,
        productName: null,
        feeInfo: null,
        loss: null,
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
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.storageOrderId)
      this.single = selection.length !== 1
      this.multiple = !selection.length

      this.$emit('listStorageOrder', selection)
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
      this.assetInfoDetailTitle = '添加入库单'
      this.$nextTick(() => {
        this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
        this.$refs.CalculateExpenseRef.setSumFeeInfos(null);
      })

    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const storageOrderId = row.storageOrderId || this.ids
      getStorage_order(storageOrderId).then(response => {
        this.form = response.data;
        this.purchaseOrdersList = response.data.purchaseOrders
        this.outboundOrderList = response.data.outboundOrders
        this.containerList = response.data.containers
        if (JSON.parse(this.form.feeInfo) === null || JSON.parse(this.form.feeInfo).length === 0) {
          this.$nextTick(() => {
            this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
            this.$refs.CalculateExpenseRef.setSumFeeInfos(null);
          })

        } else {
          this.$nextTick(() => {

            this.$refs.feeInfo.setFeeInfoList(JSON.parse(this.form.feeInfo));
            this.$refs.CalculateExpenseRef.setSumFeeInfos(this.form.sumFeeInfos);
          })

        }
        this.ButtonState.paymentSlip = false;
        this.open = true;
        this.assetInfoDetailTitle = '修改入库单'

      });
    },
    /** 提交按钮 */
    submitForm() {

      this.$refs["form"].validate(valid => {
        if (valid) {
          let feeInfo = this.$refs.feeInfo.validationFeeInfoParameter()
          if (feeInfo.success) {
            this.form.feeInfo = JSON.stringify(this.$refs.feeInfo.getFeeInfo());

          } else {
            return this.$modal.alertError(feeInfo.msg)
          }

          if (this.form.storageOrderId != null) {
            updateStorage_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              this.dataReset()
            });
          } else {
            addStorage_order(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
              this.dataReset()
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const storageOrderIds = row.storageOrderId || this.ids;
      this.$modal.confirm('是否确认删除入库单编号为"' + storageOrderIds + '"的数据项？').then(function () {
        return delStorage_order(storageOrderIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/storage_order/export', {
        ...this.queryParams
      }, `storage_order_${new Date().getTime()}.xlsx`)
    },
    selectCompanyClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectStorage = true;
    },

    onSelectStorageAgreementClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectStorageAgreement = true;
    },
    // onRowClick(row) {
    //   if (!this.singleSelect) {
    //     return;
    //   }
    //
    //   this.$emit('onSingleSelect', row)
    // },


    showStorageCompany(row) {
      if (this.select.input) {
        this.form.companyId = row.companyId;
        this.form.companyName = row.companyName;
      }
      if (this.select.query) {
        this.queryParams.companyId = row.companyId;
        this.queryParams.companyName = row.companyName;
      }
      this.dialog.selectStorage = false;
      this.select.input = false;
      this.select.query = false;
    },

    /**清除选中的数据**/
    clearCheck() {
      this.$refs.multipleTable.clearSelection();
    },

    selectProduct(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectProduct = true;
    },

    onProductSelect(row) {
      if (this.select.input) {
        this.form.productId = row.productId;
        this.form.productName = row.productName;

        this.storageOrderProductId = row.productId

      }
      if (this.select.query) {
        this.queryParams.productId = row.productId;
        this.queryParams.productName = row.productName;
      }
      this.dialog.selectProduct = false;
      this.select.input = false;
      this.select.query = false;
    },

    handleClick(tab, event) {
    },

    SelectOutboundOrderList(data) {
      this.form.outboundOrders = data
    },
    SelectContainerList(data) {
      this.form.containers = data
    },

    dataReset() {
      this.purchaseOrdersList = []
      this.outboundOrderList = []
      this.containerList = []
    },

    /** 获取费用模版 **/
    getTemplate() {
      getStorageOrderTemplate().then(response => {
        this.feeTemplate = response.data
        this.defaultFeeInfoList = this.feeTemplate.feeInfoList;
      })
    },

    addPayment() {
      let _that = this

      let paymentData = {
        paymentType: '1',
        originId: _that.form.storageOrderId,
      }
      addPaymentOriginId(paymentData).then(response => {
        _that.$modal.msgSuccess("新增成功");
      })
    },


  }
};
</script>
