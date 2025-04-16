<template>
  <div class="app-container">
    <el-form class="search-box" :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="入库单号" prop="code">
        <el-input
            v-model="queryParams.code"
            placeholder="请输入入库单号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="仓库编号" prop="storehouseId">
        <el-input
            v-model="queryParams.storehouseId"
            placeholder="请输入仓库编号"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="仓库名称" prop="storehouseName">
        <el-input
            v-model="queryParams.storehouseName"
            placeholder="请输入仓库名称"
            clearable
            @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="入库日期">
        <el-date-picker
            v-model="dateRangeStorageDate"
            style="width: 240px"
            value-format="yyyy-MM-dd"
            type="daterange"
            range-separator="-"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
        ></el-date-picker>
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
      </el-form-item> -->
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
            v-hasPermi="['storage:storage_order:add']"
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
            v-hasPermi="['storage:storage_order:edit']"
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
            v-hasPermi="['storage:storage_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['storage:storage_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storage_orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="编号" align="center" prop="id" /> -->
      <el-table-column label="入库单号" align="center" prop="code" />
      <!-- <el-table-column label="仓库编号" align="center" prop="storehouseId" /> -->
      <el-table-column label="仓库名称" align="center" prop="storehouseName" />
      <el-table-column label="入库日期" align="center" prop="storageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <!-- <el-table-column label="采购订单编号" align="center" prop="purchaseOrderCodes" />
      <el-table-column label="销售订单编号" align="center" prop="salesOrderCodes" />
      <el-table-column label="陆运单号" align="center" prop="landTransportCodes" />
      <el-table-column label="海运单号" align="center" prop="seaTransportCodes" />
      <el-table-column label="船公司名称" align="center" prop="shipCompanyNames" />
      <el-table-column label="物流公司名称" align="center" prop="logisticsNames" />
      <el-table-column label="供应商编号" align="center" prop="supplierId" />
      <el-table-column label="供应商名称" align="center" prop="supplierName" />
      <el-table-column label="客户编号" align="center" prop="customerId" />
      <el-table-column label="客户名称" align="center" prop="customerName" />
      <el-table-column label="入库方式" align="center" prop="storageType" /> -->
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="110">
        <template slot-scope="scope">
          <div>
            <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['storage:storage_order:edit']"
            >修改</el-button>
          </div>
          <div>
            <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['storage:storage_order:remove']"
            >删除</el-button>
          </div>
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

    <!-- 添加或修改入库单对话框 -->
    <el-drawer :title="title" :visible.sync="open" size="860px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px" class="p-r-lg">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="入库单号" prop="code">
              <el-input v-model="form.code" placeholder="请输入入库单号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仓库编号" prop="storehouseId">
              <el-input v-model="form.storehouseId" placeholder="请输入仓库编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="仓库名称" prop="storehouseName">
              <el-input v-model="form.storehouseName" placeholder="请输入仓库名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="入库日期" prop="storageDate">
              <el-date-picker clearable
                              v-model="form.storageDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择入库日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="采购订单编号" prop="purchaseOrderCodes">
              <el-input v-model="form.purchaseOrderCodes" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="销售订单编号" prop="salesOrderCodes">
              <el-input v-model="form.salesOrderCodes" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="陆运单号" prop="landTransportCodes">
              <el-input v-model="form.landTransportCodes" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="海运单号" prop="seaTransportCodes">
              <el-input v-model="form.seaTransportCodes" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="船公司名称" prop="shipCompanyNames">
              <el-input v-model="form.shipCompanyNames" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="物流公司名称" prop="logisticsNames">
              <el-input v-model="form.logisticsNames" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="供应商" prop="supplierId">
              <ChoiceSupplier v-model="form.supplierId" />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="供应商名称" prop="supplierName">
              <el-input v-model="form.supplierName" placeholder="请输入供应商名称" />
            </el-form-item>
          </el-col> -->
          <el-col :span="12">
            <el-form-item label="客户" prop="customerId">
              <ChoiceCustomer v-model="form.customerId" />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称" />
            </el-form-item>
          </el-col> -->
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
            </el-form-item>
          </el-col> -->
        </el-row>
      </el-form>
      <div class="drawer-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel" class="m-r">取 消</el-button>
      </div>
    </el-drawer>
  </div>
</template>

<script>
  import { listStorage_order, getStorage_order, delStorage_order, addStorage_order, updateStorage_order } from "@/api/storage/storage_order";
  import { ChoiceSupplier } from "@/components/SupplierManage";
  import { ChoiceCustomer } from "@/components/CustomerManage";

  export default {
    name: "Storage_order",
    components: {
      ChoiceSupplier,
      ChoiceCustomer
    },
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
        // 入库单表格数据
        storage_orderList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeStorageDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
          code: null,
          storehouseId: null,
          storehouseName: null,
          storageDate: null,
          purchaseOrderCodes: null,
          salesOrderCodes: null,
          landTransportCodes: null,
          seaTransportCodes: null,
          shipCompanyNames: null,
          logisticsNames: null,
          supplierId: null,
          supplierName: null,
          customerId: null,
          customerName: null,
          storageType: null,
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
      /** 查询入库单列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeStorageDate && '' != this.dateRangeStorageDate) {
          this.queryParams.params["beginStorageDate"] = this.dateRangeStorageDate[0];
          this.queryParams.params["endStorageDate"] = this.dateRangeStorageDate[1];
        }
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
      },
      // 表单重置
      reset() {
        this.form = {
                        id: null,
                        code: null,
                        storehouseId: null,
                        storehouseName: null,
                        storageDate: null,
                        purchaseOrderCodes: null,
                        salesOrderCodes: null,
                        landTransportCodes: null,
                        seaTransportCodes: null,
                        shipCompanyNames: null,
                        logisticsNames: null,
                        supplierId: null,
                        supplierName: null,
                        customerId: null,
                        customerName: null,
                        storageType: null,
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
        this.dateRangeStorageDate = [];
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
        this.title = "添加入库单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getStorage_order(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改入库单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateStorage_order(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addStorage_order(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除入库单编号为"' + ids + '"的数据项？').then(function() {
          return delStorage_order(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('storage/storage_order/export', {
      ...this.queryParams
    }, `storage_order_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
