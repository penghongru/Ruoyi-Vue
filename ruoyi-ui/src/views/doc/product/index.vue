<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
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
      <el-form-item label="年份" prop="year">
        <el-input
          v-model="queryParams.year"
          placeholder="请输入年份"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="类别" prop="typeName">
        <div @click="onTypeSelectClick(queryParams)">
          <el-input
            v-model="queryParams.typeName"
            placeholder="请选择类别"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="分类" prop="categoryName">
        <div @click="onCategorySelectClick(queryParams)">
          <el-input
            v-model="queryParams.categoryName"
            placeholder="请选择分类"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="颜色尺码" prop="colorSize">
        <el-input
          v-model="queryParams.colorSize"
          placeholder="请输入颜色尺码"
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
          v-hasPermi="['doc:product:add']"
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
          v-hasPermi="['doc:product:edit']"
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
          v-hasPermi="['doc:product:remove']"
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
          v-hasPermi="['doc:product:export']"
        >导出
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleImportTemplate"
        >下载导入模版
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-download"
          size="mini"
          @click="onImportClick"
        >导入商品数据
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="productList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="店铺SKU" align="center" prop="storeSku"/>
      <el-table-column label="sku" align="center" prop="sku"/>
      <el-table-column label="商品编号" align="center" prop="productNo"/>
      <el-table-column label="正规JAN" align="center" prop="jan"/>
      <el-table-column label="单价" align="center" prop="unitPrice"/>
      <el-table-column label="年份" align="center" prop="year"/>
      <el-table-column label="类别名称" align="center" prop="typeName"/>
      <el-table-column label="分类名称" align="center" prop="categoryName"/>
      <el-table-column label="图片" align="center" prop="img" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.img" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="颜色尺码" align="center" prop="colorSize"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['doc:product:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['doc:product:remove']"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改商品对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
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
              <el-input-number v-model="form.unitPrice" placeholder="请输入单价"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="年份" prop="year">
              <el-input v-model="form.year" placeholder="请输入年份"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="类别" prop="typeName">
              <div @click="onTypeSelectClick(form)">
                <el-input v-model="form.typeName" placeholder="请选择类别" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="分类" prop="categoryName">
              <div @click="onCategorySelectClick(form)">
                <el-input v-model="form.categoryName" placeholder="请选择分类" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="图片" prop="img">
              <el-input v-model="form.img" type="textarea" placeholder="请输入图片链接,逗号分隔"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="颜色尺码" prop="colorSize">
              <el-input v-model="form.colorSize" placeholder="请输入颜色尺码"/>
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

    <!-- 选择商品类别对话框 -->
    <el-dialog title="选择商品类别" :visible.sync="typeSelect.open" width="80vw" append-to-body>
      <product_type :single-select="true" @onSingleSelect="onTypeResponse"/>
    </el-dialog>
    <!-- 选择商品分类对话框 -->
    <el-dialog title="选择商品分类" :visible.sync="categorySelect.open" width="80vw" append-to-body>
      <product_category :single-select="true" @onSingleSelect="onCategoryResponse"/>
    </el-dialog>
    <!-- 选择商品分类对话框 -->
    <el-dialog title="导入商品" :visible.sync="importDialog.open" width="40vw" append-to-body>
      <file-upload
        :file-type="importDialog.fileType"
        v-model="importDialog.fileUrl"
        :limit="importDialog.limit"
      />
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="importData">确 定</el-button>
        <el-button @click="cancelImport">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addProduct, delProduct, getProduct, importProduct, listProduct, updateProduct} from "@/api/doc/product";
import Product_type from "@/views/doc/product_type/index.vue";
import Product_category from "@/views/doc/product_category/index.vue";

export default {
  name: "Product",
  components: {Product_category, Product_type},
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
    // 数量限制
    storeId: {
      type: Number,
      default: null,
    },
  },
  data() {
    return {
      selection: [],
      importDialog: {
        fileUrl: '',
        limit: 1,
        fileType: ['xlsx'],
        open: false,
      },
      categorySelect: {
        open: false,
        current: {},
      },
      typeSelect: {
        open: false,
        current: {},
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
      // 商品表格数据
      productList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        storeId: this.storeId,
        pageNum: 1,
        pageSize: 10,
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
        colorSize: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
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
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    importData() {
      importProduct(this.importDialog.fileUrl).then(res => {
        this.importDialog.open = false;
        this.importDialog.fileUrl = '';
        this.getList();
      })
    },
    cancelImport() {
      this.importDialog.open = false;
    },
    onImportClick() {
      this.importDialog.open = true;
    },
    onTypeSelectClick(row) {
      this.typeSelect.current = row;
      this.typeSelect.open = true;
    },
    onCategorySelectClick(row) {
      this.categorySelect.current = row;
      this.categorySelect.open = true;
    },
    onTypeResponse(data) {
      this.typeSelect.current.typeId = data.id;
      this.typeSelect.current.typeName = data.name;
      this.typeSelect.open = false;
    },
    onCategoryResponse(data) {
      this.categorySelect.current.categoryId = data.id;
      this.categorySelect.current.categoryName = data.name;
      this.categorySelect.open = false;
    },
    refresh(storeId) {
      this.storeId = storeId;
      this.queryParams.storeId = this.storeId;
      this.getList();
    },
    /** 查询商品列表 */
    getList() {
      this.loading = true;
      listProduct(this.queryParams).then(response => {
        this.productList = response.rows;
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
        colorSize: null,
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
      this.title = "添加商品";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProduct(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改商品";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateProduct(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProduct(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除商品编号为"' + ids + '"的数据项？').then(function () {
        return delProduct(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('doc/product/export', {
        ...this.queryParams
      }, `product_${new Date().getTime()}.xlsx`)
    },
    /** 导出按钮操作 */
    handleImportTemplate() {
      this.download('doc/product/import/template', {
        ...this.queryParams
      }, `product_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
