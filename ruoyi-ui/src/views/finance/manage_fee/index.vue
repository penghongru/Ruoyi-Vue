<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="单据编码" prop="billCode">
                    <el-input
                        v-model="queryParams.billCode"
                        placeholder="请输入单据编码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="业务日期">
                    <el-date-picker
                        v-model="dateRangeBusinessDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="费用项目" prop="businessName">
                    <el-input
                        v-model="queryParams.businessName"
                        placeholder="请输入费用项目"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="结算单位编号" prop="dealCompanyId">
                    <el-input
                        v-model="queryParams.dealCompanyId"
                        placeholder="请输入结算单位编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="结算单位名称" prop="dealCompanyName">
                    <el-input
                        v-model="queryParams.dealCompanyName"
                        placeholder="请输入结算单位名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="付款日期">
                    <el-date-picker
                        v-model="dateRangePayDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="付款方式" prop="payMethod">
                    <el-input
                        v-model="queryParams.payMethod"
                        placeholder="请输入付款方式"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="费用金额" prop="amount">
                    <el-input
                        v-model="queryParams.amount"
                        placeholder="请输入费用金额"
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
            v-hasPermi="['finance:manage_fee:add']"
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
            v-hasPermi="['finance:manage_fee:edit']"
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
            v-hasPermi="['finance:manage_fee:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['finance:manage_fee:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="manage_feeList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="单据编码" align="center" prop="billCode" />
              <el-table-column label="业务日期" align="center" prop="businessDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.businessDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="费用类型" align="center" prop="type" />
              <el-table-column label="费用项目" align="center" prop="businessName" />
              <el-table-column label="结算单位编号" align="center" prop="dealCompanyId" />
              <el-table-column label="结算单位名称" align="center" prop="dealCompanyName" />
              <el-table-column label="单据状态" align="center" prop="billStatus" />
              <el-table-column label="付款日期" align="center" prop="payDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.payDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="付款方式" align="center" prop="payMethod" />
              <el-table-column label="费用金额" align="center" prop="amount" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['finance:manage_fee:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['finance:manage_fee:remove']"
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

    <!-- 添加或修改管理费用对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="单据编码" prop="billCode">
                              <el-input v-model="form.billCode" placeholder="请输入单据编码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="业务日期" prop="businessDate">
                              <el-date-picker clearable
                                              v-model="form.businessDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择业务日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="费用项目" prop="businessName">
                              <el-input v-model="form.businessName" placeholder="请输入费用项目" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="结算单位编号" prop="dealCompanyId">
                              <el-input v-model="form.dealCompanyId" placeholder="请输入结算单位编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="结算单位名称" prop="dealCompanyName">
                              <el-input v-model="form.dealCompanyName" placeholder="请输入结算单位名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款日期" prop="payDate">
                              <el-date-picker clearable
                                              v-model="form.payDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择付款日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款方式" prop="payMethod">
                              <el-input v-model="form.payMethod" placeholder="请输入付款方式" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="费用金额" prop="amount">
                              <el-input v-model="form.amount" placeholder="请输入费用金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="备注" prop="remark">
                              <el-input v-model="form.remark" placeholder="请输入备注" />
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
  import { listManage_fee, getManage_fee, delManage_fee, addManage_fee, updateManage_fee } from "@/api/finance/manage_fee";

  export default {
    name: "Manage_fee",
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
        // 管理费用表格数据
        manage_feeList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 备注时间范围
        dateRangeBusinessDate: [],
        // 备注时间范围
        dateRangePayDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        billCode: null,
                        businessDate: null,
                        type: null,
                        businessName: null,
                        dealCompanyId: null,
                        dealCompanyName: null,
                        billStatus: null,
                        payDate: null,
                        payMethod: null,
                        amount: null,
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
      /** 查询管理费用列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeBusinessDate && '' != this.dateRangeBusinessDate) {
          this.queryParams.params["beginBusinessDate"] = this.dateRangeBusinessDate[0];
          this.queryParams.params["endBusinessDate"] = this.dateRangeBusinessDate[1];
        }
        if (null != this.dateRangePayDate && '' != this.dateRangePayDate) {
          this.queryParams.params["beginPayDate"] = this.dateRangePayDate[0];
          this.queryParams.params["endPayDate"] = this.dateRangePayDate[1];
        }
        listManage_fee(this.queryParams).then(response => {
          this.manage_feeList = response.rows;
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
                        billCode: null,
                        businessDate: null,
                        type: null,
                        businessName: null,
                        dealCompanyId: null,
                        dealCompanyName: null,
                        billStatus: null,
                        payDate: null,
                        payMethod: null,
                        amount: null,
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
        this.dateRangeBusinessDate = [];
        this.dateRangePayDate = [];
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
        this.title = "添加管理费用";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getManage_fee(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改管理费用";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateManage_fee(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addManage_fee(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除管理费用编号为"' + ids + '"的数据项？').then(function() {
          return delManage_fee(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('finance/manage_fee/export', {
      ...this.queryParams
    }, `manage_fee_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
