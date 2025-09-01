<template>
  <div class="app-container">
    <el-form class="search-box" v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="客户编号" prop="customerId">
        <el-input
          v-model="queryParams.customerId"
          clearable
          placeholder="请输入客户编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="客户名称" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          clearable
          placeholder="请输入客户名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="生产日期">
        <el-date-picker
          v-model="dateRangeProductionDate"
          end-placeholder="结束日期"
          range-separator="-"
          start-placeholder="开始日期"
          style="width: 240px"
          type="daterange"
          value-format="yyyy-MM-dd"
        ></el-date-picker>
      </el-form-item>
      <!-- <el-form-item label="产品编号" prop="productId">
        <el-input
          v-model="queryParams.productId"
          clearable
          placeholder="请输入产品编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="产品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          clearable
          placeholder="请输入产品名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="产品单位" prop="productUnit">
        <el-input
          v-model="queryParams.productUnit"
          clearable
          placeholder="请输入产品单位"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- <el-form-item label="合格数量" prop="qualifiedCount">
        <el-input
          v-model="queryParams.qualifiedCount"
          clearable
          placeholder="请输入合格数量"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="不合格数量" prop="unqualifiedCount">
        <el-input
          v-model="queryParams.unqualifiedCount"
          clearable
          placeholder="请输入不合格数量"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:product_monitor:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:product_monitor:edit']"
          :disabled="single"
          icon="el-icon-edit"
          plain
          size="mini"
          type="success"
          @click="handleUpdate"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:product_monitor:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:product_monitor:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          :disabled="multiple"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="product_monitorList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="编号" prop="id" width="75"/>
      <el-table-column align="center" label="客户名称" prop="customerId">
        <template slot-scope="scope">
          <CustomerInfo :customer-id="scope.row.customerId" />
        </template>
      </el-table-column>
      <el-table-column align="center" label="生产日期" prop="productionDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.productionDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="产品名称">
        <template slot-scope="scope">
          <ProductInfo :product-id="scope.row.productId" />
        </template>
      </el-table-column>
      <el-table-column align="center" label="产品单位" prop="productUnit" width="75"/>
      <el-table-column align="center" label="合格数量" prop="qualifiedCount" width="115"/>
      <el-table-column align="center" label="不合格数量" prop="unqualifiedCount" width="115"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="110">
        <template slot-scope="scope">
          <div>
            <el-button
              v-hasPermi="['business:product_monitor:edit']"
              icon="el-icon-edit"
              size="mini"
              type="text"
              @click="handleUpdate(scope.row)"
            >修改生产
            </el-button>
          </div>
          <div>
            <el-button
              v-hasPermi="['business:product_monitor:remove']"
              icon="el-icon-delete"
              size="mini"
              type="text"
              @click="handleDelete(scope.row)"
            >删除生产
            </el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <el-row v-if="multipleSelect" :gutter="20">
      <el-col :offset="22" :span="1.5" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
      v-if="!multipleSelect"
      v-show="total>0"
      :limit.sync="queryParams.pageSize"
      :page.sync="queryParams.pageNum"
      :total="total"
      @pagination="getList"
    />

    <!-- 添加或修改生产管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="客户" prop="customerId">
              <ChoiceCustomer v-model="form.customerId" placeholder="请输入客户"/>
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称"/>
            </el-form-item>
          </el-col> -->
          <el-col :span="12">
            <el-form-item label="生产日期" prop="productionDate">
              <el-date-picker v-model="form.productionDate"
                              clearable
                              placeholder="请选择生产日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="产品编号" prop="productId">
              <ChoiceProduct v-model="form.productId" />
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="产品名称" prop="productName">
              <el-input v-model="form.productName" placeholder="请输入产品名称"/>
            </el-form-item>
          </el-col> -->
          <el-col :span="12">
            <el-form-item label="产品单位" prop="productUnit">
              <el-input v-model="form.productUnit" placeholder="请输入产品单位"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="合格数量" prop="qualifiedCount">
              <el-input v-model="form.qualifiedCount" placeholder="请输入合格数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="不合格数量" prop="unqualifiedCount">
              <el-input v-model="form.unqualifiedCount" placeholder="请输入不合格数量"/>
            </el-form-item>
          </el-col>
          <!-- <el-col :span="12">
            <el-form-item label="删除标志" prop="delFlag">
              <el-input v-model="form.delFlag" placeholder="请输入删除标志"/>
            </el-form-item>
          </el-col> -->
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel" class="m-r">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addProduct_monitor,
  delProduct_monitor,
  getProduct_monitor,
  listProduct_monitor,
  updateProduct_monitor
} from "@/api/business/product_monitor";
import { ProductInfo, ChoiceProduct } from "@/components/ProductManage";
import { ChoiceCustomer, CustomerInfo } from "@/components/CustomerManage";

export default {
  name: "Product_monitor",
  components: {
    CustomerInfo,
    ChoiceCustomer,
    ProductInfo,
    ChoiceProduct
  },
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
      // 生产管理表格数据
      product_monitorList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 删除标志时间范围
      dateRangeProductionDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        customerId: null,
        customerName: null,
        productionDate: null,
        productId: null,
        productName: null,
        productUnit: null,
        qualifiedCount: null,
        unqualifiedCount: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询生产管理列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeProductionDate && '' != this.dateRangeProductionDate) {
        this.queryParams.params["beginProductionDate"] = this.dateRangeProductionDate[0];
        this.queryParams.params["endProductionDate"] = this.dateRangeProductionDate[1];
      }
      listProduct_monitor(this.queryParams).then(response => {
        this.product_monitorList = response.rows;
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
        customerId: null,
        customerName: null,
        productionDate: null,
        productId: null,
        productName: null,
        productUnit: null,
        qualifiedCount: null,
        unqualifiedCount: null,
        delFlag: null,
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
      this.dateRangeProductionDate = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.selection = selection;
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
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
      this.title = "添加生产管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProduct_monitor(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改生产管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateProduct_monitor(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProduct_monitor(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除生产管理编号为"' + ids + '"的数据项？').then(function () {
        return delProduct_monitor(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/product_monitor/export', {
        ...this.queryParams
      }, `product_monitor_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
