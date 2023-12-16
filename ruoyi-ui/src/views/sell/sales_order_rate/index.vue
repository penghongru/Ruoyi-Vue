<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="销售订单id" prop="salesId">
        <el-input
          v-model="queryParams.salesId"
          placeholder="请输入销售订单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售客户id" prop="customerId">
        <el-input
          v-model="queryParams.customerId"
          placeholder="请输入销售客户id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="评分日期" prop="rateDate">
        <el-date-picker clearable
          v-model="queryParams.rateDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择评分日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="评价" prop="evaluate">
        <el-input
          v-model="queryParams.evaluate"
          placeholder="请输入评价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="评价人id" prop="evaluateUserId">
        <el-input
          v-model="queryParams.evaluateUserId"
          placeholder="请输入评价人id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="质量评分" prop="qualityRate">
        <el-input
          v-model="queryParams.qualityRate"
          placeholder="请输入质量评分"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="接货速度评分" prop="pickSpeedRate">
        <el-input
          v-model="queryParams.pickSpeedRate"
          placeholder="请输入接货速度评分"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="资金速度评分" prop="fundSpeedRate">
        <el-input
          v-model="queryParams.fundSpeedRate"
          placeholder="请输入资金速度评分"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="沟通情况评分" prop="contractRate">
        <el-input
          v-model="queryParams.contractRate"
          placeholder="请输入沟通情况评分"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="合同执行率评分" prop="executeRate">
        <el-input
          v-model="queryParams.executeRate"
          placeholder="请输入合同执行率评分"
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
          v-hasPermi="['sell:sales_order_rate:add']"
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
          v-hasPermi="['sell:sales_order_rate:edit']"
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
          v-hasPermi="['sell:sales_order_rate:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['sell:sales_order_rate:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sales_order_rateList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="销售订单id" align="center" prop="salesId" />
      <el-table-column label="销售客户id" align="center" prop="customerId" />
      <el-table-column label="评分日期" align="center" prop="rateDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.rateDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="评价" align="center" prop="evaluate" />
      <el-table-column label="评价人id" align="center" prop="evaluateUserId" />
      <el-table-column label="质量评分" align="center" prop="qualityRate" />
      <el-table-column label="接货速度评分" align="center" prop="pickSpeedRate" />
      <el-table-column label="资金速度评分" align="center" prop="fundSpeedRate" />
      <el-table-column label="沟通情况评分" align="center" prop="contractRate" />
      <el-table-column label="合同执行率评分" align="center" prop="executeRate" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['sell:sales_order_rate:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['sell:sales_order_rate:remove']"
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

    <!-- 添加或修改销售评分对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="销售订单id" prop="salesId">
          <el-input v-model="form.salesId" placeholder="请输入销售订单id" />
        </el-form-item>
        <el-form-item label="销售客户id" prop="customerId">
          <el-input v-model="form.customerId" placeholder="请输入销售客户id" />
        </el-form-item>
        <el-form-item label="评分日期" prop="rateDate">
          <el-date-picker clearable
            v-model="form.rateDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择评分日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="评价" prop="evaluate">
          <el-input v-model="form.evaluate" placeholder="请输入评价" />
        </el-form-item>
        <el-form-item label="评价人id" prop="evaluateUserId">
          <el-input v-model="form.evaluateUserId" placeholder="请输入评价人id" />
        </el-form-item>
        <el-form-item label="质量评分" prop="qualityRate">
          <el-input v-model="form.qualityRate" placeholder="请输入质量评分" />
        </el-form-item>
        <el-form-item label="接货速度评分" prop="pickSpeedRate">
          <el-input v-model="form.pickSpeedRate" placeholder="请输入接货速度评分" />
        </el-form-item>
        <el-form-item label="资金速度评分" prop="fundSpeedRate">
          <el-input v-model="form.fundSpeedRate" placeholder="请输入资金速度评分" />
        </el-form-item>
        <el-form-item label="沟通情况评分" prop="contractRate">
          <el-input v-model="form.contractRate" placeholder="请输入沟通情况评分" />
        </el-form-item>
        <el-form-item label="合同执行率评分" prop="executeRate">
          <el-input v-model="form.executeRate" placeholder="请输入合同执行率评分" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注" />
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
import { listSales_order_rate, getSales_order_rate, delSales_order_rate, addSales_order_rate, updateSales_order_rate } from "@/api/sell/sales_order_rate";

export default {
  name: "Sales_order_rate",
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
      // 销售评分表格数据
      sales_order_rateList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        salesId: null,
        customerId: null,
        rateDate: null,
        evaluate: null,
        evaluateUserId: null,
        qualityRate: null,
        pickSpeedRate: null,
        fundSpeedRate: null,
        contractRate: null,
        executeRate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        salesId: [
          { required: true, message: "销售订单id不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询销售评分列表 */
    getList() {
      this.loading = true;
      listSales_order_rate(this.queryParams).then(response => {
        this.sales_order_rateList = response.rows;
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
        salesId: null,
        customerId: null,
        rateDate: null,
        evaluate: null,
        evaluateUserId: null,
        qualityRate: null,
        pickSpeedRate: null,
        fundSpeedRate: null,
        contractRate: null,
        executeRate: null,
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
      this.title = "添加销售评分";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getSales_order_rate(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改销售评分";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateSales_order_rate(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSales_order_rate(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除销售评分编号为"' + ids + '"的数据项？').then(function() {
        return delSales_order_rate(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('sell/sales_order_rate/export', {
        ...this.queryParams
      }, `sales_order_rate_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
