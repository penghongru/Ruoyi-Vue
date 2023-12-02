<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="180px">
      <el-form-item label="协议号" prop="fromNo">
        <el-input
          v-model="queryParams.fromNo"
          placeholder="请输入协议号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="关联融资方" prop="relatedFinanciersName">
        <el-input
          v-model="queryParams.relatedFinanciersName"
          placeholder="请输入关联融资方"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="融资方付款委托书到期时间">
        <el-date-picker
          v-model="daterangeOrderExpirationTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="协议开始日期">
        <el-date-picker
          v-model="daterangeAgreementStartDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="协议截止日期">
        <el-date-picker
          v-model="daterangeAgreementEndDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="融资金额" prop="amount">
        <el-input
          v-model="queryParams.amount"
          placeholder="请输入融资金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="利息" prop="interest">
        <el-input
          v-model="queryParams.interest"
          placeholder="请输入利息"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="利润" prop="profit">
        <el-input
          v-model="queryParams.profit"
          placeholder="请输入利润"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="租金" prop="rent">
        <el-input
          v-model="queryParams.rent"
          placeholder="请输入租金"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="仓储费" prop="storageFee">
        <el-input
          v-model="queryParams.storageFee"
          placeholder="请输入仓储费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="费用1" prop="fee1">
        <el-input
          v-model="queryParams.fee1"
          placeholder="请输入费用1"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="费用2" prop="fee2">
        <el-input
          v-model="queryParams.fee2"
          placeholder="请输入费用2"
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
          v-hasPermi="['purchase:purchase_financing_agreement:add']"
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
          v-hasPermi="['purchase:purchase_financing_agreement:edit']"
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
          v-hasPermi="['purchase:purchase_financing_agreement:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['purchase:purchase_financing_agreement:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="purchase_financing_agreementList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="协议号" align="center" prop="fromNo" />
      <el-table-column label="关联融资方" align="center" prop="relatedFinanciersName" />
      <el-table-column label="融资方付款委托书到期时间" align="center" prop="orderExpirationTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderExpirationTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="协议开始日期" align="center" prop="agreementStartDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.agreementStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="协议截止日期" align="center" prop="agreementEndDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.agreementEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="融资金额" align="center" prop="amount" />
      <el-table-column label="利息" align="center" prop="interest" />
      <el-table-column label="利润" align="center" prop="profit" />
      <el-table-column label="租金" align="center" prop="rent" />
      <el-table-column label="仓储费" align="center" prop="storageFee" />
      <el-table-column label="费用1" align="center" prop="fee1" />
      <el-table-column label="费用2" align="center" prop="fee2" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['purchase:purchase_financing_agreement:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['purchase:purchase_financing_agreement:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改采购融资协议对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="180px">
        <el-form-item label="协议号" prop="fromNo">
          <el-input v-model="form.fromNo" placeholder="请输入协议号" />
        </el-form-item>
        <el-form-item label="关联融资方" prop="relatedFinanciersName">
          <template>
            <section class="p-10">
              <el-select v-model="form.relatedFinanciersName" placeholder="请输入关联融资方" filterable
                         :filter-method="dataFilter">
                <el-option v-for="item in financingList" :key="item.id" :label="item.unitName" :value="item.unitName"/>
              </el-select>
            </section>
          </template>
        </el-form-item>
        <el-form-item label="融资方付款委托书到期时间" prop="orderExpirationTime">
          <el-date-picker clearable
            v-model="form.orderExpirationTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择融资方付款委托书到期时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="协议开始日期" prop="agreementStartDate">
          <el-date-picker clearable
            v-model="form.agreementStartDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择协议开始日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="协议截止日期" prop="agreementEndDate">
          <el-date-picker clearable
            v-model="form.agreementEndDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择协议截止日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="融资金额" prop="amount">
          <el-input v-model="form.amount" placeholder="请输入融资金额" />
        </el-form-item>
        <el-form-item label="利息" prop="interest">
          <el-input v-model="form.interest" placeholder="请输入利息" />
        </el-form-item>
        <el-form-item label="利润" prop="profit">
          <el-input v-model="form.profit" placeholder="请输入利润" />
        </el-form-item>
        <el-form-item label="租金" prop="rent">
          <el-input v-model="form.rent" placeholder="请输入租金" />
        </el-form-item>
        <el-form-item label="仓储费" prop="storageFee">
          <el-input v-model="form.storageFee" placeholder="请输入仓储费" />
        </el-form-item>
        <el-form-item label="费用1" prop="fee1">
          <el-input v-model="form.fee1" placeholder="请输入费用1" />
        </el-form-item>
        <el-form-item label="费用2" prop="fee2">
          <el-input v-model="form.fee2" placeholder="请输入费用2" />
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
import { listPurchase_financing_agreement, getPurchase_financing_agreement, delPurchase_financing_agreement, addPurchase_financing_agreement, updatePurchase_financing_agreement } from "@/api/purchase/purchase_financing_agreement";
import {listFinancing_company} from "@/api/relation/financing_company";

export default {
  name: "Purchase_financing_agreement",
  data() {
    return {
      financingList:[],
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
      // 采购融资协议表格数据
      purchase_financing_agreementList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 费用2时间范围
      daterangeOrderExpirationTime: [],
      // 费用2时间范围
      daterangeAgreementStartDate: [],
      // 费用2时间范围
      daterangeAgreementEndDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        fromNo: null,
        relatedFinanciersName: null,
        orderExpirationTime: null,
        agreementStartDate: null,
        agreementEndDate: null,
        interest: null,
        profit: null,
        rent: null,
        storageFee: null,
        fee1: null,
        fee2: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        fromNo: [
          { required: true, message: "协议号不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
    this.getFinancingList('');
  },
  methods: {
    dataFilter(val) {
      this.form.relatedFinanciersName = val;
      this.getFinancingList(val)
    },
    getFinancingList(name) {
      listFinancing_company({
        unitName: name
      }).then(res => {
        this.financingList = res.rows;
      })
    },
    /** 查询采购融资协议列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeOrderExpirationTime && '' != this.daterangeOrderExpirationTime) {
        this.queryParams.params["beginOrderExpirationTime"] = this.daterangeOrderExpirationTime[0];
        this.queryParams.params["endOrderExpirationTime"] = this.daterangeOrderExpirationTime[1];
      }
      if (null != this.daterangeAgreementStartDate && '' != this.daterangeAgreementStartDate) {
        this.queryParams.params["beginAgreementStartDate"] = this.daterangeAgreementStartDate[0];
        this.queryParams.params["endAgreementStartDate"] = this.daterangeAgreementStartDate[1];
      }
      if (null != this.daterangeAgreementEndDate && '' != this.daterangeAgreementEndDate) {
        this.queryParams.params["beginAgreementEndDate"] = this.daterangeAgreementEndDate[0];
        this.queryParams.params["endAgreementEndDate"] = this.daterangeAgreementEndDate[1];
      }
      listPurchase_financing_agreement(this.queryParams).then(response => {
        this.purchase_financing_agreementList = response.rows;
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
        fromNo: null,
        relatedFinanciers: null,
        relatedFinanciersName: null,
        orderExpirationTime: null,
        agreementStartDate: null,
        agreementEndDate: null,
        amount: null,
        interest: null,
        profit: null,
        rent: null,
        storageFee: null,
        fee1: null,
        fee2: null,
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
      this.daterangeOrderExpirationTime = [];
      this.daterangeAgreementStartDate = [];
      this.daterangeAgreementEndDate = [];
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
      this.title = "添加采购融资协议";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getPurchase_financing_agreement(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改采购融资协议";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        this.financingList.forEach(financing => {
          if (financing.unitName === this.form.relatedFinanciersName) {
            this.form.relatedFinanciers = financing.id;
          }
        })
        if (valid) {
          if (this.form.id != null) {
            updatePurchase_financing_agreement(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPurchase_financing_agreement(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除采购融资协议编号为"' + ids + '"的数据项？').then(function() {
        return delPurchase_financing_agreement(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('purchase/purchase_financing_agreement/export', {
        ...this.queryParams
      }, `purchase_financing_agreement_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
