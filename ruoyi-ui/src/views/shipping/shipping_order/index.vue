<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="出货单号" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="请输入出货单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系人" prop="contactPerson">
        <el-input
          v-model="queryParams.contactPerson"
          placeholder="请输入联系人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="制单日期">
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
      <el-form-item label="主管" prop="manager">
        <el-input
          v-model="queryParams.manager"
          placeholder="请输入主管"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="制单" prop="orderCreator">
        <el-input
          v-model="queryParams.orderCreator"
          placeholder="请输入制单"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="问题联系人" prop="problemContact">
        <el-input
          v-model="queryParams.problemContact"
          placeholder="请输入问题联系人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 添加数据统计卡片 -->
    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon blue">
              <i class="el-icon-tickets"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">出货单总数</div>
              <div class="data-card-value">{{ statisticsData.totalCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon yellow">
              <i class="el-icon-time"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">待出货</div>
              <div class="data-card-value">{{ statisticsData.pendingCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon green">
              <i class="el-icon-check"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">已出货</div>
              <div class="data-card-value">{{ statisticsData.shippedCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="data-card-item">
            <div class="data-card-icon purple">
              <i class="el-icon-date"></i>
            </div>
            <div class="data-card-info">
              <div class="data-card-title">本月出货量</div>
              <div class="data-card-value">{{ statisticsData.monthlyCount }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['shipping:shipping_order:add']"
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
          v-hasPermi="['shipping:shipping_order:edit']"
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
          v-hasPermi="['shipping:shipping_order:remove']"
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
          v-hasPermi="['shipping:shipping_order:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <!-- 添加视图切换按钮 -->
    <el-radio-group v-model="viewMode" size="small" style="margin-bottom: 15px;">
      <el-radio-button label="table">表格视图</el-radio-button>
      <el-radio-button label="card">卡片视图</el-radio-button>
    </el-radio-group>

    <!-- 表格视图 -->
    <el-table v-if="viewMode === 'table'" v-loading="loading" :data="shipping_orderList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="出货单号" align="center" prop="code"/>
      <el-table-column label="来源现货订单" align="center">
        <template slot-scope="scope">
          <el-tag v-if="parseMetadata(scope.row.metadata) && parseMetadata(scope.row.metadata).orderCode"
                  size="small" type="info">
            {{ parseMetadata(scope.row.metadata).orderCode }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="联系人" align="center" prop="contactPerson"/>
      <el-table-column label="产品类型" align="center" prop="productType"/>
      <el-table-column label="制单日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="主管" align="center" prop="manager"/>
      <el-table-column label="制单" align="center" prop="orderCreator"/>
      <el-table-column label="问题联系人" align="center" prop="problemContact"/>
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <el-tag :type="getStatusType(scope.row.status)" effect="dark">{{ scope.row.status }}</el-tag>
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
            v-hasPermi="['shipping:shipping_order:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['shipping:shipping_order:remove']"
          >删除
          </el-button>
          <!-- 创建送货单按钮仅在待出货状态显示 -->
          <el-button
            v-if="scope.row.status === '待出货'"
            size="mini"
            type="text"
            icon="el-icon-truck"
            @click="handleCreateDeliveryOrder(scope.row)"
            v-hasPermi="['shipping:shipping_order:edit']"
          >创建送货单
          </el-button>
          <!-- 添加取消出货按钮，仅在待出货状态显示 -->
          <el-button
            v-if="scope.row.status === '待出货'"
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancelShipping(scope.row)"
            v-hasPermi="['shipping:shipping_order:edit']"
          >取消出货
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 卡片视图 -->
    <div v-if="viewMode === 'card'" class="card-container">
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="(item, index) in shipping_orderList" :key="index" style="margin-bottom: 20px;">
          <el-card shadow="hover" class="order-card" :class="'status-' + getStatusClass(item.status)" @click.native="onRowClick(item)">
            <div class="status-indicator"></div>
            <div class="card-header clearfix">
              <div class="header-main">
                <span class="order-code">{{ item.code }}</span>
                <el-tag :type="getStatusType(item.status)" effect="dark" class="order-status">{{ item.status }}</el-tag>
              </div>
              <div class="header-sub" v-if="parseMetadata(item.metadata) && parseMetadata(item.metadata).orderCode">
                <span class="sub-label">来源订单:</span>
                <el-tag size="small" effect="plain" class="source-order">{{ parseMetadata(item.metadata).orderCode }}</el-tag>
              </div>
            </div>
            <div class="order-info">
              <div class="info-section">
                <div class="section-title">基本信息</div>
                <div class="info-grid">
                  <div class="info-item">
                    <i class="el-icon-user"></i>
                    <span class="label">联系人:</span>
                    <span class="value">{{ item.contactPerson || '-' }}</span>
                  </div>
                  <div class="info-item">
                    <i class="el-icon-box"></i>
                    <span class="label">产品类型:</span>
                    <span class="value">{{ item.productType || '-' }}</span>
                  </div>
                  <div class="info-item">
                    <i class="el-icon-date"></i>
                    <span class="label">制单日期:</span>
                    <span class="value">{{ parseTime(item.orderDate, '{y}-{m}-{d}') || '-' }}</span>
                  </div>
                  <div class="info-item">
                    <i class="el-icon-s-custom"></i>
                    <span class="label">主管:</span>
                    <span class="value">{{ item.manager || '-' }}</span>
                  </div>
                  <div class="info-item">
                    <i class="el-icon-edit-outline"></i>
                    <span class="label">制单人:</span>
                    <span class="value">{{ item.orderCreator || '-' }}</span>
                  </div>
                  <div class="info-item">
                    <i class="el-icon-phone-outline"></i>
                    <span class="label">问题联系:</span>
                    <span class="value">{{ item.problemContact || '-' }}</span>
                  </div>
                </div>
              </div>
            </div>
            <div class="order-actions">
              <el-button
                size="mini"
                type="primary"
                plain
                icon="el-icon-edit"
                @click.stop="handleUpdate(item)"
                v-hasPermi="['shipping:shipping_order:edit']">修改</el-button>
              <el-button
                size="mini"
                type="danger"
                plain
                icon="el-icon-delete"
                @click.stop="handleDelete(item)"
                v-hasPermi="['shipping:shipping_order:remove']">删除</el-button>
              <!-- 创建送货单按钮仅在待出货状态显示 -->
              <el-button
                v-if="item.status === '待出货'"
                size="mini"
                type="success"
                plain
                icon="el-icon-truck"
                @click.stop="handleCreateDeliveryOrder(item)"
                v-hasPermi="['shipping:shipping_order:edit']">创建送货单</el-button>
              <!-- 添加取消出货按钮，仅在待出货状态显示 -->
              <el-button
                v-if="item.status === '待出货'"
                size="mini"
                type="info"
                plain
                icon="el-icon-close"
                @click.stop="handleCancelShipping(item)"
                v-hasPermi="['shipping:shipping_order:edit']">取消出货</el-button>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination
      v-if="!multipleSelect"
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改出货单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <!-- 基本信息分组 -->
        <div class="form-section">
          <div class="section-title">
            <i class="el-icon-document"></i> 基本信息
          </div>
          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="出货单号" prop="code">
                <el-input v-model="form.code" placeholder="系统自动生成" :disabled="true"/>
              </el-form-item>
            </el-col>
            <el-col :span="6" v-if="parseMetadata(form.metadata) && parseMetadata(form.metadata).orderCode">
              <el-form-item label="来源订单">
                <el-input v-model="parseMetadata(form.metadata).orderCode" disabled/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="产品类型" prop="productType">
                <el-input v-model="form.productType" placeholder="请输入产品类型"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="制单日期" prop="orderDate">
                <el-date-picker clearable
                                v-model="form.orderDate"
                                type="date"
                                value-format="yyyy-MM-dd"
                                placeholder="请选择制单日期">
                </el-date-picker>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="状态" prop="status">
                <el-select v-model="form.status" placeholder="请选择状态">
                  <el-option label="待出货" value="待出货" :disabled="isStatusDisabled('待出货')"></el-option>
                  <el-option label="已出货" value="已出货" :disabled="isStatusDisabled('已出货')"></el-option>
                  <el-option label="已取消" value="已取消" :disabled="isStatusDisabled('已取消')"></el-option>
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <!-- 联系人信息分组 -->
        <div class="form-section">
          <div class="section-title">
            <i class="el-icon-user"></i> 联系人信息
          </div>
          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="联系人" prop="contactPerson">
                <el-input v-model="form.contactPerson" placeholder="请输入联系人"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="问题联系人" prop="problemContact">
                <el-input v-model="form.problemContact" placeholder="请输入问题联系人"/>
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <!-- 负责人信息分组 -->
        <div class="form-section">
          <div class="section-title">
            <i class="el-icon-s-custom"></i> 负责人信息
          </div>
          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item label="主管" prop="manager">
                <el-input v-model="form.manager" placeholder="请输入主管"/>
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item label="制单" prop="orderCreator">
                <el-input v-model="form.orderCreator" placeholder="请输入制单"/>
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <!-- 备注信息分组 -->
        <div class="form-section">
          <div class="section-title">
            <i class="el-icon-edit-outline"></i> 备注信息
          </div>
          <el-row :gutter="20">
            <el-col :span="24">
              <el-form-item label="备注">
                <editor v-model="form.remark" :min-height="192"/>
              </el-form-item>
            </el-col>
          </el-row>
        </div>

        <!-- 出货单明细信息 -->
        <div class="form-section">
          <div class="section-title">
            <i class="el-icon-s-grid"></i> 出货单明细信息
          </div>
          <el-row :gutter="10" class="mb8">
            <el-col :span="1.5">
              <el-button type="primary" icon="el-icon-plus" size="mini" @click="openProductSelector">选择产品
              </el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteShippingOrderItem">删除
              </el-button>
            </el-col>
          </el-row>
          <el-table :data="shippingOrderItemList" :row-class-name="rowShippingOrderItemIndex"
                    @selection-change="handleShippingOrderItemSelectionChange" ref="shippingOrderItem"
                    border style="width: 100%; margin-bottom: 20px;" height="auto">
            <el-table-column type="selection" width="40" align="center"/>
            <el-table-column label="序号" align="center" prop="index" width="50"/>
            <el-table-column label="产品名称" prop="productName" min-width="180"/>
            <el-table-column label="规格名称" prop="specName"/>
            <el-table-column label="规格信息" prop="productParams" min-width="220">
              <template slot-scope="scope">
                <template v-if="scope.row.productParams">
                  <div class="spec-tags-container">
                    <el-tag 
                      v-for="(spec, index) in formatSpecParams(scope.row.productParams)" 
                      :key="index"
                      size="small"
                      effect="plain"
                      class="spec-tag"
                      type="info">
                      {{ spec }}
                    </el-tag>
                  </div>
                </template>
                <span v-else>-</span>
              </template>
            </el-table-column>
            <el-table-column label="产品数量" prop="quantity" min-width="100"/>
            <el-table-column label="重量" prop="weight" min-width="100"/>
            <el-table-column label="负责人" prop="responsiblePerson" min-width="120"/>
            <el-table-column label="库存状态" align="center" min-width="90">
              <template slot-scope="scope">
                <el-tag :type="getInventoryStatus(scope.row)" size="small">{{ getInventoryStatusText(scope.row) }}</el-tag>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 产品选择器对话框 -->
    <el-dialog title="选择产品" :visible.sync="productSelectorVisible" width="70%" append-to-body>
      <el-form :model="productQueryParams" ref="productQueryForm" size="small" :inline="true" label-width="68px">
        <el-form-item label="产品名称" prop="productName">
          <el-input v-model="productQueryParams.productName" placeholder="请输入产品名称" clearable @keyup.enter.native="handleProductQuery" />
        </el-form-item>
        <el-form-item label="产品类型" prop="productType">
          <el-select v-model="productQueryParams.productType" placeholder="请选择产品类型" clearable>
            <el-option label="全部" value="" />
            <el-option label="类型1" value="类型1" />
            <el-option label="类型2" value="类型2" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleProductQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetProductQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table v-loading="productLoading" :data="productList" @selection-change="handleProductSelectionChange" ref="productTable">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="产品ID" align="center" prop="id" width="80" />
        <el-table-column label="产品名称" align="center" prop="name" />
        <el-table-column label="产品类型" align="center" prop="type" />
        <el-table-column label="规格型号" align="center" prop="model">
          <template slot-scope="scope">
            <el-tag size="medium" effect="plain" type="info" v-if="scope.row.model">{{ scope.row.model }}</el-tag>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column label="库存数量" align="center" prop="stock">
          <template slot-scope="scope">
            <el-tag :type="scope.row.stock > 0 ? 'success' : 'danger'">{{ scope.row.stock || 0 }}</el-tag>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="productTotal > 0" :total="productTotal" :page.sync="productQueryParams.pageNum" :limit.sync="productQueryParams.pageSize" @pagination="getProductList" />

      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="confirmProductSelection">确 定</el-button>
        <el-button @click="productSelectorVisible = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listShipping_order,
  getShipping_order,
  delShipping_order,
  addShipping_order,
  updateShipping_order,
  createDeliveryOrderFromShippingOrder
} from "@/api/shipping/shipping_order";
import { listProduct } from "@/api/doc/product";
import { getInventoryByProductName, getInventoryByProductDetail } from "@/api/stock/inventory_stock";

export default {
  name: "Shipping_order",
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
      // 子表选中数据
      checkedShippingOrderItem: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 出货单表格数据
      shipping_orderList: [],
      // 出货单明细表格数据
      shippingOrderItemList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      dateRangeOrderDate: [],
      // 更新时间时间范围
      dateRangeCreateTime: [],
      // 更新时间时间范围
      dateRangeUpdateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        contactPerson: null,
        productType: null,
        orderDate: null,
        manager: null,
        orderCreator: null,
        problemContact: null,
        status: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        delFlag: [
          {required: true, message: "删除标记不能为空", trigger: "blur"}
        ],
      },
      statisticsData: {
        totalCount: 0,
        pendingCount: 0,
        shippedCount: 0,
        monthlyCount: 0
      },
      // 视图模式：table表格视图，card卡片视图
      viewMode: 'table',
      // 产品选择器相关数据
      productSelectorVisible: false,
      productLoading: false,
      productList: [],
      productTotal: 0,
      selectedProducts: [],
      productQueryParams: {
        pageNum: 1,
        pageSize: 10,
        productName: "",
        productType: ""
      },
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询出货单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeOrderDate && '' != this.dateRangeOrderDate) {
        this.queryParams.params["beginOrderDate"] = this.dateRangeOrderDate[0];
        this.queryParams.params["endOrderDate"] = this.dateRangeOrderDate[1];
      }
      if (null != this.dateRangeCreateTime && '' != this.dateRangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.dateRangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.dateRangeCreateTime[1];
      }
      if (null != this.dateRangeUpdateTime && '' != this.dateRangeUpdateTime) {
        this.queryParams.params["beginUpdateTime"] = this.dateRangeUpdateTime[0];
        this.queryParams.params["endUpdateTime"] = this.dateRangeUpdateTime[1];
      }
      listShipping_order(this.queryParams).then(response => {
        this.shipping_orderList = response.rows;
        this.total = response.total;

        // 使用后端返回的统计数据
        if (response.statistics) {
          this.statisticsData.totalCount = response.statistics.totalCount || 0;
          this.statisticsData.pendingCount = response.statistics.pendingCount || 0;
          this.statisticsData.shippedCount = response.statistics.shippedCount || 0;
          this.statisticsData.monthlyCount = response.statistics.monthlyCount || 0;
        } else {
          // 如果后端未返回统计数据，则保持原来的计算方式作为备用
          this.statisticsData.totalCount = response.total || 0;
          this.statisticsData.pendingCount = 0;
          this.statisticsData.shippedCount = 0;
          this.statisticsData.monthlyCount = 0;
        }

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
        code: null,
        contactPerson: null,
        productType: null,
        orderDate: null,
        manager: null,
        orderCreator: null,
        problemContact: null,
        status: null,
        remark: null,
        metadata: null,
        tenantId: null,
        version: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.shippingOrderItemList = [];
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRangeOrderDate = [];
      this.dateRangeCreateTime = [];
      this.dateRangeUpdateTime = [];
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
      // 确保清除originalStatus
      if (this.form.hasOwnProperty('originalStatus')) {
        delete this.form.originalStatus;
      }
      this.open = true;
      this.title = "添加出货单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getShipping_order(id).then(response => {
        this.form = response.data;
        // 保存原始状态，用于后续状态转换判断
        this.form.originalStatus = response.data.status;
        this.shippingOrderItemList = response.data.shippingOrderItemList;
        this.open = true;
        this.title = "修改出货单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.shippingOrderItemList = this.shippingOrderItemList;
          if (this.form.id != null) {
            updateShipping_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addShipping_order(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除出货单编号为"' + ids + '"的数据项？').then(function () {
        return delShipping_order(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 创建送货单按钮操作 */
    handleCreateDeliveryOrder(row) {
      const id = row.id;
      // 状态判断已通过v-if控制按钮显示，此处可以简化逻辑

      // 验证联系人和负责人信息是否已填写
      if (!row.contactPerson || row.contactPerson.trim() === '') {
        this.$modal.msgError("请先填写出货单的联系人信息再创建送货单");
        return;
      }

      // 检查是否有明细数据
      if (!row.shippingOrderItemList || row.shippingOrderItemList.length === 0) {
        // 如果当前row没有shippingOrderItemList，则需要获取完整数据
        getShipping_order(id).then(response => {
          const fullData = response.data;
          if (!fullData.shippingOrderItemList || fullData.shippingOrderItemList.length === 0) {
            this.$modal.msgError("出货单没有明细数据，无法创建送货单");
            return;
          }

          // 检查负责人信息
          const missingResponsiblePerson = fullData.shippingOrderItemList.some(item =>
            !item.responsiblePerson || item.responsiblePerson.trim() === '');

          if (missingResponsiblePerson) {
            this.$modal.msgError("请先为所有出货单明细填写负责人信息再创建送货单");
            return;
          }

          // 所有检查通过，确认创建送货单
          this.confirmCreateDeliveryOrder(id);
        });
      } else {
        // 检查负责人信息
        const missingResponsiblePerson = row.shippingOrderItemList.some(item =>
          !item.responsiblePerson || item.responsiblePerson.trim() === '');

        if (missingResponsiblePerson) {
          this.$modal.msgError("请先为所有出货单明细填写负责人信息再创建送货单");
          return;
        }

        // 所有检查通过，确认创建送货单
        this.confirmCreateDeliveryOrder(id);
      }
    },

    /** 确认创建送货单 */
    confirmCreateDeliveryOrder(id) {
      this.$modal.confirm('确认要基于此出货单创建送货单吗？').then(function() {
        console.log('调用创建送货单API，ID:', id);
        return createDeliveryOrderFromShippingOrder(id);
      }).then(response => {
        console.log('创建送货单成功:', response);
        this.getList();
        this.$modal.msgSuccess('送货单创建成功！出货单状态已更新为"已出货"，相关订单状态可能已更新为"送货中"。');
      }).catch((error) => {
        console.error('创建送货单失败:', error);
        this.$modal.msgError('创建送货单失败！请检查系统日志或联系管理员。');
      });
    },
    /** 出货单明细序号 */
    rowShippingOrderItemIndex({row, rowIndex}) {
      row.index = rowIndex + 1;
    },
    /** 出货单明细添加按钮操作 */
    handleAddShippingOrderItem() {
      this.openProductSelector();
    },
    /** 出货单明细删除按钮操作 */
    handleDeleteShippingOrderItem() {
      if (this.checkedShippingOrderItem.length == 0) {
        this.$modal.msgError("请先选择要删除的出货单明细数据");
      } else {
        const shippingOrderItemList = this.shippingOrderItemList;
        const checkedShippingOrderItem = this.checkedShippingOrderItem;
        this.shippingOrderItemList = shippingOrderItemList.filter(function (item) {
          return checkedShippingOrderItem.indexOf(item.index) == -1
        });
      }
    },
    /** 复选框选中数据 */
    handleShippingOrderItemSelectionChange(selection) {
      this.checkedShippingOrderItem = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('shipping/shipping_order/export', {
        ...this.queryParams
      }, `shipping_order_${new Date().getTime()}.xlsx`)
    },
    /** 获取状态对应的样式类型 */
    getStatusType(status) {
      const statusMap = {
        '待出货': 'warning',
        '已出货': 'success',
        '已取消': 'info',
        '发货中': 'danger'
      };
      return statusMap[status] || '';
    },
    /** 获取状态对应的CSS类名 */
    getStatusClass(status) {
      const statusClassMap = {
        '待出货': 'pending',
        '已出货': 'shipped',
        '已取消': 'canceled',
        '发货中': 'shipping'
      };
      return statusClassMap[status] || 'default';
    },
    /** 计算行项目的总计值 */
    calculateItemTotals(row) {
      // 确保数值有效
      row.quantity = Number(row.quantity) || 0;
      row.completedQuantity = Number(row.completedQuantity) || 0;
      row.weight = Number(row.weight) || 0;
    },

    /** 获取库存状态类型 */
    getInventoryStatus(row) {
      // 判断是否有足够库存
      if (row.quantity > row.availableStock) {
        return 'danger';
      } else if (row.quantity > 0 && row.availableStock > 0) {
        return 'success';
      } else {
        return 'info';
      }
    },

    /** 获取库存状态文本 */
    getInventoryStatusText(row) {
      if (!row.availableStock && row.availableStock !== 0) {
        return '未知';
      } else if (row.quantity > row.availableStock) {
        return '库存不足';
      } else if (row.quantity > 0 && row.availableStock > 0) {
        return '库存充足';
      } else {
        return '待确认';
      }
    },

    /** 检查库存状态 */
    checkInventoryStatus(row) {
      // 产品名称和规格是必须的
      if (row.productName) {
        // 使用产品名称和规格名称查询
        const specName = row.productParams || '';

        // 实际调用API查询库存
        getInventoryByProductDetail(row.productName, specName).then(res => {
          if (res.code === 200 && res.data) {
            row.availableStock = res.data.stockQuantity || 0;
          } else {
            row.availableStock = 0;
          }
        }).catch(() => {
          row.availableStock = 0;
        });
      }
    },
    /** 打开产品选择器 */
    openProductSelector() {
      this.productSelectorVisible = true;
      this.getProductList();
    },

    /** 查询产品列表 */
    getProductList() {
      this.productLoading = true;
      listProduct(this.productQueryParams).then(response => {
        this.productList = response.rows || [];
        this.productTotal = response.total;

        // 查询每个产品的库存
        this.productList.forEach(product => {
          this.getProductInventory(product).then(stock => {
            this.$set(product, 'stock', stock);
          });
        });

        this.productLoading = false;
      });
    },

    /** 产品选择器搜索按钮操作 */
    handleProductQuery() {
      this.productQueryParams.pageNum = 1;
      this.getProductList();
    },

    /** 产品选择器重置按钮操作 */
    resetProductQuery() {
      this.resetForm("productQueryForm");
      this.handleProductQuery();
    },

    /** 产品多选框选中数据 */
    handleProductSelectionChange(selection) {
      this.selectedProducts = selection;
    },

    /** 确认产品选择 */
    confirmProductSelection() {
      if (this.selectedProducts.length === 0) {
        this.$modal.msgError("请至少选择一个产品");
        return;
      }

      // 将选中的产品添加到出货单明细中（只读展示）
      this.selectedProducts.forEach(product => {
        // 查找是否已存在相同产品和规格的明细项
        const existItem = this.shippingOrderItemList.find(item =>
          item.productName === product.name &&
          item.productParams === (product.model || '')
        );

        if (existItem) {
          // 如果已存在该产品，增加数量
          existItem.quantity = (parseInt(existItem.quantity) || 0) + 1;
          this.calculateItemTotals(existItem);
        } else {
          // 添加新的产品项
          const newItem = {
            orderId: this.form.id,
            productId: product.id,
            productName: product.name,
            productParams: product.model || '', // 保存规格信息
            quantity: 1,
            completedQuantity: 0,
            weight: product.weight || 0,
            responsiblePerson: "",
            availableStock: product.stock || 0,
            index: this.shippingOrderItemList.length + 1
          };

          this.shippingOrderItemList.push(newItem);
          this.calculateItemTotals(newItem);
        }
      });

      this.productSelectorVisible = false;
    },

    /** 获取产品库存信息 */
    getProductInventory(product) {
      return new Promise((resolve) => {
        if (!product || !product.name) {
          resolve(0);
          return;
        }

        // 使用产品名称和规格（如果有）查询库存
        const specName = product.model || '';

        // 实际调用API查询库存
        getInventoryByProductDetail(product.name, specName).then(res => {
          if (res.code === 200 && res.data) {
            resolve(res.data.stockQuantity || 0);
          } else {
            resolve(0);
          }
        }).catch(() => {
          resolve(0);
        });
      });
    },
    // 添加isStatusDisabled方法，判断状态是否应该被禁用
    isStatusDisabled(targetStatus) {
      // 如果是新增，不禁用任何状态
      if (!this.form.id) {
        return false;
      }

      const currentStatus = this.form.originalStatus || this.form.status;

      // 如果目标状态和当前状态相同，不禁用
      if (currentStatus === targetStatus) {
        return false;
      }

      // 根据当前状态确定禁用规则
      switch (currentStatus) {
        case "待出货":
          // 待出货状态可以切换到任意其他状态
          return false;
        case "已出货":
        case "已取消":
          // 已出货和已取消状态不能再切换到其他状态
          return true;
        default:
          return false;
      }
    },
    parseMetadata(metadata) {
      if (metadata) {
        try {
          return JSON.parse(metadata);
        } catch (e) {
          console.error("解析metadata失败", e);
          return null;
        }
      }
      return null;
    },
    /** 取消出货按钮操作 */
    handleCancelShipping(row) {
      const id = row.id;
      this.$modal.confirm('确认要取消此出货单吗？此操作不可恢复！').then(function() {
        // 克隆对象，避免直接修改row
        const updatedOrder = JSON.parse(JSON.stringify(row));
        updatedOrder.status = '已取消';
        return updateShipping_order(updatedOrder);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("出货单已取消");
      }).catch(() => {});
    },
    /** 格式化规格参数以标签方式显示 */
    formatSpecParams(paramsStr) {
      if (!paramsStr) return [];

      // 尝试解析JSON格式的规格参数
      try {
        const paramsObj = JSON.parse(paramsStr);
        if (typeof paramsObj === 'object' && paramsObj !== null) {
          // 如果是对象，将每个键值对转为标签
          return Object.entries(paramsObj).map(([key, value]) => `${key}: ${value}`);
        }
      } catch (e) {
        // 如果解析失败，按照分隔符拆分
        // 假设规格参数用逗号、分号或换行符分隔
        return paramsStr.split(/[,;\n]+/).filter(item => item.trim());
      }

      // 如果不是JSON也没有分隔符，则整体作为一个标签
      return [paramsStr];
    },
  }
};
</script>
<style scoped>
.data-card {
  height: 120px;
}
.data-card-item {
  display: flex;
  align-items: center;
  height: 100%;
}
.data-card-icon {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 60px;
  height: 60px;
  border-radius: 50%;
  margin-right: 15px;
}
.data-card-icon i {
  font-size: 30px;
  color: #fff;
}
.data-card-icon.blue {
  background-color: #409EFF;
}
.data-card-icon.yellow {
  background-color: #E6A23C;
}
.data-card-icon.green {
  background-color: #67C23A;
}
.data-card-icon.purple {
  background-color: #909399;
}
.data-card-info {
  flex: 1;
}
.data-card-title {
  font-size: 14px;
  color: #606266;
  margin-bottom: 10px;
}
.data-card-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

/* 订单卡片样式 */
.order-card {
  cursor: pointer;
  transition: all 0.3s;
  position: relative;
  border-radius: 8px;
  overflow: hidden;
}
.order-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 18px 0 rgba(0, 0, 0, 0.1);
}
.order-code {
  font-weight: bold;
  font-size: 16px;
  margin-right: 10px;
}
.order-status {
  font-size: 12px;
}
.order-info {
  margin-bottom: 15px;
}

/* 卡片视图样式 */
.card-container {
  padding: 10px 0;
}

.status-indicator {
  position: absolute;
  top: 0;
  left: 0;
  width: 4px;
  height: 100%;
  background-color: #409EFF;
}

.status-pending .status-indicator {
  background-color: #E6A23C; /* 黄色 - 待出货 */
}

.status-shipped .status-indicator {
  background-color: #67C23A; /* 绿色 - 已出货 */
}

.status-canceled .status-indicator {
  background-color: #909399; /* 灰色 - 已取消 */
}

.status-shipping .status-indicator {
  background-color: #F56C6C; /* 红色 - 发货中 */
}

.card-header {
  padding: 0 0 15px 10px;
  border-bottom: 1px solid #EBEEF5;
  margin-bottom: 15px;
}

.header-main {
  display: flex;
  align-items: center;
  margin-bottom: 8px;
}

.header-sub {
  display: flex;
  align-items: center;
  font-size: 12px;
  color: #909399;
}

.sub-label {
  margin-right: 5px;
}

.source-order {
  font-size: 12px;
}

.info-section {
  padding: 0 0 0 10px;
}

.section-title {
  font-size: 14px;
  font-weight: bold;
  margin-bottom: 10px;
  color: #606266;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 10px;
}

.info-item {
  display: flex;
  align-items: center;
  margin-bottom: 6px;
}

.info-item i {
  font-size: 14px;
  margin-right: 5px;
  color: #909399;
  width: 16px;
  text-align: center;
}

.info-item .label {
  color: #909399;
  font-size: 13px;
  width: auto;
  margin-right: 5px;
}

.info-item .value {
  color: #606266;
  font-size: 13px;
  font-weight: 500;
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.order-actions {
  display: flex;
  flex-wrap: wrap;
  justify-content: flex-end;
  gap: 10px;
  padding: 12px 0 0 10px;
  border-top: 1px solid #EBEEF5;
  margin-top: 10px;
}

.order-actions .el-button {
  margin-left: 0 !important;
  margin-right: 10px;
  margin-bottom: 5px;
}

/* 表单分组样式 */
.form-section {
  margin-bottom: 20px;
  padding: 15px;
  border: 1px solid #ebeef5;
  border-radius: 5px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
}
.section-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #ebeef5;
}
.section-title i {
  margin-right: 5px;
}

.spec-tags-container {
  display: flex;
  flex-wrap: wrap;
  gap: 5px;
}

.spec-tag {
  margin-right: 5px;
  margin-bottom: 5px;
}

@media screen and (max-width: 1200px) {
  .info-grid {
    grid-template-columns: 1fr;
  }
}
</style>

