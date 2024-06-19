<template>
  <div class="app-container">
    <el-form v-if="QueryButtonStatus==='1'" v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams"
             label-width="68px"
             size="small">
      <el-form-item label="采购单名" prop="purchaseOrderNo">
        <el-input
          v-model="queryParams.purchaseOrderNo"
          clearable
          placeholder="请输入采购名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="交付类型" prop="deliveryType">
        <el-select v-model="queryParams.deliveryType" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_purchase_order_delivery_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item v-show="false" label="供应商ID" prop="supplierId">
        <el-input
          v-model="queryParams.supplierId"
          clearable
          placeholder="请输入供应商ID"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商" prop="supplierName">
        <div @click="selectSupplierClick('1')">
          <el-input
            v-model="queryParams.supplierName"
            clearable
            placeholder="请选择供应商名称"
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>


      </el-form-item>
      <el-form-item v-show="false" label="商品ID" prop="productId">
        <el-input
          v-model="queryParams.productId"
          clearable
          placeholder="请输入商品ID"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="商品名称" prop="productName">
        <div @click="selectProductClick('1')">
          <el-input
            v-model="queryParams.productName"
            clearable
            placeholder="请选择商品名称"
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>


      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>
    <el-table ref="multipleTable" v-loading="loading" :data="purchase_orderList"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" fixed label="No." prop="purchaseOrderId"/>
      <el-table-column align="center" fixed label="采购单名称" prop="purchaseOrderNo" width="220"/>
      <el-table-column align="center" fixed label="交付类型" prop="deliveryType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_purchase_order_delivery_type"
                    :value="scope.row.deliveryType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="供应商名称" prop="supplierName" width="220"/>
      <el-table-column align="center" label="商品名称" prop="productName"/>
      <el-table-column align="center" label="结算磅" prop="settlementPoundType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_container_settlement_pound_type"
                    :value="scope.row.settlementPoundType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="北方港磅" prop="portPoundTotal"/>
      <el-table-column align="center" label="南方港磅" prop="storagePoundTotal"/>
      <el-table-column align="center" label="销售磅" prop="salesPoundTotal"/>
      <el-table-column align="center" label="出库磅" prop="deliveryPound"/>
      <el-table-column align="center" label="入库磅" prop="warehousePound"/>
      <el-table-column align="center" label="我司入库时间" prop="storageDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="签约时间" prop="signDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.signDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="交货时间" prop="deliveryDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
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
    <el-dialog :visible.sync="dialog.selectProduct" append-to-body title="选择商品" width="60vw">
      <product :singleSelect="true" @onSingleSelect="onProductSelect"/>
    </el-dialog>
    <el-dialog :visible.sync="dialog.selectSupplier" append-to-body title="选择供应商" width="60vw">
      <company :ControlsButtonStatus="'1'"
               :ModifyButtonStatus="'1'"
               :QueryButtonStatus="'1'"
               :VisitLogStatus="'1'"
               :singleSelect="true"
               type="0"
               @onSingleSelect="onSupplierSelect"/>
    </el-dialog>

  </div>
</template>

<script>
import {
  listPurchase_order,
} from "@/api/business/purchase_order";

import product from "@/views/business/product/index.vue"
import Company from "@/components/Company/index.vue";

export default {
  name: "custom_single_purchase",
  components: {Company, product},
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
    purchaseOrders: Array,

  },
  dicts: ['sys_yes_no', 'jiayuhua_purchase_order_delivery_type', 'jiayuhua_container_settlement_pound_type', 'jiayuhua_warehouse_pound_type', 'jiayuhua_bulk_settlement_pound_type'],
  data() {
    return {
      //弹窗状态
      dialog: {
        selectProduct: false,
        selectSupplier: false,
        selectUser: false,
        selectPurchaseOrder: false,
        Overtime: false,
      },
      select: {
        input: false,
        query: false,
      },
      //按钮状态
      ButtonState: {
        paymentSlip: true,
      },

      //采购单数据
      PurchaseOrderList: [],
      activeName: 'container',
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
      // 采购单表格数据
      purchase_orderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        purchaseOrderNo: null,
        deliveryType: null,
        purchaseFee: null,
        supplierId: null,
        supplierName: null,
        productId: null,
        productPrice: null,
        productName: null,
        productLocation: null,
        productDate: null,
        airDry: null,
        filterPass: null,
        signDate: null,
        deliveryDate: null,
        billDate: null,
        paymentDate: null,
        settleDate: null,
        supplierOutboundDate: null,
        storageDate: null,
        portPoundTotal: null,
        contractPurchasePrice: null,
        storagePoundTotal: null,
        salesPoundTotal: null,
        deduction: null,
        rankInfo: null,
        rankPersonId: null,
        rankPersonName: null,
        feeInfo: null,
        deliveryPound: null,
        warehousePound: null,
        settlementPoundType: null,
        warehousePoundType: null,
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
  watch: {},
  methods: {
    /** 查询采购单列表 */
    getList() {
      this.loading = true;
      listPurchase_order(this.queryParams).then(response => {
        this.purchase_orderList = response.rows;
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
        purchaseOrderId: null,
        purchaseOrderNo: null,
        deliveryType: null,
        purchaseFee: null,
        supplierId: null,
        supplierName: null,
        productId: null,
        productPrice: null,
        productName: null,
        productLocation: null,
        productDate: null,
        airDry: null,
        filterPass: null,
        signDate: null,
        deliveryDate: null,
        billDate: null,
        paymentDate: null,
        settleDate: null,
        supplierOutboundDate: null,
        portPoundTotal: null,
        storagePoundTotal: null,
        salesPoundTotal: null,
        storageDate: null,
        deduction: null,
        rankInfo: null,
        rankPersonId: null,
        rankPersonName: null,
        feeInfo: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        deliveryPound: null,
        warehousePound: null,
        settlementPoundType: null,
        warehousePoundType: null,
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
      this.ids = selection.map(item => item.purchaseOrderId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
      this.$emit('listPurchaseOrder', selection)
      console.log('selection', selection)
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },

    selectProductClick(type) {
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
        this.form.deliveryType = row.productType
        this.form.settlementPoundType = null
      }
      if (this.select.query) {
        this.queryParams.productId = row.productId;
        this.queryParams.productName = row.productName;
      }
      this.dialog.selectProduct = false;
      this.select.input = false;
      this.select.query = false;
    },
    selectSupplierClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectSupplier = true;
    },
    onSupplierSelect(row) {
      if (this.select.input) {
        this.form.supplierId = row.companyId;
        this.form.supplierName = row.companyName;
      }
      if (this.select.query) {
        this.queryParams.supplierId = row.companyId;
        this.queryParams.supplierName = row.companyName;
      }
      this.dialog.selectSupplier = false;
      this.select.input = false;
      this.select.query = false;
    },

    /**清除选中的数据**/
    clearCheck() {
      this.$refs.multipleTable.clearSelection();
    },

  },
};
</script>

<style scoped>
</style>
