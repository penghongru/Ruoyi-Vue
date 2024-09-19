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
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['storage:returned:add']"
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
          v-hasPermi="['storage:returned:edit']"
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
          v-hasPermi="['storage:returned:remove']"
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
          v-hasPermi="['storage:returned:export']"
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
        >导入采购单数据
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="returnedList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="退货单号" align="center" prop="returnedNo"/>
      <el-table-column label="仓库" align="center" prop="storehouseName"/>
      <el-table-column label="负责人" align="center" prop="responseName"/>
      <el-table-column label="供应商" align="center" prop="supplierName"/>
      <el-table-column label="退货日期" align="center" prop="returnedDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.returnedDate, '{y}-{m}-{d}') }}</span>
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
            v-hasPermi="['storage:returned:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['storage:returned:remove']"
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

    <!-- 添加或修改退货对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="退货单号" prop="returnedNo">
              <el-input v-model="form.returnedNo" placeholder="为空时自动生成"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="仓库" prop="storehouseName">
              <div @click="onStorehouseSelectClick(form)">
                <el-input v-model="form.storehouseName" placeholder="请选择仓库" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="负责人" prop="responseName">
              <div @click="onResponseSelectClick(form)">
                <el-input v-model="form.responseName" placeholder="请选择负责人" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="供应商" prop="supplierName">
              <div @click="onSupplierSelectClick(form)">
                <el-input v-model="form.supplierName" placeholder="请选择供应商" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="退货日期" prop="returnedDate">
              <el-date-picker clearable
                              v-model="form.returnedDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择退货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">退货详情信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="success" icon="el-icon-circle-plus-outline" size="mini" @click="selectProduct">添加产品</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteReturnedDetail">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button
              type="primary"
              plain
              icon="el-icon-download"
              size="mini"
              @click="handleProductImportTemplate"
            >下载产品导入模版
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button
              type="primary"
              plain
              icon="el-icon-download"
              size="mini"
              @click="onImportProductClick"
            >导入订单产品数据
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button
              type="primary"
              plain
              icon="el-icon-download"
              size="mini"
              @click="onScanCodeClick"
            >条形码录入
            </el-button>
          </el-col>
        </el-row>
        <el-table :data="returnedDetailList" :row-class-name="rowReturnedDetailIndex" @selection-change="handleReturnedDetailSelectionChange" ref="returnedDetail">
          <el-table-column type="selection" width="50" align="center"/>
          <el-table-column label="序号" align="center" prop="index" width="50"/>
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
          <el-table-column label="单价" prop="unitPrice" width="250">
            <template slot-scope="scope">
              <el-input-number v-model="scope.row.unitPrice" placeholder="请输入单价"/>
            </template>
          </el-table-column>
          <el-table-column label="数量" prop="count" width="250">
            <template slot-scope="scope">
              <el-input-number v-model="scope.row.count" placeholder="请输入数量"/>
            </template>
          </el-table-column>
        </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 选择供应商对话框 -->
    <product-multiple-select ref="productMultipleSelect"/>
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

    <!-- 选择供应商对话框 -->
    <el-dialog title="选择负责人" :visible.sync="supplierSelect.open" width="80vw" append-to-body>
      <supplier :single-select="true" @onSingleSelect="onSupplierResponse"/>
    </el-dialog>
    <!-- 选择商品分类对话框 -->
    <el-dialog title="导入退款" :visible.sync="importDialog.open" width="40vw" append-to-body>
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
    <!-- 选择订单导入对话框 -->
    <el-dialog title="导入退款商品" :visible.sync="importProductDialog.open" width="40vw" append-to-body>
      <file-upload
        :file-type="importProductDialog.fileType"
        v-model="importProductDialog.fileUrl"
        :limit="importProductDialog.limit"
      />
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="importProductData">确 定</el-button>
        <el-button @click="cancelProductImport">取 消</el-button>
      </div>
    </el-dialog>
    <scan-code-dialog ref="scanCodeDialog"/>
  </div>
