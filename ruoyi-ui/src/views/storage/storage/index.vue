<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="入库单号" prop="storageNo">
        <el-input
          v-model="queryParams.storageNo"
          placeholder="请输入入库单号"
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
      <el-form-item label="入库日期">
        <el-date-picker
          v-model="dateRangeStorageDate"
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
          v-hasPermi="['storage:storage:add']"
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
          v-hasPermi="['storage:storage:edit']"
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
          v-hasPermi="['storage:storage:remove']"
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
          v-hasPermi="['storage:storage:export']"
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
        >导入数据
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storageList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="入库单号" align="center" prop="storageNo"/>
      <el-table-column label="仓库名称" align="center" prop="storehouseName"/>
      <el-table-column label="负责人名称" align="center" prop="responseName"/>
      <el-table-column label="供应商名称" align="center" prop="supplierName"/>
      <el-table-column label="入库日期" align="center" prop="storageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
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
            v-hasPermi="['storage:storage:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['storage:storage:remove']"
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

    <!-- 添加或修改入库对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="入库单号" prop="storageNo">
              <el-input v-model="form.storageNo" placeholder="为空时自动生成"/>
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
            <el-form-item label="入库日期" prop="storageDate">
              <el-date-picker clearable
                              v-model="form.storageDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择入库日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">入库详情信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="success" icon="el-icon-circle-plus-outline" size="mini" @click="selectProduct">添加产品</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteStorageDetail">删除</el-button>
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
        <el-table :data="storageDetailList" :row-class-name="rowStorageDetailIndex" @selection-change="handleStorageDetailSelectionChange" ref="storageDetail">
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
    <el-dialog title="选择供应商" :visible.sync="supplierSelect.open" width="80vw" append-to-body>
      <supplier :single-select="true" @onSingleSelect="onSupplierResponse"/>
    </el-dialog>
    <!-- 选择商品对话框 -->
    <product-multiple-select ref="productMultipleSelect"/>
    <!-- 选择仓库对话框 -->
    <el-dialog title="选择仓库" :visible.sync="storehouseSelect.open" width="80vw" append-to-body>
      <storehouse :single-select="true" @onSingleSelect="onStorehouseResponse"/>
    </el-dialog>

    <!-- 选择负责人对话框 -->
    <el-dialog title="选择负责人" :visible.sync="responseSelect.open" width="80vw" append-to-body>
      <user :single-select="true" @onSingleSelect="onResponseResponse"/>
    </el-dialog>
    <!-- 选择商品分类对话框 -->
    <el-dialog title="导入入库" :visible.sync="importDialog.open" width="40vw" append-to-body>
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
    <el-dialog title="导入入库商品" :visible.sync="importProductDialog.open" width="40vw" append-to-body>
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
import {listStorage, getStorage, delStorage, addStorage, updateStorage, importStorage, importProductStorage} from "@/api/storage/storage";
import User from "@/views/system/user/index.vue";
import Storehouse from "@/views/storage/storehouse/index.vue";
import Supplier from "@/views/doc/supplier/index.vue";
import Product from "@/views/doc/product/index.vue";
import ScanCodeDialog from "@/components/ScanCodeDialog/index.vue";
import ProductMultipleSelect from "@/views/doc/product/product-multiple-select.vue";

