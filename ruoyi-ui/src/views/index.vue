<template>
  <div>
    <!-- 供应商用户欢迎页面 -->
    <div v-if="isSupplierUser" class="app-container home">
      <el-row justify="center" type="flex">
        <el-col :span="12">
          <el-card class="welcome-card">
            <div class="welcome-content">
              <div class="welcome-icon">
                <i class="el-icon-user-solid"></i>
              </div>
              <h1 class="welcome-title">欢迎使用雅曼ERP系统</h1>
              <p class="welcome-subtitle">{{ $store.getters.name }}，您好！</p>
              <p class="welcome-description">
                作为供应商用户，您可以通过左侧菜单访问相关的采购单管理和分析功能。
              </p>
              <div class="welcome-actions">
                <el-button type="primary" size="large" @click="$router.push('/business/purchase_statistics')">
                  <i class="el-icon-data-line"></i>
                  采购单统计
                </el-button>
                <el-button type="success" size="large" @click="$router.push('/business/purchase_analyze')">
                  <i class="el-icon-data-analysis"></i>
                  采购单分析
                </el-button>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <!-- 普通用户统计页面 -->
    <div v-else class="app-container home">
      <el-row :gutter="20">
        <el-col :span="6">
          <el-card v-loading="storeLoading">
            <div slot="header" class="clearfix" style="margin-bottom: 10px">
              <span style="font-weight: bold;font-size: 28px">店铺订单统计</span>
            </div>
            <!-- 店铺订单统计卡片布局 -->
            <el-skeleton :loading="storeLoading" animated :count="3" v-if="storeLoading">
              <template slot="template">
                <el-card shadow="hover" class="stat-card">
                  <div class="stat-card-content">
                    <div class="stat-card-header">
                      <el-skeleton-item variant="circle" style="width: 40px; height: 40px; margin-right: 12px;"/>
                      <el-skeleton-item variant="h3" style="width: 120px;"/>
                    </div>
                    <div class="stat-card-body">
                      <div class="stat-info">
                        <el-skeleton-item variant="text" style="margin-right: 16px;"/>
                        <el-skeleton-item variant="text" style="width: 50px;"/>
                      </div>
                    </div>
                  </div>
                </el-card>
              </template>
            </el-skeleton>
            <el-row :gutter="16" v-else>
              <el-col :xs="24" :sm="12" v-for="store in statistics.store" :key="store.name"
                      class="store-card-container">
                <el-card shadow="hover" class="stat-card" @click.native="handleStoreClick(store)">
                  <div class="stat-card-content">
                    <div class="stat-card-header">
                      <i class="el-icon-shopping-cart-full store-icon"></i>
                      <div class="stat-title" :title="store.name">{{ store.name }}</div>
                    </div>
                    <div class="stat-card-body">
                      <div class="stat-info">
                        <div class="stat-label">待出库数量</div>
                        <div class="stat-value">
                          <el-tag :type="getCountTagType(store.preCount)" size="medium">{{
                              store.preCount || 0
                            }}
                          </el-tag>
                        </div>
                      </div>
                    </div>
                  </div>
                </el-card>
              </el-col>
            </el-row>
          </el-card>
        </el-col>
        <el-col :span="6">
          <el-card v-loading="supplierLoading">
            <div slot="header" class="clearfix" style="margin-bottom: 10px">
              <span style="font-weight: bold;font-size: 28px">供应商统计</span>
            </div>
            <!-- 供应商统计卡片布局 -->
            <el-skeleton :loading="supplierLoading" animated :count="3" v-if="supplierLoading">
              <template slot="template">
                <el-card shadow="hover" class="stat-card">
                  <div class="stat-card-content">
                    <div class="stat-card-header">
                      <el-skeleton-item variant="circle" style="width: 40px; height: 40px; margin-right: 12px;"/>
                      <el-skeleton-item variant="h3" style="width: 120px;"/>
                    </div>
                    <div class="stat-card-body">
                      <div class="stat-info">
                        <el-skeleton-item variant="text" style="margin-right: 16px;"/>
                        <el-skeleton-item variant="text" style="width: 50px;"/>
                      </div>
                    </div>
                  </div>
                </el-card>
              </template>
            </el-skeleton>
            <el-row :gutter="16" v-else>
              <el-col :xs="24" :sm="12" v-for="supplier in statistics.supplier" :key="supplier.name"
                      class="supplier-card-container">
                <el-card shadow="hover" class="stat-card" @click.native="handleSupplierClick(supplier)">
                  <div class="stat-card-content">
                    <div class="stat-card-header">
                      <i class="el-icon-box supplier-icon"></i>
                      <div class="stat-title" :title="supplier.name">{{ supplier.name }}</div>
                    </div>
                    <div class="stat-card-body">
                      <div class="stat-info">
                        <div class="stat-label">待入库数量</div>
                        <div class="stat-value">
                          <el-tag :type="getCountTagType(supplier.preInCount)" size="medium">{{
                              supplier.preInCount || 0
                            }}
                          </el-tag>
                        </div>
                      </div>
                    </div>
                  </div>
                </el-card>
              </el-col>
            </el-row>
          </el-card>
        </el-col>
        <el-col :span="12">
          <el-card v-loading="stockLoading">
            <div slot="header" class="clearfix" style="margin-bottom: 10px">
              <span style="font-weight: bold;font-size: 28px">库存统计</span>
              <el-button type="primary" style="margin-left: 20px" @click="handleExport">库存导出</el-button>
            </div>

            <!-- 搜索区域 -->
            <el-form :model="stockQueryParams" inline class="stock-search-form">
              <el-form-item label="产品编号">
                <el-input v-model="stockQueryParams.productNo" placeholder="请输入产品编号" clearable
                          @keyup.enter.native="handleStockQuery"/>
              </el-form-item>
              <el-form-item>
                <el-button type="primary" icon="el-icon-search" @click="handleStockQuery">搜索</el-button>
                <el-button icon="el-icon-refresh" @click="resetStockQuery">重置</el-button>
              </el-form-item>
            </el-form>

            <el-skeleton :loading="stockLoading" animated :count="6" v-if="stockLoading">
              <template slot="template">
                <el-row :gutter="12">
                  <el-col :xs="12" :sm="8" :md="6" :lg="4" v-for="index in 6" :key="index" class="stock-card-container">
                    <el-card shadow="hover" class="stock-card">
                      <div class="stock-img-container">
                        <el-skeleton-item variant="image" style="width: 160px; height: 200px;"/>
                      </div>
                      <div class="stock-info">
                        <el-skeleton-item variant="p" style="width: 60%; margin-bottom: 10px;"/>
                        <el-skeleton-item variant="text" style="width: 100%; margin-bottom: 10px;"/>
                        <div class="stock-bottom">
                          <el-skeleton-item variant="text" style="width: 30%;"/>
                          <el-skeleton-item variant="text" style="width: 30%;"/>
                        </div>
                      </div>
                    </el-card>
                  </el-col>
                </el-row>
              </template>
            </el-skeleton>

            <template v-else>
              <el-row :gutter="12">
                <el-col :xs="12" :sm="8" :md="6" :lg="4" v-for="stock in stockStatistics.rows" :key="stock.productNo"
                        class="stock-card-container">
                  <el-card shadow="hover" class="stock-card">
                    <div class="stock-img-container">
                      <image-preview :src="stock.img" :width="160" :height="200" class="stock-img"/>
                      <div v-if="stock.stock <= stockThreshold.low" class="stock-label low-stock">库存偏低</div>
                      <div v-else-if="stock.stock >= stockThreshold.high" class="stock-label high-stock">库存充足</div>
                    </div>
                    <div class="stock-info">
                      <div class="product-no">{{ stock.productNo }}</div>
                      <div class="product-details" v-if="stock.categoryName">
                        <span class="product-category">{{ stock.categoryName }}</span>
                      </div>
                      <div class="stock-bottom">
                        <span class="price" v-if="stock.unitPrice">¥{{ stock.unitPrice }}</span>
                        <el-tag :type="getStockTagType(stock.stock)" class="stock-tag">库存: {{
                            stock.stock || 0
                          }}
                        </el-tag>
                      </div>
                    </div>
                  </el-card>
                </el-col>
              </el-row>

              <!-- 分页控件 -->
              <div class="pagination-container">
                <el-pagination
                  @size-change="handleSizeChange"
                  @current-change="handleCurrentChange"
                  :current-page="stockQueryParams.pageNum"
                  :page-sizes="[12, 24, 36, 48]"
                  :page-size="stockQueryParams.pageSize"
                  layout="total, sizes, prev, pager, next, jumper"
                  :total="stockStatistics.total">
                </el-pagination>
              </div>
            </template>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <!-- 店铺待出库商品明细弹窗 -->
    <el-dialog :title="storePendingDialog.title" :visible.sync="storePendingDialog.open" width="90vw" append-to-body>
      <div class="store-pending-container">
        <!-- 搜索区域 -->
        <el-form :model="storePendingDialog.queryParams" inline class="search-form">
          <el-form-item label="商品编号">
            <el-input v-model="storePendingDialog.queryParams.productNo" placeholder="请输入商品编号" clearable
                      @keyup.enter.native="handleStorePendingQuery"/>
          </el-form-item>
          <el-form-item label="SKU">
            <el-input v-model="storePendingDialog.queryParams.sku" placeholder="请输入SKU" clearable
                      @keyup.enter.native="handleStorePendingQuery"/>
          </el-form-item>
          <el-form-item label="店铺SKU">
            <el-input v-model="storePendingDialog.queryParams.storeSku" placeholder="请输入店铺SKU" clearable
                      @keyup.enter.native="handleStorePendingQuery"/>
          </el-form-item>
          <el-form-item label="订单编号">
            <el-input v-model="storePendingDialog.queryParams.orderNo" placeholder="请输入订单编号" clearable
                      @keyup.enter.native="handleStorePendingQuery"/>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" icon="el-icon-search" @click="handleStorePendingQuery">搜索</el-button>
            <el-button icon="el-icon-refresh" @click="resetStorePendingQuery">重置</el-button>
            <el-button type="success" icon="el-icon-download" @click="handleStorePendingExport">导出</el-button>
          </el-form-item>
        </el-form>

        <!-- 数据表格 -->
        <el-table
          v-loading="storePendingDialog.loading"
          :data="storePendingDialog.dataList"
          style="width: 100%"
          max-height="700"
          stripe
          border>
          <el-table-column label="商品图片" align="center" width="120">
            <template slot-scope="scope">
              <image-preview :src="scope.row.img" :width="60" :height="60" v-if="scope.row.img"/>
              <span v-else>无图片</span>
            </template>
          </el-table-column>
          <el-table-column prop="productNo" label="商品编号" align="center" min-width="140" show-overflow-tooltip/>
          <el-table-column prop="sku" label="SKU" align="center" min-width="140" show-overflow-tooltip/>
          <el-table-column prop="jan" label="JAN码" align="center" min-width="150" show-overflow-tooltip/>
          <el-table-column prop="orderNo" label="订单编码" align="center" min-width="150" show-overflow-tooltip/>
          <el-table-column prop="typeName" label="商品类别" align="center" min-width="120" show-overflow-tooltip/>
          <el-table-column prop="categoryName" label="商品分类" align="center" min-width="120" show-overflow-tooltip/>
          <el-table-column prop="year" label="年份" align="center" width="80"/>
          <el-table-column prop="unitPrice" label="单价" align="center" width="100">
            <template slot-scope="scope">
              <span v-if="scope.row.unitPrice">¥{{ scope.row.unitPrice }}</span>
              <span v-else>-</span>
            </template>
          </el-table-column>
          <el-table-column prop="deliveryDate" label="交货日期" align="center" width="120">
            <template slot-scope="scope">
              <span v-if="scope.row.deliveryDate">{{ scope.row.deliveryDate | parseTime('{y}-{m}-{d}') }}</span>
              <span v-else>-</span>
            </template>
          </el-table-column>
          <el-table-column prop="preOutCount" label="待出库数量" align="center" width="130">
            <template slot-scope="scope">
              <el-tag :type="getCountTagType(scope.row.preOutCount)" size="medium">
                {{ scope.row.preOutCount || 0 }}
              </el-tag>
            </template>
          </el-table-column>
        </el-table>

        <!-- 分页控件 -->
        <div class="pagination-container">
          <el-pagination
            @size-change="handleStorePendingSizeChange"
            @current-change="handleStorePendingCurrentChange"
            :current-page="storePendingDialog.queryParams.pageNum"
            :page-sizes="[10, 20, 50, 100]"
            :page-size="storePendingDialog.queryParams.pageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="storePendingDialog.total">
          </el-pagination>
        </div>
      </div>
    </el-dialog>

    <!-- 供应商待入库商品明细弹窗 -->
    <el-dialog :title="supplierPendingDialog.title" :visible.sync="supplierPendingDialog.open" width="90vw"
               append-to-body>
      <div class="supplier-pending-container">
        <!-- 搜索区域 -->
        <el-form :model="supplierPendingDialog.queryParams" inline class="search-form">
          <el-form-item label="产品编号">
            <el-input v-model="supplierPendingDialog.queryParams.productNo" placeholder="请输入产品编号" clearable
                      @keyup.enter.native="handleSupplierPendingQuery"/>
          </el-form-item>
          <el-form-item label="SKU">
            <el-input v-model="supplierPendingDialog.queryParams.sku" placeholder="请输入SKU" clearable
                      @keyup.enter.native="handleSupplierPendingQuery"/>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" icon="el-icon-search" @click="handleSupplierPendingQuery">搜索</el-button>
            <el-button icon="el-icon-refresh" @click="resetSupplierPendingQuery">重置</el-button>
            <el-button type="success" icon="el-icon-download" @click="handleSupplierPendingExport">导出</el-button>
          </el-form-item>
        </el-form>

        <!-- 数据表格 -->
        <el-table
          v-loading="supplierPendingDialog.loading"
          :data="supplierPendingDialog.dataList"
          style="width: 100%"
          max-height="700"
          stripe
          border>
          <el-table-column label="商品图片" align="center" width="120">
            <template slot-scope="scope">
              <image-preview :src="scope.row.img" :width="60" :height="60" v-if="scope.row.img"/>
              <span v-else>无图片</span>
            </template>
          </el-table-column>
          <el-table-column prop="productNo" label="商品编号" align="center" min-width="140" show-overflow-tooltip/>
          <el-table-column prop="sku" label="SKU" align="center" min-width="140" show-overflow-tooltip/>
          <el-table-column prop="jan" label="JAN码" align="center" min-width="150" show-overflow-tooltip/>
          <el-table-column prop="typeName" label="商品类别" align="center" min-width="120" show-overflow-tooltip/>
          <el-table-column prop="categoryName" label="商品分类" align="center" min-width="120" show-overflow-tooltip/>
          <el-table-column prop="year" label="年份" align="center" width="80"/>
          <el-table-column prop="unitPrice" label="单价" align="center" width="100">
            <template slot-scope="scope">
              <span v-if="scope.row.unitPrice">¥{{ scope.row.unitPrice }}</span>
              <span v-else>-</span>
            </template>
          </el-table-column>
          <el-table-column prop="preInCount" label="待入库数量" align="center" width="130">
            <template slot-scope="scope">
              <el-tag :type="getCountTagType(scope.row.preInCount)" size="medium">
                {{ scope.row.preInCount || 0 }}
              </el-tag>
            </template>
          </el-table-column>
        </el-table>

        <!-- 分页控件 -->
        <div class="pagination-container">
          <el-pagination
            @size-change="handleSupplierPendingSizeChange"
            @current-change="handleSupplierPendingCurrentChange"
            :current-page="supplierPendingDialog.queryParams.pageNum"
            :page-sizes="[10, 20, 50, 100]"
            :page-size="supplierPendingDialog.queryParams.pageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="supplierPendingDialog.total">
          </el-pagination>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {indexStatistics, stockStatistics, storePendingOutbound, supplierPendingInbound} from "@/api/business/index";

