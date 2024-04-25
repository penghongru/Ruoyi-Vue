<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="85px" size="small"
             v-if="QueryButtonStatus==='1'">
      <el-form-item label="出库编号" prop="outboundOrderNo">
        <el-input
          v-model="queryParams.outboundOrderNo"
          placeholder="请输入出库单编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="仓库id" prop="companyId" v-show="false">
        <el-input
          v-model="queryParams.companyId"
          clearable
          placeholder="请输入仓库id"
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
      <el-form-item label="出库日期" prop="outboundDate">
        <el-date-picker v-model="queryParams.outboundDate"
                        clearable
                        placeholder="请选择出库日期"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8" v-if="ModifyButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:outbound_order:add']"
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
          v-hasPermi="['business:outbound_order:edit']"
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
          v-hasPermi="['business:outbound_order:remove']"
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
          v-hasPermi="['business:outbound_order:export']"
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
    <el-row :gutter="10" class="mb8" v-if="AddButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:outbound_order:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleSelectAdd"
        >选择
        </el-button>
      </el-col>

      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:outbound_order:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleRemove"
        >移除
        </el-button>
      </el-col>
    </el-row>
    <el-table ref="multipleTable" v-loading="loading" :data="outbound_orderList"
              @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column label="出库单编号" align="center" prop="outboundOrderNo" width="220"/>
      <el-table-column align="center" label="仓库名称" prop="companyName" width="220"/>
      <el-table-column align="center" label="商品名称" prop="productName" width="220"/>
      <el-table-column align="center" label="商品总数量" prop="productTotal"/>
      <el-table-column align="center" label="出库日期" prop="outboundDate">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.outboundDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="出库单状态" prop="orderStatus" width="100">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_warehouse_status" :value="scope.row.orderStatus"/>
        </template>
      </el-table-column>

      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作"
                       v-if="ControlsButtonStatus==='1'">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:outbound_order:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:outbound_order:remove']"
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

    <!-- 添加或修改出库单对话框 -->
    <el-dialog :visible.sync="open" append-to-body width="75vw">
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
            <el-form-item label="出库单编号" prop="outboundOrderNo">
              <el-input v-model="form.outboundOrderNo" placeholder="请输入出库单编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="仓库名称" prop="companyName">
              <div @click="selectCompanyClick('0')" style="width: 195px">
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
            <el-form-item label="出库日期" prop="outboundDate">
              <el-date-picker v-model="form.outboundDate"
                              clearable
                              placeholder="请选择出库日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品总数量" prop="productTotal">
              <el-input-number v-model="form.productTotal" :min="0"></el-input-number>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item prop="orderStatus" label="出库单状态">
              <el-select v-model="form.orderStatus" clearable placeholder="出库单状态">
                <el-option
                  v-for="dict in dict.type.jiayuhua_warehouse_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6"></el-col>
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

        <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">

          <el-tab-pane label="入库" name="putStorage">
            <companyStorageOrder
              :ModifyButtonStatus="'1'"
              :AddButtonStatus="'1'"
              :singleSelect="true"
              :companyId="storageOrderCompanyId"
              :productId="storageOrderProductId"
              :productTotal="form.productTotal"
              :storageOrders='storageOrderList'
              @selectStorageData='SelectStorageOrderList'></companyStorageOrder>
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

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="选择仓储" :visible.sync="dialog.selectStorage" width="60vw" append-to-body>
      <storageCompany :singleSelect="true" :operatingState="true" v-on:StorageCompany='showStorageCompany'/>
    </el-dialog>
    <el-dialog title="选择商品" :visible.sync="dialog.selectProduct" width="60vw" append-to-body>
      <product :singleSelect="true" @onSingleSelect="onProductSelect"/>
    </el-dialog>

    <!-- 添加或修改出库单对话框 -->
    <el-dialog title="选择出库单" :visible.sync="dialog.selectOutboundOrder" append-to-body width="80vw">
      <Outbound_order ref="outboundOrderRef"
                      @lisOutboundOrder="SelectStorageOrderIds"></Outbound_order>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitSelectForm">提交</el-button>
        <el-button @click="cancelSelect">取 消</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {
  addOutbound_order,
  delOutbound_order,
  getOutbound_order,
  listOutbound_order,
  updateOutbound_order,
  getOutboundOrderTemplate
} from "@/api/business/outbound_order";
import {getStorageOrderTemplate} from "@/api/business/storage_order";
import FeeEdit from "@/components/FeeEdit/index.vue";
import CalculateExpense from "@/components/CalculateExpense/index.vue";
import {addPaymentOriginId} from "@/api/business/payment_bill";


