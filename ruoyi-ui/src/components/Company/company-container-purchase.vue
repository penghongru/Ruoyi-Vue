<template>
  <div class="app-container">
    <el-row :gutter="10" class="mb8" v-if="ModifyButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:container:add']"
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
          v-hasPermi="['business:container:edit']"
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
          v-hasPermi="['business:container:remove']"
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
          v-hasPermi="['business:container:export']"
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
    <el-row :gutter="10" class="mb8" v-if="AddButtonStatus ==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:container:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >选择
        </el-button>
      </el-col>

      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:container:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleRemove"
        >移除
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>
    <el-table ref="multipleTable" v-loading="loading" :data="purchase_orderList"
              @selection-change="handleSelectionChange"
    >
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="采购单ID" prop="purchaseOrderId" width="220px"/>
      <el-table-column align="center" label="采购单号" prop="purchaseOrderNo" width="220px"/>
      <el-table-column align="center" label="交付类型" prop="deliveryType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_purchase_order_delivery_type"
                    :value="scope.row.deliveryType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="采购费用信息" prop="purchaseFee" width="220px"/>
      <el-table-column align="center" label="供应商ID" prop="supplierId"/>
      <el-table-column align="center" label="供应商名称" prop="supplierName" width="220px"/>
      <el-table-column align="center" label="商品ID" prop="productId"/>
      <!--      <el-table-column align="center" label="商品采购价" prop="productPrice"/>-->
      <el-table-column align="center" label="商品名称" prop="productName"/>
      <el-table-column align="center" label="商品产地" prop="productLocation"/>
      <el-table-column align="center" label="商品生产日期" prop="productDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.productDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="吹风" prop="airDry">
        <template v-slot="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.airDry"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="过筛" prop="filterPass">
        <template v-slot="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.filterPass"/>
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
      <el-table-column align="center" label="开票时间" prop="billDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.billDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="付款时间" prop="paymentDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.paymentDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="结算时间" prop="settleDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.settleDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="供应商出库时间" prop="supplierOutboundDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.supplierOutboundDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="我司入库时间" prop="storageDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="不符合质量标准扣费" prop="deduction" width="220px"/>
      <el-table-column align="center" label="评分信息" prop="rankInfo"/>
      <el-table-column align="center" label="评价人ID" prop="rankPersonId"/>
      <el-table-column align="center" label="评价人名称" prop="rankPersonName" width="220"/>
      <el-table-column align="center" label="费用信息" prop="feeInfo"/>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="320px"
                       v-if="ControlsButtonStatus==='1'">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:purchase_order:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:purchase_order:remove']"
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

    <!-- 添加或修改采购单对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <purchaseOrder ref='purOrder' :singleSelect="true" @listPurchaseOrder="SelectPurchaseIds"></purchaseOrder>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">提交</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addPurchase_order,
  delPurchase_order,
  getPurchase_order,
  listPurchase_order,
  updatePurchase_order
} from "@/api/business/purchase_order";


import {
  listContainer,
  addContainer,
  getContainer,
  addContainerBatch,
  updateContainer,
  updateContainerBatch,
  delContainer
} from "@/api/business/container"

import purchaseOrder from "@/views/business/purchase_order";


export default {
  name: "companyContainerPurchase",
  components: {purchaseOrder},
  props: {

    singleSelect: {
      type: Boolean,
      default: false,
    },

    // 操作按钮状态 0/隐藏, 1/显示
    ControlsButtonStatus: {
      type: String,
      default: '0',
    },
    //增加按钮状态 0/隐藏, 1/显示
    AddButtonStatus: {
      type: String,
      default: '0',
    },
    //修改按钮状态 0/隐藏, 1/显示
    ModifyButtonStatus: {
      type: String,
      default: '0',
    },
    //查询按钮状态 0/隐藏, 1/显示
    QueryButtonStatus: {
      type: String,
      default: '0',
    },


    purchaseOrders: Array,
  },
  dicts: ['sys_yes_no', 'jiayuhua_purchase_order_delivery_type'],
  data() {
    return {
      SelectPurchaseList: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      purchaseOrderNoMap: [],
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
        deduction: null,
        rankInfo: null,
        rankPersonId: null,
        rankPersonName: null,
        feeInfo: null,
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
  watch: {
    purchaseOrders(val) {
      // console.log('子组件监听父组件',val)
      this.purchase_orderList = val
    }
  },
  methods: {

    getList() {
      this.loading = false;
      this.purchase_orderList = this.purchaseOrders
      //this.purchase_orderList = this.purchaseOrders
      // getContainer(this.queryParams).then(response => {
      //   this.purchase_orderList = response.rows;
      //   this.total = response.total;
      //   this.loading = false;
      // });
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
      this.ids = selection.map(item => item.purchaseOrderId)
      this.purchaseOrderNoMap = selection.map(item => item.purchaseOrderNo)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    // onRowClick(row) {
    //   if (!this.singleSelect) {
    //     return;
    //   }
    //   this.$emit('onSingleSelect', row)
    // },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "选择采购单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const purchaseOrderId = row.purchaseOrderId || this.ids
      getPurchase_order(purchaseOrderId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改采购单";
      });
    },
    /** 提交按钮 */
    submitForm() {

      let map = new Map()
      let result = this.purchase_orderList.concat(this.SelectPurchaseList).filter(item => !map.has(item.purchaseOrderId) && map.set(item.purchaseOrderId, 1))
      this.purchase_orderList = result
      this.$refs['purOrder'].clearCheck()
      this.$emit('selectPurchaseData', this.purchase_orderList)
      this.open = false;
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      let _that = this
      const purchaseOrderIds = row.purchaseOrderId || _that.ids;
      const purchaseOrderNo = _that.purchaseOrderNoMap

      _that.$modal.confirm('是否确认删除关联采购单编号为"' + purchaseOrderNo + '"的数据项？').then(function () {
        _that.purchase_orderList = _that.purchase_orderList.filter(item => {
          return !purchaseOrderIds.includes(item.purchaseOrderId)
        })
        _that.$emit('selectPurchaseData', _that.purchase_orderList)


      }).then(() => {
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/purchase_order/export', {
        ...this.queryParams
      }, `purchase_order_${new Date().getTime()}.xlsx`)
    },
    SelectPurchaseIds(data) {
      this.SelectPurchaseList = data

    },
    handleRemove(row) {
      let _that = this
      const purchaseOrderIds = row.purchaseOrderId || _that.ids;
      const purchaseOrderNo = _that.purchaseOrderNoMap
      _that.$modal.confirm('是否确认移除关联采购单编号为"' + purchaseOrderNo + '"的数据项？').then(function () {
        _that.purchase_orderList = _that.purchase_orderList.filter(item => {
          return !purchaseOrderIds.includes(item.purchaseOrderId)
        })
        _that.$emit('selectPurchaseData', _that.purchase_orderList)


      }).then(() => {
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
  }
};
</script>
