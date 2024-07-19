<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="采购单号" prop="purchaseOrder">
        <el-input
          v-model="queryParams.purchaseOrder"
          placeholder="请输入采购单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商" prop="supplierName">
        <div @click="onSupplierSelectClick(queryParams)">
          <el-input
            v-model="queryParams.supplierName"
            placeholder="请选择供应商"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.ym_puchase_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="采购日期">
        <el-date-picker
          v-model="dateRangePurchaseDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="交货日期">
        <el-date-picker
          v-model="dateRangeDeliveryDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="sku" prop="sku">
        <el-input
          v-model="queryParams.sku"
          placeholder="请输入sku"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品编号" prop="productNo">
        <el-input
          v-model="queryParams.productNo"
          placeholder="请输入商品编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="正规JAN" prop="jan">
        <el-input
          v-model="queryParams.jan"
          placeholder="请输入正规JAN"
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
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['order:purchase:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="purchaseList">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="采购日期" align="center" prop="purchaseDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.purchaseDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="交货日期" align="center" prop="deliveryDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="采购单号" align="center" prop="purchaseOrder"/>
      <el-table-column label="供应商名称" align="center" prop="supplierName"/>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.ym_puchase_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="sku" align="center" prop="sku"/>
      <el-table-column label="商品编号" align="center" prop="productNo"/>
      <el-table-column label="jan" align="center" prop="jan"/>
      <el-table-column label="单价" align="center" prop="unitPrice"/>
      <el-table-column label="数量" align="center" prop="count"/>
      <el-table-column label="总价" align="center" prop="totalPrice">
        <template slot-scope="scope">
          <span>{{ scope.row.count * scope.row.unitPrice }}</span>
        </template>
      </el-table-column>
      <el-table-column label="冲销数量" align="center" prop="writeOffCount"/>
      <el-table-column label="实际数量" align="center" prop="actualCount">
        <template slot-scope="scope">
          <span>{{ scope.row.count - scope.row.writeOffCount }}</span>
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

    <!-- 选择供应商对话框 -->
    <el-dialog title="选择供应商" :visible.sync="supplierSelect.open" width="80vw" append-to-body>
      <supplier :single-select="true" @onSingleSelect="onSupplierResponse"/>
    </el-dialog>
    <!-- 选择商品对话框 -->
    <el-dialog title="选择商品" :visible.sync="productSelect.open" width="80vw" append-to-body>
      <product :single-select="true" @onSingleSelect="onProductResponse"/>
    </el-dialog>
  </div>
</template>

<script>
import {listPurchase, getPurchase, delPurchase, addPurchase, updatePurchase} from "@/api/order/purchase";
import Supplier from "@/views/doc/supplier/index.vue";
import Product from "@/views/doc/product/index.vue";
import {purchaseStatistics} from "@/api/business";

export default {
  name: "Purchase",
  components: {Product, Supplier},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['ym_puchase_status', 'ym_puchase_detail_status'],
  data() {
    return {
      supplierSelect: {
        open: false,
        current: {},
      },
      productSelect: {
        open: false,
        current: {},
      },
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedPurchaseDetail: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 采购单表格数据
      purchaseList: [],
      // 采购单详情表格数据
      purchaseDetailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      dateRangePurchaseDate: [],
      // 图片时间范围
      dateRangeDeliveryDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        purchaseDate: null,
        purchaseOrder: null,
        supplierId: null,
        supplierName: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        purchaseDate: [
          {required: true, message: "采购日期不能为空", trigger: "blur"}
        ],
        purchaseOrder: [
          {required: true, message: "采购单号不能为空", trigger: "blur"}
        ],
        supplierId: [
          {required: true, message: "供应商id不能为空", trigger: "blur"}
        ],
        supplierName: [
          {required: true, message: "供应商名称不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    onSupplierSelectClick(row) {
      this.supplierSelect.current = row;
      this.supplierSelect.open = true;
    },
    onSupplierResponse(data) {
      this.supplierSelect.current.supplierId = data.id;
      this.supplierSelect.current.supplierName = data.name;
      this.supplierSelect.open = false;
    },
    onProductSelectClick(row) {
      this.productSelect.current = row;
      this.productSelect.open = true;
    },
    onProductResponse(data) {
      this.productSelect.current.categoryId = data.categoryId;
      this.productSelect.current.categoryName = data.categoryName;
      this.productSelect.current.productId = data.id;
      this.productSelect.current.img = data.img;
      this.productSelect.current.jan = data.jan;
      this.productSelect.current.productNo = data.productNo;
      this.productSelect.current.sku = data.sku;
      this.productSelect.current.storeSku = data.storeSku;
      this.productSelect.current.typeId = data.typeId;
      this.productSelect.current.typeName = data.typeName;
      this.productSelect.current.unitPrice = data.unitPrice;
      this.productSelect.current.year = data.year;
      this.productSelect.open = false;
    },
    /** 查询采购单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangePurchaseDate && '' != this.dateRangePurchaseDate) {
        this.queryParams.params["beginPurchaseDate"] = this.dateRangePurchaseDate[0];
        this.queryParams.params["endPurchaseDate"] = this.dateRangePurchaseDate[1];
      }
      if (null != this.dateRangeDeliveryDate && '' != this.dateRangeDeliveryDate) {
        this.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
        this.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
      }
      purchaseStatistics(this.queryParams).then(response => {
        this.purchaseList = response.data;
        this.total = response.data.length;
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
        purchaseDate: null,
        purchaseOrder: null,
        supplierId: null,
        supplierName: null,
        status: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.purchaseDetailList = [];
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
    /** 导出按钮操作 */
    handleExport() {
      this.download('index/purchase/statistics/export', {
        ...this.queryParams
      }, `purchase_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
