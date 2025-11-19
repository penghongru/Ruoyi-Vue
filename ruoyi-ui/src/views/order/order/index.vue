<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="订单号" prop="orderNo">
        <el-input
          v-model="queryParams.orderNo"
          placeholder="请输入订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单日期">
        <el-date-picker
          v-model="dateRangeOrderDate"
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
      <el-form-item label="店铺" prop="storeName">
        <div @click="onStoreSelectClick(queryParams)">
          <el-input
            v-model="queryParams.storeName"
            placeholder="请选择店铺"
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
      <el-form-item label="订单类型" prop="type">
        <el-select v-model="queryParams.type" placeholder="请选择订单类型" clearable>
          <el-option
            v-for="dict in dict.type.ym_order_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.ym_order_status"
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
          v-hasPermi="['order:order:add']"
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
          v-hasPermi="['order:order:edit']"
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
          v-hasPermi="['order:order:remove']"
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
          v-hasPermi="['order:order:export']"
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
        >导入订单数据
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
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="订单日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="单号" align="center" prop="orderNo"/>
      <el-table-column label="交货日期" align="center" prop="deliveryDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="店铺名称" align="center" prop="storeName"/>
      <el-table-column label="负责人名称" align="center" prop="responseName"/>
      <el-table-column label="订单类型" align="center" prop="type">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.ym_order_type" :value="scope.row.type"/>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.ym_order_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="出库状态" align="center" prop="preOutCount">
        <template slot-scope="scope">
          <el-tag type="success" v-if="scope.row.preOutCount === 0">已出完</el-tag>
          <el-tag v-if="scope.row.preOutCount !== 0">出库中</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="完成状态" align="center" prop="isCompleted">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.ym_completed_status" :value="scope.row.isCompleted"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="280">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="clearOrderPreOut(scope.row)"
            v-hasPermi="['order:order:edit']"
            v-if="scope.row.isCompleted === '0'"
          >清空待出库
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['order:order:edit']"
            v-if="scope.row.isCompleted === '0'"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['order:order:remove']"
            v-if="scope.row.isCompleted === '0'"
          >删除
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleComplete(scope.row)"
            v-hasPermi="['order:order:complete']"
            v-if="scope.row.isCompleted === '0'"
          >完成
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-refresh-left"
            @click="handleUncomplete(scope.row)"
            v-hasPermi="['order:order:uncomplete']"
            v-if="scope.row.isCompleted === '1'"
          >取消完成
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

    <!-- 添加或修改订单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="订单日期" prop="orderDate">
              <el-date-picker clearable
                              v-model="form.orderDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择订单日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单号" prop="orderNo">
              <el-input v-model="form.orderNo" placeholder="为空时自动生成"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="店铺" prop="storeName">
              <div @click="onStoreSelectClick(form)">
                <el-input v-model="form.storeName" placeholder="请选择店铺" readonly/>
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
            <el-form-item label="订单类型" prop="type">
              <el-select v-model="form.type" placeholder="请选择订单类型">
                <el-option
                  v-for="dict in dict.type.ym_order_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.ym_order_status"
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
        <el-divider content-position="center">订单详情信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="success" icon="el-icon-circle-plus-outline" size="mini" @click="selectProduct">添加产品</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteOrderDetail">删除</el-button>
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
        <el-table :data="orderDetailList" :row-class-name="rowOrderDetailIndex" @selection-change="handleOrderDetailSelectionChange" ref="orderDetail">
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
          <el-table-column label="单价" prop="unitPrice" width="150">
            <template slot-scope="scope">
              <el-input v-model="scope.row.unitPrice" placeholder="请输入单价"/>
            </template>
          </el-table-column>
          <el-table-column label="交货日期" prop="deliveryDate" width="230">
            <template slot-scope="scope">
              <el-date-picker clearable
                              v-model="scope.row.deliveryDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择交货日期">
              </el-date-picker>
            </template>
          </el-table-column>
          <el-table-column label="数量" prop="count" width="250">
            <template slot-scope="scope">
              <el-input-number v-model="scope.row.count" placeholder="请输入数量"/>
            </template>
          </el-table-column>
          <el-table-column label="待出库数量" prop="preOutCount" width="250">
            <template slot-scope="scope">
              <el-input-number v-model="scope.row.preOutCount" placeholder="请输入待出库数量"/>
            </template>
          </el-table-column>
        </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 选择店铺对话框 -->
    <el-dialog title="选择店铺" :visible.sync="storeSelect.open" width="80vw" append-to-body>
      <store :single-select="true" @onSingleSelect="onStoreResponse"/>
    </el-dialog>

    <!-- 选择负责人对话框 -->
    <el-dialog title="选择负责人" :visible.sync="responseSelect.open" width="80vw" append-to-body>
      <user :single-select="true" @onSingleSelect="onResponseResponse"/>
    </el-dialog>

    <!-- 选择商品对话框 -->
    <product-multiple-select ref="productMultipleSelect"/>
    <!-- 选择订单导入对话框 -->
    <el-dialog title="导入订单" :visible.sync="importDialog.open" width="40vw" append-to-body>
      <file-upload
        :file-type="importDialog.fileType"
        v-model="importDialog.fileUrl"
        :limit="importDialog.limit"
      />
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="importData" :loading="importLoading">确 定</el-button>
        <el-button @click="cancelImport" :disabled="importLoading">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 选择订单导入对话框 -->
    <el-dialog title="导入订单商品" :visible.sync="importProductDialog.open" width="40vw" append-to-body>
      <file-upload
        :file-type="importProductDialog.fileType"
        v-model="importProductDialog.fileUrl"
        :limit="importProductDialog.limit"
      />
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="importProductData" :loading="importProductLoading">确 定</el-button>
        <el-button @click="cancelProductImport" :disabled="importProductLoading">取 消</el-button>
      </div>
    </el-dialog>
    <scan-code-dialog ref="scanCodeDialog" :store-id="form.storeId"/>

  </div>
