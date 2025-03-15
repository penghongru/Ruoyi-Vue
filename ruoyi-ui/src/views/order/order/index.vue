<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="单号" prop="serialNumber">
        <el-input v-model="queryParams.serialNumber" placeholder="请输入单号关键字" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="客户" prop="customerName">
        <el-input v-model="queryParams.customerName" placeholder="请输入客户关键字" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="电话" prop="phone">
        <el-input v-model="queryParams.phone" placeholder="请输入电话关键字" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="地址" prop="address">
        <el-input v-model="queryParams.address" placeholder="请输入地址关键字" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="业务员" prop="businessName">
        <el-input v-model="queryParams.businessName" placeholder="请输入业务员关键字" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="下单人" prop="orderPeople">
        <el-input v-model="queryParams.orderPeople" placeholder="请输入下单人" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="下单日期">
        <el-date-picker v-model="dateRangeOrderDate" style="width: 240px" value-format="yyyy-MM-dd" type="daterange"
          range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
      </el-form-item>
      <el-form-item label="出货日期">
        <el-date-picker v-model="dateRangeDeliveryDate" style="width: 240px" value-format="yyyy-MM-dd" type="daterange"
          range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
      </el-form-item>
      <el-form-item label="安装日期">
        <el-date-picker v-model="dateRangeInstallDate" style="width: 240px" value-format="yyyy-MM-dd" type="daterange"
          range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
      </el-form-item>
      <el-form-item label="出货方式" prop="deliveryMethod">
        <el-select v-model="queryParams.deliveryMethod" placeholder="请选择出货方式" clearable>
          <el-option v-for="dict in dict.type.cw_order_delivery_method" :key="dict.value" :label="dict.label"
            :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd"
          v-hasPermi="['order:' + orderType + ':add']">新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate"
          v-hasPermi="['order:' + orderType + ':edit']">修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['order:' + orderType + ':remove']">删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport"
          v-hasPermi="['order:' + orderType + ':export']">导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="orderList" @selection-change="handleSelectionChange" @row-click="onRowClick"
      border>
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="id" width="60" />
      <el-table-column label="单号" align="center" prop="serialNumber" width="180" />
      <el-table-column label="类型" align="center" prop="type" width="80">
        <template slot-scope="scope">
          <el-tag :type="scope.row.type === '现货' ? 'success' : 'primary'">{{ scope.row.type }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="客户" align="center" prop="customerName" width="120" />
      <el-table-column label="电话" align="center" prop="phone" width="120" />
      <el-table-column label="地址" align="center" prop="address" :show-overflow-tooltip="true" min-width="150" />
      <el-table-column label="业务员" align="center" prop="businessName" width="90" />
      <el-table-column label="下单人" align="center" prop="orderPeople" width="90" />
      <el-table-column label="下单日期" align="center" prop="orderDate" width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="出货日期" align="center" prop="deliveryDate" width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="安装日期" align="center" prop="installDate" width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.installDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="付款凭证" align="center" prop="paymentCertificate" width="80">
        <template slot-scope="scope">
          <image-preview :src="scope.row.paymentCertificate" :width="50" :height="50" />
        </template>
      </el-table-column>
      <el-table-column label="利润" align="center" prop="profit" width="100" />
      <el-table-column label="合同总价" align="center" prop="totalAmount" width="100" />
      <el-table-column label="总重量" align="center" prop="weight" width="90">
        <template slot-scope="scope">
          <span>{{ scope.row.weight }} kg</span>
        </template>
      </el-table-column>
      <el-table-column label="总体积" align="center" prop="volume" width="90">
        <template slot-scope="scope">
          <span>{{ scope.row.volume }} m³</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" :show-overflow-tooltip="true" min-width="100" />
      <el-table-column label="操作" align="center" width="180">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['order:' + orderType + ':edit']">修改
          </el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)"
            v-hasPermi="['order:' + orderType + ':remove']">删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-row :gutter="20" v-if="multipleSelect">
      <el-col :span="1.5" :offset="22" style="margin-top: 20px">
        <el-button type="primary" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <pagination v-if="!multipleSelect" v-show="total > 0" :total="total" :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize" @pagination="getList" />

    <!-- 添加或修改订单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="type-selector">
              <el-form-item label="订单类型" prop="type" required>
                <el-radio-group v-model="form.type" @change="handleTypeChange"
                  :class="{ 'type-spot': form.type === '现货', 'type-custom': form.type === '定制' }">
                  <el-radio label="现货">
                    <span class="radio-label-content">
                      <i class="el-icon-shopping-cart-2"></i> 现货订单
                    </span>
                  </el-radio>
                  <el-radio label="定制">
                    <span class="radio-label-content">
                      <i class="el-icon-set-up"></i> 定制订单
                    </span>
                  </el-radio>
                </el-radio-group>
                <div class="type-desc" v-if="form.type === '现货'">
                  <small><i class="el-icon-info"></i> 现货订单：直接选择已有产品规格，规格参数不可修改</small>
                </div>
                <div class="type-desc" v-else-if="form.type === '定制'">
                  <small><i class="el-icon-info"></i> 定制订单：可根据需求修改参数，支持公式计算</small>
                </div>
              </el-form-item>
            </div>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单号" prop="serialNumber">
              <el-input v-model="form.serialNumber" placeholder="自动生成" disabled />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户" prop="customerName">
              <div @click="selectCustomer(form)">
                <el-input v-model="form.customerName" placeholder="选择客户" readonly />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="电话" prop="phone">
              <el-input v-model="form.phone" placeholder="请输入电话" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="地址" prop="address">
              <el-input v-model="form.address" type="textarea" :rows="2" placeholder="请输入地址" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务员" prop="businessName">
              <div @click="selectBusiness(form)">
                <el-input v-model="form.businessName" placeholder="选择业务员" readonly />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="下单人" prop="orderPeople">
              <el-input v-model="form.orderPeople" placeholder="请输入下单人" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="下单日期" prop="orderDate">
              <el-date-picker clearable v-model="form.orderDate" type="date" value-format="yyyy-MM-dd"
                placeholder="请选择下单日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货日期" prop="deliveryDate">
              <el-date-picker clearable v-model="form.deliveryDate" type="date" value-format="yyyy-MM-dd"
                placeholder="请选择出货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="安装日期" prop="installDate">
              <el-date-picker clearable v-model="form.installDate" type="date" value-format="yyyy-MM-dd"
                placeholder="请选择安装日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="回单" prop="refund">
              <el-input v-model="form.refund" placeholder="请输入回单" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货方式" prop="deliveryMethod">
              <el-select v-model="form.deliveryMethod" placeholder="请选择出货方式">
                <el-option v-for="dict in dict.type.cw_order_delivery_method" :key="dict.value" :label="dict.label"
                  :value="dict.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="总重量" prop="weight">
              <el-input v-model="form.weight" placeholder="自动统计" disabled>
                <template slot="append">kg</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="总体积" prop="volume">
              <el-input v-model="form.volume" placeholder="自动统计" disabled>
                <template slot="append">方</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <div class="order-fee-section">
              <el-row :gutter="20">
                <el-col :span="6">
                  <el-form-item label="订单总金额" prop="totalAmount">
                    <el-input v-model="form.totalAmount" placeholder="请输入订单总金额">
                      <template slot="prepend">¥</template>
                    </el-input>
                  </el-form-item>
                </el-col>
                <el-col :span="6">
                  <el-form-item label="运费" prop="transFee">
                    <el-input v-model="form.transFee" placeholder="请输入运费">
                      <template slot="prepend">¥</template>
                    </el-input>
                  </el-form-item>
                </el-col>
                <el-col :span="6">
                  <el-form-item label="税费" prop="tax">
                    <el-input v-model="form.tax" placeholder="请输入税费">
                      <template slot="prepend">¥</template>
                    </el-input>
                  </el-form-item>
                </el-col>
                <el-col :span="6">
                  <el-form-item label="安装费" prop="installFee">
                    <el-input v-model="form.installFee" placeholder="请输入安装费">
                      <template slot="prepend">¥</template>
                    </el-input>
                  </el-form-item>
                </el-col>
                <el-col :span="6">
                  <el-form-item label="额外费用" prop="extraFee">
                    <el-input v-model="form.extraFee" placeholder="请输入额外费用">
                      <template slot="prepend">¥</template>
                    </el-input>
                  </el-form-item>
                </el-col>
                <el-col :span="6">
                  <el-form-item label="利润" prop="profit">
                    <el-input v-model="form.profit" placeholder="自动计算" disabled>
                      <template slot="prepend">¥</template>
                    </el-input>
                  </el-form-item>
                </el-col>
              </el-row>
            </div>
          </el-col>
          <el-col :span="24">
            <el-form-item label="付款凭证" prop="paymentCertificate">
              <image-upload v-model="form.paymentCertificate" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">产品信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5" v-if="form.type === '定制'">
            <el-button type="primary" icon="el-icon-plus" size="mini"
              @click="selectCustomizedProduct">选择定制产品</el-button>
          </el-col>
          <el-col :span="1.5" v-if="form.type === '现货'">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="selectSpotProduct">选择现货产品</el-button>
          </el-col>
        </el-row>
        <div class="order-product-section">
          <div class="product-cards-container">
            <div v-for="(product, productIndex) in orderProductList" :key="'product-' + productIndex"
              class="product-card-wrapper">
              <el-card class="product-card" shadow="hover">
                <div slot="header" class="product-card-header">
                  <span class="product-name">{{ product.productName }}</span>
                  <el-button type="danger" icon="el-icon-delete" size="mini" circle
                    @click="removeProduct(productIndex)"></el-button>
                </div>

                <!-- 卡片式产品规格展示 -->
                <div class="product-specs">
                  <el-collapse v-model="activeSpecs">
                    <el-collapse-item :title="`产品规格列表 (${product.specList ? product.specList.length : 0}个规格)`"
                      :name="'spec-' + productIndex">
                      <div v-if="product.specList && product.specList.length > 0">
                        <el-row :gutter="10" class="mb8">
                          <el-col :span="1.5">
                            <el-button type="primary" size="mini" icon="el-icon-plus"
                              @click="handleAddOrderProduct(product)" v-if="addSpecVisible(form.type)">添加规格</el-button>
                          </el-col>
                        </el-row>

                        <!-- 卡片式展示每个规格 -->
                        <div class="spec-cards-container">
                          <el-card v-for="(spec, specIndex) in product.specList"
                            :key="'spec-' + productIndex + '-' + specIndex" class="spec-card" shadow="hover">
                            <div slot="header" class="spec-card-header">
                              <el-input v-model="spec.name" placeholder="规格名称" size="small"
                                :disabled="form.type === '现货'"
                                style="width: 200px"></el-input>
                              <el-button type="danger" icon="el-icon-delete" size="mini" circle
                                @click="removeSpec(product, specIndex)"></el-button>
                            </div>

                            <!-- 规格参数 -->
                            <el-form :model="spec" label-width="120px" size="small">
                              <el-row :gutter="20">
                                <template v-if="spec.settleList">
                                  <!-- 规格参数字段 -->
                                  <el-col :span="6" v-for="(key, paramIndex) in getSpecParamKeys(spec)" :key="'param-' + paramIndex">
                                    <el-form-item :label="key" class="param-form-item">
                                      <el-input v-model="spec.settleList[key]"
                                        :disabled="!specParamEditable(form.type) || isFormulaCalculatedField(product, key)"
                                                @blur="handleSpecParamChange(product, spec, key)"
                                        @input="handleSpecParamChange(product, spec, key)"
                                        placeholder="请输入参数值">
                                      </el-input>
                                    </el-form-item>
                                  </el-col>
                                </template>

                                <!-- 分隔线 -->
                                <el-col :span="24">
                                  <div class="spec-divider">
                                    <span>数量和价格信息</span>
                                  </div>
                                </el-col>

                                <!-- 特殊字段 -->
                                <el-col :span="12">
                                  <el-form-item label="数量">
                                    <el-input v-model.number="spec.count" placeholder="请输入数量"
                                      type="number" min="1" @blur="reactProductTotalAmount(spec)" @input="reactProductTotalAmount(spec)" />
                                  </el-form-item>
                                </el-col>
                                <el-col :span="12">
                                  <el-form-item label="总价">
                                    <el-input v-model="spec.totalAmount" placeholder="自动计算" disabled>
                                      <template slot="prepend">¥</template>
                                    </el-input>
                                  </el-form-item>
                                </el-col>
                                <el-col :span="24">
                                  <el-form-item label="备注">
                                    <el-input v-model="spec.remark" type="textarea" placeholder="请输入备注" rows="2" />
                                  </el-form-item>
                                </el-col>
                              </el-row>
                            </el-form>
                          </el-card>
                        </div>
                      </div>
                      <el-empty v-else description="暂无产品规格" :image-size="80"></el-empty>
                    </el-collapse-item>
                  </el-collapse>
                </div>
              </el-card>
            </div>

            <el-empty v-if="!orderProductList || orderProductList.length === 0" description="暂无产品，请点击添加按钮选择产品"
              :image-size="100"></el-empty>
          </div>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <customer-single-select ref="customerSingleSelect" />
    <user-single-select ref="userSingleSelect" />
    <product-single-select ref="productSingleSelect" />
    <product-spec-single-select ref="productSpecSingleSelect" />
  </div>
