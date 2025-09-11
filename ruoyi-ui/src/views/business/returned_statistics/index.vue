<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="退货单号" prop="returnedNo">
        <el-input
          v-model="queryParams.returnedNo"
          placeholder="请输入退货单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="仓库" prop="storehouseName">
        <div @click="onStorehouseSelectClick(queryParams)">
          <el-input
            v-model="queryParams.storehouseName"
            placeholder="请选择仓库"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="负责人" prop="responseName">
        <div @click="onResponseSelectClick(queryParams)">
          <el-input
            v-model="queryParams.responseName"
            placeholder="请选择负责人"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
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
      <el-form-item label="退货日期">
        <el-date-picker
          v-model="dateRangeReturnedDate"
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
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['storage:returned:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="returnedList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="退货单号" align="center" prop="returnedNo"/>
      <el-table-column label="仓库" align="center" prop="storehouseName"/>
      <el-table-column label="负责人" align="center" prop="responseName"/>
      <el-table-column label="退货日期" align="center" prop="returnedDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.returnedDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="商品编号" align="center" prop="productNo"/>
      <el-table-column label="sku" align="center" prop="sku"/>
      <el-table-column label="jan" align="center" prop="jan"/>
      <el-table-column label="数量" align="center" prop="count"/>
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
    <!-- 选择仓库对话框 -->
    <el-dialog title="选择仓库" :visible.sync="storehouseSelect.open" width="80vw" append-to-body>
      <storehouse :single-select="true" @onSingleSelect="onStorehouseResponse"/>
    </el-dialog>

    <!-- 选择负责人对话框 -->
    <el-dialog title="选择负责人" :visible.sync="responseSelect.open" width="80vw" append-to-body>
      <user :single-select="true" @onSingleSelect="onResponseResponse"/>
    </el-dialog>
  </div>
</template>

<script>
import {listReturned, getReturned, delReturned, addReturned, updateReturned} from "@/api/storage/returned";
import Supplier from "@/views/doc/supplier/index.vue";
import Product from "@/views/doc/product/index.vue";
import Storehouse from "@/views/storage/storehouse/index.vue";
import User from "@/views/system/user/index.vue";
import {returnedStatistics} from "@/api/business";

export default {
  name: "Returned_statistics",
  components: {User, Storehouse, Product, Supplier},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  data() {
    return {
      storehouseSelect: {
        open: false,
        current: {},
      },
      responseSelect: {
        open: false,
        current: {},
      },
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
      checkedReturnedDetail: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 退货表格数据
      returnedList: [],
      // 退货详情表格数据
      returnedDetailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      dateRangeReturnedDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        returnedNo: null,
        storehouseId: null,
        storehouseName: null,
        responseId: null,
        responseName: null,
        supplierId: null,
        supplierName: null,
        returnedDate: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        returnedNo: [
          {required: true, message: "退货单号不能为空", trigger: "blur"}
        ],
        storehouseId: [
          {required: true, message: "仓库id不能为空", trigger: "blur"}
        ],
        storehouseName: [
          {required: true, message: "仓库名称不能为空", trigger: "blur"}
        ],
        responseId: [
          {required: true, message: "负责人id不能为空", trigger: "blur"}
        ],
        responseName: [
          {required: true, message: "负责人名称不能为空", trigger: "blur"}
        ],
        supplierId: [
          {required: true, message: "供应商id不能为空", trigger: "blur"}
        ],
        supplierName: [
          {required: true, message: "供应商名称不能为空", trigger: "blur"}
        ],
        returnedDate: [
          {required: true, message: "退货日期不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    onStorehouseSelectClick(row) {
      this.storehouseSelect.current = row;
      this.storehouseSelect.open = true;
    },
    onStorehouseResponse(data) {
      this.storehouseSelect.current.storehouseId = data.id;
      this.storehouseSelect.current.storehouseName = data.name;
      this.storehouseSelect.open = false;
    },
    onResponseSelectClick(row) {
      this.responseSelect.current = row;
      this.responseSelect.open = true;
    },
    onResponseResponse(data) {
      this.responseSelect.current.responseId = data.userId;
      this.responseSelect.current.responseName = data.nickName;
      this.responseSelect.open = false;
    },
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
    /** 查询退货列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeReturnedDate && '' != this.dateRangeReturnedDate) {
        this.queryParams.params["beginReturnedDate"] = this.dateRangeReturnedDate[0];
        this.queryParams.params["endReturnedDate"] = this.dateRangeReturnedDate[1];
      }
      returnedStatistics(this.queryParams).then(response => {
        this.returnedList = response.data;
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
        returnedNo: null,
        storehouseId: null,
        storehouseName: null,
        responseId: null,
        responseName: null,
        supplierId: null,
        supplierName: null,
        returnedDate: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.returnedDetailList = [];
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
      this.download('index/returned/statistics/export', {
        ...this.queryParams
      }, `returned_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
