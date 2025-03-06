<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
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
                  <el-form-item label="收款单号" prop="receiveOrderCode">
                    <el-input
                        v-model="queryParams.receiveOrderCode"
                        placeholder="请输入收款单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="收款金额" prop="receiveAmount">
                    <el-input
                        v-model="queryParams.receiveAmount"
                        placeholder="请输入收款金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="付款人" prop="payer">
                    <el-input
                        v-model="queryParams.payer"
                        placeholder="请输入付款人"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="付款账户" prop="payAccount">
                    <el-input
                        v-model="queryParams.payAccount"
                        placeholder="请输入付款账户"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="收款项目" prop="receiveProject">
                    <el-input
                        v-model="queryParams.receiveProject"
                        placeholder="请输入收款项目"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="付款金额" prop="payAmount">
                    <el-input
                        v-model="queryParams.payAmount"
                        placeholder="请输入付款金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="对方收款人名称" prop="targetReceiverName">
                    <el-input
                        v-model="queryParams.targetReceiverName"
                        placeholder="请输入对方收款人名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="对方收款账户" prop="targetReceiveAccount">
                    <el-input
                        v-model="queryParams.targetReceiveAccount"
                        placeholder="请输入对方收款账户"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="对方收款银行" prop="targetReceiveBank">
                    <el-input
                        v-model="queryParams.targetReceiveBank"
                        placeholder="请输入对方收款银行"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="账户编号" prop="bankAccountId">
                    <el-input
                        v-model="queryParams.bankAccountId"
                        placeholder="请输入账户编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="账户名称" prop="bankAccountName">
                    <el-input
                        v-model="queryParams.bankAccountName"
                        placeholder="请输入账户名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="账户卡号" prop="bankAccount">
                    <el-input
                        v-model="queryParams.bankAccount"
                        placeholder="请输入账户卡号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="账户余额" prop="bankBalance">
                    <el-input
                        v-model="queryParams.bankBalance"
                        placeholder="请输入账户余额"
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
            v-hasPermi="['finance:payment_flow:add']"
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
            v-hasPermi="['finance:payment_flow:edit']"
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
            v-hasPermi="['finance:payment_flow:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['finance:payment_flow:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="payment_flowList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="业务日期" align="center" prop="businessDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.businessDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="收款单号" align="center" prop="receiveOrderCode" />
              <el-table-column label="收款金额" align="center" prop="receiveAmount" />
              <el-table-column label="付款人" align="center" prop="payer" />
              <el-table-column label="付款账户" align="center" prop="payAccount" />
              <el-table-column label="收款类型" align="center" prop="receiveType" />
              <el-table-column label="收款项目" align="center" prop="receiveProject" />
              <el-table-column label="付款金额" align="center" prop="payAmount" />
              <el-table-column label="对方收款人名称" align="center" prop="targetReceiverName" />
              <el-table-column label="对方收款账户" align="center" prop="targetReceiveAccount" />
              <el-table-column label="对方收款银行" align="center" prop="targetReceiveBank" />
              <el-table-column label="付款类型" align="center" prop="payType" />
              <el-table-column label="账户编号" align="center" prop="bankAccountId" />
              <el-table-column label="账户名称" align="center" prop="bankAccountName" />
              <el-table-column label="账户卡号" align="center" prop="bankAccount" />
              <el-table-column label="账户余额" align="center" prop="bankBalance" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['finance:payment_flow:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['finance:payment_flow:remove']"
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

    <!-- 添加或修改收付流水对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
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
                            <el-form-item label="收款单号" prop="receiveOrderCode">
                              <el-input v-model="form.receiveOrderCode" placeholder="请输入收款单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="收款金额" prop="receiveAmount">
                              <el-input v-model="form.receiveAmount" placeholder="请输入收款金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款人" prop="payer">
                              <el-input v-model="form.payer" placeholder="请输入付款人" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款账户" prop="payAccount">
                              <el-input v-model="form.payAccount" placeholder="请输入付款账户" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="收款项目" prop="receiveProject">
                              <el-input v-model="form.receiveProject" placeholder="请输入收款项目" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款金额" prop="payAmount">
                              <el-input v-model="form.payAmount" placeholder="请输入付款金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="对方收款人名称" prop="targetReceiverName">
                              <el-input v-model="form.targetReceiverName" placeholder="请输入对方收款人名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="对方收款账户" prop="targetReceiveAccount">
                              <el-input v-model="form.targetReceiveAccount" placeholder="请输入对方收款账户" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="对方收款银行" prop="targetReceiveBank">
                              <el-input v-model="form.targetReceiveBank" placeholder="请输入对方收款银行" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="账户编号" prop="bankAccountId">
                              <el-input v-model="form.bankAccountId" placeholder="请输入账户编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="账户名称" prop="bankAccountName">
                              <el-input v-model="form.bankAccountName" placeholder="请输入账户名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="账户卡号" prop="bankAccount">
                              <el-input v-model="form.bankAccount" placeholder="请输入账户卡号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="账户余额" prop="bankBalance">
                              <el-input v-model="form.bankBalance" placeholder="请输入账户余额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="备注" prop="remark">
                              <el-input v-model="form.remark" placeholder="请输入备注" />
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
  import { listPayment_flow, getPayment_flow, delPayment_flow, addPayment_flow, updatePayment_flow } from "@/api/finance/payment_flow";

  export default {
    name: "Payment_flow",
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
        // 收付流水表格数据
        payment_flowList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeBusinessDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        businessDate: null,
                        receiveOrderCode: null,
                        receiveAmount: null,
                        payer: null,
                        payAccount: null,
                        receiveType: null,
                        receiveProject: null,
                        payAmount: null,
                        targetReceiverName: null,
                        targetReceiveAccount: null,
                        targetReceiveBank: null,
                        payType: null,
                        bankAccountId: null,
                        bankAccountName: null,
                        bankAccount: null,
                        bankBalance: null,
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
      /** 查询收付流水列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeBusinessDate && '' != this.dateRangeBusinessDate) {
          this.queryParams.params["beginBusinessDate"] = this.dateRangeBusinessDate[0];
          this.queryParams.params["endBusinessDate"] = this.dateRangeBusinessDate[1];
        }
        listPayment_flow(this.queryParams).then(response => {
          this.payment_flowList = response.rows;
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
                        businessDate: null,
                        receiveOrderCode: null,
                        receiveAmount: null,
                        payer: null,
                        payAccount: null,
                        receiveType: null,
                        receiveProject: null,
                        payAmount: null,
                        targetReceiverName: null,
                        targetReceiveAccount: null,
                        targetReceiveBank: null,
                        payType: null,
                        bankAccountId: null,
                        bankAccountName: null,
                        bankAccount: null,
                        bankBalance: null,
                        remark: null,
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
        this.dateRangeBusinessDate = [];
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
        this.title = "添加收付流水";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getPayment_flow(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改收付流水";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updatePayment_flow(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addPayment_flow(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除收付流水编号为"' + ids + '"的数据项？').then(function() {
          return delPayment_flow(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('finance/payment_flow/export', {
      ...this.queryParams
    }, `payment_flow_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
