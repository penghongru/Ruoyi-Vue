<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="销售订单id" prop="salesOrderId">
        <el-input
          v-model="queryParams.salesOrderId"
          placeholder="请输入销售订单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="提货日期" prop="pickDate">
        <el-date-picker clearable
          v-model="queryParams.pickDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择提货日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="销售数量" prop="salesCount">
        <el-input
          v-model="queryParams.salesCount"
          placeholder="请输入销售数量"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售单价" prop="salesUnitPrice">
        <el-input
          v-model="queryParams.salesUnitPrice"
          placeholder="请输入销售单价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="运输费" prop="transportFee">
        <el-input
          v-model="queryParams.transportFee"
          placeholder="请输入运输费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="港杂费" prop="portChargeFee">
        <el-input
          v-model="queryParams.portChargeFee"
          placeholder="请输入港杂费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="堆存费" prop="storageFee">
        <el-input
          v-model="queryParams.storageFee"
          placeholder="请输入堆存费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="滞箱费" prop="packageOverFee">
        <el-input
          v-model="queryParams.packageOverFee"
          placeholder="请输入滞箱费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="洗箱费" prop="packageWashFee">
        <el-input
          v-model="queryParams.packageWashFee"
          placeholder="请输入洗箱费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="修箱费" prop="packageFixFee">
        <el-input
          v-model="queryParams.packageFixFee"
          placeholder="请输入修箱费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="过磅费" prop="outPoundFee">
        <el-input
          v-model="queryParams.outPoundFee"
          placeholder="请输入过磅费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="税费" prop="taxFee">
        <el-input
          v-model="queryParams.taxFee"
          placeholder="请输入税费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="办单费" prop="billFee">
        <el-input
          v-model="queryParams.billFee"
          placeholder="请输入办单费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="还柜费" prop="returnFee">
        <el-input
          v-model="queryParams.returnFee"
          placeholder="请输入还柜费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="thc费用" prop="thcFee">
        <el-input
          v-model="queryParams.thcFee"
          placeholder="请输入thc费用"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="电子信息服务费" prop="infoServiceFee">
        <el-input
          v-model="queryParams.infoServiceFee"
          placeholder="请输入电子信息服务费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="拆箱费" prop="unboxFee">
        <el-input
          v-model="queryParams.unboxFee"
          placeholder="请输入拆箱费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="长途运输费" prop="longTransportFee">
        <el-input
          v-model="queryParams.longTransportFee"
          placeholder="请输入长途运输费"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="额外费用" prop="extFee">
        <el-input
          v-model="queryParams.extFee"
          placeholder="请输入额外费用"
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
          v-hasPermi="['sell:sales_order_detail:add']"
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
          v-hasPermi="['sell:sales_order_detail:edit']"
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
          v-hasPermi="['sell:sales_order_detail:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['sell:sales_order_detail:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sales_order_detailList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键id" align="center" prop="id" />
      <el-table-column label="销售订单id" align="center" prop="salesOrderId" />
      <el-table-column label="集装箱id" align="center" prop="shipPackageId" />
      <el-table-column label="提货日期" align="center" prop="pickDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.pickDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="销售数量" align="center" prop="salesCount" />
      <el-table-column label="销售单价" align="center" prop="salesUnitPrice" />
      <el-table-column label="运输费" align="center" prop="transportFee" />
      <el-table-column label="港杂费" align="center" prop="portChargeFee" />
      <el-table-column label="堆存费" align="center" prop="storageFee" />
      <el-table-column label="滞箱费" align="center" prop="packageOverFee" />
      <el-table-column label="洗箱费" align="center" prop="packageWashFee" />
      <el-table-column label="修箱费" align="center" prop="packageFixFee" />
      <el-table-column label="过磅费" align="center" prop="outPoundFee" />
      <el-table-column label="税费" align="center" prop="taxFee" />
      <el-table-column label="办单费" align="center" prop="billFee" />
      <el-table-column label="还柜费" align="center" prop="returnFee" />
      <el-table-column label="thc费用" align="center" prop="thcFee" />
      <el-table-column label="电子信息服务费" align="center" prop="infoServiceFee" />
      <el-table-column label="拆箱费" align="center" prop="unboxFee" />
      <el-table-column label="长途运输费" align="center" prop="longTransportFee" />
      <el-table-column label="额外费用" align="center" prop="extFee" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['sell:sales_order_detail:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['sell:sales_order_detail:remove']"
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

    <!-- 添加或修改销售订单详情对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="销售订单id" prop="salesOrderId">
          <el-input v-model="form.salesOrderId" placeholder="请输入销售订单id" />
        </el-form-item>
        <el-form-item label="提货日期" prop="pickDate">
          <el-date-picker clearable
            v-model="form.pickDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择提货日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="销售数量" prop="salesCount">
          <el-input v-model="form.salesCount" placeholder="请输入销售数量" />
        </el-form-item>
        <el-form-item label="销售单价" prop="salesUnitPrice">
          <el-input v-model="form.salesUnitPrice" placeholder="请输入销售单价" />
        </el-form-item>
        <el-form-item label="运输费" prop="transportFee">
          <el-input v-model="form.transportFee" placeholder="请输入运输费" />
        </el-form-item>
        <el-form-item label="港杂费" prop="portChargeFee">
          <el-input v-model="form.portChargeFee" placeholder="请输入港杂费" />
        </el-form-item>
        <el-form-item label="堆存费" prop="storageFee">
          <el-input v-model="form.storageFee" placeholder="请输入堆存费" />
        </el-form-item>
        <el-form-item label="滞箱费" prop="packageOverFee">
          <el-input v-model="form.packageOverFee" placeholder="请输入滞箱费" />
        </el-form-item>
        <el-form-item label="洗箱费" prop="packageWashFee">
          <el-input v-model="form.packageWashFee" placeholder="请输入洗箱费" />
        </el-form-item>
        <el-form-item label="修箱费" prop="packageFixFee">
          <el-input v-model="form.packageFixFee" placeholder="请输入修箱费" />
        </el-form-item>
        <el-form-item label="过磅费" prop="outPoundFee">
          <el-input v-model="form.outPoundFee" placeholder="请输入过磅费" />
        </el-form-item>
        <el-form-item label="税费" prop="taxFee">
          <el-input v-model="form.taxFee" placeholder="请输入税费" />
        </el-form-item>
        <el-form-item label="办单费" prop="billFee">
          <el-input v-model="form.billFee" placeholder="请输入办单费" />
        </el-form-item>
        <el-form-item label="还柜费" prop="returnFee">
          <el-input v-model="form.returnFee" placeholder="请输入还柜费" />
        </el-form-item>
        <el-form-item label="thc费用" prop="thcFee">
          <el-input v-model="form.thcFee" placeholder="请输入thc费用" />
        </el-form-item>
        <el-form-item label="电子信息服务费" prop="infoServiceFee">
          <el-input v-model="form.infoServiceFee" placeholder="请输入电子信息服务费" />
        </el-form-item>
        <el-form-item label="拆箱费" prop="unboxFee">
          <el-input v-model="form.unboxFee" placeholder="请输入拆箱费" />
        </el-form-item>
        <el-form-item label="长途运输费" prop="longTransportFee">
          <el-input v-model="form.longTransportFee" placeholder="请输入长途运输费" />
        </el-form-item>
        <el-form-item label="额外费用" prop="extFee">
          <el-input v-model="form.extFee" placeholder="请输入额外费用" />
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
import { listSales_order_detail, getSales_order_detail, delSales_order_detail, addSales_order_detail, updateSales_order_detail } from "@/api/sell/sales_order_detail";

export default {
  name: "Sales_order_detail",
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
      // 销售订单详情表格数据
      sales_order_detailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        salesOrderId: null,
        shipPackageId: null,
        pickDate: null,
        salesCount: null,
        salesUnitPrice: null,
        transportFee: null,
        portChargeFee: null,
        storageFee: null,
        packageOverFee: null,
        packageWashFee: null,
        packageFixFee: null,
        outPoundFee: null,
        taxFee: null,
        billFee: null,
        returnFee: null,
        thcFee: null,
        infoServiceFee: null,
        unboxFee: null,
        longTransportFee: null,
        extFee: null,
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
    /** 查询销售订单详情列表 */
    getList() {
      this.loading = true;
      listSales_order_detail(this.queryParams).then(response => {
        this.sales_order_detailList = response.rows;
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
        salesOrderId: null,
        shipPackageId: null,
        pickDate: null,
        salesCount: null,
        salesUnitPrice: null,
        transportFee: null,
        portChargeFee: null,
        storageFee: null,
        packageOverFee: null,
        packageWashFee: null,
        packageFixFee: null,
        outPoundFee: null,
        taxFee: null,
        billFee: null,
        returnFee: null,
        thcFee: null,
        infoServiceFee: null,
        unboxFee: null,
        longTransportFee: null,
        extFee: null,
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
      this.title = "添加销售订单详情";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getSales_order_detail(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改销售订单详情";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateSales_order_detail(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSales_order_detail(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除销售订单详情编号为"' + ids + '"的数据项？').then(function() {
        return delSales_order_detail(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('sell/sales_order_detail/export', {
        ...this.queryParams
      }, `sales_order_detail_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
