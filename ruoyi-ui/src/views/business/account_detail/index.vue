<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="100px" size="small"
             v-if="QueryButtonStatus==='1'"
    >
      <el-form-item label="付款账户" prop="paymentAccount">
        <el-input
          v-model="queryParams.paymentAccount"
          clearable
          placeholder="请输入付款账户"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="付款账户名称" prop="paymentName">
        <el-input
          v-model="queryParams.paymentName"
          clearable
          placeholder="请输入付款账户名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款账户" prop="receiveAccount">
        <el-input
          v-model="queryParams.receiveAccount"
          clearable
          placeholder="请输入收款账户"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款账户名称" prop="receiveName">
        <el-input
          v-model="queryParams.receiveName"
          clearable
          placeholder="请输入收款账户名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="创建时间" prop="createTime">
        <el-date-picker v-model="queryParams.createTime"
                        clearable
                        placeholder="请选择创建日期"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8" v-if="ModifyButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:account_detail:add']"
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
          v-hasPermi="['business:account_detail:edit']"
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
          v-hasPermi="['business:account_detail:remove']"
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
      <!--          v-hasPermi="['business:account_detail:export']"-->
      <!--        >导出</el-button>-->
      <!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="account_detailList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="付款账户" prop="paymentAccount"/>
      <el-table-column align="center" label="付款账户名称" prop="paymentName"/>
      <el-table-column align="center" label="收款账户" prop="receiveAccount"/>
      <el-table-column align="center" label="收款账户名称" prop="receiveName"/>
      <el-table-column align="center" label="流水类型" prop="detailType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_detail_type" :value="scope.row.detailType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="金额/单位￥" prop="amount"/>
      <el-table-column align="center" label="当前账户余额" prop="currentBalance"/>
      <el-table-column align="center" label="创建日期" prop="createTime" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作"
                       v-if="ControlsButtonStatus==='1'">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:account_detail:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:account_detail:remove']"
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

    <!-- 添加或修改账户明细对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="75vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="付款账户" prop="paymentAccount">
              <el-input v-model="form.paymentAccount" placeholder="请输入付款账户"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款账户名称" prop="paymentName">
              <el-input v-model="form.paymentName" placeholder="请输入付款账户名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收款账户" prop="receiveAccount">
              <el-input v-model="form.receiveAccount" placeholder="请输入收款账户"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收款账户名称" prop="receiveName">
              <el-input v-model="form.receiveName" placeholder="请输入收款账户名称"/>
            </el-form-item>
          </el-col>

        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="流水类型" prop="detailType">
              <el-select v-model="form.detailType" clearable>
                <el-option
                  v-for="dict in dict.type.	jiayuhua_detail_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="金额/￥" prop="amount" class="moneyStyle">
              <el-input v-model="form.amount" placeholder="请输入金额"/>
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
  addAccount_detail,
  delAccount_detail,
  getAccount_detail,
  listAccount_detail,
  updateAccount_detail
} from "@/api/business/account_detail";

export default {
  name: "Account_detail",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    // 操作按钮状态 0/隐藏, 1/显示
    ControlsButtonStatus: {
      type: String,
      default: '1',
    },
    //增加按钮状态 0/隐藏, 1/显示
    AddButtonStatus: {
      type: String,
      default: '0',
    },
    //修改按钮状态 0/隐藏, 1/显示
    ModifyButtonStatus: {
      type: String,
      default: '1',
    },
    //查询按钮状态 0/隐藏, 1/显示
    QueryButtonStatus: {
      type: String,
      default: '1',
    },

    //是否是原始页面数据 0/否, 1/是
    originalPage: {
      type: String,
      default: '1'
    },

    accountDetailDate: Array,
  },
  dicts: ['jiayuhua_detail_type'],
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
      // 账户明细表格数据
      account_detailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        paymentAccount: null,
        currentBalance: null,
        createTime: null,
        paymentName: null,
        receiveAccount: null,
        receiveName: null,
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
    /** 查询账户明细列表 */
    getList() {
      this.loading = true;
      if (null != this.queryParams.createTime && '' != this.queryParams.createTime) {
        this.queryParams["createTime"] = this.queryParams.createTime;

      }
      listAccount_detail(this.queryParams).then(response => {
        this.account_detailList = response.rows;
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
        accountDetailId: null,
        paymentAccount: null,
        paymentName: null,
        receiveAccount: null,
        receiveName: null,
        currentBalance: null,
        amount: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,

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
      this.ids = selection.map(item => item.accountDetailId)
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
      this.title = "添加账户明细";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const accountDetailId = row.accountDetailId || this.ids
      getAccount_detail(accountDetailId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改账户明细";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.accountDetailId != null) {
            updateAccount_detail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addAccount_detail(this.form).then(response => {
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
      const accountDetailIds = row.accountDetailId || this.ids;
      this.$modal.confirm('是否确认删除账户明细编号为"' + accountDetailIds + '"的数据项？').then(function () {
        return delAccount_detail(accountDetailIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/account_detail/export', {
        ...this.queryParams
      }, `account_detail_${new Date().getTime()}.xlsx`)
    },
    isMoney(data) {
      return data ? true : false
    },
  }
};
</script>
<!--<style lang="css" scoped>-->
<!--// 金额样式-->
<!--.moneyStyle {-->
<!--  el-input::before {-->
<!--    content: "￥";-->
<!--    position: absolute;-->
<!--    left: 5px;-->
<!--    top: 0;-->
<!--    color: #000000;-->
<!--    font-size: 14px;-->
<!--  }-->

<!--}-->
<!--</style>-->