</template>

<script>
import { addOrder, calculateProductPrice, delOrder, getOrder, listOrder, updateOrder } from "@/api/order/order";
import DictDataEdit from "@/views/system/dict/dict-data-edit.vue";
import CustomerSingleSelect from "@/views/doc/customer/customer-single-select.vue";
import UserSingleSelect from "@/views/system/user/user-single-select.vue";
import ProductSingleSelect from "@/views/doc/product/product-single-select.vue";
import { getProduct } from "@/api/doc/product";
import ProductSpecSingleSelect from "@/views/doc/product_spec/product-spec-single-select.vue";
import { addSpecVisible, customerSelectVisible, specParamEditable, spotSelectVisible } from "@/views/order/order/component_visible";

export default {
  name: "Order",
  components: { ProductSpecSingleSelect, ProductSingleSelect, UserSingleSelect, CustomerSingleSelect, DictDataEdit },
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
    orderType: {
      type: String,
      default: null,
    },
    status: {
      type: String,
      default: null,
    },
  },
  dicts: ['cw_order_delivery_method'],
  data() {
    return {
      selection: [],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedOrderProduct: [],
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
      // 订单产品表格数据
      orderProductList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 备注时间范围
      dateRangeOrderDate: [],
      // 备注时间范围
      dateRangeDeliveryDate: [],
      // 备注时间范围
      dateRangeInstallDate: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        type: this.orderType,
        serialNumber: null,
        customerId: null,
        customerName: null,
        phone: null,
        address: null,
        businessId: null,
        businessName: null,
        orderPeople: null,
        orderDate: null,
        deliveryDate: null,
        installDate: null,
        paymentCertificate: null,
        transFee: null,
        installFee: null,
        tax: null,
        extraFee: null,
        profit: null,
        totalAmount: null,
        refund: null,
        deliveryMethod: null,
        weight: null,
        volume: null,
        shelvesType: null,
        status: this.status,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      activeSpecs: [], // 当前展开的规格
      calculatedFields: {}, // 存储哪些字段是由公式计算的
      productMap: {}, // 用于缓存产品信息
    };
  },
  created() {
    this.getList();
  },
  watch: {
    // 监听总金额变化
    'form.totalAmount': function(newVal) {
      this.reactProfit(this.form);
    },
    // 监听运费变化
    'form.transFee': function(newVal) {
      this.reactProfit(this.form);
    },
    // 监听税费变化
    'form.tax': function(newVal) {
      this.reactProfit(this.form);
    },
    // 监听安装费变化
    'form.installFee': function(newVal) {
      this.reactProfit(this.form);
    },
    // 监听额外费用变化
    'form.extraFee': function(newVal) {
      this.reactProfit(this.form);
    }
  },
  methods: {
    specParamEditable,
    addSpecVisible,
    spotSelectVisible,
    customerSelectVisible,
    async selectSpotProduct() {
      this.$refs.productSpecSingleSelect.startSelect(async spotProduct => {
        try {
          // 直接调用优化后的handleSpotProduct方法
          await this.handleSpotProduct(spotProduct);
        } catch (e) {
          console.error('选择现货产品失败:', e);
          this.$message.error('选择产品失败，请重试');
        }
      });
    },
    /** 选择现货产品回调事件 */
    async handleSpotProduct(spotProduct) {
      try {
        console.log('选择的现货产品:', spotProduct);

        // 获取产品最新规格模板信息
        const productInfo = await this.getProductSpecTemplate(spotProduct.productId);
        if (!productInfo) {
          return;
        }

        // 检查产品是否已存在于列表中
        let existingProductIndex = this.orderProductList.findIndex(p => p.productId === spotProduct.productId);
        let product;
        let isNewProduct = existingProductIndex === -1;

        if (isNewProduct) {
          // 如果是新产品，创建产品对象
          product = {
            isSpot: true,
            orderId: this.form.id,
            orderSn: this.form.orderSn,
            productId: spotProduct.productId,
            productName: spotProduct.name,
            model: spotProduct.model,
            price: spotProduct.price,
            unitWeight: spotProduct.weight,
            weight: spotProduct.weight,
            unit: spotProduct.unit,
            volume: spotProduct.volume,
            shelvesType: spotProduct.shelvesType,
            warehouseId: spotProduct.warehouseId,
            warehouse: spotProduct.warehouse,
            formula: spotProduct.operationFormula,
            remark: spotProduct.remark,
            // 确保产品对象有specList属性，初始化为空数组
            specList: []
          };
        } else {
          // 如果产品已存在，使用已有产品
          product = this.orderProductList[existingProductIndex];
        }

        // 设置规格模板
        try {
          if (productInfo && productInfo.specModal) {
            product.specModal = typeof productInfo.specModal === 'string'
              ? JSON.parse(productInfo.specModal)
              : productInfo.specModal;
            
            // 初始化specModals字段，这对定制类型产品很重要
            this.initProductSpecModals(product, productInfo);
          }
          
          // 如果是定制类型订单，获取公式
          if (this.form.type === '定制' && productInfo) {
            // 优先使用后端返回的产品公式，如果没有则使用产品信息中的公式
            if (!product.formula && productInfo.operationFormula) {
              product.formula = productInfo.operationFormula;
              console.log('获取产品公式成功:', product.productName, product.formula);
            }
          }
        } catch (error) {
          console.error('解析规格模板失败:', error);
        }

        // 设置规格参数
        try {
          if (spotProduct.settle) {
            const settle = typeof spotProduct.settle === 'string'
              ? JSON.parse(spotProduct.settle)
              : spotProduct.settle;

            if (settle && typeof settle === 'object') {
              product.settleList = { ...settle };

              // 确保价格、重量、体积字段有初始值
              if (!product.settleList.price && product.price) {
                product.settleList.price = product.price;
              }
              if (!product.settleList.weight && product.weight) {
                product.settleList.weight = product.weight;
              }
              if (!product.settleList.volume && product.volume) {
                product.settleList.volume = product.volume;
              }

              // 更新settle字段以保持一致
              product.settle = JSON.stringify(product.settleList);
            } else {
              product.settleList = {};
            }
          } else {
            product.settleList = {};
          }
        } catch (error) {
          console.error('解析规格参数失败:', error);
          product.settleList = {
            price: product.price || 0,
            weight: product.weight || 0,
            volume: product.volume || 0
          };
          product.settle = JSON.stringify(product.settleList);
        }

        // 如果有规格模板但没有设置规格参数，初始化默认值
        if (product.specModal && product.specModal.length > 0 &&
          (!product.settleList || Object.keys(product.settleList).length === 0)) {
          product.settleList = {};
          // 遍历规格模板，设置默认值
          product.specModal.forEach(modal => {
            if (modal.field && modal.label) {
              product.settleList[modal.field] = '';
            }
          });
          // 设置特殊字段默认值
          product.settleList.price = product.price || 0;
          product.settleList.weight = product.weight || 0;
          product.settleList.volume = product.volume || 0;

          // 更新settle字段
          product.settle = JSON.stringify(product.settleList);
        }

        // 直接使用产品名称作为规格名称，不添加编号后缀
        const specName = spotProduct.name;

        // 检查是否已经存在相同规格
        let existingSpecIndex = -1;
        if (!isNewProduct && product.specList && product.specList.length > 0) {
          // 对于现货产品，我们只比较产品名称和规格名称
          existingSpecIndex = product.specList.findIndex(spec =>
            spec.productId === spotProduct.productId &&
            spec.name === specName
          );
        }

        if (existingSpecIndex !== -1) {
          // 如果找到相同规格，增加数量
          let existingSpec = product.specList[existingSpecIndex];
          // 将字符串转为数字，确保计算正确
          existingSpec.count = (parseFloat(existingSpec.count) || 0) + 1;

          // 重新计算总价
          this.reactProductTotalAmount(existingSpec);

          console.log('找到相同规格，数量+1:', existingSpec);
        } else {
          // 创建默认规格项
          const defaultSpec = {
            productId: product.productId,
            productName: product.productName,
            name: specName,
            price: product.price || 0,
            count: 1,
            totalAmount: product.price || 0,
            settleList: { ...product.settleList },
            remark: product.remark || '',
            specModal: product.specModal
          };

          // 添加规格项到产品的规格列表顶部
          product.specList.unshift(defaultSpec);

          // 如果是新产品，将其添加到产品列表顶部
          if (isNewProduct) {
            this.orderProductList.unshift(product);
          }

          // 计算产品价格 - 需要计算规格项的价格而不是产品的价格
          this.calculatePrice(defaultSpec);

          // 计算总价
          this.reactProductTotalAmount(defaultSpec);
        }

        // 展开产品的规格面板
        this.$nextTick(() => {
          // 如果是新产品，设置activeSpecs为第一个产品的规格
          if (isNewProduct) {
            this.activeSpecs = ['spec-0'];
          } else {
            // 如果是已有产品，确保该产品的规格面板是展开的
            const productIndex = this.orderProductList.findIndex(p => p.productId === product.productId);
            if (productIndex !== -1 && !this.activeSpecs.includes('spec-' + productIndex)) {
              this.activeSpecs.push('spec-' + productIndex);
            }
          }
        });

        console.log('成功添加现货产品:', product);
      } catch (error) {
        console.error('处理现货产品选择失败:', error);
        this.$modal.msgError('处理现货产品选择失败');
      }
    },
    selectCustomizedProduct() {
      let productMap = {};
      this.orderProductList.forEach(item => {
        productMap[item.productId] = item;
      })
      this.$refs.productSingleSelect.startSelect(res => {
        let product = productMap[res.id];
        if (product === undefined || product === null) {
          product = {};
          product.productId = res.id;
          product.productName = res.name;
          product.specModal = res.specModal;
          product.formula = res.operationFormula;

          // 尝试解析specModal数据
          try {
            if (typeof res.specModal === 'string') {
              try {
                // 首先尝试标准JSON解析
                product.specModals = JSON.parse(res.specModal);
              } catch (jsonError) {
                console.warn('规格模板不是标准JSON格式，尝试使用替代方法解析', jsonError);

                // 如果不是有效的JSON，尝试将其作为逗号分隔的列表处理
                if (res.specModal.includes(',')) {
                  product.specModals = res.specModal.split(',').map(item => item.trim());
                } else {
                  // 如果也不是逗号分隔的列表，则作为单个字段处理
                  product.specModals = [res.specModal];
                }
              }
            } else if (Array.isArray(res.specModal)) {
              product.specModals = res.specModal;
            } else if (res.specModal && typeof res.specModal === 'object' && res.specModal.params) {
              product.specModals = res.specModal.params;
            } else {
              product.specModals = [];
            }

            // 确保specModals是有效的字段数组
            if (product.specModals && typeof product.specModals === 'object' && !Array.isArray(product.specModals)) {
              // 处理非数组格式的规格模板
              if (product.specModals.params && Array.isArray(product.specModals.params)) {
                product.specModals = product.specModals.params;
              } else {
                // 尝试从对象提取字段
                const fields = [];
                for (const key in product.specModals) {
                  if (typeof product.specModals[key] === 'object' && product.specModals[key].field) {
                    fields.push(product.specModals[key].field);
                  } else if (typeof product.specModals[key] === 'string') {
                    fields.push(product.specModals[key]);
                  }
                }
                product.specModals = fields.length > 0 ? fields : [];
              }
            }
          } catch (e) {
            console.error('解析规格模板失败:', e);
            product.specModals = [];
          }

          // 初始化规格列表
          product.specList = [];

          // 初始化默认规格
          const defaultSpec = {
            productId: product.productId,
            productName: product.productName,
            name: '',  // 修改：将产品名称改为空字符串
            price: 0,
            count: 1,
            totalAmount: 0,
            settleList: {},
            remark: '',
            specModal: product.specModal
          };

          // 设置规格参数默认值
          if (product.specModals && product.specModals.length > 0) {
            product.specModals.forEach(field => {
              defaultSpec.settleList[field] = '';
            });
          }

          // 添加规格到产品规格列表
          product.specList.push(defaultSpec);
        }

        // 添加产品到订单产品列表
        this.orderProductList.unshift(product);

        // 展开规格面板
        this.$nextTick(() => {
          this.activeSpecs = ['spec-0'];
        });
      });
    },
    selectBusiness(data) {
      this.$refs.userSingleSelect.startSelectUser(res => {
        data.businessId = res.userId;
        data.businessName = res.nickName;
      })
    },
    selectCustomer(data) {
      this.$refs.customerSingleSelect.startSelect(res => {
        data.customerId = res.id;
        data.customerName = res.name;
      })
    },
    /** 查询订单列表 */
    getList() {
      this.loading = true;
      listOrder(this.queryParams).then(response => {
        this.orderList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 查询单个订单详细信息 */
    async getOrder(id) {
      return new Promise((resolve, reject) => {
        getOrder(id).then(response => {
          if (response.code === 200) {
            this.form = response.data;

            // 设置订单类型（如果不存在）
            if (!this.form.type) {
              this.form.type = this.form.orderType === '1' ? '定制' : '现货';
            }

            // 处理订单产品列表 - 修改为使用orderProductList字段
            if (this.form.orderProductList) {
              // 清空当前产品列表
              this.orderProductList = [];
              
              // 产品ID分组映射
              const productGroups = {};
              
              // 按产品ID对规格进行分组
              this.form.orderProductList.forEach(spec => {
                if (!spec.productId) {
                  return;
                }
                
                // 如果该产品ID尚未分组，创建新分组
                if (!productGroups[spec.productId]) {
                  productGroups[spec.productId] = {
                    productId: spec.productId,
                    productName: spec.productName,
                    specList: [],
                    specModal: spec.specModal || []
                  };
                }
                
                // 解析settle数据到settleList
                try {
                  if (spec.settle) {
                    spec.settleList = typeof spec.settle === 'string' 
                      ? JSON.parse(spec.settle) 
                      : spec.settle;
                  } else {
                    spec.settleList = {};
                  }
                } catch (error) {
                  console.error('解析规格参数失败:', error);
                  spec.settleList = {};
                }
                
                // 将规格添加到对应产品的规格列表
                productGroups[spec.productId].specList.push(spec);
              });
              
              // 将分组后的产品添加到产品列表
              for (const productId in productGroups) {
                this.orderProductList.push(productGroups[productId]);
              }
              
              // 获取产品规格模板信息并为定制类型产品初始化specModals
              const promises = this.orderProductList.map(async product => {
                // 获取最新的产品规格模板信息
                const productInfo = await this.getProductSpecTemplate(product.productId);
                
                // 设置规格模板
                try {
                  if (productInfo && productInfo.specModal) {
                    product.specModal = typeof productInfo.specModal === 'string'
                      ? JSON.parse(productInfo.specModal)
                      : productInfo.specModal;
                    
                    // 初始化specModals字段，这对定制类型产品很重要
                    this.initProductSpecModals(product, productInfo);
                  }
                } catch (error) {
                  console.error('解析规格模板失败:', error);
                }
                
                // 为每个规格确保必要字段都存在
                product.specList.forEach(spec => {
                  // 确保价格、重量、体积字段有初始值
                  if (!spec.settleList.price && spec.price) {
                    spec.settleList.price = spec.price;
                  }
                  if (!spec.settleList.weight && spec.weight) {
                    spec.settleList.weight = spec.weight;
                  }
                  if (!spec.settleList.volume && spec.volume) {
                    spec.settleList.volume = spec.volume;
                  }
                  
                  // 确保每个规格也有specModal字段
                  if (!spec.specModal && product.specModal) {
                    spec.specModal = product.specModal;
                  }
                  
                  // 更新settle字段保持一致
                  spec.settle = JSON.stringify(spec.settleList);
                  
                  // 如果是定制类型订单，计算公式
                  if (this.form.type === '定制' && product.formula) {
                    try {
                      const formulas = JSON.parse(product.formula);
                      if (Array.isArray(formulas)) {
                        // 计算所有公式
                        this.calculateFormulas(product, spec, formulas);
                        
                        // 更新价格、重量、体积字段
                        this.updateSpecialFields(product, spec);
                        
                        // 重新计算总价
                        this.reactProductTotalAmount(spec);
                      }
                    } catch (e) {
                      console.error('计算公式失败:', e);
                    }
                  } else {
                    // 非定制类型，只需计算总金额
                    this.reactProductTotalAmount(spec);
                  }
                });
              });
              
              // 等待所有产品信息处理完成
              Promise.all(promises).then(() => {
                // 展开所有规格面板
                this.$nextTick(() => {
                  this.activeSpecs = this.orderProductList.map((_, index) => 'spec-' + index);
                });
                resolve();
              }).catch(err => {
                console.error('处理产品数据失败:', err);
                reject(err);
              });
            } else if (this.form.orderProducts) {
              // 向下兼容，继续支持老的字段名
              this.orderProductList = [];
              
              // 处理每个产品的Promise数组
              const promises = this.form.orderProducts.map(async product => {
                // 确保产品ID存在
                if (!product.productId) {
                  return;
                }

                // 获取最新的产品规格模板信息
                const productInfo = await this.getProductSpecTemplate(product.productId);

                // 设置规格模板
                try {
                  if (productInfo && productInfo.specModal) {
                    product.specModal = typeof productInfo.specModal === 'string'
                      ? JSON.parse(productInfo.specModal)
                      : productInfo.specModal;
                  } else {
                    product.specModal = [];
                  }
                } catch (error) {
                  console.error('解析规格模板失败:', error);
                  product.specModal = [];
                }

                // 设置规格参数
                try {
                  if (product.settle) {
                    const settle = typeof product.settle === 'string'
                      ? JSON.parse(product.settle)
                      : product.settle;

                    if (settle && typeof settle === 'object') {
                      product.settleList = { ...settle };
                    } else {
                      product.settleList = {};
                    }
                  } else {
                    product.settleList = {};
                  }
                } catch (error) {
                  console.error('解析规格参数失败:', error);
                  product.settleList = {};
                }

                // 确保价格、重量、体积字段有初始值
                if (!product.settleList.price && product.price) {
                  product.settleList.price = product.price;
                }
                if (!product.settleList.weight && product.weight) {
                  product.settleList.weight = product.weight;
                }
                if (!product.settleList.volume && product.volume) {
                  product.settleList.volume = product.volume;
                }

                // 更新settle字段
                product.settle = JSON.stringify(product.settleList);

                // 添加到产品列表
                this.orderProductList.push(product);
              });

              // 等待所有产品处理完成
              Promise.all(promises).then(() => {
                // 展开所有规格面板
                this.$nextTick(() => {
                  this.activeSpecs = this.orderProductList.map((_, index) => 'spec-' + index);
                });
                resolve();
              }).catch(err => {
                console.error('处理产品数据失败:', err);
                reject(err);
              });
            } else {
              resolve();
            }
          } else {
            this.$modal.msgError(response.msg);
            reject(new Error(response.msg));
          }
        }).catch(error => {
          console.error('获取订单详情失败:', error);
          this.$modal.msgError('获取订单详情失败');
          reject(error);
        });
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
        type: this.orderType,
        serialNumber: null,
        customerId: null,
        customerName: null,
        phone: null,
        address: null,
        businessId: null,
        businessName: null,
        orderPeople: null,
        orderDate: null,
        deliveryDate: null,
        installDate: null,
        paymentCertificate: null,
        transFee: null,
        installFee: null,
        tax: null,
        extraFee: null,
        profit: null,
        totalAmount: null,
        refund: null,
        deliveryMethod: null,
        weight: null,
        volume: null,
        shelvesType: null,
        status: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.orderProductList = [];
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
      this.dateRangeDeliveryDate = [];
      this.dateRangeInstallDate = [];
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
      // 默认选择现货类型，但用户可以在界面上修改
      this.form.type = '现货';
      this.open = true;
      this.title = "添加订单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const orderId = row.id || this.ids;
      this.getOrder(orderId).then(() => {
        this.title = "修改订单";
        this.open = true;
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          // 重置orderProductList，准备从规格列表构建
          this.form.orderProductList = [];
          
          // 遍历每个产品
          for (let i = 0; i < this.orderProductList.length; i++) {
            let product = this.orderProductList[i];
            
            // 确保每个产品都有规格列表
            if (!product.specList || product.specList.length === 0) {
              continue;
            }
            
            // 遍历每个规格
            for (let j = 0; j < product.specList.length; j++) {
              let spec = product.specList[j];
              
              // 确保规格有settleList并转为JSON字符串
              if (spec.settleList) {
                // 确保更新settle字段与settleList保持一致
                spec.settle = JSON.stringify(spec.settleList);
              }
              
              // 添加规格到提交列表
              this.form.orderProductList.push(spec);
            }
          }
          
          // 创建提交数据的副本
          const data = Object.assign({}, this.form);
          
          // 再次确保每个规格的settleList是JSON字符串
          if (data.orderProductList) {
            data.orderProductList.forEach(product => {
              if (typeof product.settleList !== 'string') {
                product.settleList = JSON.stringify(product.settleList);
              }
            });
          }
          
          // 提交数据
          if (data.id != null) {
            updateOrder(data).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOrder(data).then(response => {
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
    /** 订单产品序号 */
    rowOrderProductIndex({ row, rowIndex }) {
      row.index = rowIndex + 1;
    },
    /** 订单产品添加按钮操作 */
    handleAddOrderProduct(product) {
      let obj = {};
      obj.productId = product.productId;
      obj.productName = product.productName;
      obj.specModal = product.specModal;
      obj.name = "";
      obj.settle = "";
      obj.price = "";
      obj.unitWeight = "";
      obj.count = "";
      obj.weight = "";
      obj.volume = "";
      obj.totalAmount = "";
      obj.remark = "";
      obj.settleList = {};
      for (let i = 0; i < product.specModals.length; i++) {
        obj.settleList[product.specModals[i]] = '';
      }
      if (product.specList === undefined || product.specList === null) {
        this.$set(product, 'specList', [])
      }
      product.checkedOrderProduct = [];
      product.specList.unshift(obj);
    },
    /** 订单产品删除按钮操作 */
    handleDeleteOrderProduct(product) {
      if (product?.checkedOrderProduct?.length === 0) {
        this.$modal.msgError("请先选择要删除的订单产品数据");
      } else {
        const orderProductList = product.specList;
        const checkedOrderProduct = product.checkedOrderProduct;
        product.specList = orderProductList.filter(function (item) {
          return checkedOrderProduct.indexOf(item.index) === -1
        });
      }
    },
    /** 复选框选中数据 */
    handleOrderProductSelectionChange(selection) {
      if (selection.length === 0) {
        return;
      }
      let productId = selection[0].productId;
      let product = {};
      for (let i = 0; i < this.orderProductList.length; i++) {
        if (this.orderProductList[i].productId === productId) {
          product = this.orderProductList[i];
        }
      }
      product.checkedOrderProduct = selection.map(item => item.index)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('order/order/export', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    },
    calculatePrice(spec) {
      let product = null;

      // 查找产品
      for (let i = 0; i < this.orderProductList.length; i++) {
        if (this.orderProductList[i].productId === spec.productId) {
          product = this.orderProductList[i];
          break;
        }
      }

      // 如果没有找到产品或公式，直接使用已有价格
      if (!product || !product.formula) {
        console.log('没有找到产品或公式，使用已有价格:', spec.price);
        if (spec.price) {
          this.reactProductTotalAmount(spec);
        }
        return;
      }

      console.log('开始计算价格，产品类型:', this.form.type);
      console.log('规格参数:', spec.settleList);

      // 现货订单，直接调用后端计算价格或使用已有价格
      if (this.form.type === '现货') {
        // 如果已经有价格，先用已有价格计算总价
        if (spec.price) {
          this.reactProductTotalAmount(spec);
        }

        // 如果有合法的settleList和公式，则计算价格
        if (spec.settleList && Object.keys(spec.settleList).length > 0 && product.formula) {
          calculateProductPrice(product.formula, spec.settleList).then(response => {
            if (response.data) {
              spec.price = parseFloat(response.data).toFixed(2);
              console.log('现货产品价格计算结果:', spec.price);
              this.reactProductTotalAmount(spec);
            }
          }).catch(error => {
            console.error('计算价格失败:', error);
            // 不要显示错误消息，避免干扰用户
          });
        }
      } else {
        // 定制订单，前端计算价格
        try {
          const formulas = JSON.parse(product.formula);
          if (Array.isArray(formulas)) {
            // 计算所有公式
            this.calculateFormulas(product, spec, formulas);

            // 更新价格、重量、体积字段
            this.updateSpecialFields(product, spec);

            // 重新计算总价
            this.reactProductTotalAmount(spec);
          }
        } catch (e) {
          console.error('解析公式失败:', e);
          this.$modal.msgError('解析公式失败，请检查公式格式');
        }
      }
    },
    reactProductTotalAmount(spec) {
      // 确保数量为数值类型
      const count = parseFloat(spec.count) || 0;

      // 获取规格中的价格
      let price = parseFloat(spec.price) || 0;

      // 如果价格为0，尝试从规格参数中获取
      if (price === 0) {
        // 查找对应的产品
        const product = this.orderProductList.find(p =>
          p.specList && p.specList.some(s => s.productId === spec.productId)
        );

        if (product && product.specModal) {
          let specModalData;
          try {
            // 解析规格模板数据
            if (typeof product.specModal === 'string') {
              specModalData = JSON.parse(product.specModal);
            } else {
              specModalData = product.specModal;
            }

            // 从规格模板中获取价格字段
            if (typeof specModalData === 'object' && !Array.isArray(specModalData)) {
              // 新格式
              if (specModalData.priceField && spec.settleList && spec.settleList[specModalData.priceField]) {
                price = parseFloat(spec.settleList[specModalData.priceField]) || 0;
              }
            } else if (Array.isArray(specModalData) && specModalData.length > 0) {
              // 旧格式，第一个字段作为价格字段
              if (spec.settleList && spec.settleList[specModalData[0]]) {
                price = parseFloat(spec.settleList[specModalData[0]]) || 0;
              }
            }
          } catch (e) {
            console.error('解析规格模板数据失败:', e);
          }
        }
      }

      // 计算总价并更新
      spec.price = price; // 更新价格字段
      spec.totalAmount = (price * count).toFixed(2);

      // 更新订单总重量、总体积和利润
      this.reactWeight(this.form);
      this.reactVolume(this.form);
      this.reactProfit(this.form);
    },
    reactWeight(order) {
      let totalWeight = 0;
      this.orderProductList.forEach(item => {
        // 检查产品是否有规格列表
        if (item.specList && Array.isArray(item.specList)) {
          for (let i = 0; i < item.specList.length; i++) {
            const spec = item.specList[i];
            // 获取数量
            const count = parseFloat(spec.count) || 0;

            // 获取重量：优先使用spec.weight，该字段已在updateSpecialFields方法中从规格参数中更新
            let weight = parseFloat(spec.weight) || 0;

            // 如果weight为0，尝试从规格参数中获取
            if (weight === 0 && item.specModal && spec.settleList) {
              try {
                // 解析规格模板数据
                let specModalData;
                if (typeof item.specModal === 'string') {
                  specModalData = JSON.parse(item.specModal);
                } else {
                  specModalData = item.specModal;
                }

                // 从规格模板中获取重量字段
                if (typeof specModalData === 'object' && !Array.isArray(specModalData)) {
                  // 新格式
                  if (specModalData.weightField && spec.settleList[specModalData.weightField]) {
                    weight = parseFloat(spec.settleList[specModalData.weightField]) || 0;
                  }
                }
              } catch(e) {
                console.error('获取规格重量字段失败:', e);
              }
            }

            // 计算此规格的总重量
            totalWeight += (weight * count);
          }
        }
      });

      // 更新订单总重量
      order.weight = totalWeight;
    },
    reactVolume(order) {
      let totalVolume = 0;
      this.orderProductList.forEach(item => {
        // 检查产品是否有规格列表
        if (item.specList && Array.isArray(item.specList)) {
          for (let i = 0; i < item.specList.length; i++) {
            const spec = item.specList[i];
            // 获取数量
            const count = parseFloat(spec.count) || 0;

            // 获取体积：优先使用spec.volume，该字段已在updateSpecialFields方法中从规格参数中更新
            let volume = parseFloat(spec.volume) || 0;

            // 如果volume为0，尝试从规格参数中获取
            if (volume === 0 && item.specModal && spec.settleList) {
              try {
                // 解析规格模板数据
                let specModalData;
                if (typeof item.specModal === 'string') {
                  specModalData = JSON.parse(item.specModal);
                } else {
                  specModalData = item.specModal;
                }

                // 从规格模板中获取体积字段
                if (typeof specModalData === 'object' && !Array.isArray(specModalData)) {
                  // 新格式
                  if (specModalData.volumeField && spec.settleList[specModalData.volumeField]) {
                    volume = parseFloat(spec.settleList[specModalData.volumeField]) || 0;
                  }
                }
              } catch(e) {
                console.error('获取规格体积字段失败:', e);
              }
            }

            // 计算此规格的总体积
            totalVolume += (volume * count);
          }
        }
      });

      // 更新订单总体积
      order.volume = totalVolume;
    },
    reactProfit(order) {
      let productAmount = 0;
      this.orderProductList.forEach(item => {
        // 添加对specList的存在性检查
        if (item.specList && Array.isArray(item.specList)) {
          for (let i = 0; i < item.specList.length; i++) {
            if (item.specList[i] && item.specList[i].totalAmount) {
              productAmount += Number(item.specList[i].totalAmount) || 0;
            }
          }
        }
      })

      // 确保所有金额字段都转换为数字，防止NaN
      const totalAmount = parseFloat(order.totalAmount) || 0;
      const transFee = parseFloat(order.transFee) || 0;
      const tax = parseFloat(order.tax) || 0;
      const installFee = parseFloat(order.installFee) || 0;
      const extraFee = parseFloat(order.extraFee) || 0;

      // 计算利润
      let profit = totalAmount;
      profit -= transFee;
      profit -= tax;
      profit -= installFee;
      profit -= extraFee;
      profit -= productAmount;

      // 更新利润字段，并确保它是数字格式，保留两位小数
      order.profit = profit.toFixed(2);
    },
    // 新增方法：获取规格参数的所有键
    getSpecParamKeys(spec) {
      if (!spec.settleList) return [];
      return Object.keys(spec.settleList);
    },

    // 新增方法：判断是否为公式计算的字段
    isFormulaCalculatedField(product, fieldName) {
      if (!product.formula) return false;

      try {
        const formulas = JSON.parse(product.formula);
        if (Array.isArray(formulas)) {
          return formulas.some(formula => formula.name === fieldName);
        }
        return false;
      } catch (e) {
        return false;
      }
    },

    // 处理规格参数变化
    handleSpecParamChange(product, spec, changedField) {
      // 只有在定制单中才需要触发公式计算
      if (this.form.type !== '定制') return;

      if (!product.formula) return;

      try {
        // 解析公式
        let formulas;
        try {
          formulas = typeof product.formula === 'string' ?
            JSON.parse(product.formula) : product.formula;
        } catch (parseError) {
          console.error('解析公式失败:', parseError);
          return;
        }

        if (!Array.isArray(formulas) || formulas.length === 0) return;

        // 记录修改前的所有值，用于比较
        const oldValues = {...spec.settleList};

        // 计算所有公式
        this.calculateFormulas(product, spec, formulas);

        // 检查值是否有变化
        let valuesChanged = false;
        for (const key in spec.settleList) {
          if (spec.settleList[key] !== oldValues[key]) {
            valuesChanged = true;
            break;
          }
        }

        // 如果有值变化，则更新界面
        if (valuesChanged) {
          // 更新价格、重量、体积字段
          this.updateSpecialFields(product, spec);

          // 重新计算总价
          this.reactProductTotalAmount(spec);

          // 更新订单的总重量、总体积和利润
          this.reactWeight(this.form);
          this.reactVolume(this.form);
          this.reactProfit(this.form);

          // 触发视图更新
          this.$forceUpdate();
        }
      } catch (e) {
        console.error('公式计算错误:', e);
      }
    },

    // 提取公式中的必要参数
    extractRequiredParams(expression) {
      // 增强的正则表达式来匹配完整的变量名，避免匹配到表达式片段
      // 这个正则表达式会匹配单独的变量名，而不是表达式的一部分
      const varPattern = /(?<![+\-*/&|!%,.()[\]{}a-zA-Z0-9\u4e00-\u9fa5])([a-zA-Z\u4e00-\u9fa5][a-zA-Z0-9\u4e00-\u9fa5\(\)\[\]\{\}\s\-\+\._]*?[a-zA-Z0-9\u4e00-\u9fa5\)\]\}])(?![+\-*/&|!%,.()[\]{}a-zA-Z0-9\u4e00-\u9fa5])/g;

      const matches = [...new Set(expression.match(varPattern) || [])];

      // 过滤常见的JavaScript内置函数和常量
      const jsBuiltIns = ['Math', 'parseInt', 'parseFloat', 'Number', 'String', 'Boolean', 'Array', 'Object', 'Date', 'RegExp', 'JSON', 'undefined', 'null', 'NaN', 'Infinity', 'isNaN', 'isFinite'];

      // 过滤常见的数学函数
      const mathFunctions = ['sin', 'cos', 'tan', 'asin', 'acos', 'atan', 'atan2', 'abs', 'ceil', 'floor', 'exp', 'log', 'pow', 'sqrt', 'max', 'min', 'random', 'round'];

      // 过滤数字表达式，如1000、7.85等
      const isNumeric = (str) => !isNaN(parseFloat(str)) && isFinite(str);

      // 过滤掉运算符和冗余字符
      const operators = ['return', '+', '-', '*', '/', '%', '&&', '||', '==', '===', '!=', '!==', '>', '<', '>=', '<=', '!', '?', ':', '(', ')', '[', ']', '{', '}'];

      // 过滤后的变量名列表
      const filteredMatches = matches.filter(param =>
        !jsBuiltIns.includes(param) &&
        !mathFunctions.includes(param) &&
        !operators.includes(param) &&
        !isNumeric(param)
      );

      // 二次处理：移除字符串末尾可能的操作符
      const cleanMatches = filteredMatches.map(match => {
        // 移除末尾可能的操作符和括号等非变量部分
        return match.replace(/[+\-*/&|!%,.\s]+$/, '');
      });

      return [...new Set(cleanMatches)];
    },

    // 计算所有公式
    calculateFormulas(product, spec, formulas) {
      // 构建依赖图来确定计算顺序
      const dependencyMap = new Map();
      const calculatedFields = new Set();
      const formulaMap = new Map(); // 用于快速查找公式
      const processedFormulas = new Set(); // 记录已处理的公式，避免重复处理

      // 首先建立公式查找映射
      formulas.forEach(formula => {
        if (formula.name && formula.expression) {
          formulaMap.set(formula.name, formula);
        }
      });

      // 为每个公式创建依赖列表
      for (const formula of formulas) {
        if (!formula.name || !formula.expression) continue;

        // 找出表达式中依赖的所有字段
        const dependencies = [];

        // 提取表达式中的变量名
        const requiredParams = this.extractRequiredParams(formula.expression);

        // 遍历所有提取出的变量，检查它们是否存在于settleList或是其他公式的计算结果
        for (const param of requiredParams) {
          // 检查是否是其他公式的计算结果
          if (formulaMap.has(param)) {
            dependencies.push(param);
            continue;
          }

          // 检查是否在settleList中存在
          if (param in spec.settleList) {
            dependencies.push(param);
          }
        }

        dependencyMap.set(formula.name, dependencies);
      }

      // 检测循环依赖
      const detectCycle = (formulaName, visited = new Set(), path = []) => {
        if (path.includes(formulaName)) {
          console.error(`检测到循环依赖: ${path.join(' -> ')} -> ${formulaName}`);
          return true;
        }

        if (visited.has(formulaName)) return false;
        visited.add(formulaName);

        const dependencies = dependencyMap.get(formulaName) || [];
        path.push(formulaName);

        for (const dep of dependencies) {
          if (dependencyMap.has(dep) && detectCycle(dep, visited, [...path])) {
            return true;
          }
        }

        return false;
      };

      // 检查所有公式是否存在循环依赖
      for (const formula of formulas) {
        if (formula.name && detectCycle(formula.name)) {
          console.error(`公式 ${formula.name} 存在循环依赖，无法计算`);
          // 将导致循环依赖的公式标记为已计算，避免无限循环
          calculatedFields.add(formula.name);
          processedFormulas.add(formula.name);
        }
      }

      // 根据依赖关系计算公式
      const calculateFormula = (formulaName) => {
        // 如果已经计算过或处理过，则跳过
        if (calculatedFields.has(formulaName) || processedFormulas.has(formulaName)) return;

        // 标记为已处理，防止重复处理
        processedFormulas.add(formulaName);

        // 找到对应的公式
        const formula = formulaMap.get(formulaName);
        if (!formula) return;

        // 首先计算所有依赖
        const dependencies = dependencyMap.get(formulaName) || [];
        for (const dep of dependencies) {
          // 如果依赖也是计算字段，先计算依赖
          if (dependencyMap.has(dep) && !calculatedFields.has(dep) && !processedFormulas.has(dep)) {
            calculateFormula(dep);
          }
        }

        // 然后计算当前公式
        try {
          // 检查公式所需的所有参数是否都已输入
          const requiredParams = this.extractRequiredParams(formula.expression);
          const missingParams = this.checkMissingParams(requiredParams, spec.settleList);

          // 过滤掉已计算的公式依赖，这些依赖已经在计算过程中处理
          const realMissingParams = missingParams.filter(param => !calculatedFields.has(param));

          if (realMissingParams.length > 0) {
            // 对未能满足依赖关系的公式，给出更友好的提示
            console.log(`公式 ${formula.name} 暂时无法计算：缺少必要参数 ${realMissingParams.join(', ')}`);
            // 如果缺少必要参数，不进行计算，但标记为已处理
            spec.settleList[formula.name] = '';
            processedFormulas.add(formulaName);
            return;
          }

          const { expression, variableMap } = this.replaceFormulaVariables(formula.expression, spec.settleList);

          // 记录用于调试的信息
          console.log(`计算公式 ${formula.name}，原始表达式: ${formula.expression}`);
          console.log(`使用的变量值:`, variableMap);

          // 使用更安全的方法计算公式
          let result = this.safeEvaluateExpression(expression, variableMap);

          // 检查计算结果
          if (result === '' || result === null || result === undefined || isNaN(result)) {
            console.log(`公式 ${formula.name} 计算结果无效，已忽略`);
            spec.settleList[formula.name] = '';
          } else {
            // 设置计算结果到对应字段
            spec.settleList[formula.name] = result;
            console.log(`公式 ${formula.name} 计算结果: ${result}`);
            calculatedFields.add(formula.name);
          }

          // 关键优化：当一个公式计算完成后，重新检查所有未计算的公式
          // 看是否有公式因为这个新计算出的结果而可以开始计算
          for (const nextFormula of formulas) {
            if (nextFormula.name && !calculatedFields.has(nextFormula.name) && !processedFormulas.has(nextFormula.name)) {
              const nextRequiredParams = this.extractRequiredParams(nextFormula.expression);
              const nextMissingParams = this.checkMissingParams(nextRequiredParams, spec.settleList);
              const nextRealMissingParams = nextMissingParams.filter(param => !calculatedFields.has(param));

              // 如果没有缺失的参数，并且依赖当前刚计算的公式，则立即计算
              if (nextRealMissingParams.length === 0 &&
                  (dependencyMap.get(nextFormula.name) || []).includes(formula.name)) {
                calculateFormula(nextFormula.name);
              }
            }
          }
        } catch (e) {
          console.error(`计算公式 ${formula.name} 错误:`, e);
          // 计算错误时设置为空
          spec.settleList[formula.name] = '';
          processedFormulas.add(formulaName);
        }
      };

      // 计算所有公式
      for (const formula of formulas) {
        if (!formula.name || !formula.expression) continue;
        calculateFormula(formula.name);
      }
    },

    // 检查缺少的参数
    checkMissingParams(requiredParams, settleList) {
      const missingParams = [];

      for (const param of requiredParams) {
        let found = false;

        // 检查参数是否在settleList中存在且有值
        if (param in settleList &&
          settleList[param] !== '' &&
          settleList[param] !== null &&
            settleList[param] !== undefined) {
          found = true;
        }

        if (!found) {
          missingParams.push(param);
        }
      }

      return missingParams;
    },
    // 新增方法：替换公式中的变量为实际值
    replaceFormulaVariables(expression, values) {
      // 创建一个变量映射，将公式中的变量名和实际值一一对应
      const variableMap = {};

      // 遍历所有变量，创建映射
      for (const [key, value] of Object.entries(values)) {
        if (value === '' || value === null || value === undefined) continue;
        // 将变量值转换为数字
        variableMap[key] = parseFloat(value) || 0;
      }

      return {
        expression: expression,
        variableMap: variableMap
      };
    },

    // 安全计算表达式的方法，避免直接使用eval
    safeEvaluateExpression(expression, variableMap) {
      try {
        // 创建一个计算函数，将变量映射作为参数传入
        const paramNames = Object.keys(variableMap);
        const paramValues = Object.values(variableMap);

        // 处理表达式：替换所有变量名为正确的JavaScript变量名
        let safeExpression = expression;

        // 首先，对表达式中的所有变量按照长度排序（从最长到最短），避免子字符串替换问题
        const sortedParamNames = [...paramNames].sort((a, b) => b.length - a.length);

        // 遍历并替换所有变量
        for (let i = 0; i < sortedParamNames.length; i++) {
          const paramName = sortedParamNames[i];
          // 确保paramName存在于variableMap中且对应的值不为空
          if (paramName in variableMap) {
            // 转义正则表达式特殊字符
            const escapedParam = paramName.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');

            // 创建正则表达式匹配整个变量名，避免部分匹配
            const regex = new RegExp(escapedParam, 'g');

            // 替换为数组索引引用
            const paramIndex = paramNames.indexOf(paramName);
            safeExpression = safeExpression.replace(regex, `args[${paramIndex}]`);
          }
        }

        // 记录处理后的表达式，便于调试
        console.log(`安全处理后的表达式: ${safeExpression}`);

        // 检查表达式是否还包含未替换的变量（有中文字符或特殊符号的）
        // 使用正则表达式匹配可能的未替换变量
        const unreplacedVarsRegex = /[^\w\s\(\)\[\]\{\}\.\+\-\*\/\%\&\|\!\=\<\>\?\:\;,]/g;
        const potentialUnreplacedVars = safeExpression.match(unreplacedVarsRegex);

        if (potentialUnreplacedVars && potentialUnreplacedVars.length > 0) {
          console.warn('表达式中可能存在未替换的变量:', potentialUnreplacedVars);
          return '';
        }

        // 创建并执行函数
        try {
          const calculatorFunction = new Function('args', `return ${safeExpression};`);
          const result = calculatorFunction(paramValues);

          // 验证结果是否为合法数字
          if (isNaN(result)) {
            console.error('计算结果不是有效数字:', result);
            return '';
          }

          // 结果格式化为数字，保留两位小数
          return parseFloat(result).toFixed(2);
        } catch (evalError) {
          console.error(`表达式计算失败: ${safeExpression}`, evalError);
          // 如果是因为变量未定义导致的错误，说明表达式中还有未处理的变量
          if (evalError instanceof ReferenceError) {
            console.error('存在未定义的变量，表达式计算已取消');
            return '';
          }
          throw evalError;
        }
      } catch (error) {
        console.error('安全计算表达式失败:', error);
        console.error('原始表达式:', expression);
        console.error('变量映射:', variableMap);
        return '';
      }
    },

    // 新增方法：更新特殊字段（价格、重量、体积）
    updateSpecialFields(product, spec) {
      if (!product.specModal) return;

      try {
        let specModalData;
        if (typeof product.specModal === 'string') {
          specModalData = JSON.parse(product.specModal);
        } else {
          specModalData = product.specModal;
        }

        // 判断是对象还是数组格式
        if (typeof specModalData === 'object' && !Array.isArray(specModalData)) {
          // 新格式
          if (specModalData.priceField && spec.settleList[specModalData.priceField]) {
            spec.price = spec.settleList[specModalData.priceField];
          }

          if (specModalData.weightField && spec.settleList[specModalData.weightField]) {
            spec.unitWeight = spec.settleList[specModalData.weightField];
            // 确保weight字段也被更新，用于总重量计算
            spec.weight = spec.settleList[specModalData.weightField];
          }

          if (specModalData.volumeField && spec.settleList[specModalData.volumeField]) {
            spec.volume = spec.settleList[specModalData.volumeField];
            // 确保volume字段被正确更新，用于总体积计算
          }
        } else if (Array.isArray(specModalData) && specModalData.length > 0) {
          // 旧格式
          if (specModalData.length > 0 && spec.settleList[specModalData[0]]) {
            spec.price = spec.settleList[specModalData[0]];
          }
        }
      } catch (e) {
        console.error('更新特殊字段错误:', e);
      }
    },

    // 新增方法：移除整个产品
    removeProduct(productIndex) {
      this.$confirm('确定要删除此产品吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.orderProductList.splice(productIndex, 1);
        this.reactWeight(this.form);
        this.reactVolume(this.form);
        this.reactProfit(this.form);
      }).catch(() => { });
    },

    // 新增方法：移除单个规格
    removeSpec(product, specIndex) {
      this.$confirm('确定要删除此规格吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        product.specList.splice(specIndex, 1);
        this.reactWeight(this.form);
        this.reactVolume(this.form);
        this.reactProfit(this.form);
      }).catch(() => { });
    },
    handleTypeChange(type) {
      // 检查是否有现有产品需要清空
      const hasProducts = this.orderProductList && this.orderProductList.length > 0;

      // 如果有产品，则需要先确认再清空
      if (hasProducts) {
        this.$confirm(`切换订单类型将清空已选产品信息，是否确认切换为"${type}订单"？`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          // 用户确认切换，现在安全地清空产品列表
          this.orderProductList = [];

          // 根据类型设置相关配置
          this.setTypeSpecificSettings(type);

          // 重新计算利润
          this.reactProfit(this.form);

          // 提示用户
          this.$message({
            message: `订单类型已切换为「${type}订单」，已清空原有产品信息`,
            type: 'success'
          });
        }).catch(() => {
          // 用户取消切换，恢复原来的订单类型
          this.$nextTick(() => {
            // 使用相反的类型恢复
            const originalType = type === '现货' ? '定制' : '现货';
            this.form.type = originalType;
          });
        });
      } else {
        // 没有产品需要清空，直接切换类型
        this.setTypeSpecificSettings(type);

        // 重新计算利润（即使没有产品变化，也需要确保利润计算正确）
        this.reactProfit(this.form);

        // 提示用户
        this.$message({
          message: `订单类型已切换为「${type}订单」`,
          type: 'info'
        });
      }
    },

    // 新增方法：根据订单类型设置相关配置
    setTypeSpecificSettings(type) {
      // 根据类型显示不同的产品选择按钮和功能
      if (type === '现货') {
        // 现货类型设置
        this.$nextTick(() => {
          // 确保DOM更新后再展开第一个规格面板（如果有的话）
          if (this.orderProductList.length > 0) {
            this.activeSpecs = ['spec-0'];
          }
        });
      } else if (type === '定制') {
        // 定制类型设置
        this.$nextTick(() => {
          // 确保DOM更新后再展开第一个规格面板（如果有的话）
          if (this.orderProductList.length > 0) {
            this.activeSpecs = ['spec-0'];
          }
        });
      }
    },
    /** 获取产品最新规格模板信息 */
    async getProductSpecTemplate(productId) {
      try {
        // 检查是否已经有缓存的产品信息
        if (this.productMap && this.productMap[productId]) {
          return this.productMap[productId];
        }

        // 如果没有缓存，则请求API获取产品信息
        const response = await getProduct(productId);
        if (response.code === 200 && response.data) {
          // 缓存产品信息
          if (!this.productMap) {
            this.productMap = {};
          }
          this.productMap[productId] = response.data;
          return response.data;
        } else {
          this.$modal.msgError('获取产品信息失败');
          return null;
        }
      } catch (error) {
        console.error('获取产品规格模板失败:', error);
        this.$modal.msgError('获取产品规格模板失败');
        return null;
      }
    },
    // 根据文本生成随机浅色背景色
    getRandomLightColor(text) {
      if (!text) return '#f0f0f0';

      // 使用文本的哈希值生成固定颜色
      let hash = 0;
      for (let i = 0; i < text.length; i++) {
        hash = text.charCodeAt(i) + ((hash << 5) - hash);
      }

      // 确保生成的是浅色调
      const h = Math.abs(hash) % 360;
      const s = 25 + Math.abs(hash) % 20; // 低饱和度
      const l = 80 + Math.abs(hash) % 15; // 高亮度

      return `hsl(${h}, ${s}%, ${l}%)`;
    },
    // 初始化specModals字段，这对定制类型产品很重要
    initProductSpecModals(product, productInfo) {
      try {
        // 尝试从specModal中解析规格字段列表
        if (typeof productInfo.specModal === 'string') {
          try {
            // 首先尝试标准JSON解析
            product.specModals = JSON.parse(productInfo.specModal);
          } catch (jsonError) {
            console.warn('规格模板不是标准JSON格式，尝试使用替代方法解析', jsonError);
            
            // 如果不是有效的JSON，尝试将其作为逗号分隔的列表处理
            if (productInfo.specModal.includes(',')) {
              product.specModals = productInfo.specModal.split(',').map(item => item.trim());
            } else {
              // 如果也不是逗号分隔的列表，则作为单个字段处理
              product.specModals = [productInfo.specModal];
            }
          }
        } else if (Array.isArray(productInfo.specModal)) {
          product.specModals = productInfo.specModal;
        } else if (productInfo.specModal && typeof productInfo.specModal === 'object' && productInfo.specModal.params) {
          product.specModals = productInfo.specModal.params;
        } else {
          product.specModals = [];
        }
        
        // 确保specModals是有效的字段数组
        if (product.specModals && typeof product.specModals === 'object' && !Array.isArray(product.specModals)) {
          // 处理非数组格式的规格模板
          if (product.specModals.params && Array.isArray(product.specModals.params)) {
            product.specModals = product.specModals.params;
          } else {
            // 尝试从对象提取字段
            const fields = [];
            for (const key in product.specModals) {
              if (typeof product.specModals[key] === 'object' && product.specModals[key].field) {
                fields.push(product.specModals[key].field);
              } else if (typeof product.specModals[key] === 'string') {
                fields.push(product.specModals[key]);
              }
            }
            product.specModals = fields.length > 0 ? fields : [];
          }
        }
        
        // 确保每个规格的settleList包含所有specModals字段
        if (product.specList && product.specList.length > 0 && product.specModals && product.specModals.length > 0) {
          product.specList.forEach(spec => {
            if (!spec.settleList) {
              spec.settleList = {};
            }
            
            // 为每个规格字段设置默认值（如果不存在）
            product.specModals.forEach(field => {
              if (typeof field === 'string' && !spec.settleList[field]) {
                spec.settleList[field] = '';
              } else if (typeof field === 'object' && field.field && !spec.settleList[field.field]) {
                spec.settleList[field.field] = '';
              }
            });
            
            // 更新settle字符串
            spec.settle = JSON.stringify(spec.settleList);
          });
        }
      } catch (e) {
        console.error('初始化产品规格模板字段失败:', e);
        product.specModals = [];
      }
    },
  },
};
</script>

<style scoped>
/* 保留原有样式 */

/* 添加新样式 */
.product-cards-container {
  display: flex;
  flex-direction: column;
  gap: 20px;
  margin-bottom: 20px;
}

.product-card {
  width: 100%;
  margin-bottom: 15px;
}

.product-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.product-name {
  font-weight: bold;
  font-size: 16px;
  color: #409EFF;
}

.spec-cards-container {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.spec-card {
  margin-bottom: 10px;
  border: 1px solid #EBEEF5;
}

.spec-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.order-product-section {
  margin-top: 20px;
}

.el-divider {
  margin: 20px 0;
}

.el-collapse-item__header {
  font-weight: bold;
  color: #303133;
}

.el-empty {
  margin: 30px 0;
}

/* 规格参数标签样式 */
.spec-params-preview {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
  margin-bottom: 15px;
  padding: 12px;
  background-color: #f9f9f9;
  border-radius: 6px;
  border: 1px dashed #e0e0e0;
  position: relative;
  min-height: 40px;
}

.spec-params-title {
  position: absolute;
  top: -10px;
  left: 10px;
  background: white;
  padding: 0 8px;
  font-size: 12px;
  color: #909399;
  border-radius: 4px;
  border: 1px solid #e0e0e0;
}

.spec-param-tag {
  margin: 3px;
  border-radius: 4px;
  font-size: 12px;
  padding: 0 8px;
  height: 28px;
  line-height: 26px;
  border: 1px solid rgba(0, 0, 0, 0.05);
}

.param-name {
  font-weight: bold;
  margin-right: 3px;
}

.param-value {
  color: #333;
}

.no-params {
  width: 100%;
  text-align: center;
  color: #909399;
  font-size: 12px;
  margin-top: 5px;
}

.no-params i {
  margin-right: 5px;
}

/* 订单类型选择样式 */
.el-radio-group {
  margin-top: 5px;
}

.el-radio {
  margin-right: 20px;
}

.el-radio__label {
  font-size: 14px;
}

.el-radio.is-checked {
  font-weight: bold;
}

.el-radio.is-checked .el-radio__label {
  color: #409EFF;
}

/* 类型为现货时的样式 */
.type-spot .el-radio:first-child .el-radio__label {
  color: #67C23A;
  font-weight: bold;
}

/* 类型为定制时的样式 */
.type-custom .el-radio:last-child .el-radio__label {
  color: #409EFF;
  font-weight: bold;
}

/* 订单类型选择框样式 */
.el-form-item.is-required .el-form-item__label:before {
  color: #F56C6C;
}

.type-desc {
  margin-top: 5px;
  color: #909399;
  line-height: 1.4;
}

.radio-label-content {
  display: inline-flex;
  align-items: center;
}

.radio-label-content i {
  margin-right: 5px;
  font-size: 16px;
}

/* 类型框样式 */
.type-selector {
  padding: 15px;
  background-color: #f8f9fa;
  border-radius: 5px;
  margin-bottom: 15px;
  border-left: 4px solid #409EFF;
}

.type-spot .el-radio:first-child {
  padding: 8px 15px;
  border-radius: 4px;
  background-color: rgba(103, 194, 58, 0.1);
  border: 1px solid #67C23A;
}

.type-custom .el-radio:last-child {
  padding: 8px 15px;
  border-radius: 4px;
  background-color: rgba(64, 158, 255, 0.1);
  border: 1px solid #409EFF;
}

/* 规格参数表单项样式 */
.param-form-item>>>.el-form-item__label {
  min-width: 120px;
  width: auto !important;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.param-form-item>>>.el-form-item__content {
  margin-left: 120px !important;
}

/* 确保每行参数排列紧凑 */
.param-form-item {
  margin-bottom: 15px;
}

/* 规格参数与数量价格的分隔线样式 */
.spec-divider {
  position: relative;
  display: flex;
  align-items: center;
  margin: 16px 0;
  color: #409EFF;
  font-size: 14px;
  font-weight: 500;
}

.spec-divider::before,
.spec-divider::after {
  content: '';
  flex: 1;
  height: 1px;
  background-color: #EBEEF5;
}

.spec-divider span {
  display: inline-block;
  padding: 0 10px;
}

/* 费用信息区域样式 */
.order-fee-section {
  margin-top: 20px;
}

.section-title {
  font-weight: bold;
  font-size: 16px;
  color: #409EFF;
  margin-bottom: 10px;
}
</style>