export default {
  name: "Index",
  computed: {
    // 判断当前用户是否为供应商角色
    isSupplierUser() {
      const roles = this.$store.getters.roles || [];
      return roles.includes('supplier');
    }
  },
  data() {
    return {
      // 其他统计数据
      statistics: {
        "store": [
          {
            "name": "0",
            "preCount": 0,
            "outCount": 0
          }
        ],
        "supplier": [
          {
            "name": "",
            "productCount": 0,
            "storageCount": 0
          }
        ],
        "stock": []
      },
      // 库存统计数据
      stockStatistics: {
        total: 0,
        rows: [],
        pageNum: 1,
        pageSize: 12
      },
      // 库存查询参数
      stockQueryParams: {
        productNo: "",
        pageNum: 1,
        pageSize: 12
      },
      // 库存阈值设置
      stockThreshold: {
        low: 10,
        high: 100
      },
      // 数量阈值设置
      countThreshold: {
        low: 5,
        high: 20
      },
      storeLoading: false,
      supplierLoading: false,
      stockLoading: false,
      // 店铺待出库弹窗数据
      storePendingDialog: {
        open: false,
        title: "",
        loading: false,
        dataList: [],
        total: 0,
        queryParams: {
          storeId: null,
          storeName: "",
          productNo: "",
          sku: "",
          storeSku: "",
          orderNo: "",
          pageNum: 1,
          pageSize: 20
        }
      },
      // 供应商待入库弹窗数据
      supplierPendingDialog: {
        open: false,
        title: "",
        loading: false,
        dataList: [],
        total: 0,
        queryParams: {
          supplierId: null,
          supplierName: "",
          productNo: "",
          sku: "",
          pageNum: 1,
          pageSize: 20
        }
      }
    };
  },
  created() {
    // 供应商用户不加载统计数据
    if (!this.isSupplierUser) {
      this.getInfo();
      this.getStockList();
    }
  },
  methods: {
    // 获取基础统计信息
    getInfo() {
      this.storeLoading = true;
      this.supplierLoading = true;
      indexStatistics().then(response => {
        console.log(response)
        this.statistics = response.data;
        // 不再包含库存数据
        this.statistics.stock = [];
      }).finally(() => {
        this.storeLoading = false;
        this.supplierLoading = false;
      })
    },
    // 获取库存列表
    getStockList() {
      this.stockLoading = true;
      stockStatistics(this.stockQueryParams).then(response => {
        this.stockStatistics = response.data;
      }).finally(() => {
        this.stockLoading = false;
      })
    },
    /** 搜索按钮操作 */
    handleStockQuery() {
      this.stockQueryParams.pageNum = 1;
      this.getStockList();
    },
    /** 重置按钮操作 */
    resetStockQuery() {
      this.stockQueryParams = {
        productNo: "",
        pageNum: 1,
        pageSize: 12
      };
      this.getStockList();
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('index/stock/statistics/export', {
        ...this.stockQueryParams
      }, `stock_${new Date().getTime()}.xlsx`)
    },
    /** 每页数量改变 */
    handleSizeChange(val) {
      this.stockQueryParams.pageSize = val;
      this.getStockList();
    },
    /** 页码改变 */
    handleCurrentChange(val) {
      this.stockQueryParams.pageNum = val;
      this.getStockList();
    },
    /** 获取库存标签类型 */
    getStockTagType(stock) {
      if (stock <= this.stockThreshold.low) {
        return 'danger';
      } else if (stock >= this.stockThreshold.high) {
        return 'success';
      }
      return 'warning';
    },
    /** 获取数量标签类型 */
    getCountTagType(count) {
      if (count <= this.countThreshold.low) {
        return 'info';
      } else if (count >= this.countThreshold.high) {
        return 'warning';
      }
      return 'success';
    },
    /** 店铺卡片点击事件 */
    handleStoreClick(store) {
      // 打开店铺待出库商品明细弹窗
      this.storePendingDialog.title = `${store.name} - 待出库商品明细`;
      this.storePendingDialog.queryParams.storeId = store.id;
      this.storePendingDialog.queryParams.storeName = store.name;
      this.storePendingDialog.queryParams.pageNum = 1;
      this.storePendingDialog.open = true;
      this.getStorePendingOutboundList();
    },
    /** 获取店铺待出库商品列表 */
    getStorePendingOutboundList() {
      this.storePendingDialog.loading = true;
      storePendingOutbound(this.storePendingDialog.queryParams).then(response => {
        this.storePendingDialog.dataList = response.rows;
        this.storePendingDialog.total = response.total;
      }).finally(() => {
        this.storePendingDialog.loading = false;
      });
    },
    /** 店铺待出库搜索 */
    handleStorePendingQuery() {
      this.storePendingDialog.queryParams.pageNum = 1;
      this.getStorePendingOutboundList();
    },
    /** 重置店铺待出库搜索 */
    resetStorePendingQuery() {
      this.storePendingDialog.queryParams.productNo = "";
      this.storePendingDialog.queryParams.sku = "";
      this.storePendingDialog.queryParams.storeSku = "";
      this.storePendingDialog.queryParams.orderNo = "";
      this.storePendingDialog.queryParams.pageNum = 1;
      this.getStorePendingOutboundList();
    },
    /** 店铺待出库分页 - 每页数量改变 */
    handleStorePendingSizeChange(val) {
      this.storePendingDialog.queryParams.pageSize = val;
      this.storePendingDialog.queryParams.pageNum = 1;
      this.getStorePendingOutboundList();
    },
    /** 店铺待出库分页 - 页码改变 */
    handleStorePendingCurrentChange(val) {
      this.storePendingDialog.queryParams.pageNum = val;
      this.getStorePendingOutboundList();
    },
    /** 导出店铺待出库商品明细 */
    handleStorePendingExport() {
      this.download('index/store/pending-outbound/export', {
        ...this.storePendingDialog.queryParams
      }, `store_pending_outbound_${new Date().getTime()}.xlsx`);
    },
    /** 供应商卡片点击事件 */
    handleSupplierClick(supplier) {
      // 打开供应商待入库商品明细弹窗
      this.supplierPendingDialog.title = `${supplier.name} - 待入库商品明细`;
      this.supplierPendingDialog.queryParams.supplierId = supplier.id;
      this.supplierPendingDialog.queryParams.supplierName = supplier.name;
      this.supplierPendingDialog.queryParams.pageNum = 1;
      this.supplierPendingDialog.open = true;
      this.getSupplierPendingInboundList();
    },
    /** 获取供应商待入库商品列表 */
    getSupplierPendingInboundList() {
      this.supplierPendingDialog.loading = true;
      supplierPendingInbound(this.supplierPendingDialog.queryParams).then(response => {
        this.supplierPendingDialog.dataList = response.rows;
        this.supplierPendingDialog.total = response.total;
      }).finally(() => {
        this.supplierPendingDialog.loading = false;
      });
    },
    /** 供应商待入库搜索 */
    handleSupplierPendingQuery() {
      this.supplierPendingDialog.queryParams.pageNum = 1;
      this.getSupplierPendingInboundList();
    },
    /** 重置供应商待入库搜索 */
    resetSupplierPendingQuery() {
      this.supplierPendingDialog.queryParams.productNo = "";
      this.supplierPendingDialog.queryParams.sku = "";
      this.supplierPendingDialog.queryParams.pageNum = 1;
      this.getSupplierPendingInboundList();
    },
    /** 供应商待入库分页 - 每页数量改变 */
    handleSupplierPendingSizeChange(val) {
      this.supplierPendingDialog.queryParams.pageSize = val;
      this.supplierPendingDialog.queryParams.pageNum = 1;
      this.getSupplierPendingInboundList();
    },
    /** 供应商待入库分页 - 页码改变 */
    handleSupplierPendingCurrentChange(val) {
      this.supplierPendingDialog.queryParams.pageNum = val;
      this.getSupplierPendingInboundList();
    },
    /** 导出供应商待入库商品明细 */
    handleSupplierPendingExport() {
      this.download('index/supplier/pending-inbound/export', {
        ...this.supplierPendingDialog.queryParams
      }, `supplier_pending_inbound_${new Date().getTime()}.xlsx`);
    }
  }
};
</script>

