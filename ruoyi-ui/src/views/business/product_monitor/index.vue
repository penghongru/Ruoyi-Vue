<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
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
                  <el-form-item label="生产日期">
                    <el-date-picker
                        v-model="dateRangeProductionDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="产品编号" prop="productId">
                    <el-input
                        v-model="queryParams.productId"
                        placeholder="请输入产品编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产品名称" prop="productName">
                    <el-input
                        v-model="queryParams.productName"
                        placeholder="请输入产品名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产品单位" prop="productUnit">
                    <el-input
                        v-model="queryParams.productUnit"
                        placeholder="请输入产品单位"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="合格数量" prop="qualifiedCount">
                    <el-input
                        v-model="queryParams.qualifiedCount"
                        placeholder="请输入合格数量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="不合格数量" prop="unqualifiedCount">
                    <el-input
                        v-model="queryParams.unqualifiedCount"
                        placeholder="请输入不合格数量"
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
            v-hasPermi="['business:product_monitor:add']"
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
            v-hasPermi="['business:product_monitor:edit']"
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
            v-hasPermi="['business:product_monitor:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:product_monitor:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="product_monitorList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="生产日期" align="center" prop="productionDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.productionDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="产品编号" align="center" prop="productId" />
              <el-table-column label="产品名称" align="center" prop="productName" />
              <el-table-column label="产品单位" align="center" prop="productUnit" />
              <el-table-column label="合格数量" align="center" prop="qualifiedCount" />
              <el-table-column label="不合格数量" align="center" prop="unqualifiedCount" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:product_monitor:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:product_monitor:remove']"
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

    <!-- 添加或修改生产管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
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
                            <el-form-item label="生产日期" prop="productionDate">
                              <el-date-picker clearable
                                              v-model="form.productionDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择生产日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产品编号" prop="productId">
                              <el-input v-model="form.productId" placeholder="请输入产品编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产品名称" prop="productName">
                              <el-input v-model="form.productName" placeholder="请输入产品名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产品单位" prop="productUnit">
                              <el-input v-model="form.productUnit" placeholder="请输入产品单位" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="合格数量" prop="qualifiedCount">
                              <el-input v-model="form.qualifiedCount" placeholder="请输入合格数量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="不合格数量" prop="unqualifiedCount">
                              <el-input v-model="form.unqualifiedCount" placeholder="请输入不合格数量" />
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
  import { listProduct_monitor, getProduct_monitor, delProduct_monitor, addProduct_monitor, updateProduct_monitor } from "@/api/business/product_monitor";

  export default {
    name: "Product_monitor",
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
        // 生产管理表格数据
        product_monitorList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeProductionDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        customerId: null,
                        customerName: null,
                        productionDate: null,
                        productId: null,
                        productName: null,
                        productUnit: null,
                        qualifiedCount: null,
                        unqualifiedCount: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        customerId: [
                    { required: true, message: "客户编号不能为空", trigger: "blur" }
                  ],
                        customerName: [
                    { required: true, message: "客户名称不能为空", trigger: "blur" }
                  ],
                        productionDate: [
                    { required: true, message: "生产日期不能为空", trigger: "blur" }
                  ],
                        productId: [
                    { required: true, message: "产品编号不能为空", trigger: "blur" }
                  ],
                        productName: [
                    { required: true, message: "产品名称不能为空", trigger: "blur" }
                  ],
                        productUnit: [
                    { required: true, message: "产品单位不能为空", trigger: "blur" }
                  ],
                        qualifiedCount: [
                    { required: true, message: "合格数量不能为空", trigger: "blur" }
                  ],
                        unqualifiedCount: [
                    { required: true, message: "不合格数量不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询生产管理列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeProductionDate && '' != this.dateRangeProductionDate) {
          this.queryParams.params["beginProductionDate"] = this.dateRangeProductionDate[0];
          this.queryParams.params["endProductionDate"] = this.dateRangeProductionDate[1];
        }
        listProduct_monitor(this.queryParams).then(response => {
          this.product_monitorList = response.rows;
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
                        customerId: null,
                        customerName: null,
                        productionDate: null,
                        productId: null,
                        productName: null,
                        productUnit: null,
                        qualifiedCount: null,
                        unqualifiedCount: null,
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
        this.dateRangeProductionDate = [];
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
        this.title = "添加生产管理";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getProduct_monitor(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改生产管理";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateProduct_monitor(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addProduct_monitor(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除生产管理编号为"' + ids + '"的数据项？').then(function() {
          return delProduct_monitor(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/product_monitor/export', {
      ...this.queryParams
    }, `product_monitor_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
