<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="采购日期" prop="purchaseDate">
        <el-date-picker clearable
                        v-model="queryParams.purchaseDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择采购日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="采购单号" prop="purchaseOrder">
        <el-input
          v-model="queryParams.purchaseOrder"
          placeholder="请输入采购单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商id" prop="supplierId">
        <el-input
          v-model="queryParams.supplierId"
          placeholder="请输入供应商id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商名称" prop="supplierName">
        <el-input
          v-model="queryParams.supplierName"
          placeholder="请输入供应商名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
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
          v-hasPermi="['order:purchase:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['order:purchase:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['order:purchase:remove']"
        >删除
        </el-button>
      </el-col>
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

    <el-table v-loading="loading" :data="purchaseList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="主键id" align="center" prop="id"/>
      <el-table-column label="采购日期" align="center" prop="purchaseDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.purchaseDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="采购单号" align="center" prop="purchaseOrder"/>
      <el-table-column label="供应商id" align="center" prop="supplierId"/>
      <el-table-column label="供应商名称" align="center" prop="supplierName"/>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.ym_puchase_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['order:purchase:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['order:purchase:remove']"
          >删除
          </el-button>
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

    <!-- 添加或修改采购单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="采购日期" prop="purchaseDate">
              <el-date-picker clearable
                              v-model="form.purchaseDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择采购日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="采购单号" prop="purchaseOrder">
              <el-input v-model="form.purchaseOrder" placeholder="请输入采购单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="供应商id" prop="supplierId">
              <el-input v-model="form.supplierId" placeholder="请输入供应商id"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="供应商名称" prop="supplierName">
              <el-input v-model="form.supplierName" placeholder="请输入供应商名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.ym_puchase_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">采购单详情信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddPurchaseDetail">添加</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeletePurchaseDetail">删除</el-button>
          </el-col>
        </el-row>
        <el-table :data="purchaseDetailList" :row-class-name="rowPurchaseDetailIndex" @selection-change="handlePurchaseDetailSelectionChange" ref="purchaseDetail">
          <el-table-column type="selection" width="50" align="center"/>
          <el-table-column label="序号" align="center" prop="index" width="50"/>
          <el-table-column label="采购单号" prop="purchaseNo" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.purchaseNo" placeholder="请输入采购单号"/>
            </template>
          </el-table-column>
          <el-table-column label="数量" prop="count" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.count" placeholder="请输入数量"/>
            </template>
          </el-table-column>
          <el-table-column label="待入库数量" prop="preInCount" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.preInCount" placeholder="请输入待入库数量"/>
            </template>
          </el-table-column>
          <el-table-column label="总价" prop="totalPrice" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.totalPrice" placeholder="请输入总价"/>
            </template>
          </el-table-column>
          <el-table-column label="交货日期" prop="deliveryDate" width="240">
            <template slot-scope="scope">
              <el-date-picker clearable v-model="scope.row.deliveryDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择交货日期"/>
            </template>
          </el-table-column>
          <el-table-column label="状态" prop="status" width="150">
            <template slot-scope="scope">
              <el-select v-model="scope.row.status" placeholder="请选择状态">
                <el-option label="请选择字典生成" value=""/>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column label="商品id" prop="productId" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.productId" placeholder="请输入商品id"/>
            </template>
          </el-table-column>
          <el-table-column label="店铺SKU" prop="storeSku" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.storeSku" placeholder="请输入店铺SKU"/>
            </template>
          </el-table-column>
          <el-table-column label="sku" prop="sku" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.sku" placeholder="请输入sku"/>
            </template>
          </el-table-column>
          <el-table-column label="商品编号" prop="productNo" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.productNo" placeholder="请输入商品编号"/>
            </template>
          </el-table-column>
          <el-table-column label="正规JAN" prop="jan" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.jan" placeholder="请输入正规JAN"/>
            </template>
          </el-table-column>
          <el-table-column label="单价" prop="unitPrice" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.unitPrice" placeholder="请输入单价"/>
            </template>
          </el-table-column>
          <el-table-column label="年份" prop="year" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.year" placeholder="请输入年份"/>
            </template>
          </el-table-column>
          <el-table-column label="类别id" prop="typeId" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.typeId" placeholder="请输入类别id"/>
            </template>
          </el-table-column>
          <el-table-column label="类别名称" prop="typeName" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.typeName" placeholder="请输入类别名称"/>
            </template>
          </el-table-column>
          <el-table-column label="分类id" prop="categoryId" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.categoryId" placeholder="请输入分类id"/>
            </template>
          </el-table-column>
          <el-table-column label="分类名称" prop="categoryName" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.categoryName" placeholder="请输入分类名称"/>
            </template>
          </el-table-column>
        </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listPurchase, getPurchase, delPurchase, addPurchase, updatePurchase} from "@/api/order/purchase";

export default {
  name: "Purchase",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['ym_puchase_status'],
  data() {
    return {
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
    /** 查询采购单列表 */
    getList() {
      this.loading = true;
      listPurchase(this.queryParams).then(response => {
        this.purchaseList = response.rows;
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
    // 多选框选中数据
    handleSelectionChange(selection) {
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
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加采购单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getPurchase(id).then(response => {
        this.form = response.data;
        this.purchaseDetailList = response.data.purchaseDetailList;
        this.open = true;
        this.title = "修改采购单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.purchaseDetailList = this.purchaseDetailList;
          if (this.form.id != null) {
            updatePurchase(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPurchase(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除采购单编号为"' + ids + '"的数据项？').then(function () {
        return delPurchase(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 采购单详情序号 */
    rowPurchaseDetailIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 采购单详情添加按钮操作 */
    handleAddPurchaseDetail() {
      let obj = {};
      obj.purchaseNo = "";
      obj.count = "";
      obj.preInCount = "";
      obj.totalPrice = "";
      obj.deliveryDate = "";
      obj.status = "";
      obj.productId = "";
      obj.storeSku = "";
      obj.sku = "";
      obj.productNo = "";
      obj.jan = "";
      obj.unitPrice = "";
      obj.year = "";
      obj.typeId = "";
      obj.typeName = "";
      obj.categoryId = "";
      obj.categoryName = "";
      obj.img = "";
      this.purchaseDetailList.push(obj);
    },
    /** 采购单详情删除按钮操作 */
    handleDeletePurchaseDetail() {
      if (this.checkedPurchaseDetail.length == 0) {
        this.$modal.msgError("请先选择要删除的采购单详情数据");
      } else {
        const purchaseDetailList = this.purchaseDetailList;
        const checkedPurchaseDetail = this.checkedPurchaseDetail;
        this.purchaseDetailList = purchaseDetailList.filter(function (item) {
          return checkedPurchaseDetail.indexOf(item.index) == -1
      });
      }
    },
    /** 复选框选中数据 */
    handlePurchaseDetailSelectionChange(selection) {
      this.checkedPurchaseDetail = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('order/purchase/export', {
        ...this.queryParams
      }, `purchase_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