export default {
  name: "Storage",
  components: {ProductMultipleSelect, ScanCodeDialog, Product, Supplier, Storehouse, User},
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
      checkedStorageDetail: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 入库表格数据
      storageList: [],
      // 入库详情表格数据
      storageDetailList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      // 更新时间时间范围
      dateRangeStorageDate: [],
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        storageNo: null,
        storehouseId: null,
        storehouseName: null,
        responseId: null,
        responseName: null,
        supplierId: null,
        supplierName: null,
        storageDate: null,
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
        storageDate: [
          {required: true, message: "入库日期不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /**
     * 生成合并键
     * 基于以下字段：storage_id, product_id, store_sku, sku, product_no, jan, unit_price, year, type_id, type_name, category_id, category_name, img
     */
    generateMergeKey(item) {
      return [
        item.storageId || '',
        item.productId || '',
        item.storeSku || '',
        item.sku || '',
        item.productNo || '',
        item.jan || '',
        item.unitPrice || '',
        item.year || '',
        item.typeId || '',
        item.typeName || '',
        item.categoryId || '',
        item.categoryName || '',
        item.img || ''
      ].join('|');
    },

    /**
     * 合并入库详情数据
     * 相同合并键的记录会合并count字段
     */
    mergeStorageDetailList(newDataList) {
      if (!newDataList || newDataList.length === 0) {
        return;
      }

      // 创建现有数据的合并键映射
      const existingMap = new Map();
      this.storageDetailList.forEach((item, index) => {
        const key = this.generateMergeKey(item);
        existingMap.set(key, {item, index});
      });

      // 处理新数据
      newDataList.forEach(newItem => {
        const key = this.generateMergeKey(newItem);
        const existing = existingMap.get(key);

        if (existing) {
          // 合并数量
          const existingCount = parseFloat(existing.item.count) || 0;
          const newCount = parseFloat(newItem.count) || 0;
          existing.item.count = existingCount + newCount;

          // 合并备注
          if (newItem.remark && newItem.remark.trim()) {
            if (existing.item.remark && existing.item.remark.trim()) {
              existing.item.remark = existing.item.remark + '; ' + newItem.remark;
            } else {
              existing.item.remark = newItem.remark;
            }
          }
        } else {
          // 新增记录
          this.storageDetailList.push(newItem);
          // 更新映射
          existingMap.set(key, {
            item: newItem,
            index: this.storageDetailList.length - 1
          });
        }
      });
    },

    selectProduct() {
      this.$refs.productMultipleSelect.startMultipleSelect(row => {
        const newProducts = [];

        for (let i = 0; i < row.length; i++) {
          let product = {};
          Object.assign(product, row[i]);
          product.productId = product.id;
          product.id = null;
          product.count = 1; // 默认数量为1
          newProducts.push(product);
        }

        // 使用合并逻辑添加产品
        this.mergeStorageDetailList(newProducts);
      });
    },
    onScanCodeClick() {
      // 传递一个回调函数来处理扫码结果
      this.$refs.scanCodeDialog.startScanProduct(this.storageDetailList, (scannedProducts) => {
        // 使用合并逻辑处理扫码得到的产品
        this.mergeStorageDetailList(scannedProducts);
      });
    },
    importProductData() {
      if (!this.importProductDialog.fileUrl) {
        this.$modal.msgError("请先选择要导入的文件");
        return;
      }

      this.$modal.loading("正在导入数据，请稍候...");

      importProductStorage(this.importProductDialog.fileUrl).then(res => {
        this.$modal.closeLoading();

        if (res.code === 200) {
          // 合并数据到现有列表中
          this.mergeStorageDetailList(res.data);

          // 关闭弹窗
          this.importProductDialog.open = false;
          this.importProductDialog.fileUrl = '';

          // 显示成功消息
          this.$modal.msgSuccess(`成功导入 ${res.data.length} 条商品数据`);
        } else {
          this.$modal.msgError(res.msg || "导入失败");
        }
      }).catch(error => {
        this.$modal.closeLoading();
        console.error('导入失败:', error);
        this.$modal.msgError("导入失败，请检查文件格式或网络连接");
      });
    },
    cancelProductImport() {
      this.importProductDialog.open = false;
    },
    onImportProductClick() {
      this.importProductDialog.open = true;
    },
    importData() {
      importStorage(this.importDialog.fileUrl).then(res => {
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
    /** 查询入库列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeStorageDate && '' != this.dateRangeStorageDate) {
        this.queryParams.params["beginStorageDate"] = this.dateRangeStorageDate[0];
        this.queryParams.params["endStorageDate"] = this.dateRangeStorageDate[1];
      }
      listStorage(this.queryParams).then(response => {
        this.storageList = response.rows;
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
        storageNo: null,
        storehouseId: null,
        storehouseName: null,
        responseId: null,
        responseName: null,
        supplierId: null,
        supplierName: null,
        storageDate: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.storageDetailList = [];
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
      this.title = "添加入库";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getStorage(id).then(response => {
        this.form = response.data;
        this.storageDetailList = response.data.storageDetailList;
        this.open = true;
        this.title = "修改入库";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.storageDetailList = this.storageDetailList;
          if (this.form.id != null) {
            updateStorage(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addStorage(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除入库编号为"' + ids + '"的数据项？').then(function () {
        return delStorage(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 入库详情序号 */
    rowStorageDetailIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 入库详情添加按钮操作 */
    handleAddStorageDetail() {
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
      this.storageDetailList.push(obj);
    },
    /** 入库详情删除按钮操作 */
    handleDeleteStorageDetail() {
      if (this.checkedStorageDetail.length == 0) {
        this.$modal.msgError("请先选择要删除的入库详情数据");
      } else {
        const storageDetailList = this.storageDetailList;
        const checkedStorageDetail = this.checkedStorageDetail;
        this.storageDetailList = storageDetailList.filter(function (item) {
          return checkedStorageDetail.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleStorageDetailSelectionChange(selection) {
      this.checkedStorageDetail = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('storage/storage/export', {
        ...this.queryParams
      }, `storage_${new Date().getTime()}.xlsx`)
    },
    /** 导出按钮操作 */
    handleImportTemplate() {
      this.download('storage/storage/import/template', {
        ...this.queryParams
      }, `storage_${new Date().getTime()}.xlsx`)
    },
    /** 导出按钮操作 */
    handleProductImportTemplate() {
      this.download('storage/storage/product/import/template', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
