<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="采购单id" prop="purchaseId">
        <el-input
          v-model="queryParams.purchaseId"
          placeholder="请输入采购单id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="采购单号" prop="purchaseNo">
        <el-input
          v-model="queryParams.purchaseNo"
          placeholder="请输入采购单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="冲销日期" prop="writeOffDate">
        <el-date-picker clearable
                        v-model="queryParams.writeOffDate"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择冲销日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="商品id" prop="productId">
        <el-input
          v-model="queryParams.productId"
          placeholder="请输入商品id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="店铺SKU" prop="storeSku">
        <el-input
          v-model="queryParams.storeSku"
          placeholder="请输入店铺SKU"
          clearable
          @keyup.enter.native="handleQuery"
        />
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
      <el-form-item label="单价" prop="unitPrice">
        <el-input
          v-model="queryParams.unitPrice"
          placeholder="请输入单价"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="年份" prop="year">
        <el-input
          v-model="queryParams.year"
          placeholder="请输入年份"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="类别id" prop="typeId">
        <el-input
          v-model="queryParams.typeId"
          placeholder="请输入类别id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="类别名称" prop="typeName">
        <el-input
          v-model="queryParams.typeName"
          placeholder="请输入类别名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="分类id" prop="categoryId">
        <el-input
          v-model="queryParams.categoryId"
          placeholder="请输入分类id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="分类名称" prop="categoryName">
        <el-input
          v-model="queryParams.categoryName"
          placeholder="请输入分类名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="冲销数量" prop="count">
        <el-input
          v-model="queryParams.count"
          placeholder="请输入冲销数量"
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
          v-hasPermi="['order:purchase_write_off:add']"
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
          v-hasPermi="['order:purchase_write_off:edit']"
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
          v-hasPermi="['order:purchase_write_off:remove']"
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
          v-hasPermi="['order:purchase_write_off:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="purchase_write_offList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="主键id" align="center" prop="id"/>
      <el-table-column label="采购单id" align="center" prop="purchaseId"/>
      <el-table-column label="采购单号" align="center" prop="purchaseNo"/>
      <el-table-column label="冲销日期" align="center" prop="writeOffDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.writeOffDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="商品id" align="center" prop="productId"/>
      <el-table-column label="店铺SKU" align="center" prop="storeSku"/>
      <el-table-column label="sku" align="center" prop="sku"/>
      <el-table-column label="商品编号" align="center" prop="productNo"/>
      <el-table-column label="正规JAN" align="center" prop="jan"/>
      <el-table-column label="单价" align="center" prop="unitPrice"/>
      <el-table-column label="年份" align="center" prop="year"/>
      <el-table-column label="类别id" align="center" prop="typeId"/>
      <el-table-column label="类别名称" align="center" prop="typeName"/>
      <el-table-column label="分类id" align="center" prop="categoryId"/>
      <el-table-column label="分类名称" align="center" prop="categoryName"/>
      <el-table-column label="图片" align="center" prop="img"/>
      <el-table-column label="冲销数量" align="center" prop="count"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['order:purchase_write_off:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['order:purchase_write_off:remove']"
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

    <!-- 添加或修改采购冲销对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="采购单id" prop="purchaseId">
              <el-input v-model="form.purchaseId" placeholder="请输入采购单id"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="采购单号" prop="purchaseNo">
              <el-input v-model="form.purchaseNo" placeholder="请输入采购单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="冲销日期" prop="writeOffDate">
              <el-date-picker clearable
                              v-model="form.writeOffDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择冲销日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品id" prop="productId">
              <el-input v-model="form.productId" placeholder="请输入商品id"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="店铺SKU" prop="storeSku">
              <el-input v-model="form.storeSku" placeholder="请输入店铺SKU"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="sku" prop="sku">
              <el-input v-model="form.sku" placeholder="请输入sku"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品编号" prop="productNo">
              <el-input v-model="form.productNo" placeholder="请输入商品编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="正规JAN" prop="jan">
              <el-input v-model="form.jan" placeholder="请输入正规JAN"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单价" prop="unitPrice">
              <el-input v-model="form.unitPrice" placeholder="请输入单价"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="年份" prop="year">
              <el-input v-model="form.year" placeholder="请输入年份"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="类别id" prop="typeId">
              <el-input v-model="form.typeId" placeholder="请输入类别id"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="类别名称" prop="typeName">
              <el-input v-model="form.typeName" placeholder="请输入类别名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="分类id" prop="categoryId">
              <el-input v-model="form.categoryId" placeholder="请输入分类id"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="分类名称" prop="categoryName">
              <el-input v-model="form.categoryName" placeholder="请输入分类名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="图片" prop="img">
              <el-input v-model="form.img" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="冲销数量" prop="count">
              <el-input v-model="form.count" placeholder="请输入冲销数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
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
import {listPurchase_write_off, getPurchase_write_off, delPurchase_write_off, addPurchase_write_off, updatePurchase_write_off} from "@/api/order/purchase_write_off";

export default {
  name: "Purchase_write_off",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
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
      // 采购冲销表格数据
      purchase_write_offList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        purchaseId: null,
        purchaseNo: null,
        writeOffDate: null,
        productId: null,
        storeSku: null,
        sku: null,
        productNo: null,
        jan: null,
        unitPrice: null,
        year: null,
        typeId: null,
        typeName: null,
        categoryId: null,
        categoryName: null,
        img: null,
        count: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        purchaseId: [
          {required: true, message: "采购单id不能为空", trigger: "blur"}
        ],
        purchaseNo: [
          {required: true, message: "采购单号不能为空", trigger: "blur"}
        ],
        writeOffDate: [
          {required: true, message: "冲销日期不能为空", trigger: "blur"}
        ],
        productId: [
          {required: true, message: "商品id不能为空", trigger: "blur"}
        ],
        storeSku: [
          {required: true, message: "店铺SKU不能为空", trigger: "blur"}
        ],
        sku: [
          {required: true, message: "sku不能为空", trigger: "blur"}
        ],
        productNo: [
          {required: true, message: "商品编号不能为空", trigger: "blur"}
        ],
        jan: [
          {required: true, message: "正规JAN不能为空", trigger: "blur"}
        ],
        count: [
          {required: true, message: "冲销数量不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询采购冲销列表 */
    getList() {
      this.loading = true;
      listPurchase_write_off(this.queryParams).then(response => {
        this.purchase_write_offList = response.rows;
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
        purchaseId: null,
        purchaseNo: null,
        writeOffDate: null,
        productId: null,
        storeSku: null,
        sku: null,
        productNo: null,
        jan: null,
        unitPrice: null,
        year: null,
        typeId: null,
        typeName: null,
        categoryId: null,
        categoryName: null,
        img: null,
        count: null,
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
      this.title = "添加采购冲销";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getPurchase_write_off(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改采购冲销";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updatePurchase_write_off(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPurchase_write_off(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除采购冲销编号为"' + ids + '"的数据项？').then(function () {
        return delPurchase_write_off(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('order/purchase_write_off/export', {
        ...this.queryParams
      }, `purchase_write_off_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
