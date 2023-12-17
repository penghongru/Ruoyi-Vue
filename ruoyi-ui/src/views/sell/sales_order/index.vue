<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="合同编号" prop="orderNum">
        <el-input
          v-model="queryParams.orderNum"
          placeholder="请输入合同编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售客户" prop="customerId">
        <customer-select v-model="queryParams.customerId"/>
      </el-form-item>
      <el-form-item label="商品" prop="productId">
        <product-select v-model="queryParams.productId"/>
      </el-form-item>
      <el-form-item label="开票" prop="invoice">
        <el-select v-model="queryParams.invoice" placeholder="请选择开票" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="负责人" prop="principal">
        <user-select v-model="queryParams.principal"/>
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
          v-hasPermi="['sell:sales_order:add']"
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
          v-hasPermi="['sell:sales_order:edit']"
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
          v-hasPermi="['sell:sales_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['sell:sales_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sales_orderList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="合同编号" align="center" prop="orderNum" />
      <el-table-column label="订货日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="销售客户" align="center" prop="customerInfo.name" />
      <el-table-column label="商品" align="center" prop="productInfo.name" />
      <el-table-column label="箱数" align="center" prop="packageCount" />
      <el-table-column label="合同数量" align="center" prop="orderCount" />
      <el-table-column label="合同单价" align="center" prop="orderUnitPrice" />
      <el-table-column label="交货日期" align="center" prop="deliveryDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="交货港口" align="center" prop="deliveryPortInfo.name" />
      <el-table-column label="提货方式" align="center" prop="pickType">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_sale_order_pick_type" :value="scope.row.pickType"/>
        </template>
      </el-table-column>
      <el-table-column label="结算方式" align="center" prop="settleType" />
      <el-table-column label="开票" align="center" prop="invoice">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.invoice"/>
        </template>
      </el-table-column>
      <el-table-column label="负责人" align="center" prop="principalInfo.userName" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_sales_order_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-s-order"
                @click="handleSalesOrderDetail(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >详情
              </el-button>
            </el-col>
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-s-order"
                @click="handleSalesRate(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >评分
              </el-button>
            </el-col>
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="handleUpdate(scope.row)"
                v-hasPermi="['store:storage:edit']"
              >修改
              </el-button>
            </el-col>
            <el-col :span="12">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDelete(scope.row)"
                v-hasPermi="['store:storage:remove']"
              >删除
              </el-button>
            </el-col>
          </el-row>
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

    <!-- 添加或修改销售订单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="40vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20" >
          <el-col :span="12">
            <el-form-item label="合同编号" prop="orderNum">
              <el-input v-model="form.orderNum" placeholder="请输入合同编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="订货日期" prop="orderDate">
              <el-date-picker clearable
                              v-model="form.orderDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择订货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="销售客户" prop="customerId">
              <customer-select v-model="form.customerId"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="商品" prop="productId">
              <product-select v-model="form.productId"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="箱数" prop="packageCount">
              <el-input v-model="form.packageCount" placeholder="请输入箱数" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="合同数量" prop="orderCount">
              <el-input v-model="form.orderCount" placeholder="请输入合同数量" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="合同单价" prop="orderUnitPrice">
              <el-input v-model="form.orderUnitPrice" placeholder="请输入合同单价" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="交货日期" prop="deliveryDate">
              <el-date-picker clearable
                              v-model="form.deliveryDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择交货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="交货港口" prop="deliveryPortId">
              <port-select v-model="form.deliveryPortId"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="提货方式" prop="pickType">
              <el-select v-model="form.pickType" placeholder="请选择提货方式">
                <el-option
                  v-for="dict in dict.type.jiayuhua_sale_order_pick_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结算方式" prop="settleType">
              <el-input v-model="form.settleType" placeholder="请输入结算方式" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开票" prop="invoice">
              <el-select v-model="form.invoice" placeholder="请选择开票">
                <el-option
                  v-for="dict in dict.type.jiayuhua_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="交货地址" prop="deliveryAddress">
              <el-input v-model="form.deliveryAddress" type="textarea" placeholder="请输入交货地址" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预提资金利息" prop="preFundInterest">
              <el-input v-model="form.preFundInterest" placeholder="请输入预提资金利息" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预提质量风险金" prop="preQualityRis">
              <el-input v-model="form.preQualityRis" placeholder="请输入预提质量风险金" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="折算码头价" prop="coverPortPrice">
              <el-input v-model="form.coverPortPrice" placeholder="请输入折算码头价" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="负责人" prop="principal">
              <user-select v-model="form.principal"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.jiayuhua_sales_order_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 销售订单详情对话框 -->
    <el-dialog :title="orderDetail.title" :visible.sync="orderDetail.open" width="60vw"
               append-to-body>
      <div style="width: 100%;height: 100%">
        <sale-order-detail-table v-model="orderDetail.salesOrderId" :dialog="true"/>
      </div>
    </el-dialog>
    <!-- 销售订单评分对话框 -->
    <el-dialog :title="orderRate.title" :visible.sync="orderRate.open" width="60vw"
               append-to-body>
      <div style="width: 100%;height: 100%">
        <sales-rate-table v-model="orderRate.salesOrderId" :dialog="true"/>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listSales_order, getSales_order, delSales_order, addSales_order, updateSales_order } from "@/api/sell/sales_order";