<style scoped lang="scss">
.home {
  blockquote {
    padding: 10px 20px;
    margin: 0 0 20px;
    font-size: 17.5px;
    border-left: 5px solid #eee;
  }

  hr {
    margin-top: 20px;
    margin-bottom: 20px;
    border: 0;
    border-top: 1px solid #eee;
  }

  .col-item {
    margin-bottom: 20px;
  }

  ul {
    padding: 0;
    margin: 0;
  }

  font-family: "open sans", "Helvetica Neue", Helvetica, Arial, sans-serif;
  font-size: 13px;
  color: #676a6c;
  overflow-x: hidden;

  ul {
    list-style-type: none;
  }

  h4 {
    margin-top: 0px;
  }

  h2 {
    margin-top: 10px;
    font-size: 26px;
    font-weight: 100;
  }

  p {
    margin-top: 10px;

    b {
      font-weight: 700;
    }
  }

  .update-log {
    ol {
      display: block;
      list-style-type: decimal;
      margin-block-start: 1em;
      margin-block-end: 1em;
      margin-inline-start: 0;
      margin-inline-end: 0;
      padding-inline-start: 40px;
    }
  }

  /* 店铺和供应商统计卡片样式 */
  .store-card-container, .supplier-card-container {
    margin-bottom: 10px;
  }

  .stat-card {
    transition: all 0.3s;
    padding: 0;
    height: auto;
    min-height: 120px;

    &:hover {
      transform: translateY(-5px);
      box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
      cursor: pointer;
    }
  }

  .stat-card-content {
    padding: 10px 10px 10px 10px;
    height: 100%;
    display: flex;
    flex-direction: column;
  }

  .stat-card-header {
    display: flex;
    align-items: center;
    margin-bottom: 15px;
  }

  .store-icon, .supplier-icon {
    font-size: 22px;
    margin-right: 12px;
    padding: 10px;
    border-radius: 50%;
    background-color: #ecf5ff;
    color: #409EFF;
  }

  .supplier-icon {
    background-color: #f0f9eb;
    color: #67C23A;
  }

  .stat-title {
    font-weight: bold;
    font-size: 16px;
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
    max-width: 120px;
  }

  .stat-card-body {
    padding-top: 5px;
    flex-grow: 1;
  }

  .stat-info {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .stat-label {
    color: #909399;
    font-size: 14px;
  }

  .stat-value {
    font-weight: bold;
    font-size: 16px;
  }

  /* 库存统计卡片样式 */
  .stock-card-container {
    margin-bottom: 20px;
  }

  .stock-card {
    transition: all 0.3s;
    height: 300px;
    display: flex;
    flex-direction: column;

    &:hover {
      transform: translateY(-5px);
    }
  }

  .stock-img-container {
    position: relative;
    display: flex;
    justify-content: center;
    margin-bottom: 10px;
  }

  .stock-img {
    border-radius: 4px;
    object-fit: contain;
  }

  .stock-label {
    position: absolute;
    top: 10px;
    right: 10px;
    padding: 2px 8px;
    color: white;
    border-radius: 4px;
    font-size: 12px;
  }

  .low-stock {
    background-color: #F56C6C;
  }

  .high-stock {
    background-color: #67C23A;
  }

  .stock-info {
    padding: 0 10px;
    flex-grow: 1;
    display: flex;
    flex-direction: column;
  }

  .product-no {
    font-weight: bold;
    font-size: 14px;
    margin-bottom: 5px;
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
  }

  .product-category {
    font-size: 12px;
    color: #909399;
  }

  .product-details {
    margin-bottom: 5px;
  }

  .stock-bottom {
    margin-top: auto;
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .price {
    color: #F56C6C;
    font-weight: bold;
  }

  .stock-tag {
    margin-left: auto;
  }

  .stock-search-form {
    margin-bottom: 15px;
  }

  .pagination-container {
    text-align: center;
    margin-top: 20px;
  }

  .store-pending-container {
    .search-form {
      margin-bottom: 15px;
    }

    .pagination-container {
      text-align: center;
      margin-top: 20px;
    }
  }

  .supplier-pending-container {
    .search-form {
      margin-bottom: 15px;
    }

    .pagination-container {
      text-align: center;
      margin-top: 20px;
    }
  }

  // 供应商用户欢迎页面样式
  .welcome-card {
    margin-top: 100px;
    text-align: center;

    .welcome-content {
      padding: 40px 20px;

      .welcome-icon {
        font-size: 80px;
        color: #409EFF;
        margin-bottom: 20px;
      }

      .welcome-title {
        font-size: 32px;
        color: #303133;
        margin-bottom: 10px;
        font-weight: 600;
      }

      .welcome-subtitle {
        font-size: 20px;
        color: #606266;
        margin-bottom: 20px;
      }

      .welcome-description {
        font-size: 16px;
        color: #909399;
        margin-bottom: 40px;
        line-height: 1.6;
      }

      .welcome-actions {
        .el-button {
          margin: 0 10px;
          padding: 15px 30px;
          font-size: 16px;

          i {
            margin-right: 8px;
          }
        }
      }
    }
  }
}
</style>

