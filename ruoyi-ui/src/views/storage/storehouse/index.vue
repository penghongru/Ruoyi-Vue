<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系人" prop="contractPerson">
        <el-input
          v-model="queryParams.contractPerson"
          placeholder="请输入联系人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="电话" prop="contractPhone">
        <el-input
          v-model="queryParams.contractPhone"
          placeholder="请输入电话"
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
          v-hasPermi="['storage:storehouse:add']"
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
          v-hasPermi="['storage:storehouse:edit']"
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
          v-hasPermi="['storage:storehouse:remove']"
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
          v-hasPermi="['storage:storehouse:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="storehouseList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="名称" align="center" prop="name">
        <template slot-scope="scope">
          <div style="color: cornflowerblue;cursor: pointer" @click="showStock(scope.row)">{{ scope.row.name }}</div>
        </template>
      </el-table-column>
      <el-table-column label="地址" align="center" prop="address"/>
      <el-table-column label="联系人" align="center" prop="contractPerson"/>
      <el-table-column label="联系人电话" align="center" prop="contractPhone"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['storage:storehouse:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['storage:storehouse:remove']"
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

    <!-- 添加或修改仓库对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="地址" prop="address">
              <el-input v-model="form.address" placeholder="请输入地址"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="联系人" prop="contractPerson">
              <el-input v-model="form.contractPerson" placeholder="请输入联系人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="联系人电话" prop="contractPhone">
              <el-input v-model="form.contractPhone" placeholder="请输入联系人电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">库存信息</el-divider>
        <!-- 搜索区域 -->
        <el-row :gutter="10" class="mb8">
          <el-col :span="6">
            <el-input
              v-model="formStock.queryParams.sku"
              placeholder="请输入SKU搜索"
              clearable
              @keyup.enter.native="handleFormStockQuery"
              @clear="handleFormStockQuery">
              <el-button slot="append" icon="el-icon-search" @click="handleFormStockQuery"></el-button>
            </el-input>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" icon="el-icon-circle-plus-outline" size="mini" @click="selectProduct">添加产品</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteStorehouseStock">删除</el-button>
          </el-col>
        </el-row>
        <div v-loading="formStock.loading">
          <el-table :data="formStock.currentPageData" :row-class-name="rowStorehouseStockIndex"
                    @selection-change="handleStorehouseStockSelectionChange" ref="storehouseStock">
            <el-table-column type="selection" width="50" align="center"/>
            <el-table-column label="序号" align="center" prop="index" width="50"/>
            <el-table-column label="sku" prop="sku" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.sku" placeholder="请输入sku" @change="onStockDataChange(scope.row)"/>
              </template>
            </el-table-column>
            <el-table-column label="商品编号" prop="productNo" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.productNo" placeholder="请输入商品编号"
                          @change="onStockDataChange(scope.row)"/>
              </template>
            </el-table-column>
            <el-table-column label="单价" prop="unitPrice" width="250">
              <template slot-scope="scope">
                <el-input-number v-model="scope.row.unitPrice" placeholder="请输入单价"
                                 @change="onStockDataChange(scope.row)"/>
              </template>
            </el-table-column>
            <el-table-column label="数量" prop="count" width="250">
              <template slot-scope="scope">
                <el-input-number v-model="scope.row.count" placeholder="请输入数量"
                                 @change="onStockDataChange(scope.row)"/>
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
              <template slot-scope="scope">
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-edit"
                  @click="onDeliveryClick(scope.row)"
                >配货
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>

        <!-- 分页控件 -->
        <div class="pagination-container" v-if="formStock.total > 0">
          <el-pagination
            @size-change="handleFormStockSizeChange"
            @current-change="handleFormStockCurrentChange"
            :current-page="formStock.queryParams.pageNum"
            :page-sizes="[20, 40, 60, 80]"
            :page-size="formStock.queryParams.pageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="formStock.total">
          </el-pagination>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 选择商品对话框 -->
    <product-multiple-select ref="productMultipleSelect"/>
    <!-- 添加配货对话框 -->
    <el-dialog title="配货" :visible.sync="deliveryInsert.open" width="80vw" append-to-body>
      <el-form ref="form" :model="deliverForm" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="配货日期" prop="distributionDate">
              <el-date-picker clearable
                              v-model="deliverForm.distributionDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择配货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="仓库" prop="storehouseName">
              <div>
                <el-input v-model="deliverForm.storehouseName" placeholder="请选择仓库" disabled/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="订单编号" prop="orderNo">
              <div @click="onOrderSelectClick(deliverForm)">
                <el-input v-model="deliverForm.orderNo" placeholder="请选择订单" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="配货方式" prop="distributionType">
              <el-select v-model="deliverForm.distributionType" placeholder="请选择配货方式">
                <el-option
                  v-for="dict in dict.type.ym_distribution_deliver_method"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="负责人" prop="responseName">
              <div @click="onResponseSelectClick(deliverForm)">
                <el-input v-model="deliverForm.responseName" placeholder="请选择负责人" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品" prop="productId">
              <div>
                <el-input v-model="deliverForm.productId" placeholder="请选择商品" disabled/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="店铺SKU" prop="storeSku">
              <el-input v-model="deliverForm.storeSku" placeholder="请输入店铺SKU" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="sku" prop="sku">
              <el-input v-model="deliverForm.sku" placeholder="请输入sku" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品编号" prop="productNo">
              <el-input v-model="deliverForm.productNo" placeholder="请输入商品编号" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="正规JAN" prop="jan">
              <el-input v-model="deliverForm.jan" placeholder="请输入正规JAN" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单价" prop="unitPrice">
              <el-input-number v-model="deliverForm.unitPrice" placeholder="请输入单价" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="库存" prop="count">
              <el-input-number v-model="deliverForm.stock" placeholder="请输入数量" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="数量" prop="count">
              <el-input-number v-model="deliverForm.count" placeholder="请输入数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="deliverForm.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitDeliveryForm">确 定</el-button>
        <el-button @click="deliveryCancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 选择订单对话框 -->
    <el-dialog title="选择订单" :visible.sync="orderSelect.open" width="80vw" append-to-body>
      <order :single-select="true" @onSingleSelect="onOrderResponse"/>
    </el-dialog>

    <!-- 选择负责人对话框 -->
    <el-dialog title="选择负责人" :visible.sync="responseSelect.open" width="80vw" append-to-body>
      <user :single-select="true" @onSingleSelect="onResponseResponse"/>
    </el-dialog>

    <el-dialog :title="stock.title" :visible.sync="stock.open" width="60vw" append-to-body>
      <div class="stock-container">
        <!-- 搜索区域 -->
        <div class="stock-header">
          <div class="search-area">
            <el-input
              placeholder="请输入sku进行搜索"
              v-model="stock.search"
              prefix-icon="el-icon-search"
              clearable
              @clear="searchStockSku"
              @keyup.enter.native="searchStockSku">
            </el-input>
            <el-button type="primary" icon="el-icon-search" @click="searchStockSku">搜索</el-button>
          </div>
          <el-button type="success" icon="el-icon-download" @click="exportStoreHouseStock(stock.storehouseId)">
            导出库存数据
          </el-button>
        </div>

        <!-- 统计信息 -->
        <div class="stock-summary" v-if="stock.total > 0">
          <div class="summary-item">
            <div class="summary-title">总库存项</div>
            <div class="summary-value">{{ stock.total }}</div>
          </div>
          <div class="summary-item">
            <div class="summary-title">当前页库存为零</div>
            <div class="summary-value">{{ getZeroStockCount() }}</div>
          </div>
          <div class="summary-item">
            <div class="summary-title">当前页库存不足</div>
            <div class="summary-value negative">{{ getNegativeStockCount() }}</div>
          </div>
          <div class="summary-item">
            <div class="summary-title">当前页库存较低</div>
            <div class="summary-value warning">{{ getLowStockCount() }}</div>
          </div>
          <div class="summary-item">
            <div class="summary-title">当前页库存充足</div>
            <div class="summary-value positive">{{ getHighStockCount() }}</div>
          </div>
        </div>

        <!-- 库存信息展示 -->
        <div class="stock-content">
          <el-empty v-if="storehouseStockList.length === 0 && !stock.loading" description="暂无库存数据"></el-empty>
          <div v-loading="stock.loading">
            <el-row :gutter="16" v-if="storehouseStockList.length > 0">
              <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="(stockItem, index) in storehouseStockList" :key="index"
                      class="stock-card-wrapper">
                <el-card shadow="hover" :class="['stock-card', getStockCardClass(stockItem.count)]">
                  <div class="stock-card-header">
                    <div class="stock-sku">{{ stockItem.sku || '无SKU' }}</div>
                    <el-tag size="mini" :type="getStockTagType(stockItem.count)">{{
                        getStockStatusText(stockItem.count)
                      }}
                    </el-tag>
                  </div>
                  <div class="stock-card-body">
                    <div class="stock-info-item">
                      <span class="label">商品编号:</span>
                      <span class="value">{{ stockItem.productNo || '无编号' }}</span>
                    </div>
                    <div class="stock-info-item">
                      <span class="label">库存数量:</span>
                      <span class="value" :class="getStockValueClass(stockItem.count)">{{ stockItem.count || 0 }}</span>
                    </div>
                    <div class="stock-info-item" v-if="stockItem.unitPrice">
                      <span class="label">单价:</span>
                      <span class="value price">¥{{ stockItem.unitPrice }}</span>
                    </div>
                  </div>
                </el-card>
              </el-col>
            </el-row>
          </div>

          <!-- 分页控件 -->
          <div class="pagination-container" v-if="stock.total > 0">
            <el-pagination
              @size-change="handleStockSizeChange"
              @current-change="handleStockCurrentChange"
              :current-page="stock.queryParams.pageNum"
              :page-sizes="[20, 40, 60, 80]"
              :page-size="stock.queryParams.pageSize"
              layout="total, sizes, prev, pager, next, jumper"
              :total="stock.total">
            </el-pagination>
          </div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addStorehouse,
  delStorehouse,
  getStorehouseBasicInfo,
  listStorehouse,
  updateStorehouse,
  getStorehouseStockList,
  getStorehouseFormStockList,
  smartUpdateStorehouseStock
} from "@/api/storage/storehouse";
import Product from "@/views/doc/product/index.vue";
import User from "@/views/system/user/index.vue";
import Order from "@/views/order/order/index.vue";
import {addDistribution, updateDistribution} from "@/api/distribution/distribution";
import ProductMultipleSelect from "@/views/doc/product/product-multiple-select.vue";

