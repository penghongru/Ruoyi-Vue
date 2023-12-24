<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="日期">
        <el-date-picker
          v-model="daterangePaymentDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="销售订单" prop="salesOrderId">
        <sale-order-select v-model="queryParams.salesOrderId"/>
      </el-form-item>
      <el-form-item label="已付金额" prop="paymentValue">
        <el-input
          v-model="queryParams.paymentValue"
          placeholder="请输入已付金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发票状态" prop="billStatus">
        <el-select v-model="queryParams.billStatus" placeholder="请选择发票状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_bill_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="发票日期">
        <el-date-picker
          v-model="daterangeBillDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="费用日期">
        <el-date-picker
          v-model="daterangeFeeDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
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
          v-hasPermi="['finance:receive_bill:add']"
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
          v-hasPermi="['finance:receive_bill:edit']"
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
          v-hasPermi="['finance:receive_bill:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['finance:receive_bill:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="receive_billList" @row-click="handleInfoDisplay" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="日期" align="center" prop="paymentDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.paymentDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="销售订单" align="center" prop="salesOrderInfo.orderNum" />
      <el-table-column label="应收金额" align="center" prop="paymentValue" >
        <template slot-scope="scope">
            <el-tag type="primary">
              {{ parseNum(scope.row.salesTotal) }}
            </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="已收金额" align="center" prop="paymentValue">
        <template slot-scope="scope">
          <el-tag type="danger"> {{ scope.row.paymentValue }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="发票状态" align="center" prop="billStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_bill_status" :value="scope.row.billStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="发票日期" align="center" prop="billDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.billDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="费用日期" align="center" prop="feeDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.feeDate, '{y}-{m}-{d}') }}</span>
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


    <!-- 收款单信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="收款单信息" :column="4"  border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleReceive(form)">收款</el-button>
          <el-button type="primary" size="small" @click="handleDetail(form)">流水</el-button>
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
                        <el-descriptions-item label="日期">
                          {{parseTime(form.paymentDate, '{y}-{m}-{d}')}}
                        </el-descriptions-item>
                      <el-descriptions-item label="销售订单">
                        {{checkParam(form.salesOrderInfo) ? '' : form.salesOrderInfo.orderNum}}
                      </el-descriptions-item>
                      <el-descriptions-item label="已付金额">
                        {{form.paymentValue}}
                      </el-descriptions-item>
                        <el-descriptions-item label="发票状态">
                          {{form.billStatus}}
                        </el-descriptions-item>
                        <el-descriptions-item label="发票日期">
                          {{parseTime(form.billDate, '{y}-{m}-{d}')}}
                        </el-descriptions-item>
                        <el-descriptions-item label="费用日期">
                          {{parseTime(form.feeDate, '{y}-{m}-{d}')}}
                        </el-descriptions-item>
                      <el-descriptions-item label="备注">
                        {{form.remark}}
                      </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改收款单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
         <el-col :span="6">
           <el-form-item label="日期" prop="paymentDate">
             <el-date-picker clearable
                             v-model="form.paymentDate"
                             type="date"
                             value-format="yyyy-MM-dd"
                             placeholder="请选择日期">
             </el-date-picker>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="销售订单" prop="salesOrderId">
             <sale-order-select v-model="form.salesOrderId"/>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="发票状态" prop="billStatus">
             <el-select v-model="form.billStatus" placeholder="请选择发票状态">
               <el-option
                   v-for="dict in dict.type.jiayuhua_bill_status"
                   :key="dict.value"
                   :label="dict.label"
                   :value="dict.value"
               ></el-option>
             </el-select>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="发票日期" prop="billDate">
             <el-date-picker clearable
                             v-model="form.billDate"
                             type="date"
                             value-format="yyyy-MM-dd"
                             placeholder="请选择发票日期">
             </el-date-picker>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="费用日期" prop="feeDate">
             <el-date-picker clearable
                             v-model="form.feeDate"
                             type="date"
                             value-format="yyyy-MM-dd"
                             placeholder="请选择费用日期">
             </el-date-picker>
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
    <el-dialog title="账户流水" :visible.sync="detailDisplay.open" width="30vw" append-to-body>
      <div>
        <el-timeline>
          <template v-for="detail in detailDisplay.detailList">
            <el-timeline-item :timestamp="detail.createTime" placement="top">
              <el-card>
                <h4 style="font-weight: bold">{{ detail.receiveTitle }}</h4>
                <el-descriptions :column="2">
                  <el-descriptions-item label="收款金额">
                    <div style="color: #1ab394">{{ detail.receive }}</div>
                  </el-descriptions-item>
                  <el-descriptions-item label="备注">
                    {{ detail.remark }}
                  </el-descriptions-item>
                </el-descriptions>
              </el-card>
            </el-timeline-item>
          </template>
        </el-timeline>
      </div>
    </el-dialog>
    <el-dialog title="支付" :visible.sync="receiveDisplay.open" width="20vw" append-to-body>
      <el-form>
        <el-form-item label="收款账户">
          <receive-account-select v-model="receiveDisplay.receiveAccountId"/>
        </el-form-item>
        <el-form-item label="收款金额">
          <el-input-number v-model="receiveDisplay.payValue"/>
        </el-form-item>
      </el-form>
      <el-row :gutter="20">
        <el-col :span="1.5" :offset="20">
          <el-button type="primary" @click="sureReceive(form)">确定</el-button>
        </el-col>
      </el-row>
    </el-dialog>
  </div>
</template>

<script>
import { listReceive_bill, getReceive_bill, delReceive_bill, addReceive_bill, updateReceive_bill } from "@/api/finance/receive_bill";
import SalesAreaSelect from "@/components/SalesArea/SalesAreaSelect.vue";
import SaleOrderSelect from "@/components/SaleOrder/SaleOrderSelect.vue";
import {checkParam, parseNum} from "../../../utils/ruoyi";
import {addAccount_detail, listAccount_detail} from "@/api/finance/account_detail";
import ReceiveAccountSelect from "@/components/ReceiveAccount/ReceiveAccountSelect.vue";

export default {
  components: {ReceiveAccountSelect, SaleOrderSelect, SalesAreaSelect},
  props: {
    paymentDate: null,
    salesOrderId: null,
    paymentValue: null,
    billStatus: null,
    billDate: null,
    feeDate: null,
  },
  watch: {
    paymentDate: {
        handler(newValue) {
          this.queryParams.paymentDate = newValue;
          this.getList();
        }
      },
    salesOrderId: {
        handler(newValue) {
          this.queryParams.salesOrderId = newValue;
          this.getList();
        }
      },
    paymentValue: {
        handler(newValue) {
          this.queryParams.paymentValue = newValue;
          this.getList();
        }
      },
    billStatus: {
        handler(newValue) {
          this.queryParams.billStatus = newValue;
          this.getList();
        }
      },
    billDate: {
        handler(newValue) {
          this.queryParams.billDate = newValue;
          this.getList();
        }
      },
    feeDate: {
        handler(newValue) {
          this.queryParams.feeDate = newValue;
          this.getList();
        }
      },
  },
  name: "Receive_bill-table",
  dicts: ['jiayuhua_bill_status'],
  data() {
    return {
      detailDisplay: {
        open: false,
        detailList: [],
      },
      receiveDisplay: {
        open: false,
        receiveAccountId: null,
        payValue: 0,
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
      // 收款单表格数据
      receive_billList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      daterangePaymentDate: [],
      // 备注时间范围
      daterangeBillDate: [],
      // 备注时间范围
      daterangeFeeDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        paymentDate: this.paymentDate,
        salesOrderId: this.salesOrderId,
        paymentValue: this.paymentValue,
        billStatus: this.billStatus,
        billDate: this.billDate,
        feeDate: this.feeDate,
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
    checkParam,
    parseNum,
    /** 查询收款单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangePaymentDate && '' != this.daterangePaymentDate) {
        this.queryParams.params["beginPaymentDate"] = this.daterangePaymentDate[0];
        this.queryParams.params["endPaymentDate"] = this.daterangePaymentDate[1];
      }
      if (null != this.daterangeBillDate && '' != this.daterangeBillDate) {
        this.queryParams.params["beginBillDate"] = this.daterangeBillDate[0];
        this.queryParams.params["endBillDate"] = this.daterangeBillDate[1];
      }
      if (null != this.daterangeFeeDate && '' != this.daterangeFeeDate) {
        this.queryParams.params["beginFeeDate"] = this.daterangeFeeDate[0];
        this.queryParams.params["endFeeDate"] = this.daterangeFeeDate[1];
      }
      listReceive_bill(this.queryParams).then(response => {
        this.receive_billList = response.rows;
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
        paymentDate: this.paymentDate,
        salesOrderId: this.salesOrderId,
        paymentValue: this.paymentValue,
        billStatus: this.billStatus,
        billDate: this.billDate,
        feeDate: this.feeDate,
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
      this.daterangePaymentDate = [];
      this.daterangeBillDate = [];
      this.daterangeFeeDate = [];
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
      this.title = "添加收款单";
    },
    /** 行点击按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getReceive_bill(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    handleReceive(row) {
      this.receiveDisplay.open = true;
    },
    sureReceive(row) {
      let param = {
        accountId: this.receiveDisplay.receiveAccountId,
        receiveId: row.id,
        receive: this.receiveDisplay.payValue,
        receiveTitle: '收款',
      }
      addAccount_detail(param).then(res => {
        this.$modal.msgSuccess("成功");
        this.receiveDisplay.open = false;
        getReceive_bill(row.id).then(response => {
          this.form = response.data;
        });
        this.getList()
      })
    },
    handleDetail(row) {
      listAccount_detail({
        pageNum: 1,
        pageSize: 1000,
        receiveId: row.id
      }).then(res => {
        this.detailDisplay.detailList = res.rows;
        this.detailDisplay.open = true;
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改收款单";
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateReceive_bill(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              getReceive_bill(this.form.id).then(response => {
                this.form = response.data;
              });
            });
          } else {
            addReceive_bill(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除收款单编号为"' + ids + '"的数据项？').then(function() {
        return delReceive_bill(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('finance/receive_bill/export', {
        ...this.queryParams
      }, `receive_bill_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