import CustomerSelect from "@/components/Customer/CustomerSelect.vue";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import PortSelect from "@/components/port/PortSelect.vue";
import ShipPackageExceptionTable from "@/components/ShipPackageException/ShipPackageExceptionTable.vue";
import SaleOrderDetailTable from "@/components/SaleOrderDetail/SaleOrderDetailTable.vue";
import SalesRateTable from "@/components/SalesRate/SalesRateTable.vue";

export default {
  name: "Sales_order",
  components: {
    SalesRateTable,
    SaleOrderDetailTable, ShipPackageExceptionTable, PortSelect, UserSelect, ProductSelect, CustomerSelect},
  dicts: ['jiayuhua_yes_no','jiayuhua_sales_order_status','jiayuhua_sale_order_pick_type'],
  data() {
    return {
      orderDetail: {
        open: false,
        salesOrderId: '',
        title: '',
      },
      orderRate: {
        open: false,
        salesOrderId: '',
        title: '',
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
      // 销售订单表格数据
      sales_orderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNum: null,
        orderDate: null,
        customerId: null,
        productId: null,
        packageCount: null,
        orderCount: null,
        orderUnitPrice: null,
        deliveryDate: null,
        deliveryPortId: null,
        deliveryAddress: null,
        pickType: null,
        settleType: null,
        preFundInterest: null,
        preQualityRis: null,
        coverPortPrice: null,
        invoice: null,
        principal: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        principal: [
          { required: true, message: "我司负责人id不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询销售订单列表 */
    getList() {
      this.loading = true;
      listSales_order(this.queryParams).then(response => {
        this.sales_orderList = response.rows;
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
        orderNum: null,
        orderDate: null,
        customerId: null,
        productId: null,
        packageCount: null,
        orderCount: null,
        orderUnitPrice: null,
        deliveryDate: null,
        deliveryPortId: null,
        deliveryAddress: null,
        pickType: null,
        settleType: null,
        preFundInterest: null,
        preQualityRis: null,
        coverPortPrice: null,
        invoice: null,
        principal: null,
        status: null,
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
      this.title = "添加销售订单";
    },
    handleSalesOrderDetail(row) {
      this.orderDetail.open = true;
      this.orderDetail.salesOrderId = row.id;
      this.orderDetail.title = "销售订单信息"
    },
    handleSalesRate(row) {
      this.orderRate.open = true;
      this.orderRate.salesOrderId = row.id;
      this.orderRate.title = "销售订单评分"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getSales_order(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改销售订单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateSales_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSales_order(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除销售订单编号为"' + ids + '"的数据项？').then(function() {
        return delSales_order(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('sell/sales_order/export', {
        ...this.queryParams
      }, `sales_order_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