export default {
  name: "Storehouse",
  components: {ProductMultipleSelect, Order, User, Product},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['ym_distribution_deliver_method'],
  data() {
    return {
      responseSelect: {
        open: false,
        current: {},
      },
      orderSelect: {
        open: false,
        current: {},
      },
      deliveryInsert: {
        open: false,
      },
      productSelect: {
        open: false,
        current: {},
      },
      stock: {
        title: "",
        open: false,
        storehouseId: null,
        search: null,
        loading: false,
        queryParams: {
          pageNum: 1,
          pageSize: 20,
          sku: null
        },
        total: 0
      },
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedStorehouseStock: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 仓库表格数据
      storehouseList: [],
      // 库存表格数据
      storehouseStockList: [],
      // 表单产品列表分页数据
      formStock: {
        loading: false,
        queryParams: {
          pageNum: 1,
          pageSize: 20,
          sku: null
        },
        total: 0,
        currentPageData: [], // 当前页面数据
        allModifiedData: new Map(), // 所有修改过的数据 (key: productId或临时ID, value: 数据对象)
        deletedIds: new Set(), // 被删除的产品ID
        tempIdCounter: 0 // 临时ID计数器，用于新增的产品
      },
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        address: null,
        contractPerson: null,
        contractPhone: null,
      },
      deliverForm: {},
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        name: [
          {required: true, message: "名称不能为空", trigger: "blur"}
        ],
        address: [
          {required: true, message: "地址不能为空", trigger: "blur"}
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
          // 检查是否已存在
          this.formStock.allModifiedData.forEach((existingItem) => {
            if (existingItem.productId === row[i].id) {
              contains = true;
            }
          });

          if (!contains) {
            let product = {};
            Object.assign(product, row[i]);
            product.productId = product.id;
            product.id = null; // 新增产品暂时没有ID

            // 添加到修改数据中
            const tempId = `temp_${this.formStock.tempIdCounter++}`;
            this.formStock.allModifiedData.set(tempId, product);

            // 如果当前页面有空间，添加到当前页面显示
            if (this.formStock.currentPageData.length < this.formStock.queryParams.pageSize) {
              this.formStock.currentPageData.push(product);
            }

            // 更新总数
            this.formStock.total = this.formStock.allModifiedData.size - this.formStock.deletedIds.size;
          }
        }
      });
    },
    // 取消按钮
    deliveryCancel() {
      this.deliveryInsert.open = false;
      this.deliverReset();
    },
    /** 提交按钮 */
    submitDeliveryForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.deliverForm.id != null) {
            updateDistribution(this.deliverForm).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.deliveryInsert.open = false;
              this.getList();
            });
          } else {
            addDistribution(this.deliverForm).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.deliveryInsert.open = false;
              this.getList();
            });
          }
        }
      });
    },
    onDeliveryClick(row) {
      this.deliverReset();
      this.deliverForm.storehouseId = this.form.id;
      this.deliverForm.storehouseName = this.form.name;
      this.deliverForm.distributionType = row.distributionType;
      this.deliverForm.categoryName = row.categoryName;
      this.deliverForm.productId = row.id;
      this.deliverForm.img = row.img;
      this.deliverForm.jan = row.jan;
      this.deliverForm.productNo = row.productNo;
      this.deliverForm.sku = row.sku;
      this.deliverForm.storeSku = row.storeSku;
      this.deliverForm.typeId = row.typeId;
      this.deliverForm.typeName = row.typeName;
      this.deliverForm.unitPrice = row.unitPrice;
      this.deliverForm.year = row.year;
      this.deliverForm.stock = row.count;
      this.deliverForm.count = 0;
      this.deliveryInsert.open = true;
    },
    onOrderSelectClick(row) {
      this.orderSelect.current = row;
      this.orderSelect.open = true;
    },
    onOrderResponse(data) {
      this.orderSelect.current.orderId = data.id;
      this.orderSelect.current.orderNo = data.orderNo;
      this.orderSelect.open = false;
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
    /** 查询仓库列表 */
    getList() {
      this.loading = true;
      listStorehouse(this.queryParams).then(response => {
        this.storehouseList = response.rows;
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
    deliverReset() {
      this.deliverForm = {
        id: null,
        storehouseId: null,
        storehouseName: null,
        orderId: null,
        orderNo: null,
        distributionType: null,
        responseId: null,
        responseName: null,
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
    // 表单重置
    reset() {
      this.form = {
        id: null,
        name: null,
        address: null,
        contractPerson: null,
        contractPhone: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.storehouseStockList = [];
      this.formStock = {
        loading: false,
        queryParams: {
          pageNum: 1,
          pageSize: 20,
          sku: null
        },
        total: 0,
        currentPageData: [],
        allModifiedData: new Map(),
        deletedIds: new Set(),
        tempIdCounter: 0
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
      this.title = "添加仓库";
    },
    searchStockSku() {
      this.stock.queryParams.sku = this.stock.search;
      this.stock.queryParams.pageNum = 1;
      this.getStockList();
    },
    /** 获取库存列表 */
    getStockList() {
      this.stock.loading = true;
      getStorehouseStockList(this.stock.storehouseId, this.stock.queryParams).then(response => {
        this.storehouseStockList = response.rows;
        this.stock.total = response.total;
      }).finally(() => {
        this.stock.loading = false;
      });
    },
    /** 库存分页 - 页码改变 */
    handleStockCurrentChange(val) {
      this.stock.queryParams.pageNum = val;
      this.getStockList();
    },
    /** 库存分页 - 每页数量改变 */
    handleStockSizeChange(val) {
      this.stock.queryParams.pageSize = val;
      this.stock.queryParams.pageNum = 1;
      this.getStockList();
    },
    exportStoreHouseStock(storehouseId) {
      this.download('storage/storehouse/export/storehouse/' + storehouseId, {
        ...this.queryParams
      }, `storehouse_${new Date().getTime()}.xlsx`)
    },
    showStock(row) {
      this.stock.title = row.name;
      this.stock.storehouseId = row.id;
      this.stock.queryParams.sku = null;
      this.stock.queryParams.pageNum = 1;
      this.stock.open = true;
      this.getStockList();
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids

      // 先查询仓库基本信息
      getStorehouseBasicInfo(id).then(response => {
        this.form = response.data;
        // 清空产品列表，准备异步加载
        this.form.storehouseStockList = [];
        this.initFormStockData([]);
        this.open = true;
        this.title = "修改仓库";

        // 表单打开后，异步查询产品列表
        this.loadStorehouseProducts(id);
      });
    },

    /** 异步加载仓库产品列表 */
    loadStorehouseProducts(storehouseId) {
      this.formStock.loading = true;

      // 使用表单专用的库存查询接口，支持分页
      this.formStock.queryParams.pageNum = 1;
      this.formStock.queryParams.pageSize = 20; // 设置为每页20条

      getStorehouseFormStockList(storehouseId, this.formStock.queryParams).then(response => {
        // 初始化表单产品数据
        this.initFormStockData(response.rows || [], response.total || 0);
      }).catch(error => {
        console.error('加载产品列表失败:', error);
        this.$modal.msgError("加载产品列表失败");
        this.initFormStockData([], 0);
      }).finally(() => {
        this.formStock.loading = false;
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 先保存仓库基本信息
          const formData = {
            id: this.form.id,
            name: this.form.name,
            address: this.form.address,
            contractPerson: this.form.contractPerson,
            contractPhone: this.form.contractPhone,
            remark: this.form.remark
          };

          if (formData.id != null) {
            // 修改仓库
            updateStorehouse(formData).then(response => {
              // 检查是否有库存数据需要更新
              this.submitStockUpdates(formData.id);
            });
          } else {
            // 新增仓库
            addStorehouse(formData).then(response => {
              // 新增成功后，如果有库存数据，则添加库存
              if (response.data && response.data.id) {
                this.submitStockUpdates(response.data.id);
              } else {
                this.$modal.msgSuccess("新增成功");
                this.open = false;
                this.getList();
              }
            });
          }
        }
      });
    },

    /** 提交库存更新 */
    submitStockUpdates(storehouseId) {
      const hasStockModifications = this.formStock.allModifiedData.size > 0 || this.formStock.deletedIds.size > 0;

      if (!hasStockModifications) {
        this.$modal.msgSuccess(this.form.id ? "修改成功" : "新增成功");
        this.open = false;
        this.getList();
        return;
      }

      // 收集修改的数据
      const addList = [];
      const updateList = [];
      const deleteIds = Array.from(this.formStock.deletedIds);

      this.formStock.allModifiedData.forEach((item, key) => {
        if (!this.formStock.deletedIds.has(item.id || key)) {
          if (item.id) {
            updateList.push(item);
          } else {
            // 新增的项目，确保有storehouseId
            item.storehouseId = storehouseId;
            addList.push(item);
          }
        }
      });

      const updateData = {
        addList: addList,
        updateList: updateList,
        deleteIds: deleteIds
      };

      // 调用智能更新API
      smartUpdateStorehouseStock(storehouseId, updateData).then(response => {
        this.$modal.msgSuccess(this.form.id ? "修改成功" : "新增成功");
        this.open = false;
        this.getList();
      }).catch(error => {
        console.error('库存更新失败:', error);
        this.$modal.msgError("库存更新失败");
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除仓库编号为"' + ids + '"的数据项？').then(function () {
        return delStorehouse(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 库存序号 */
    rowStorehouseStockIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 库存添加按钮操作 */
    handleAddStorehouseStock() {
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

      // 添加到分页数据结构中
      const tempId = `temp_${this.formStock.tempIdCounter++}`;
      obj._tempId = tempId;
      this.formStock.allModifiedData.set(tempId, obj);

      // 如果当前页有空间，添加到当前页显示
      if (this.formStock.currentPageData.length < this.formStock.queryParams.pageSize) {
        this.formStock.currentPageData.push(obj);
      }

      // 更新总数
      this.formStock.total = this.formStock.allModifiedData.size - this.formStock.deletedIds.size;
    },
    /** 库存删除按钮操作 */
    handleDeleteStorehouseStock() {
      if (this.checkedStorehouseStock.length == 0) {
        this.$modal.msgError("请先选择要删除的库存数据");
      } else {
        this.checkedStorehouseStock.forEach(index => {
          const rowToDelete = this.formStock.currentPageData.find(item => item.index === index);
          if (rowToDelete) {
            // 如果是已存在的产品，添加到删除列表
            if (rowToDelete.id) {
              this.formStock.deletedIds.add(rowToDelete.id);
            }

            // 从所有修改数据中移除
            this.formStock.allModifiedData.forEach((item, key) => {
              if (item === rowToDelete) {
                this.formStock.allModifiedData.delete(key);
              }
            });
          }
        });

        // 从当前页面数据中移除选中的项目
        this.formStock.currentPageData = this.formStock.currentPageData.filter(item =>
          !this.checkedStorehouseStock.includes(item.index)
        );

        // 更新总数
        this.formStock.total = this.formStock.allModifiedData.size - this.formStock.deletedIds.size;

        // 清空选中状态
        this.checkedStorehouseStock = [];
      }
    },
    /** 复选框选中数据 */
    handleStorehouseStockSelectionChange(selection) {
      this.checkedStorehouseStock = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('storage/storehouse/export', {
        ...this.queryParams
      }, `storehouse_${new Date().getTime()}.xlsx`)
    },
    getZeroStockCount() {
      return this.storehouseStockList.filter(item => Number(item.count) === 0).length;
    },
    getNegativeStockCount() {
      return this.storehouseStockList.filter(item => Number(item.count) < 0).length;
    },
    getLowStockCount() {
      return this.storehouseStockList.filter(item => Number(item.count) > 0 && Number(item.count) < 10).length;
    },
    getHighStockCount() {
      return this.storehouseStockList.filter(item => Number(item.count) >= 10).length;
    },
    getStockCardClass(count) {
      // 确保count是数字类型
      const stockCount = Number(count);
      if (stockCount < 0) {
        return 'stock-negative';
      } else if (stockCount === 0 || stockCount === null || stockCount === undefined) {
        return 'stock-empty';
      } else if (stockCount > 0 && stockCount < 10) {
        return 'stock-low';
      } else {
        return 'stock-high';
      }
    },
    getStockTagType(count) {
      // 确保count是数字类型
      const stockCount = Number(count);
      if (stockCount < 0) {
        return 'danger';
      } else if (stockCount === 0 || stockCount === null || stockCount === undefined) {
        return 'info';
      } else if (stockCount > 0 && stockCount < 10) {
        return 'warning';
      } else {
        return 'success';
      }
    },
    getStockStatusText(count) {
      // 确保count是数字类型
      const stockCount = Number(count);
      if (stockCount < 0) {
        return '库存不足';
      } else if (stockCount === 0 || stockCount === null || stockCount === undefined) {
        return '库存为零';
      } else if (stockCount > 0 && stockCount < 10) {
        return '库存较低';
      } else {
        return '库存充足';
      }
    },
    getStockValueClass(count) {
      // 确保count是数字类型
      const stockCount = Number(count);
      if (stockCount < 0) {
        return 'negative';
      } else if (stockCount === 0 || stockCount === null || stockCount === undefined) {
        return 'zero';
      } else if (stockCount > 0 && stockCount < 10) {
        return 'warning';
      } else {
        return 'positive';
      }
    },
    onStockDataChange(row) {
      // 当输入框内容改变时，更新 allModifiedData
      let dataKey = null;

      // 查找这个row在allModifiedData中的key
      this.formStock.allModifiedData.forEach((item, key) => {
        if (item === row) {
          dataKey = key;
        }
      });

      if (dataKey) {
        // 更新已存在的数据
        this.formStock.allModifiedData.set(dataKey, row);
        if (row.id) {
          // 如果是已存在的商品，从删除列表中移除（表示修改）
          this.formStock.deletedIds.delete(row.id);
        }
      } else {
        // 如果没有找到key，说明这是一个新增的项，分配临时ID
        const tempId = `temp_${this.formStock.tempIdCounter++}`;
        row._tempId = tempId; // 给row添加临时ID标识
        this.formStock.allModifiedData.set(tempId, row);
      }
    },
    handleFormStockQuery() {
      this.formStock.queryParams.pageNum = 1;
      this.loadFormStockCurrentPage();
    },
    handleFormStockSizeChange(val) {
      this.formStock.queryParams.pageSize = val;
      this.formStock.queryParams.pageNum = 1;
      this.loadFormStockCurrentPage();
    },
    handleFormStockCurrentChange(val) {
      this.formStock.queryParams.pageNum = val;
      this.loadFormStockCurrentPage();
    },
    initFormStockData(data, total) {
      this.formStock.allModifiedData.clear();
      this.formStock.deletedIds.clear();
      this.formStock.tempIdCounter = 0;
      this.formStock.queryParams.pageNum = 1;
      this.formStock.queryParams.sku = null;
      this.formStock.total = total || 0; // 更新总数

      // 将服务端返回的数据存储到当前页数据中
      this.formStock.currentPageData = [...data];

      // 同时也存储到全局数据中，以便追踪修改
      data.forEach(item => {
        const key = item.id || `temp_${this.formStock.tempIdCounter++}`;
        this.formStock.allModifiedData.set(key, item);
      });
    },

    loadFormStockCurrentPage() {
      // 始终使用服务端分页和搜索
      this.loadFormStockCurrentPageServer();
    },

    // 服务端分页（统一使用服务端处理搜索和分页）
    loadFormStockCurrentPageServer() {
      if (!this.form.id) {
        this.formStock.currentPageData = [];
        this.formStock.total = 0;
        return;
      }

      this.formStock.loading = true;
      getStorehouseFormStockList(this.form.id, this.formStock.queryParams).then(response => {
        this.formStock.currentPageData = response.rows || [];
        this.formStock.total = response.total || 0;

        // 同步到全局数据（仅用于跟踪修改，不影响搜索）
        this.formStock.currentPageData.forEach(item => {
          const key = item.id;
          if (!this.formStock.allModifiedData.has(key)) {
            this.formStock.allModifiedData.set(key, item);
          }
        });
      }).catch(error => {
        console.error('加载数据失败:', error);
        this.$modal.msgError("加载数据失败");
      }).finally(() => {
        this.formStock.loading = false;
      });
    }
  }
};
</script>

<style lang="scss" scoped>
// 库存管理相关样式
.stock-container {
  padding: 0;

  .stock-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;

    .search-area {
      display: flex;
      gap: 10px;
      width: 350px;
    }
  }

  .stock-summary {
    display: flex;
    justify-content: space-between;
    background: #f6f8fa;
    border-radius: 4px;
    padding: 15px;
    margin-bottom: 20px;

    .summary-item {
      text-align: center;

      .summary-title {
        font-size: 13px;
        color: #909399;
        margin-bottom: 5px;
      }

      .summary-value {
        font-size: 18px;
        font-weight: bold;
        color: #303133;

        &.positive {
          color: #67C23A;
        }

        &.warning {
          color: #E6A23C;
        }

        &.negative {
          color: #F56C6C;
        }
      }
    }
  }

  .stock-content {
    .stock-card-wrapper {
      margin-bottom: 16px;
    }

    .stock-card {
      transition: all 0.3s;
      height: 140px;

      &:hover {
        transform: translateY(-5px);
        box-shadow: 0 6px 12px rgba(0, 0, 0, 0.1);
      }

      &.stock-high {
        border-top: 3px solid #67C23A;
      }

      &.stock-low {
        border-top: 3px solid #E6A23C;
      }

      &.stock-empty {
        border-top: 3px solid #909399;
      }

      &.stock-negative {
        border-top: 3px solid #F56C6C;
      }

      .stock-card-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 10px;

        .stock-sku {
          font-weight: bold;
          font-size: 14px;
          white-space: nowrap;
          overflow: hidden;
          text-overflow: ellipsis;
          max-width: 150px;
        }
      }

      .stock-card-body {
        .stock-info-item {
          display: flex;
          justify-content: space-between;
          margin-bottom: 8px;

          .label {
            color: #909399;
            font-size: 13px;
          }

          .value {
            font-weight: 500;

            &.positive {
              color: #67C23A;
            }

            &.warning {
              color: #E6A23C;
            }

            &.negative {
              color: #F56C6C;
            }

            &.zero {
              color: #909399;
            }

            &.price {
              color: #F56C6C;
            }
          }
        }
      }
    }
  }

  // 分页样式
  .pagination-container {
    text-align: center;
    margin-top: 20px;
    padding: 10px 0;
  }

  // 表单内分页样式
  .el-dialog .pagination-container {
    border-top: 1px solid #f0f0f0;
    margin-top: 15px;
    padding-top: 15px;
  }
}
</style>
