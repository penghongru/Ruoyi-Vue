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
      <el-form-item label="订货日期" prop="orderDate">
        <el-date-picker clearable
          v-model="queryParams.orderDate"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择订货日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="销售客户" prop="customerId">
        <customer-select v-model="queryParams.customerId"/>
      </el-form-item>
      <el-form-item label="商品" prop="productId">
        <product-select v-model="queryParams.productId"/>
      </el-form-item>
      <el-form-item label="开票" prop="invoice">
        <el-input
          v-model="queryParams.invoice"
          placeholder="请输入开票"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="交货港口" prop="deliveryPortId">
        <port-select v-model="queryParams.deliveryPortId"/>
      </el-form-item>
      <el-form-item label="负责人" prop="principal">
        <user-select v-model="queryParams.principal"/>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_sales_order_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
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
      <el-col :span="1.5" v-if="false">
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

    <el-table v-loading="loading" :data="sales_orderList" @row-click="handleInfoDisplay" @selection-change="handleSelectionChange">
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
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />


    <!-- 销售订单信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="60vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="销售订单信息" :column="4"  border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleDetail(form)">详情</el-button>
          <el-button type="primary" size="small" @click="handleRate(form)">评分</el-button>
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
                      <el-descriptions-item label="合同编号">
                        {{form.orderNum}}
                      </el-descriptions-item>
                        <el-descriptions-item label="订货日期">
                          {{parseTime(form.orderDate, '{y}-{m}-{d}')}}
                        </el-descriptions-item>
                      <el-descriptions-item label="销售客户">
                        {{checkParam(form.customerInfo) ? '' : form.customerInfo.name}}
                      </el-descriptions-item>
                      <el-descriptions-item label="商品">
                        {{checkParam(form.productInfo) ? '' : form.productInfo.name}}
                      </el-descriptions-item>
                      <el-descriptions-item label="箱数">
                        {{form.packageCount}}
                      </el-descriptions-item>
                      <el-descriptions-item label="合同数量">
                        {{form.orderCount}}
                      </el-descriptions-item>
                      <el-descriptions-item label="合同单价">
                        {{form.orderUnitPrice}}
                      </el-descriptions-item>
                        <el-descriptions-item label="交货日期">
                          {{parseTime(form.deliveryDate, '{y}-{m}-{d}')}}
                        </el-descriptions-item>
                      <el-descriptions-item label="交货港口">
                        {{checkParam(form.deliveryPortInfo) ? '' : form.deliveryPortInfo.name}}
                      </el-descriptions-item>
                      <el-descriptions-item label="交货地址">
                        {{form.deliveryAddress}}
                      </el-descriptions-item>
                        <el-descriptions-item label="提货方式">
                          {{form.pickType}}
                        </el-descriptions-item>
                      <el-descriptions-item label="结算方式">
                        {{form.settleType}}
                      </el-descriptions-item>
                      <el-descriptions-item label="预提资金利息">
                        {{form.preFundInterest}}
                      </el-descriptions-item>
                      <el-descriptions-item label="预提资粮风险金">
                        {{form.preQualityRis}}
                      </el-descriptions-item>
                      <el-descriptions-item label="折算码头价">
                        {{form.coverPortPrice}}
                      </el-descriptions-item>
                      <el-descriptions-item label="开票">
                        {{form.invoice}}
                      </el-descriptions-item>
                      <el-descriptions-item label="负责人">
                        {{checkParam(form.principalInfo) ? '' : form.principalInfo.userName}}
                      </el-descriptions-item>
                        <el-descriptions-item label="状态">
                          {{form.status}}
                        </el-descriptions-item>
                        <el-descriptions-item label="备注">
                          {{form.remark}}
                        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <!-- 添加或修改销售订单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
         <el-col :span="6">
           <el-form-item label="合同编号" prop="orderNum">
             <el-input v-model="form.orderNum" placeholder="请输入合同编号" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="订货日期" prop="orderDate">
             <el-date-picker clearable
                             v-model="form.orderDate"
                             type="date"
                             value-format="yyyy-MM-dd"
                             placeholder="请选择订货日期">
             </el-date-picker>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="销售客户" prop="customerId">
             <customer-select v-model="form.customerId"/>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="商品" prop="productId">
             <product-select v-model="form.productId"/>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="箱数" prop="packageCount">
             <el-input v-model="form.packageCount" placeholder="请输入箱数" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="合同数量" prop="orderCount">
             <el-input v-model="form.orderCount" placeholder="请输入合同数量" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="合同单价" prop="orderUnitPrice">
             <el-input v-model="form.orderUnitPrice" placeholder="请输入合同单价" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="交货日期" prop="deliveryDate">
             <el-date-picker clearable
                             v-model="form.deliveryDate"
                             type="date"
                             value-format="yyyy-MM-dd"
                             placeholder="请选择交货日期">
             </el-date-picker>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="交货港口" prop="deliveryPortId">
             <port-select v-model="form.deliveryPortId"/>
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="交货地址" prop="deliveryAddress">
             <el-input v-model="form.deliveryAddress" placeholder="请输入交货地址" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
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
         <el-col :span="6">
           <el-form-item label="结算方式" prop="settleType">
             <el-input v-model="form.settleType" placeholder="请输入结算方式" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="预提资金利息" prop="preFundInterest">
             <el-input v-model="form.preFundInterest" placeholder="请输入预提资金利息" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="预提资粮风险金" prop="preQualityRis">
             <el-input v-model="form.preQualityRis" placeholder="请输入预提资粮风险金" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="折算码头价" prop="coverPortPrice">
             <el-input v-model="form.coverPortPrice" placeholder="请输入折算码头价" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="开票" prop="invoice">
             <el-input v-model="form.invoice" placeholder="请输入开票" />
           </el-form-item>
         </el-col>
         <el-col :span="6">
           <el-form-item label="负责人" prop="principal">
             <user-select v-model="form.principal"/>
           </el-form-item>
         </el-col>
         <el-col :span="6">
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
             <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
           </el-form-item>
         </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="订单详情" :visible.sync="detailDisplay.open" width="60vw" append-to-body>
      <sales_order_detail_table :sales-order-id="detailDisplay.salesOrderId"/>
    </el-dialog>
    <el-dialog title="销售评分" :visible.sync="rateDisplay.open" width="60vw" append-to-body>
      <sales-rate-table v-model="rateDisplay.salesOrderId"/>
    </el-dialog>
  </div>
