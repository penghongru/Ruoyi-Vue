<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="税费名称" prop="title">
                    <el-input
                        v-model="queryParams.title"
                        placeholder="请输入税费名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="总金额" prop="totalAmount">
                    <el-input
                        v-model="queryParams.totalAmount"
                        placeholder="请输入总金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="实付金额" prop="paymentAmount">
                    <el-input
                        v-model="queryParams.paymentAmount"
                        placeholder="请输入实付金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="费用日期" prop="feeDate">
                    <el-date-picker clearable
                                    v-model="queryParams.feeDate"
                                    type="date"
                                    value-format="yyyy-MM-dd"
                                    placeholder="请选择费用日期">
                    </el-date-picker>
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
            v-hasPermi="['business:tax_fee:add']"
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
            v-hasPermi="['business:tax_fee:edit']"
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
            v-hasPermi="['business:tax_fee:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:tax_fee:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="tax_feeList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="税费ID" align="center" prop="manageFeeId" />
              <el-table-column label="税费名称" align="center" prop="title" />
              <el-table-column label="费用类型: 0-企业所得税;1-增值税;2-印花税" align="center" prop="manageFeeType" />
              <el-table-column label="总金额" align="center" prop="totalAmount" />
              <el-table-column label="实付金额" align="center" prop="paymentAmount" />
              <el-table-column label="费用日期" align="center" prop="feeDate" width="180">
                <template v-slot="scope">
                  <span>{{ parseTime(scope.row.feeDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template v-slot="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:tax_fee:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:tax_fee:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
    />

    <!-- 添加或修改税费对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="税费名称" prop="title">
                              <el-input v-model="form.title" placeholder="请输入税费名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="总金额" prop="totalAmount">
                              <el-input v-model="form.totalAmount" placeholder="请输入总金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="实付金额" prop="paymentAmount">
                              <el-input v-model="form.paymentAmount" placeholder="请输入实付金额" />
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
  import { listTax_fee, getTax_fee, delTax_fee, addTax_fee, updateTax_fee } from "@/api/business/tax_fee";

  export default {
    name: "Tax_fee",
    props: {
      // 数量限制
      singleSelect: {
        type: Boolean,
        default: false,
      },
    },
    data() {
      return {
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
        // 税费表格数据
              tax_feeList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        title: null,
                        manageFeeType: null,
                        totalAmount: null,
                        paymentAmount: null,
                        feeDate: null,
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
      /** 查询税费列表 */
      getList() {
        this.loading = true;
        listTax_fee(this.queryParams).then(response => {
          this.tax_feeList = response.rows;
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
                        manageFeeId: null,
                        title: null,
                        manageFeeType: null,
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
        this.ids = selection.map(item => item.manageFeeId)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
      },
      /** 新增按钮操作 */
      handleAdd() {
        this.reset();
        this.open = true;
        this.title = "添加税费";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const manageFeeId = row.manageFeeId || this.ids
        getTax_fee(manageFeeId).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改税费";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.manageFeeId != null) {
              updateTax_fee(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addTax_fee(this.form).then(response => {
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
        const manageFeeIds = row.manageFeeId || this.ids;
        this.$modal.confirm('是否确认删除税费编号为"' + manageFeeIds + '"的数据项？').then(function() {
          return delTax_fee(manageFeeIds);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/tax_fee/export', {
      ...this.queryParams
    }, `tax_fee_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
