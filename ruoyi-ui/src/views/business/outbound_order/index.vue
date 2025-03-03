<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="仓库编号" prop="storehouseId">
                    <el-input
                        v-model="queryParams.storehouseId"
                        placeholder="请输入仓库编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="出库单编码" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入出库单编码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="出库日期">
                    <el-date-picker
                        v-model="dateRangeOutboundDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="采购单编号" prop="purchaseOrderId">
                    <el-input
                        v-model="queryParams.purchaseOrderId"
                        placeholder="请输入采购单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="采购单编码" prop="outboundOrderCode">
                    <el-input
                        v-model="queryParams.outboundOrderCode"
                        placeholder="请输入采购单编码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售单编号" prop="salesOrderId">
                    <el-input
                        v-model="queryParams.salesOrderId"
                        placeholder="请输入销售单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售单编码" prop="salesOrderCode">
                    <el-input
                        v-model="queryParams.salesOrderCode"
                        placeholder="请输入销售单编码"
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
            v-hasPermi="['business:outbound_order:add']"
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
            v-hasPermi="['business:outbound_order:edit']"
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
            v-hasPermi="['business:outbound_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:outbound_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="outbound_orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="仓库编号" align="center" prop="storehouseId" />
              <el-table-column label="出库单编码" align="center" prop="code" />
              <el-table-column label="出库日期" align="center" prop="outboundDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.outboundDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="采购单编号" align="center" prop="purchaseOrderId" />
              <el-table-column label="采购单编码" align="center" prop="outboundOrderCode" />
              <el-table-column label="销售单编号" align="center" prop="salesOrderId" />
              <el-table-column label="销售单编码" align="center" prop="salesOrderCode" />
              <el-table-column label="出库单状态" align="center" prop="status" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:outbound_order:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:outbound_order:remove']"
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

    <!-- 添加或修改出库单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="仓库编号" prop="storehouseId">
                              <el-input v-model="form.storehouseId" placeholder="请输入仓库编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="出库单编码" prop="code">
                              <el-input v-model="form.code" placeholder="请输入出库单编码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="出库日期" prop="outboundDate">
                              <el-date-picker clearable
                                              v-model="form.outboundDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择出库日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="采购单编号" prop="purchaseOrderId">
                              <el-input v-model="form.purchaseOrderId" placeholder="请输入采购单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="采购单编码" prop="outboundOrderCode">
                              <el-input v-model="form.outboundOrderCode" placeholder="请输入采购单编码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售单编号" prop="salesOrderId">
                              <el-input v-model="form.salesOrderId" placeholder="请输入销售单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售单编码" prop="salesOrderCode">
                              <el-input v-model="form.salesOrderCode" placeholder="请输入销售单编码" />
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
  import { listOutbound_order, getOutbound_order, delOutbound_order, addOutbound_order, updateOutbound_order } from "@/api/business/outbound_order";

  export default {
    name: "Outbound_order",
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
        // 出库单表格数据
        outbound_orderList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeOutboundDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        storehouseId: null,
                        code: null,
                        outboundDate: null,
                        purchaseOrderId: null,
                        outboundOrderCode: null,
                        salesOrderId: null,
                        salesOrderCode: null,
                        status: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        storehouseId: [
                    { required: true, message: "仓库编号不能为空", trigger: "blur" }
                  ],
                        code: [
                    { required: true, message: "出库单编码不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询出库单列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeOutboundDate && '' != this.dateRangeOutboundDate) {
          this.queryParams.params["beginOutboundDate"] = this.dateRangeOutboundDate[0];
          this.queryParams.params["endOutboundDate"] = this.dateRangeOutboundDate[1];
        }
        listOutbound_order(this.queryParams).then(response => {
          this.outbound_orderList = response.rows;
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
                        storehouseId: null,
                        code: null,
                        outboundDate: null,
                        purchaseOrderId: null,
                        outboundOrderCode: null,
                        salesOrderId: null,
                        salesOrderCode: null,
                        status: null,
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
        this.dateRangeOutboundDate = [];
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
        this.title = "添加出库单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getOutbound_order(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改出库单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateOutbound_order(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addOutbound_order(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除出库单编号为"' + ids + '"的数据项？').then(function() {
          return delOutbound_order(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/outbound_order/export', {
      ...this.queryParams
    }, `outbound_order_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
