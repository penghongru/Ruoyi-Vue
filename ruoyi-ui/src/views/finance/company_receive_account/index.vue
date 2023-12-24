<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="全称" prop="totalName">
        <el-input
          v-model="queryParams.totalName"
          placeholder="请输入全称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="账户" prop="account">
        <el-input
          v-model="queryParams.account"
          placeholder="请输入账户"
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
          v-hasPermi="['finance:company_receive_account:add']"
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
          v-hasPermi="['finance:company_receive_account:edit']"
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
          v-hasPermi="['finance:company_receive_account:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['finance:company_receive_account:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="company_receive_accountList" @row-click="handleInfoDisplay" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="名称" align="center" prop="name" />
      <el-table-column label="全称" align="center" prop="totalName" />
      <el-table-column label="账户" align="center" prop="account" />
      <el-table-column label="开户行" align="center" prop="openBank" />
      <el-table-column label="余额" align="center" prop="balance" >
        <template slot-scope="scope">
        <el-tag type="success">{{scope.row.balance}}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />


    <!-- 我司收款账户信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="我司收款账户信息" :column="4"  border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleDetail(form)">流水</el-button>
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="名称">
          {{form.name}}
        </el-descriptions-item>
        <el-descriptions-item label="全称">
          {{form.totalName}}
        </el-descriptions-item>
        <el-descriptions-item label="账户">
          {{form.account}}
        </el-descriptions-item>
        <el-descriptions-item label="开户行">
          {{form.openBank}}
        </el-descriptions-item>
        <el-descriptions-item label="备注">
          {{form.remark}}
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改我司收款账户对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入名称" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="全称" prop="totalName">
              <el-input v-model="form.totalName" placeholder="请输入全称" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="账户" prop="account">
              <el-input v-model="form.account" placeholder="请输入账户" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开户行" prop="openBank">
              <el-input v-model="form.openBank" placeholder="请输入开户行" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="账户流水" :visible.sync="detailDisplay.open" width="30vw" append-to-body>
      <div>
        <el-timeline>
          <template v-for="detail in detailDisplay.detailList">
            <el-timeline-item :timestamp="detail.createTime" placement="top">
              <el-card>
                <h4 style="font-weight: bold">{{ detail.receiveTitle }}</h4>
                <el-descriptions :column="2">
                  <el-descriptions-item label="付款金额">
                    <div style="color: #C03639">{{detail.payment}}</div>
                  </el-descriptions-item>
                  <el-descriptions-item label="收款金额">
                    <div style="color: #1ab394">{{detail.receive}}</div>
                  </el-descriptions-item>
                  <el-descriptions-item label="备注">
                    {{detail.remark}}
                  </el-descriptions-item>
                </el-descriptions>
              </el-card>
            </el-timeline-item>
          </template>
        </el-timeline>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listCompany_receive_account, getCompany_receive_account, delCompany_receive_account, addCompany_receive_account, updateCompany_receive_account } from "@/api/finance/company_receive_account";
import {listAccount_detail} from "@/api/finance/account_detail";

export default {
  props: {
    name: null,
    totalName: null,
    account: null,
    openBank: null,
  },
  watch: {
    name: {
      handler(newValue) {
        this.queryParams.name = newValue;
        this.getList();
      }
    },
    totalName: {
      handler(newValue) {
        this.queryParams.totalName = newValue;
        this.getList();
      }
    },
    account: {
      handler(newValue) {
        this.queryParams.account = newValue;
        this.getList();
      }
    },
    openBank: {
      handler(newValue) {
        this.queryParams.openBank = newValue;
        this.getList();
      }
    },
  },
  name: "Company_receive_account-table",
  data() {
    return {
      detailDisplay: {
        open: false,
        detailList: [],
      },
      // 信息弹窗
      infoDisplay: {
        open: false,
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
      company_receive_accountList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: this.name,
        totalName: this.totalName,
        account: this.account,
        openBank: this.openBank,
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
    /** 查询我司收款账户列表 */
    getList() {
      this.loading = true;
      listCompany_receive_account(this.queryParams).then(response => {
        this.company_receive_accountList = response.rows;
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
        id: this.id,
        name: this.name,
        totalName: this.totalName,
        account: this.account,
        openBank: this.openBank,
        remark: this.remark,
        createBy: this.createBy,
        createTime: this.createTime,
        updateBy: this.updateBy,
        updateTime: this.updateTime,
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
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加我司收款账户";
    },
    /** 行点击按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getCompany_receive_account(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改我司收款账户";
    },
    handleDetail(row) {
      listAccount_detail({
        pageNum: 1,
        pageSize: 1000,
        accountId:row.id
      }).then(res => {
        this.detailDisplay.detailList = res.rows;
        this.detailDisplay.open = true;
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCompany_receive_account(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              getCompany_receive_account(this.form.id).then(response => {
                this.form = response.data;
              });
            });
          } else {
            addCompany_receive_account(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除我司收款账户编号为"' + ids + '"的数据项？').then(function() {
        return delCompany_receive_account(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('finance/company_receive_account/export', {
        ...this.queryParams
      }, `company_receive_account_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
