<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="审批单编号" prop="approvalId">
                    <el-input
                        v-model="queryParams.approvalId"
                        placeholder="请输入审批单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="审批单名称" prop="approvalName">
                    <el-input
                        v-model="queryParams.approvalName"
                        placeholder="请输入审批单名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="审批类型" prop="approvalType">
                    <el-input
                        v-model="queryParams.approvalType"
                        placeholder="请输入审批类型"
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
                  <el-form-item label="当前审批流程编号" prop="currentProcessId">
                    <el-input
                        v-model="queryParams.currentProcessId"
                        placeholder="请输入当前审批流程编号"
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
              <el-table-column label="审批单编号" align="center" prop="approvalId" />
              <el-table-column label="审批单名称" align="center" prop="approvalName" />
              <el-table-column label="审批类型" align="center" prop="approvalType" />
              <el-table-column label="审批内容" align="center" prop="content" />
              <el-table-column label="审批数据" align="center" prop="data" />
              <el-table-column label="审批状态" align="center" prop="status">
                <template slot-scope="scope">
                      <dict-tag :options="dict.type.beta_approval_status" :value="scope.row.status"/>
                </template>
              </el-table-column>
              <el-table-column label="申请人编号" align="center" prop="applierId" />
              <el-table-column label="申请人名称" align="center" prop="applierName" />
              <el-table-column label="当前审批流程编号" align="center" prop="currentProcessId" />
              <el-table-column label="当前审批人员编号" align="center" prop="currentApprovalPeopleId" />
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
                            <el-form-item label="审批单编号" prop="approvalId">
                              <el-input v-model="form.approvalId" placeholder="请输入审批单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="审批单名称" prop="approvalName">
                              <el-input v-model="form.approvalName" placeholder="请输入审批单名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="审批类型" prop="approvalType">
                              <el-input v-model="form.approvalType" placeholder="请输入审批类型" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="审批内容">
                              <editor v-model="form.content" :min-height="192"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="审批数据" prop="data">
                              <el-input v-model="form.data" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="审批状态" prop="status">
                              <el-select v-model="form.status" placeholder="请选择审批状态">
                                <el-option
                                    v-for="dict in dict.type.beta_approval_status"
                                    :key="dict.value"
                                    :label="dict.label"
                                    :value="dict.value"
                                ></el-option>
                              </el-select>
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
                            <el-form-item label="当前审批流程编号" prop="currentProcessId">
                              <el-input v-model="form.currentProcessId" placeholder="请输入当前审批流程编号" />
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
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        approvalId: null,
                        approvalName: null,
                        approvalType: null,
                        content: null,
                        data: null,
                        status: null,
                        applierId: null,
                        applierName: null,
                        currentProcessId: null,
                        currentApprovalPeopleId: null,
                        currentApprovalPeopleName: null,
                        preApprovalCount: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        approvalId: [
                    { required: true, message: "审批单编号不能为空", trigger: "blur" }
                  ],
                        approvalName: [
                    { required: true, message: "审批单名称不能为空", trigger: "blur" }
                  ],
                        approvalType: [
                    { required: true, message: "审批类型不能为空", trigger: "blur" }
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
                        approvalType: null,
                        content: null,
                        data: null,
                        status: null,
                        applierId: null,
                        applierName: null,
                        currentProcessId: null,
                        currentApprovalPeopleId: null,
                        currentApprovalPeopleName: null,
                        preApprovalCount: null,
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
        this.title = "添加审批单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getApproval_order(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改审批单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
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
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/approval_order/export', {
      ...this.queryParams
    }, `approval_order_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