</template>

<script>
import {listReturned, getReturned, delReturned, addReturned, updateReturned, importReturned, importProductReturned} from "@/api/storage/returned";
import Supplier from "@/views/doc/supplier/index.vue";
import Product from "@/views/doc/product/index.vue";
import Storehouse from "@/views/storage/storehouse/index.vue";
import User from "@/views/system/user/index.vue";
import ScanCodeDialog from "@/components/ScanCodeDialog/index.vue";
import ProductMultipleSelect from "@/views/doc/product/product-multiple-select.vue";

export default {
  name: "Returned",
  components: {ProductMultipleSelect, ScanCodeDialog, User, Storehouse, Product, Supplier},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  data() {
    return {
      scanProductDialog: {
        code: '',
        open: false,
      },
      importDialog: {
        fileUrl: '',
        limit: 1,
        fileType: ['xlsx'],
        open: false,
      },
      importProductDialog: {
        fileUrl: '',
        limit: 1,
        fileType: ['xlsx'],
        open: false,
      },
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
    selectProduct() {
      this.$refs.productMultipleSelect.startMultipleSelect(row => {
        for (let i = 0; i < row.length; i++) {
          let contains = false;
          for (let j = 0; j < this.returnedDetailList.length; j++) {
            if (!contains) {
              if (this.returnedDetailList[j].productId === row[i].id) {
                contains = true;
              }
            }
          }
          if (!contains) {
            let product = {};
            Object.assign(product, row[i]);
            product.productId = product.id;
            product.id = null;
            this.returnedDetailList.push(product)
          }
        }
      });
    },
    onScanCodeClick() {
      this.$refs.scanCodeDialog.startScanProduct(this.returnedDetailList)
    },
    importProductData() {
      importProductReturned(this.importProductDialog.fileUrl).then(res => {
        if (res.code === 200) {
          this.returnedDetailList.push.apply(this.returnedDetailList, res.data);
        }
      })
    },
    cancelProductImport() {
      this.importProductDialog.open = false;
    },
    onImportProductClick() {
      this.importProductDialog.open = true;
    },
    importData() {
      console.log(this.importDialog.fileUrl)
      importReturned(this.importDialog.fileUrl).then(res => {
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
      listReturned(this.queryParams).then(response => {
        this.returnedList = response.rows;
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
      this.title = "添加退货";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getReturned(id).then(response => {
        this.form = response.data;
        this.returnedDetailList = response.data.returnedDetailList;
        this.open = true;
        this.title = "修改退货";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.returnedDetailList = this.returnedDetailList;
          if (this.form.id != null) {
            updateReturned(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addReturned(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除退货编号为"' + ids + '"的数据项？').then(function () {
        return delReturned(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 退货详情序号 */
    rowReturnedDetailIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 退货详情添加按钮操作 */
    handleAddReturnedDetail() {
      let obj = {};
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
      obj.count = "";
      obj.remark = "";
      this.returnedDetailList.push(obj);
    },
    /** 退货详情删除按钮操作 */
    handleDeleteReturnedDetail() {
      if (this.checkedReturnedDetail.length == 0) {
        this.$modal.msgError("请先选择要删除的退货详情数据");
      } else {
        const returnedDetailList = this.returnedDetailList;
        const checkedReturnedDetail = this.checkedReturnedDetail;
        this.returnedDetailList = returnedDetailList.filter(function (item) {
          return checkedReturnedDetail.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleReturnedDetailSelectionChange(selection) {
      this.checkedReturnedDetail = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('storage/returned/export', {
        ...this.queryParams
      }, `returned_${new Date().getTime()}.xlsx`)
    },
    /** 导出按钮操作 */
    handleImportTemplate() {
      this.download('storage/returned/import/template', {
        ...this.queryParams
      }, `returned_${new Date().getTime()}.xlsx`)
    },
    /** 导出按钮操作 */
    handleProductImportTemplate() {
      this.download('storage/returned/product/import/template', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