</template>

<script>
import { listSales_order, getSales_order, delSales_order, addSales_order, updateSales_order } from "@/api/sell/sales_order";
import CustomerSelect from "@/components/Customer/CustomerSelect.vue";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import {checkParam} from "../../../utils/ruoyi";
import PortSelect from "@/components/port/PortSelect.vue";
import Sales_order_detail_table from "@/views/sell/sales_order_detail/index.vue";
import SalesRateTable from "@/components/SalesRate/SalesRateTable.vue";

export default {
  components: {SalesRateTable, Sales_order_detail_table, PortSelect, UserSelect, ProductSelect, CustomerSelect},
  props: {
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
  watch: {
    orderNum: {
        handler(newValue) {
          this.queryParams.orderNum = newValue;
          this.getList();
        }
      },
    orderDate: {
        handler(newValue) {
          this.queryParams.orderDate = newValue;
          this.getList();
        }
      },
    customerId: {
        handler(newValue) {
          this.queryParams.customerId = newValue;
          this.getList();
        }
      },
    productId: {
        handler(newValue) {
          this.queryParams.productId = newValue;
          this.getList();
        }
      },
    packageCount: {
        handler(newValue) {
          this.queryParams.packageCount = newValue;
          this.getList();
        }
      },
    orderCount: {
        handler(newValue) {
          this.queryParams.orderCount = newValue;
          this.getList();
        }
      },
    orderUnitPrice: {
        handler(newValue) {
          this.queryParams.orderUnitPrice = newValue;
          this.getList();
        }
      },
    deliveryDate: {
        handler(newValue) {
          this.queryParams.deliveryDate = newValue;
          this.getList();
        }
      },
    deliveryPortId: {
        handler(newValue) {
          this.queryParams.deliveryPortId = newValue;
          this.getList();
        }
      },
    deliveryAddress: {
        handler(newValue) {
          this.queryParams.deliveryAddress = newValue;
          this.getList();
        }
      },
    pickType: {
        handler(newValue) {
          this.queryParams.pickType = newValue;
          this.getList();
        }
      },
    settleType: {
        handler(newValue) {
          this.queryParams.settleType = newValue;
          this.getList();
        }
      },
    preFundInterest: {
        handler(newValue) {
          this.queryParams.preFundInterest = newValue;
          this.getList();
        }
      },
    preQualityRis: {
        handler(newValue) {
          this.queryParams.preQualityRis = newValue;
          this.getList();
        }
      },
    coverPortPrice: {
        handler(newValue) {
          this.queryParams.coverPortPrice = newValue;
          this.getList();
        }
      },
    invoice: {
        handler(newValue) {
          this.queryParams.invoice = newValue;
          this.getList();
        }
      },
    principal: {
        handler(newValue) {
          this.queryParams.principal = newValue;
          this.getList();
        }
      },
    status: {
        handler(newValue) {
          this.queryParams.status = newValue;
          this.getList();
        }
      },
  },
  name: "Sales_order-table",
  dicts: ['jiayuhua_sale_order_pick_type', 'jiayuhua_sales_order_status'],
  data() {
    return {
      rateDisplay: {
        open:false,
        salesOrderId: null,
      },
      detailDisplay: {
        open: false,
        salesOrderId: null,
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
        orderNum: this.orderNum,
        orderDate: this.orderDate,
        customerId: this.customerId,
        productId: this.productId,
        packageCount: this.packageCount,
        orderCount: this.orderCount,
        orderUnitPrice: this.orderUnitPrice,
        deliveryDate: this.deliveryDate,
        deliveryPortId: this.deliveryPortId,
        deliveryAddress: this.deliveryAddress,
        pickType: this.pickType,
        settleType: this.settleType,
        preFundInterest: this.preFundInterest,
        preQualityRis: this.preQualityRis,
        coverPortPrice: this.coverPortPrice,
        invoice: this.invoice,
        principal: this.principal,
        status: this.status,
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
        id: this.id,
        orderNum: this.orderNum,
        orderDate: this.orderDate,
        customerId: this.customerId,
        productId: this.productId,
        packageCount: this.packageCount,
        orderCount: this.orderCount,
        orderUnitPrice: this.orderUnitPrice,
        deliveryDate: this.deliveryDate,
        deliveryPortId: this.deliveryPortId,
        deliveryAddress: this.deliveryAddress,
        pickType: this.pickType,
        settleType: this.settleType,
        preFundInterest: this.preFundInterest,
        preQualityRis: this.preQualityRis,
        coverPortPrice: this.coverPortPrice,
        invoice: this.invoice,
        principal: this.principal,
        status: this.status,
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
      this.title = "添加销售订单";
    },
    /** 行点击按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getSales_order(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改销售订单";
    },
    handleDetail(row) {
      this.detailDisplay.salesOrderId = row.id;
      this.detailDisplay.open = true;
    },
    handleRate(row) {
      this.rateDisplay.salesOrderId = row.id;
      this.rateDisplay.open = true;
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
              getSales_order(this.form.id).then(response => {
                this.form = response.data;
              });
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
        this.infoDisplay.open = false;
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