</template>

<script>
import {
  addOrder,
  clearPreOut,
  completeOrder,
  uncompleteOrder,
  delOrder,
  getOrder,
  importOrder,
  importOrderProduct,
  listOrder,
  updateOrder
} from "@/api/order/order";
import Store from "@/views/doc/store/index.vue";
import User from "@/views/system/user/index.vue";
import Product from "@/views/doc/product/index.vue";
import ScanCodeDialog from "@/components/ScanCodeDialog/index.vue";
import ProductMultipleSelect from "@/views/doc/product/product-multiple-select.vue";

export default {
  name: "Order",
  components: {ProductMultipleSelect, ScanCodeDialog, Product, User, Store},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['ym_order_status', 'ym_order_type', 'ym_completed_status'],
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
      // 导入按钮加载状态
      importLoading: false,
      // 导入产品按钮加载状态
      importProductLoading: false,
      storeSelect: {
        open: false,
        current: {},
      },
      responseSelect: {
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
      checkedOrderDetail: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 订单表格数据
      orderList: [],
      // 订单详情表格数据
      orderDetailList: [],
      // 弹出层标题
      title: "",
      // 更新时间时间范围
      dateRangeOrderDate: [],
      // 更新时间时间范围
      dateRangeDeliveryDate: [],
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderDate: null,
        orderNo: null,
        deliveryDate: null,
        storeId: null,
        storeName: null,
        responseId: null,
        responseName: null,
        type: null,
        status: null,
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
    selectProduct() {
      this.$refs.productMultipleSelect.startMultipleSelect(row => {
        for (let i = 0; i < row.length; i++) {
          let contains = false;
          for (let j = 0; j < this.orderDetailList.length; j++) {
            if (!contains) {
              if (this.orderDetailList[j].productId === row[i].id) {
                contains = true;
              }
            }
          }
          if (!contains) {
            let product = {};
            Object.assign(product, row[i]);
            product.productId = product.id;
            product.id = null;
            this.orderDetailList.push(product)
          }
        }
      }, this.form.storeId);
    },
    onScanCodeClick() {
      this.$refs.scanCodeDialog.startScanProduct(this.orderDetailList)
    },
    importProductData() {
      // 如果没有选择文件，直接返回
      if (!this.importProductDialog.fileUrl) {
        this.$modal.msgError("请选择要导入的文件");
        return;
      }

      // 设置加载状态为true
      this.importProductLoading = true;

      importOrderProduct(this.importProductDialog.fileUrl).then(res => {
        if (res.code === 200) {
          this.orderDetailList.push.apply(this.orderDetailList, res.data);
          this.importProductDialog.open = false;
          this.$modal.msgSuccess("导入成功");
        } else {
          this.$modal.msgError(res.msg || "导入失败");
        }
      }).catch(err => {
        console.error(err);
        this.$modal.msgError("导入失败，请重试");
      }).finally(() => {
        // 无论成功还是失败，最后都要关闭加载状态
        this.importProductLoading = false;
      });
    },
    cancelProductImport() {
      this.importProductDialog.open = false;
    },
    onImportProductClick() {
      this.importProductDialog.open = true;
    },
    importData() {
      // 如果没有选择文件，直接返回
      if (!this.importDialog.fileUrl) {
        this.$modal.msgError("请选择要导入的文件");
        return;
      }

      // 设置加载状态为true
      this.importLoading = true;

      console.log(this.importDialog.fileUrl)
      importOrder(this.importDialog.fileUrl).then(res => {
        this.importDialog.open = false;
        this.importDialog.fileUrl = '';
        this.getList();
        this.$modal.msgSuccess("导入成功");
      }).catch(err => {
        console.error(err);
        this.$modal.msgError("导入失败，请重试");
      }).finally(() => {
        // 无论成功还是失败，最后都要关闭加载状态
        this.importLoading = false;
      });
    },
    cancelImport() {
      this.importDialog.open = false;
    },
    onImportClick() {
      this.importDialog.open = true;
    },
    onStoreSelectClick(row) {
      this.storeSelect.current = row;
      this.storeSelect.open = true;
    },
    onStoreResponse(data) {
      this.storeSelect.current.storeId = data.id;
      this.storeSelect.current.storeName = data.name;
      this.storeSelect.open = false;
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
    /** 查询订单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeOrderDate && '' != this.dateRangeOrderDate) {
        this.queryParams.params["beginOrderDate"] = this.dateRangeOrderDate[0];
        this.queryParams.params["endOrderDate"] = this.dateRangeOrderDate[1];
      }
      if (null != this.dateRangeDeliveryDate && '' != this.dateRangeDeliveryDate) {
        this.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
        this.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
      }
      listOrder(this.queryParams).then(response => {
        this.orderList = response.rows;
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
        orderDate: null,
        orderNo: null,
        deliveryDate: null,
        storeId: null,
        storeName: null,
        responseId: null,
        responseName: null,
        type: null,
        status: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.orderDetailList = [];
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
      this.title = "添加订单";
    },
    clearOrderPreOut(row) {
      clearPreOut(row.id).then(res => {
        this.getList();
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getOrder(id).then(response => {
        this.form = response.data;
        this.orderDetailList = response.data.orderDetailList;
        this.open = true;
        this.title = "修改订单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.orderDetailList = this.orderDetailList;
          if (this.form.id != null) {
            updateOrder(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOrder(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除订单编号为"' + ids + '"的数据项？').then(function () {
        return delOrder(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 完成订单按钮操作 */
    handleComplete(row) {
      const id = row.id;
      this.$modal.confirm('是否确认完成订单"' + row.orderNo + '"？完成后该订单将不再出现在统计和分析中。').then(function () {
        return completeOrder(id);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("完成成功");
      }).catch(() => {
      });
    },
    /** 取消完成订单按钮操作 */
    handleUncomplete(row) {
      const id = row.id;
      this.$modal.confirm('是否确认取消完成订单"' + row.orderNo + '"？').then(function () {
        return uncompleteOrder(id);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("取消完成成功");
      }).catch(() => {
      });
    },
    /** 订单详情序号 */
    rowOrderDetailIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 订单详情添加按钮操作 */
    handleAddOrderDetail() {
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
      obj.status = "";
      obj.preOutCount = "";
      this.orderDetailList.push(obj);
    },
    /** 订单详情删除按钮操作 */
    handleDeleteOrderDetail() {
      if (this.checkedOrderDetail.length == 0) {
        this.$modal.msgError("请先选择要删除的订单详情数据");
      } else {
        const orderDetailList = this.orderDetailList;
        const checkedOrderDetail = this.checkedOrderDetail;
        this.orderDetailList = orderDetailList.filter(function (item) {
          return checkedOrderDetail.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleOrderDetailSelectionChange(selection) {
      this.checkedOrderDetail = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('order/order/export', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    },
    /** 导出按钮操作 */
    handleImportTemplate() {
      this.download('order/order/import/template', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    },
    /** 导出按钮操作 */
    handleProductImportTemplate() {
      this.download('order/order/product/import/template', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