export default {
  name: "Outbound_order",
  components: {
    purchaseOrder: () => import ("@/views/business/purchase_order/index.vue"),
    CalculateExpense, FeeEdit,
    companyStorageOrder: () => import ("@/components/Company/company-storage-order.vue"),
    companyContainerPurchase: () => import ("@/components/Company/company-container-purchase.vue"),
    product: () => import ("@/views/business/product/index.vue"),
    storageCompany: () => import ("@/views/business/storage_company/index.vue"),
    containerOrder: () => import ("@/views/business/container/index.vue"),
  },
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
    //是否是原始页面数据 0/否, 1/是
    originalPage: {
      type: String,
      default: '1'
    },

    outboundOrders: Array,
  },
  dicts: ['jiayuhua_warehouse_status'],
  data() {
    return {

      dialog: {
        selectStorage: false,
        buttonStatus: true,
        selectProduct: false,
        selectOutboundOrder: false,
      },
      selectOutboundData: {},
      activeName: 'putStorage',
      feeTemplate: null,
      defaultFeeInfoList: null,
      //入库单数据
      storageOrderList: [],
      //采购单数据
      purchaseOrdersList: [],

      selectOutboundOrderList: [],

      //集装箱数据
      containerList: [],
      storageOrderCompanyId: 0,
      storageOrderProductId: 0,

      //出库单数据
      outboundOrderList: [],

      assetInfoDetailTitle: null,
      //按钮状态
      ButtonState: {
        paymentSlip: true,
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
      // 出库单表格数据
      outbound_orderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        outboundOrderNo: null,
        outboundOrderId: null,
        companyId: null,
        companyName: null,
        productName: null,
        outboundDate: null,
        orderStatus: null,
        feeInfo: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        // outboundOrderNo: [{type: 'string', required: true, message: "出库单编号必填", trigger: 'blur'}],
        // companyName: [{type: 'string', required: true, message: "名称必填", trigger: 'change'}],
        // productName: [{type: 'string', required: true, message: "名称必填", trigger: 'change'}],
        // outboundDate: [{required: true, message: "请选择出库日期", trigger: 'change'}],
        // orderStatus: [{type: 'string', required: true, message: "名称必填", trigger: 'change'}],
      }
    };
  },
  created() {
    this.getList();
    this.getTemplate();
  },

  watch: {
    outboundOrders(val) {
      // console.log('子组件监听父组件',val)
      this.outbound_orderList = val
    }
  },
  methods: {
    /** 查询出库单列表 */
    getList() {
      if (this.originalPage === '1') {
        this.loading = true;
        listOutbound_order(this.queryParams).then(response => {
          this.outbound_orderList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      } else {
        this.outbound_orderList = this.outboundOrders
        this.loading = false
      }

    },
    // 取消按钮
    cancel() {
      this.dialog.buttonStatus = true;
      this.storageOrderProductId = 0
      this.storageOrderCompanyId = 0
      this.dataReset()
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        outboundOrderId: null,
        companyId: null,
        outboundOrderNo: null,
        companyName: null,
        outboundDate: null,
        orderStatus: '0',
        productCount: null,
        productTotal: null,
        productId: null,
        productName: null,
        feeInfo: null,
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
      this.ids = selection.map(item => item.outboundOrderId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
      this.$emit('lisOutboundOrder', selection)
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
      this.ButtonState.paymentSlip = true;
      this.open = true;
      this.assetInfoDetailTitle = '添加出库单'
      this.$nextTick(() => {
        this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
        this.$refs.CalculateExpenseRef.setSumFeeInfos(null);
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const outboundOrderId = row.outboundOrderId || this.ids;
      getOutbound_order(outboundOrderId).then(response => {
        const data = response.data;
        //console.log('出库单数据', data);
        this.form = data;
        this.purchaseOrdersList = data.purchaseOrders;
        this.storageOrderList = data.storageWrappers;
        this.containerList = data.containers;
        this.storageOrderProductId = data.productId;
        this.storageOrderCompanyId = data.companyId;

        // 设置 FeeInfoList SumFeeInfos
        const feeInfo = data.feeInfo;
        if (JSON.parse(data.feeInfo) === null || JSON.parse(data.feeInfo).length === 0) {
          this.$nextTick(() => {
            this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
            this.$refs.CalculateExpenseRef.setSumFeeInfos(null);
          });
        } else {
          this.$nextTick(() => {
            this.$refs.feeInfo.setFeeInfoList(JSON.parse(feeInfo));
            this.$refs.CalculateExpenseRef.setSumFeeInfos(data.sumFeeInfos);
          });
        }

        this.ButtonState.paymentSlip = false;
        this.open = true;
        this.assetInfoDetailTitle = '修改出库单'
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          //this.form.feeInfo = JSON.stringify(this.$refs.feeInfo.getFeeInfo());
          let feeInfo = this.$refs.feeInfo.validationFeeInfoParameter()
          if (feeInfo.success) {
            this.form.feeInfo = JSON.stringify(this.$refs.feeInfo.getFeeInfo());

          } else {
            return this.$modal.alertError(feeInfo.msg)
          }

          if (this.form.outboundOrderId != null) {
            updateOutbound_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.storageOrderProductId = 0
              this.storageOrderCompanyId = 0
              this.open = false;
              this.getList();
              this.dataReset()
            });
          } else {
            addOutbound_order(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.storageOrderProductId = 0
              this.storageOrderCompanyId = 0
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
      const outboundOrderIds = row.outboundOrderId || this.ids;
      this.$modal.confirm('是否确认删除出库单编号为"' + outboundOrderIds + '"的数据项？').then(function () {
        return delOutbound_order(outboundOrderIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/outbound_order/export', {
        ...this.queryParams
      }, `outbound_order_${new Date().getTime()}.xlsx`)
    },


    selectCompanyClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectStorage = true;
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

    showStorageCompany(row) {
      if (this.select.input) {
        this.form.companyId = row.companyId;
        this.form.companyName = row.companyName;
        this.storageOrderCompanyId = row.companyId
        this.dialog.buttonStatus = false;
      }
      if (this.select.query) {
        this.queryParams.companyId = row.companyId;
        this.queryParams.companyName = row.companyName;
      }
      this.dialog.selectStorage = false;
      this.select.input = false;
      this.select.query = false;
    },

    handleClick(tab, event) {
      //console.log(tab, event);
    },
    SelectStorageOrderList(data) {
      this.form.storageWrappers = data

    },

    SelectContainerList(data) {
      this.form.containers = data
    },

    /**清除选中的数据**/
    clearCheck() {
      this.$refs.multipleTable.clearSelection();
    },

    dataReset() {
      this.purchaseOrdersList = []
      this.storageOrderList = []
      this.containerList = []
    },

    /** 获取费用模版 **/
    getTemplate() {
      getOutboundOrderTemplate().then(response => {
        this.feeTemplate = response.data
        console.log('费用模板', response.data)
        this.defaultFeeInfoList = this.feeTemplate.feeInfoList;
      })
    },
    addPayment() {
      let paymentData = {
        paymentType: '2',
        originId: this.form.outboundOrderId,
      }

      addPaymentOriginId(paymentData).then(response => {
        this.$modal.msgSuccess("新增成功");
      })

    },

    SelectStorageOrderIds(data) {
      //console.log('子组件返回数据',data)
      this.selectOutboundOrderList = data
    },

    //提交选中的集装箱数据
    submitSelectForm() {
      let map = new Map()
      this.outbound_orderList = this.outbound_orderList.concat(this.selectOutboundOrderList).filter(item => !map.has(item.outboundOrderId) && map.set(item.outboundOrderId, 1))

      this.$emit('selectOutboundData', this.outbound_orderList)
      this.$refs['outboundOrderRef'].clearCheck()
      this.dialog.selectOutboundOrder = false
    },
    cancelSelect() {
      this.$refs['outboundOrderRef'].clearCheck()
      this.dialog.selectOutboundOrder = false
    },
    handleSelectAdd() {
      this.dialog.selectOutboundOrder = true
    },

    //移除选择
    handleRemove(row) {
      let _that = this
      const outboundOrderIds = row.outboundOrderId || this.ids;
      _that.$modal.confirm('是否确认移除出库单？').then(function () {
        _that.outbound_orderList = _that.outbound_orderList.filter(item => {
          return !outboundOrderIds.includes(item.outboundOrderId)
        })
        _that.$emit('selectOutboundData', _that.outbound_orderList)
      }).then(() => {

        this.$modal.msgSuccess("移除成功");
      }).catch(() => {
      });
    },

  }
};
</script>
