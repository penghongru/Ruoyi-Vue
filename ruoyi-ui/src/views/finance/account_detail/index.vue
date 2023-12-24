<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="账户" prop="accountId">
        <receive-account-select v-model="queryParams.accountId"/>
      </el-form-item>
      <el-form-item label="付款单" prop="paymentId">
        <payment-bill-select v-model="queryParams.paymentId"/>
      </el-form-item>
      <el-form-item label="收款单" prop="receiveId">
        <receive-bill-select v-model="queryParams.receiveId"/>
      </el-form-item>
      <el-form-item label="明细说明" prop="receiveTitle">
        <el-input
          v-model="queryParams.receiveTitle"
          placeholder="请输入明细说明"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款金额" prop="receive">
        <el-input
          v-model="queryParams.receive"
          placeholder="请输入收款金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="付款金额" prop="payment">
        <el-input
          v-model="queryParams.payment"
          placeholder="请输入付款金额"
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
          v-hasPermi="['finance:account_detail:add']"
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
          v-hasPermi="['finance:account_detail:edit']"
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
          v-hasPermi="['finance:account_detail:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['finance:account_detail:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="account_detailList" @row-click="handleInfoDisplay" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="账户" align="center" prop="accountInfo.name" />
      <el-table-column label="账号" align="center" prop="accountInfo.account" />
      <el-table-column label="付款单" align="center" prop="paymentBillInfo.sourceNum" />
      <el-table-column label="收款单" align="center" prop="receiveBillInfo.sourceNum" />
      <el-table-column label="明细说明" align="center" prop="receiveTitle" />
      <el-table-column label="收款金额" align="center" prop="receive" />
      <el-table-column label="付款金额" align="center" prop="payment" />
      <el-table-column label="备注" align="center" prop="remark" />
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />


    <!-- 账户明细信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="账户明细信息" :column="4"  border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="账户名称">
          {{checkParam(form.accountInfo) ? '' : form.accountInfo.name}}
        </el-descriptions-item>
        <el-descriptions-item label="账号">
          {{checkParam(form.accountInfo) ? '' : form.accountInfo.account}}
        </el-descriptions-item>
        <el-descriptions-item label="付款单">
          {{checkParam(form.paymentBillInfo) ? '' : form.paymentBillInfo.sourceNum}}
        </el-descriptions-item>
        <el-descriptions-item label="收款单">
          {{checkParam(form.receiveBillInfo) ? '' : form.receiveBillInfo.sourceNum}}
        </el-descriptions-item>
        <el-descriptions-item label="明细说明">
          {{form.receiveTitle}}
        </el-descriptions-item>
        <el-descriptions-item label="收款金额">
          {{form.receive}}
        </el-descriptions-item>
        <el-descriptions-item label="付款金额">
          {{form.payment}}
        </el-descriptions-item>
        <el-descriptions-item label="备注">
          {{form.remark}}
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改账户明细对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="账户" prop="accountId">
              <receive-account-select v-model="form.accountId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款单" prop="paymentId">
              <payment-bill-select v-model="form.paymentId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收款单" prop="receiveId">
              <receive-bill-select v-model="form.receiveId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="明细说明" prop="receiveTitle">
              <el-input v-model="form.receiveTitle" placeholder="请输入明细说明" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="收款金额" prop="receive">
              <el-input v-model="form.receive" placeholder="请输入收款金额" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款金额" prop="payment">
              <el-input v-model="form.payment" placeholder="请输入付款金额" />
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
import { listAccount_detail, getAccount_detail, delAccount_detail, addAccount_detail, updateAccount_detail } from "@/api/finance/account_detail";
import ReceiveAccountSelect from "@/components/ReceiveAccount/ReceiveAccountSelect.vue";
import PaymentBillSelect from "@/components/PaymentBill/PaymentBillSelect.vue";
import {checkParam} from "../../../utils/ruoyi";
import ReceiveBillSelect from "@/components/ReceiveBill/ReceiveBillSelect.vue";

export default {
  components: {ReceiveBillSelect, PaymentBillSelect, ReceiveAccountSelect},
  props: {
    accountId: null,
    paymentId: null,
    receiveId: null,
    receiveTitle: null,
    receive: null,
    payment: null,
  },
  watch: {
    accountId: {
      handler(newValue) {
        this.queryParams.accountId = newValue;
        this.getList();
      }
    },
    paymentId: {
      handler(newValue) {
        this.queryParams.paymentId = newValue;
        this.getList();
      }
    },
    receiveId: {
      handler(newValue) {
        this.queryParams.receiveId = newValue;
        this.getList();
      }
    },
    receiveTitle: {
      handler(newValue) {
        this.queryParams.receiveTitle = newValue;
        this.getList();
      }
    },
    receive: {
      handler(newValue) {
        this.queryParams.receive = newValue;
        this.getList();
      }
    },
    payment: {
      handler(newValue) {
        this.queryParams.payment = newValue;
        this.getList();
      }
    },
  },
  name: "Account_detail-table",
  data() {
    return {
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
        accountId: this.accountId,
        paymentId: this.paymentId,
        receiveId: this.receiveId,
        receiveTitle: this.receiveTitle,
        receive: this.receive,
        payment: this.payment,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        accountId: [
          { required: true, message: "账户id不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    checkParam,
    /** 查询账户明细列表 */
    getList() {
      this.loading = true;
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
        id: this.id,
        accountId: this.accountId,
        paymentId: this.paymentId,
        receiveId: this.receiveId,
        receiveTitle: this.receiveTitle,
        receive: this.receive,
        payment: this.payment,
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
      this.title = "添加账户明细";
    },
    /** 行点击按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getAccount_detail(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改账户明细";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateAccount_detail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              getAccount_detail(this.form.id).then(response => {
                this.form = response.data;
              });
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
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除账户明细编号为"' + ids + '"的数据项？').then(function() {
        return delAccount_detail(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('finance/account_detail/export', {
        ...this.queryParams
      }, `account_detail_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
