<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="审批配置编号" prop="approvalId">
                    <el-input
                        v-model="queryParams.approvalId"
                        placeholder="请输入审批配置编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="审批配置名称" prop="approvalName">
                    <el-input
                        v-model="queryParams.approvalName"
                        placeholder="请输入审批配置名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="审核单编号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入审核单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="审批状态" prop="status">
                    <el-select v-model="queryParams.status" placeholder="请选择审批状态" clearable>
                      <el-option
                          v-for="dict in dict.type.beta_approval_status"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="申请人编号" prop="applierId">
                    <el-input
                        v-model="queryParams.applierId"
                        placeholder="请输入申请人编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="申请人名称" prop="applierName">
                    <el-input
                        v-model="queryParams.applierName"
                        placeholder="请输入申请人名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="申请时间">
                    <el-date-picker
                        v-model="dateRangeApplyTime"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="当前审批流程编号" prop="currentProcessId">
                    <el-input
                        v-model="queryParams.currentProcessId"
                        placeholder="请输入当前审批流程编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="当前审批流程名称" prop="currentProcessName">
                    <el-input
                        v-model="queryParams.currentProcessName"
                        placeholder="请输入当前审批流程名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="当前审批人员编号" prop="currentApprovalPeopleId">
                    <el-input
                        v-model="queryParams.currentApprovalPeopleId"
                        placeholder="请输入当前审批人员编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="当前审批人员名称" prop="currentApprovalPeopleName">
                    <el-input
                        v-model="queryParams.currentApprovalPeopleName"
                        placeholder="请输入当前审批人员名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="待审批人数" prop="preApprovalCount">
                    <el-input
                        v-model="queryParams.preApprovalCount"
                        placeholder="请输入待审批人数"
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
            v-hasPermi="['business:approval_order:add']"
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
            v-hasPermi="['business:approval_order:edit']"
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
            v-hasPermi="['business:approval_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:approval_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="approval_orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="审批配置名称" align="center" prop="approvalName" />
              <el-table-column label="审核单编号" align="center" prop="code" />
              <el-table-column label="审批内容" align="center" prop="content" />
              <el-table-column label="审批数据" align="center" prop="data" />
              <el-table-column label="审批状态" align="center" prop="status">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_approval_status" :value="scope.row.status"/>
                </template>
              </el-table-column>
              <el-table-column label="申请人名称" align="center" prop="applierName" />
              <el-table-column label="申请时间" align="center" prop="applyTime" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.applyTime, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="当前审批流程名称" align="center" prop="currentProcessName" />
              <el-table-column label="当前审批人员名称" align="center" prop="currentApprovalPeopleName" />
              <el-table-column label="待审批人数" align="center" prop="preApprovalCount" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:approval_order:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:approval_order:remove']"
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

    <!-- 添加或修改审批单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="审批配置编号" prop="approvalId">
                              <el-input v-model="form.approvalId" placeholder="请输入审批配置编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="审批配置名称" prop="approvalName">
                              <el-input v-model="form.approvalName" placeholder="请输入审批配置名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="审核单编号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入审核单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="审批内容" prop="content">
                              <el-input v-model="form.content" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="审批数据" prop="data">
                              <el-input v-model="form.data" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="申请人编号" prop="applierId">
                              <el-input v-model="form.applierId" placeholder="请输入申请人编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="申请人名称" prop="applierName">
                              <el-input v-model="form.applierName" placeholder="请输入申请人名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="申请时间" prop="applyTime">
                              <el-date-picker clearable
                                              v-model="form.applyTime"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择申请时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="当前审批流程编号" prop="currentProcessId">
                              <el-input v-model="form.currentProcessId" placeholder="请输入当前审批流程编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="当前审批流程名称" prop="currentProcessName">
                              <el-input v-model="form.currentProcessName" placeholder="请输入当前审批流程名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="当前审批人员编号" prop="currentApprovalPeopleId">
                              <el-input v-model="form.currentApprovalPeopleId" placeholder="请输入当前审批人员编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="当前审批人员名称" prop="currentApprovalPeopleName">
                              <el-input v-model="form.currentApprovalPeopleName" placeholder="请输入当前审批人员名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="待审批人数" prop="preApprovalCount">
                              <el-input v-model="form.preApprovalCount" placeholder="请输入待审批人数" />
                            </el-form-item>
                          </el-col>
        </el-row>
            <el-divider content-position="center">审批单流程信息</el-divider>
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddBsApprovalOrderProcess">添加</el-button>
              </el-col>
              <el-col :span="1.5">
                <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteBsApprovalOrderProcess">删除</el-button>
              </el-col>
            </el-row>
            <el-table :data="bsApprovalOrderProcessList" :row-class-name="rowBsApprovalOrderProcessIndex" @selection-change="handleBsApprovalOrderProcessSelectionChange" ref="bsApprovalOrderProcess">
              <el-table-column type="selection" width="50" align="center" />
              <el-table-column label="序号" align="center" prop="index" width="50"/>
                      <el-table-column label="审批步骤编号" prop="stepId" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.stepId" placeholder="请输入审批步骤编号" />
                        </template>
                      </el-table-column>
                      <el-table-column label="步骤名称" prop="name" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.name" placeholder="请输入步骤名称" />
                        </template>
                      </el-table-column>
                      <el-table-column label="审批金额" prop="amount" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.amount" placeholder="请输入审批金额" />
                        </template>
                      </el-table-column>
                      <el-table-column label="审批人员编号" prop="approvalPeopleId" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.approvalPeopleId" placeholder="请输入审批人员编号" />
                        </template>
                      </el-table-column>
                      <el-table-column label="审批人员名称" prop="approvalPeopleName" width="150">
                        <template slot-scope="scope">
                          <el-input v-model="scope.row.approvalPeopleName" placeholder="请输入审批人员名称" />
                        </template>
                      </el-table-column>
                      <el-table-column label="审批状态" prop="status" width="150">
                        <template slot-scope="scope">
                          <el-select v-model="scope.row.status" placeholder="请选择审批状态">
                            <el-option label="请选择字典生成" value="" />
                          </el-select>
                        </template>
                      </el-table-column>
                      <el-table-column label="审批时间" prop="approvalDate" width="240">
                        <template slot-scope="scope">
                          <el-date-picker clearable v-model="scope.row.approvalDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择审批时间" />
                        </template>
                      </el-table-column>
            </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listApproval_order, getApproval_order, delApproval_order, addApproval_order, updateApproval_order } from "@/api/business/approval_order";

  export default {
    name: "Approval_order",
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
        dicts: ['beta_approval_status'],
    data() {
      return {
        selection: [],
        // 遮罩层
        loading: true,
        // 选中数组
        ids: [],
        // 子表选中数据
        checkedBsApprovalOrderProcess: [],
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
        // 显示搜索条件
        showSearch: true,
        // 总条数
        total: 0,
        // 审批单表格数据
        approval_orderList: [],
        // 审批单流程表格数据
        bsApprovalOrderProcessList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 更新时间时间范围
        dateRangeApplyTime: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        approvalId: null,
                        approvalName: null,
                        code: null,
                        status: null,
                        applierId: null,
                        applierName: null,
                        applyTime: null,
                        currentProcessId: null,
                        currentProcessName: null,
                        currentApprovalPeopleId: null,
                        currentApprovalPeopleName: null,
                        preApprovalCount: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        approvalId: [
                    { required: true, message: "审批配置编号不能为空", trigger: "blur" }
                  ],
                        approvalName: [
                    { required: true, message: "审批配置名称不能为空", trigger: "blur" }
                  ],
                        content: [
                    { required: true, message: "审批内容不能为空", trigger: "blur" }
                  ],
                        status: [
                    { required: true, message: "审批状态不能为空", trigger: "change" }
                  ],
                        applierId: [
                    { required: true, message: "申请人编号不能为空", trigger: "blur" }
                  ],
                        applierName: [
                    { required: true, message: "申请人名称不能为空", trigger: "blur" }
                  ],
                        currentProcessId: [
                    { required: true, message: "当前审批流程编号不能为空", trigger: "blur" }
                  ],
                        currentApprovalPeopleId: [
                    { required: true, message: "当前审批人员编号不能为空", trigger: "blur" }
                  ],
                        currentApprovalPeopleName: [
                    { required: true, message: "当前审批人员名称不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询审批单列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeApplyTime && '' != this.dateRangeApplyTime) {
          this.queryParams.params["beginApplyTime"] = this.dateRangeApplyTime[0];
          this.queryParams.params["endApplyTime"] = this.dateRangeApplyTime[1];
        }
        listApproval_order(this.queryParams).then(response => {
          this.approval_orderList = response.rows;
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
                        approvalId: null,
                        approvalName: null,
                        code: null,
                        content: null,
                        data: null,
                        status: null,
                        applierId: null,
                        applierName: null,
                        applyTime: null,
                        currentProcessId: null,
                        currentProcessName: null,
                        currentApprovalPeopleId: null,
                        currentApprovalPeopleName: null,
                        preApprovalCount: null,
                        delFlag: null,
                        createBy: null,
                        createTime: null,
                        updateBy: null,
                        updateTime: null
        };
            this.bsApprovalOrderProcessList = [];
        this.resetForm("form");
      },
      /** 搜索按钮操作 */
      handleQuery() {
        this.queryParams.pageNum = 1;
        this.getList();
      },
      /** 重置按钮操作 */
      resetQuery() {
        this.dateRangeApplyTime = [];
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
        this.title = "添加审批单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getApproval_order(id).then(response => {
          this.form = response.data;
          this.bsApprovalOrderProcessList = response.data.bsApprovalOrderProcessList;
          this.open = true;
          this.title = "修改审批单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            this.form.bsApprovalOrderProcessList = this.bsApprovalOrderProcessList;
            if (this.form.id != null) {
              updateApproval_order(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addApproval_order(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除审批单编号为"' + ids + '"的数据项？').then(function() {
          return delApproval_order(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 审批单流程序号 */
  rowBsApprovalOrderProcessIndex({ row, rowIndex }) {
    row.index = rowIndex + 1;
  },
  /** 审批单流程添加按钮操作 */
  handleAddBsApprovalOrderProcess() {
    let obj = {};
    obj.stepId = "";
    obj.name = "";
    obj.amount = "";
    obj.approvalPeopleId = "";
    obj.approvalPeopleName = "";
    obj.status = "";
    obj.approvalDate = "";
    this.bsApprovalOrderProcessList.push(obj);
  },
  /** 审批单流程删除按钮操作 */
  handleDeleteBsApprovalOrderProcess() {
    if (this.checkedBsApprovalOrderProcess.length == 0) {
      this.$modal.msgError("请先选择要删除的审批单流程数据");
    } else {
      const bsApprovalOrderProcessList = this.bsApprovalOrderProcessList;
      const checkedBsApprovalOrderProcess = this.checkedBsApprovalOrderProcess;
      this.bsApprovalOrderProcessList = bsApprovalOrderProcessList.filter(function(item) {
        return checkedBsApprovalOrderProcess.indexOf(item.index) == -1
      });
    }
  },
  /** 复选框选中数据 */
  handleBsApprovalOrderProcessSelectionChange(selection) {
    this.checkedBsApprovalOrderProcess = selection.map(item => item.index)
  },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/approval_order/export', {
      ...this.queryParams
    }, `approval_order_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
