<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="收款账户" prop="account">
        <el-input
          v-model="queryParams.account"
          clearable
          placeholder="请输入收款账户"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="账户名称" prop="accountName">
        <el-input
          v-model="queryParams.accountName"
          clearable
          placeholder="请输入账户名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="账户全称" prop="fullName">
        <el-input
          v-model="queryParams.fullName"
          clearable
          placeholder="请输入账户全称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开户行" prop="openBank">
        <el-input
          v-model="queryParams.openBank"
          clearable
          placeholder="请输入开户行"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:receive_account:add']"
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
          v-hasPermi="['business:receive_account:edit']"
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
          v-hasPermi="['business:receive_account:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >删除
        </el-button>
      </el-col>
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--          type="warning"-->
      <!--          plain-->
      <!--          icon="el-icon-download"-->
      <!--          size="mini"-->
      <!--          @click="handleExport"-->
      <!--          v-hasPermi="['business:receive_account:export']"-->
      <!--        >导出</el-button>-->
      <!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="receive_accountList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="收款账户" prop="account"/>
      <el-table-column align="center" label="账户名称" prop="accountName"/>
      <el-table-column align="center" label="账户全称" prop="fullName"/>
      <el-table-column align="center" label="开户行" prop="openBank"/>
      <el-table-column align="center" label="当前金额" prop="amount"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:receive_account:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:receive_account:remove']"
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

    <!-- 添加或修改我司收款账户对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="75vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">

        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="收款账户" prop="account">
              <el-input v-model="form.account" placeholder="请输入收款账户"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="账户名称" prop="accountName">
              <el-input v-model="form.accountName" placeholder="请输入账户名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="账户全称" prop="fullName">
              <el-input v-model="form.fullName" placeholder="请输入账户全称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开户行" prop="openBank">
              <el-input v-model="form.openBank" placeholder="请输入开户行"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="当前金额" prop="amount">
              <el-input v-model="form.amount" :readonly="true" placeholder="请输入当前金额"/>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="备注">
          <editor v-model="form.remark" :min-height="192"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addReceive_account,
  delReceive_account,
  getReceive_account,
  listReceive_account,
  updateReceive_account
} from "@/api/business/receive_account";

export default {
  name: "Receive_account",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  data() {
    return {

      select: {
        input: false,
        query: false,
      },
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
      // 我司收款账户表格数据
      receive_accountList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        account: null,
        accountName: null,
        fullName: null,
        openBank: null,
        amount: null,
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
  methods: {
    /** 查询我司收款账户列表 */
    getList() {
      this.loading = true;
      listReceive_account(this.queryParams).then(response => {
        this.receive_accountList = response.rows;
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
        receiveAccountId: null,
        account: null,
        accountName: null,
        fullName: null,
        openBank: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        amount: null,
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
      this.ids = selection.map(item => item.receiveAccountId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加我司收款账户";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const receiveAccountId = row.receiveAccountId || this.ids
      getReceive_account(receiveAccountId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改我司收款账户";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.receiveAccountId != null) {
            updateReceive_account(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addReceive_account(this.form).then(response => {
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
      const receiveAccountIds = row.receiveAccountId || this.ids;
      this.$modal.confirm('是否确认删除我司收款账户编号为"' + receiveAccountIds + '"的数据项？').then(function () {
        return delReceive_account(receiveAccountIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/receive_account/export', {
        ...this.queryParams
      }, `receive_account_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
