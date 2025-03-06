<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="采购单编号" prop="purchaseOrderId">
                    <el-input
                        v-model="queryParams.purchaseOrderId"
                        placeholder="请输入采购单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="采购单编码" prop="purchaseOrderCode">
                    <el-input
                        v-model="queryParams.purchaseOrderCode"
                        placeholder="请输入采购单编码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="付款日期">
                    <el-date-picker
                        v-model="dateRangePaymentDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="供应商编号" prop="supplierId">
                    <el-input
                        v-model="queryParams.supplierId"
                        placeholder="请输入供应商编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="供应商名称" prop="supplierName">
                    <el-input
                        v-model="queryParams.supplierName"
                        placeholder="请输入供应商名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="开户行" prop="openBank">
                    <el-input
                        v-model="queryParams.openBank"
                        placeholder="请输入开户行"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="付款方式" prop="payMethod">
                    <el-input
                        v-model="queryParams.payMethod"
                        placeholder="请输入付款方式"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="付款商品数量" prop="payCount">
                    <el-input
                        v-model="queryParams.payCount"
                        placeholder="请输入付款商品数量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="应付金额合计" prop="totalAmount">
                    <el-input
                        v-model="queryParams.totalAmount"
                        placeholder="请输入应付金额合计"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="实际付款金额" prop="actualAmount">
                    <el-input
                        v-model="queryParams.actualAmount"
                        placeholder="请输入实际付款金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="未收金额" prop="prePayAmount">
                    <el-input
                        v-model="queryParams.prePayAmount"
                        placeholder="请输入未收金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="扣款金额" prop="errorDeductAmount">
                    <el-input
                        v-model="queryParams.errorDeductAmount"
                        placeholder="请输入扣款金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="扣款原因" prop="errorDeductReason">
                    <el-input
                        v-model="queryParams.errorDeductReason"
                        placeholder="请输入扣款原因"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="付款通知单模板" prop="notifyTemplate">
                    <el-input
                        v-model="queryParams.notifyTemplate"
                        placeholder="请输入付款通知单模板"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="录入人编号" prop="recorderId">
                    <el-input
                        v-model="queryParams.recorderId"
                        placeholder="请输入录入人编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="录入人名称" prop="recorderName">
                    <el-input
                        v-model="queryParams.recorderName"
                        placeholder="请输入录入人名称"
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
            v-hasPermi="['purchase:purchase_order_payment:add']"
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
            v-hasPermi="['purchase:purchase_order_payment:edit']"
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
            v-hasPermi="['purchase:purchase_order_payment:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['purchase:purchase_order_payment:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="purchase_order_paymentList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="采购单编号" align="center" prop="purchaseOrderId" />
              <el-table-column label="采购单编码" align="center" prop="purchaseOrderCode" />
              <el-table-column label="付款日期" align="center" prop="paymentDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.paymentDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="供应商编号" align="center" prop="supplierId" />
              <el-table-column label="供应商名称" align="center" prop="supplierName" />
              <el-table-column label="开户行" align="center" prop="openBank" />
              <el-table-column label="付款方式" align="center" prop="payMethod" />
              <el-table-column label="付款类型" align="center" prop="payType" />
              <el-table-column label="付款商品数量" align="center" prop="payCount" />
              <el-table-column label="应付金额合计" align="center" prop="totalAmount" />
              <el-table-column label="实际付款金额" align="center" prop="actualAmount" />
              <el-table-column label="未收金额" align="center" prop="prePayAmount" />
              <el-table-column label="扣款金额" align="center" prop="errorDeductAmount" />
              <el-table-column label="扣款原因" align="center" prop="errorDeductReason" />
              <el-table-column label="付款通知单模板" align="center" prop="notifyTemplate" />
              <el-table-column label="录入人编号" align="center" prop="recorderId" />
              <el-table-column label="录入人名称" align="center" prop="recorderName" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['purchase:purchase_order_payment:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['purchase:purchase_order_payment:remove']"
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

    <!-- 添加或修改采购单付款明细对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="采购单编号" prop="purchaseOrderId">
                              <el-input v-model="form.purchaseOrderId" placeholder="请输入采购单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="采购单编码" prop="purchaseOrderCode">
                              <el-input v-model="form.purchaseOrderCode" placeholder="请输入采购单编码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款日期" prop="paymentDate">
                              <el-date-picker clearable
                                              v-model="form.paymentDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择付款日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供应商编号" prop="supplierId">
                              <el-input v-model="form.supplierId" placeholder="请输入供应商编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供应商名称" prop="supplierName">
                              <el-input v-model="form.supplierName" placeholder="请输入供应商名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="开户行" prop="openBank">
                              <el-input v-model="form.openBank" placeholder="请输入开户行" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款方式" prop="payMethod">
                              <el-input v-model="form.payMethod" placeholder="请输入付款方式" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款商品数量" prop="payCount">
                              <el-input v-model="form.payCount" placeholder="请输入付款商品数量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="应付金额合计" prop="totalAmount">
                              <el-input v-model="form.totalAmount" placeholder="请输入应付金额合计" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="实际付款金额" prop="actualAmount">
                              <el-input v-model="form.actualAmount" placeholder="请输入实际付款金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="未收金额" prop="prePayAmount">
                              <el-input v-model="form.prePayAmount" placeholder="请输入未收金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="扣款金额" prop="errorDeductAmount">
                              <el-input v-model="form.errorDeductAmount" placeholder="请输入扣款金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="扣款原因" prop="errorDeductReason">
                              <el-input v-model="form.errorDeductReason" placeholder="请输入扣款原因" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款通知单模板" prop="notifyTemplate">
                              <el-input v-model="form.notifyTemplate" placeholder="请输入付款通知单模板" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="录入人编号" prop="recorderId">
                              <el-input v-model="form.recorderId" placeholder="请输入录入人编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="录入人名称" prop="recorderName">
                              <el-input v-model="form.recorderName" placeholder="请输入录入人名称" />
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
  import { listPurchase_order_payment, getPurchase_order_payment, delPurchase_order_payment, addPurchase_order_payment, updatePurchase_order_payment } from "@/api/purchase/purchase_order_payment";

  export default {
    name: "Purchase_order_payment",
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
        // 采购单付款明细表格数据
        purchase_order_paymentList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 备注时间范围
        dateRangePaymentDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        purchaseOrderId: null,
                        purchaseOrderCode: null,
                        paymentDate: null,
                        supplierId: null,
                        supplierName: null,
                        openBank: null,
                        payMethod: null,
                        payType: null,
                        payCount: null,
                        totalAmount: null,
                        actualAmount: null,
                        prePayAmount: null,
                        errorDeductAmount: null,
                        errorDeductReason: null,
                        notifyTemplate: null,
                        recorderId: null,
                        recorderName: null,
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
      /** 查询采购单付款明细列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangePaymentDate && '' != this.dateRangePaymentDate) {
          this.queryParams.params["beginPaymentDate"] = this.dateRangePaymentDate[0];
          this.queryParams.params["endPaymentDate"] = this.dateRangePaymentDate[1];
        }
        listPurchase_order_payment(this.queryParams).then(response => {
          this.purchase_order_paymentList = response.rows;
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
                        purchaseOrderId: null,
                        purchaseOrderCode: null,
                        paymentDate: null,
                        supplierId: null,
                        supplierName: null,
                        openBank: null,
                        payMethod: null,
                        payType: null,
                        payCount: null,
                        totalAmount: null,
                        actualAmount: null,
                        prePayAmount: null,
                        errorDeductAmount: null,
                        errorDeductReason: null,
                        notifyTemplate: null,
                        recorderId: null,
                        recorderName: null,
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
        this.dateRangePaymentDate = [];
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
        this.title = "添加采购单付款明细";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getPurchase_order_payment(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改采购单付款明细";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updatePurchase_order_payment(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addPurchase_order_payment(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除采购单付款明细编号为"' + ids + '"的数据项？').then(function() {
          return delPurchase_order_payment(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('purchase/purchase_order_payment/export', {
      ...this.queryParams
    }, `purchase_order_payment_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
