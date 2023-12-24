<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="销售订单" prop="salesId" v-if="!dialog">
        <sale-order-select v-model="queryParams.salesId"/>
      </el-form-item>
      <el-form-item label="销售客户" prop="customerId">
        <customer-select v-model="queryParams.customerId"/>
      </el-form-item>
      <el-form-item label="评价人" prop="evaluateUserId">
        <user-select v-model="queryParams.evaluateUserId"/>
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
      <el-col :span="1.5" v-if="false">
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
      <el-table-column label="销售订单" align="center" prop="salesOrderInfo.orderNum" />
      <el-table-column label="销售客户" align="center" prop="customerInfo.name" />
      <el-table-column label="质量评分" align="center" prop="qualityRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.qualityRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="接货速度评分" align="center" prop="pickSpeedRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.pickSpeedRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="资金速度评分" align="center" prop="fundSpeedRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.fundSpeedRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="沟通情况评分" align="center" prop="contractRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.qualityRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="合同执行率评分" align="center" prop="executeRate">
        <template v-slot="scope">
          <el-rate
            style="margin-top: 10px"
            disabled
            v-model="scope.row.qualityRate"
            :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
          </el-rate>
        </template>
      </el-table-column>
      <el-table-column label="评价" align="center" prop="evaluate" />
      <el-table-column label="评分日期" align="center" prop="rateDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.rateDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="评价人" align="center" prop="evaluateInfo.userName" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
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
    <el-dialog :title="title" :visible.sync="open" width="40vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="销售订单" prop="salesId">
              <sale-order-select v-model="form.salesId" :disable="dialog"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="销售客户" prop="customerId">
              <customer-select v-model="form.customerId"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="评分日期" prop="rateDate">
              <el-date-picker clearable
                              v-model="form.rateDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择评分日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="评价" prop="evaluate">
              <el-input v-model="form.evaluate" placeholder="请输入评价" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="评价人" prop="evaluateUserId">
              <user-select v-model="form.evaluateUserId"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="质量评分" prop="qualityRate">
              <el-rate
                style="margin-top: 10px"
                v-model="form.qualityRate"
                :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
              </el-rate>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="接货速度评分" prop="pickSpeedRate">
              <el-rate
                style="margin-top: 10px"
                v-model="form.pickSpeedRate"
                :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
              </el-rate>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="资金速度评分" prop="fundSpeedRate">
              <el-rate
                style="margin-top: 10px"
                v-model="form.fundSpeedRate"
                :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
              </el-rate>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="沟通情况评分" prop="contractRate">
              <el-rate
                style="margin-top: 10px"
                v-model="form.contractRate"
                :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
              </el-rate>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="合同执行率评分" prop="executeRate">
              <el-rate
                style="margin-top: 10px"
                v-model="form.executeRate"
                :colors="['#99A9BF', '#F7BA2A', '#FF9900']">
              </el-rate>
            </el-form-item>
          </el-col>
          <el-col :span="12">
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
import { listSales_order_rate, getSales_order_rate, delSales_order_rate, addSales_order_rate, updateSales_order_rate } from "@/api/sell/sales_order_rate";
import SaleOrderSelect from "@/components/SaleOrder/SaleOrderSelect.vue";
import CustomerSelect from "@/components/Customer/CustomerSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";

export default {
  props: {
    value: {
      type: Number
    },
    dialog: {
      type: Boolean,
      default: false,
    }
  },
  components: {UserSelect, CustomerSelect, SaleOrderSelect},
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
        salesId: this.value,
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
        salesId: this.value,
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
