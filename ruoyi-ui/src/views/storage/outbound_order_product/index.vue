<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="出库单编号" prop="outboundOrderId">
                    <el-input
                        v-model="queryParams.outboundOrderId"
                        placeholder="请输入出库单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="出库单号" prop="outboundOrderCode">
                    <el-input
                        v-model="queryParams.outboundOrderCode"
                        placeholder="请输入出库单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="仓库编号" prop="storehouseId">
                    <el-input
                        v-model="queryParams.storehouseId"
                        placeholder="请输入仓库编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="仓库名称" prop="storehouseName">
                    <el-input
                        v-model="queryParams.storehouseName"
                        placeholder="请输入仓库名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品编号" prop="productId">
                    <el-input
                        v-model="queryParams.productId"
                        placeholder="请输入商品编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品名称" prop="productName">
                    <el-input
                        v-model="queryParams.productName"
                        placeholder="请输入商品名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="集装箱号" prop="containerCode">
                    <el-input
                        v-model="queryParams.containerCode"
                        placeholder="请输入集装箱号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="采购订单编号" prop="purchaseOrderId">
                    <el-input
                        v-model="queryParams.purchaseOrderId"
                        placeholder="请输入采购订单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="采购订单号" prop="purchaseOrderCode">
                    <el-input
                        v-model="queryParams.purchaseOrderCode"
                        placeholder="请输入采购订单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售订单编号" prop="salesOrderId">
                    <el-input
                        v-model="queryParams.salesOrderId"
                        placeholder="请输入销售订单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售订单号" prop="salesOrderCode">
                    <el-input
                        v-model="queryParams.salesOrderCode"
                        placeholder="请输入销售订单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="供应商编号" prop="supplierId">
                    <el-input
                        v-model="queryParams.supplierId"
                        placeholder="请输入供应商编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="供应商名称" prop="supplierName">
                    <el-input
                        v-model="queryParams.supplierName"
                        placeholder="请输入供应商名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="客户编号" prop="customerId">
                    <el-input
                        v-model="queryParams.customerId"
                        placeholder="请输入客户编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="客户名称" prop="customerName">
                    <el-input
                        v-model="queryParams.customerName"
                        placeholder="请输入客户名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品库存明细编号" prop="productStockId">
                    <el-input
                        v-model="queryParams.productStockId"
                        placeholder="请输入商品库存明细编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="出入库数量,入库为正数，出库为负数" prop="count">
                    <el-input
                        v-model="queryParams.count"
                        placeholder="请输入出入库数量,入库为正数，出库为负数"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="单位" prop="unit">
                    <el-input
                        v-model="queryParams.unit"
                        placeholder="请输入单位"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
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
            v-hasPermi="['storage:outbound_order_product:add']"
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
            v-hasPermi="['storage:outbound_order_product:edit']"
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
            v-hasPermi="['storage:outbound_order_product:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['storage:outbound_order_product:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="outbound_order_productList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="出库单编号" align="center" prop="outboundOrderId" />
              <el-table-column label="出库单号" align="center" prop="outboundOrderCode" />
              <el-table-column label="仓库编号" align="center" prop="storehouseId" />
              <el-table-column label="仓库名称" align="center" prop="storehouseName" />
              <el-table-column label="商品编号" align="center" prop="productId" />
              <el-table-column label="商品名称" align="center" prop="productName" />
              <el-table-column label="集装箱号" align="center" prop="containerCode" />
              <el-table-column label="采购订单编号" align="center" prop="purchaseOrderId" />
              <el-table-column label="采购订单号" align="center" prop="purchaseOrderCode" />
              <el-table-column label="销售订单编号" align="center" prop="salesOrderId" />
              <el-table-column label="销售订单号" align="center" prop="salesOrderCode" />
              <el-table-column label="供应商编号" align="center" prop="supplierId" />
              <el-table-column label="供应商名称" align="center" prop="supplierName" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="商品库存明细编号" align="center" prop="productStockId" />
              <el-table-column label="出入库数量,入库为正数，出库为负数" align="center" prop="count" />
              <el-table-column label="单位" align="center" prop="unit" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['storage:outbound_order_product:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['storage:outbound_order_product:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
        v-if="!multipleSelect"
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
    />

    <!-- 添加或修改出库商品对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="出库单编号" prop="outboundOrderId">
                              <el-input v-model="form.outboundOrderId" placeholder="请输入出库单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="出库单号" prop="outboundOrderCode">
                              <el-input v-model="form.outboundOrderCode" placeholder="请输入出库单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="仓库编号" prop="storehouseId">
                              <el-input v-model="form.storehouseId" placeholder="请输入仓库编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="仓库名称" prop="storehouseName">
                              <el-input v-model="form.storehouseName" placeholder="请输入仓库名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品编号" prop="productId">
                              <el-input v-model="form.productId" placeholder="请输入商品编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品名称" prop="productName">
                              <el-input v-model="form.productName" placeholder="请输入商品名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="集装箱号" prop="containerCode">
                              <el-input v-model="form.containerCode" placeholder="请输入集装箱号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="采购订单编号" prop="purchaseOrderId">
                              <el-input v-model="form.purchaseOrderId" placeholder="请输入采购订单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="采购订单号" prop="purchaseOrderCode">
                              <el-input v-model="form.purchaseOrderCode" placeholder="请输入采购订单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售订单编号" prop="salesOrderId">
                              <el-input v-model="form.salesOrderId" placeholder="请输入销售订单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售订单号" prop="salesOrderCode">
                              <el-input v-model="form.salesOrderCode" placeholder="请输入销售订单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供应商编号" prop="supplierId">
                              <el-input v-model="form.supplierId" placeholder="请输入供应商编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供应商名称" prop="supplierName">
                              <el-input v-model="form.supplierName" placeholder="请输入供应商名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户编号" prop="customerId">
                              <el-input v-model="form.customerId" placeholder="请输入客户编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户名称" prop="customerName">
                              <el-input v-model="form.customerName" placeholder="请输入客户名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品库存明细编号" prop="productStockId">
                              <el-input v-model="form.productStockId" placeholder="请输入商品库存明细编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="出入库数量,入库为正数，出库为负数" prop="count">
                              <el-input v-model="form.count" placeholder="请输入出入库数量,入库为正数，出库为负数" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="单位" prop="unit">
                              <el-input v-model="form.unit" placeholder="请输入单位" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="备注" prop="remark">
                              <el-input v-model="form.remark" placeholder="请输入备注" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="删除标志" prop="delFlag">
                              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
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
  import { listOutbound_order_product, getOutbound_order_product, delOutbound_order_product, addOutbound_order_product, updateOutbound_order_product } from "@/api/storage/outbound_order_product";

  export default {
    name: "Outbound_order_product",
    props: {
      // 数量限制
      singleSelect: {
        type: Boolean,
        default: false,
      },
      multipleSelect: {
        type: Boolean,
        default: false,
      },
    },
    data() {
      return {
        selection: [],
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
        // 出库商品表格数据
        outbound_order_productList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        outboundOrderId: null,
                        outboundOrderCode: null,
                        storehouseId: null,
                        storehouseName: null,
                        productId: null,
                        productName: null,
                        containerCode: null,
                        purchaseOrderId: null,
                        purchaseOrderCode: null,
                        salesOrderId: null,
                        salesOrderCode: null,
                        supplierId: null,
                        supplierName: null,
                        customerId: null,
                        customerName: null,
                        productStockId: null,
                        count: null,
                        unit: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        outboundOrderId: [
                    { required: true, message: "出库单编号不能为空", trigger: "blur" }
                  ],
                        outboundOrderCode: [
                    { required: true, message: "出库单号不能为空", trigger: "blur" }
                  ],
                        storehouseId: [
                    { required: true, message: "仓库编号不能为空", trigger: "blur" }
                  ],
                        storehouseName: [
                    { required: true, message: "仓库名称不能为空", trigger: "blur" }
                  ],
                        productId: [
                    { required: true, message: "商品编号不能为空", trigger: "blur" }
                  ],
                        productName: [
                    { required: true, message: "商品名称不能为空", trigger: "blur" }
                  ],
                        containerCode: [
                    { required: true, message: "集装箱号不能为空", trigger: "blur" }
                  ],
                        productStockId: [
                    { required: true, message: "商品库存明细编号不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询出库商品列表 */
      getList() {
        this.loading = true;
        listOutbound_order_product(this.queryParams).then(response => {
          this.outbound_order_productList = response.rows;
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
                        outboundOrderId: null,
                        outboundOrderCode: null,
                        storehouseId: null,
                        storehouseName: null,
                        productId: null,
                        productName: null,
                        containerCode: null,
                        purchaseOrderId: null,
                        purchaseOrderCode: null,
                        salesOrderId: null,
                        salesOrderCode: null,
                        supplierId: null,
                        supplierName: null,
                        customerId: null,
                        customerName: null,
                        productStockId: null,
                        count: null,
                        unit: null,
                        remark: null,
                        delFlag: null,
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
        this.selection = selection;
        this.ids = selection.map(item => item.id)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
      },
      onMultipleSelectSure() {
        if (!this.multipleSelect) {
          return;
        }
        this.$emit('onMultipleSelect', this.selection)
      },
      /** 新增按钮操作 */
      handleAdd() {
        this.reset();
        this.open = true;
        this.title = "添加出库商品";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getOutbound_order_product(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改出库商品";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateOutbound_order_product(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addOutbound_order_product(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除出库商品编号为"' + ids + '"的数据项？').then(function() {
          return delOutbound_order_product(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('storage/outbound_order_product/export', {
      ...this.queryParams
    }, `outbound_order_product_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
