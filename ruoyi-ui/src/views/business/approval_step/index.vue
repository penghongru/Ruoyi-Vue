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
                  <el-form-item label="步骤名称" prop="name">
                    <el-input
                        v-model="queryParams.name"
                        placeholder="请输入步骤名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="审批金额" prop="amount">
                    <el-input
                        v-model="queryParams.amount"
                        placeholder="请输入审批金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="审批人员编号" prop="approvalPeopleId">
                    <el-input
                        v-model="queryParams.approvalPeopleId"
                        placeholder="请输入审批人员编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="审批人员名称" prop="approvalPeopleName">
                    <el-input
                        v-model="queryParams.approvalPeopleName"
                        placeholder="请输入审批人员名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="排序" prop="sortWeight">
                    <el-input
                        v-model="queryParams.sortWeight"
                        placeholder="请输入排序"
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
            v-hasPermi="['business:approval_step:add']"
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
            v-hasPermi="['business:approval_step:edit']"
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
            v-hasPermi="['business:approval_step:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:approval_step:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="approval_stepList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="审批配置编号" align="center" prop="approvalId" />
              <el-table-column label="步骤名称" align="center" prop="name" />
              <el-table-column label="审批金额" align="center" prop="amount" />
              <el-table-column label="审批人员编号" align="center" prop="approvalPeopleId" />
              <el-table-column label="审批人员名称" align="center" prop="approvalPeopleName" />
              <el-table-column label="排序" align="center" prop="sortWeight" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:approval_step:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:approval_step:remove']"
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

    <!-- 添加或修改审批配置步骤对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="审批配置编号" prop="approvalId">
                              <el-input v-model="form.approvalId" placeholder="请输入审批配置编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="步骤名称" prop="name">
                              <el-input v-model="form.name" placeholder="请输入步骤名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="审批金额" prop="amount">
                              <el-input v-model="form.amount" placeholder="请输入审批金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="审批人员编号" prop="approvalPeopleId">
                              <el-input v-model="form.approvalPeopleId" placeholder="请输入审批人员编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="审批人员名称" prop="approvalPeopleName">
                              <el-input v-model="form.approvalPeopleName" placeholder="请输入审批人员名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="排序" prop="sortWeight">
                              <el-input v-model="form.sortWeight" placeholder="请输入排序" />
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
  import { listApproval_step, getApproval_step, delApproval_step, addApproval_step, updateApproval_step } from "@/api/business/approval_step";

  export default {
    name: "Approval_step",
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
        // 审批配置步骤表格数据
        approval_stepList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        approvalId: null,
                        name: null,
                        amount: null,
                        approvalPeopleId: null,
                        approvalPeopleName: null,
                        sortWeight: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        approvalId: [
                    { required: true, message: "审批配置编号不能为空", trigger: "blur" }
                  ],
                        name: [
                    { required: true, message: "步骤名称不能为空", trigger: "blur" }
                  ],
                        amount: [
                    { required: true, message: "审批金额不能为空", trigger: "blur" }
                  ],
                        approvalPeopleId: [
                    { required: true, message: "审批人员编号不能为空", trigger: "blur" }
                  ],
                        approvalPeopleName: [
                    { required: true, message: "审批人员名称不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询审批配置步骤列表 */
      getList() {
        this.loading = true;
        listApproval_step(this.queryParams).then(response => {
          this.approval_stepList = response.rows;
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
                        name: null,
                        amount: null,
                        approvalPeopleId: null,
                        approvalPeopleName: null,
                        sortWeight: null,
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
        this.title = "添加审批配置步骤";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getApproval_step(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改审批配置步骤";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateApproval_step(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addApproval_step(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除审批配置步骤编号为"' + ids + '"的数据项？').then(function() {
          return delApproval_step(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/approval_step/export', {
      ...this.queryParams
    }, `approval_step_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
