<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="单号" prop="serialNumber">
        <el-input
          v-model="queryParams.serialNumber"
          placeholder="请输入单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="客户" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          placeholder="请输入客户"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="电话" prop="phone">
        <el-input
          v-model="queryParams.phone"
          placeholder="请输入电话"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="地址" prop="address">
        <el-input
          v-model="queryParams.address"
          placeholder="请输入地址"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="业务员" prop="businessName">
        <el-input
          v-model="queryParams.businessName"
          placeholder="请输入业务员"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="下单人" prop="orderPeople">
        <el-input
          v-model="queryParams.orderPeople"
          placeholder="请输入下单人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="下单日期">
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
      <el-form-item label="出货日期">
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
      <el-form-item label="安装日期">
        <el-date-picker
          v-model="dateRangeInstallDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="出货方式" prop="deliveryMethod">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-select v-model="queryParams.deliveryMethod" placeholder="请选择出货方式" clearable>
              <el-option
                v-for="dict in dict.type.cw_order_delivery_method"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-col>
          <el-col :span="8">
            <dict-data-edit :dict-id="15"/>
          </el-col>
        </el-row>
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
          v-hasPermi="['order:' + orderType + ':add']"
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
          v-hasPermi="['order:' + orderType + ':edit']"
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
          v-hasPermi="['order:' + orderType + ':remove']"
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
          v-hasPermi="['order:' + orderType + ':export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id"/>
      <el-table-column label="单号" align="center" prop="serialNumber" width="200"/>
      <el-table-column label="客户" align="center" prop="customerName"/>
      <el-table-column label="电话" align="center" prop="phone"/>
      <el-table-column label="地址" align="center" prop="address"/>
      <el-table-column label="业务员" align="center" prop="businessName"/>
      <el-table-column label="下单人" align="center" prop="orderPeople"/>
      <el-table-column label="下单日期" align="center" prop="orderDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="出货日期" align="center" prop="deliveryDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="安装日期" align="center" prop="installDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.installDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="付款凭证" align="center" prop="paymentCertificate" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.paymentCertificate" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="利润" align="center" prop="profit"/>
      <el-table-column label="合同总价" align="center" prop="totalAmount"/>
      <el-table-column label="备注" align="center" prop="remark"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['order:' + orderType + ':edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['order:' + orderType + ':remove']"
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
      v-if="!multipleSelect"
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
            <el-form-item label="单号" prop="serialNumber">
              <el-input v-model="form.serialNumber" placeholder="自动生成" disabled/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="客户" prop="customerName">
              <div @click="selectCustomer(form)">
                <el-input v-model="form.customerName" placeholder="选择客户" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="电话" prop="phone">
              <el-input v-model="form.phone" placeholder="请输入电话"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="地址" prop="address">
              <el-input v-model="form.address" placeholder="请输入地址"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="业务员" prop="businessName">
              <div @click="selectBusiness(form)">
                <el-input v-model="form.businessName" placeholder="选择业务员" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="下单人" prop="orderPeople">
              <el-input v-model="form.orderPeople" placeholder="请输入下单人"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="下单日期" prop="orderDate">
              <el-date-picker clearable
                              v-model="form.orderDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择下单日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货日期" prop="deliveryDate">
              <el-date-picker clearable
                              v-model="form.deliveryDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择出货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="安装日期" prop="installDate">
              <el-date-picker clearable
                              v-model="form.installDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择安装日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="回单" prop="refund">
              <el-input v-model="form.refund" placeholder="请输入回单"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="出货方式" prop="deliveryMethod">
              <el-row :gutter="20">
                <el-col :span="12">
                  <el-select v-model="form.deliveryMethod" placeholder="请选择出货方式">
                    <el-option
                      v-for="dict in dict.type.cw_order_delivery_method"
                      :key="dict.value"
                      :label="dict.label"
                      :value="dict.value"
                    ></el-option>
                  </el-select>
                </el-col>
                <el-col :span="8">
                  <dict-data-edit :dict-id="15"/>
                </el-col>
              </el-row>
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
            <el-form-item label="付款凭证" prop="paymentCertificate">
              <image-upload v-model="form.paymentCertificate"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-divider>费用信息</el-divider>
          </el-col>
          <el-col :span="6">
            <el-form-item label="运费" prop="transFee">
              <el-input v-model="form.transFee" placeholder="请输入运费" @blur="reactProfit(form)">
                <template slot="prepend">¥</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="安装费" prop="installFee">
              <el-input v-model="form.installFee" placeholder="请输入安装费" @blur="reactProfit(form)">
                <template slot="prepend">¥</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="税金" prop="tax">
              <el-input v-model="form.tax" placeholder="请输入税金" @blur="reactProfit(form)">
                <template slot="prepend">¥</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="其他费用" prop="extraFee">
              <el-input v-model="form.extraFee" placeholder="请输入其他费用" @blur="reactProfit(form)">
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
          <el-col :span="6">
            <el-form-item label="合同总价" prop="totalAmount">
              <el-input v-model="form.totalAmount" placeholder="请输入合同总价" @blur="reactProfit(form)">
                <template slot="prepend">¥</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">产品信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5" v-if="customerSelectVisible(orderType)">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="selectCustomizedProduct">选择定制产品</el-button>
          </el-col>
          <el-col :span="1.5" v-if="spotSelectVisible(orderType)">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="selectSpotProduct">选择现货产品</el-button>
          </el-col>
        </el-row>
        <div v-for="product in orderProductList">
          <el-row :gutter="10" style="margin-bottom: 10px">
            <el-col :span="1.5">
              <el-tag style="font-weight: bold;font-size: 16px">{{ product.productName }}</el-tag>
            </el-col>
            <el-col :span="1.5">
              <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddOrderProduct(product)" v-if="addSpecVisible(orderType)">添加规格</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteOrderProduct(product)">删除</el-button>
            </el-col>
          </el-row>
          <el-table :data="product.specList" :row-class-name="rowOrderProductIndex" @selection-change="handleOrderProductSelectionChange" ref="orderProduct">
            <el-table-column type="selection" width="50" align="center"/>
            <el-table-column label="序号" align="center" prop="index" width="50" fixed/>
            <el-table-column label="名称" prop="name" width="150" fixed>
              <template slot-scope="scope">
                <el-input v-model="scope.row.name" placeholder="请输入名称"/>
              </template>
            </el-table-column>
            <template v-for="(model, modelIndex) in product.specModals">
              <el-table-column :label="model" width="150" :key="modelIndex + '-' + model">
                <template slot-scope="scope">
                  <el-input v-model="scope.row.settleList[model]" placeholder="请输入参数" @blur="calculatePrice(scope.row)" :disabled="specParamEditable(orderType)"/>
                </template>
              </el-table-column>
            </template>
            <el-table-column label="单重" prop="unitWeight" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.unitWeight" placeholder="请输入单重"/>
              </template>
            </el-table-column>
            <el-table-column label="重量" prop="weight" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.weight" placeholder="请输入重量" @blur="reactWeight(form)">
                  <template slot="append">kg</template>
                </el-input>
              </template>
            </el-table-column>
            <el-table-column label="体积" prop="volume" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.volume" placeholder="请输入体积" @blur="reactVolume(form)">
                  <template slot="append">方</template>
                </el-input>
              </template>
            </el-table-column>
            <el-table-column label="价格" prop="price" width="150" fixed="right">
              <template slot-scope="scope">
                <el-input v-model="scope.row.price" placeholder="自动计算" disabled>
                  <template slot="prepend">¥</template>
                </el-input>
              </template>
            </el-table-column>
            <el-table-column label="数量" prop="count" width="150" fixed="right">
              <template slot-scope="scope">
                <el-input v-model="scope.row.count" placeholder="请输入数量" @blur="reactProductTotalAmount(scope.row)"/>
              </template>
            </el-table-column>
            <el-table-column label="总价" prop="totalAmount" width="150" fixed="right">
              <template slot-scope="scope">
                <el-input v-model="scope.row.totalAmount" placeholder="自动计算" disabled>
                  <template slot="prepend">¥</template>
                </el-input>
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
    <customer-single-select ref="customerSingleSelect"/>
    <user-single-select ref="userSingleSelect"/>
    <product-single-select ref="productSingleSelect"/>
    <product-spec-single-select ref="productSpecSingleSelect"/>
  </div>
</template>

<script>
import {addOrder, calculateProductPrice, delOrder, getOrder, listOrder, updateOrder} from "@/api/order/order";
import DictDataEdit from "@/views/system/dict/dict-data-edit.vue";
import CustomerSingleSelect from "@/views/doc/customer/customer-single-select.vue";
import UserSingleSelect from "@/views/system/user/user-single-select.vue";
import ProductSingleSelect from "@/views/doc/product/product-single-select.vue";
import {getProduct} from "@/api/doc/product";
import ProductSpecSingleSelect from "@/views/doc/product_spec/product-spec-single-select.vue";
import {addSpecVisible, customerSelectVisible, specParamEditable, spotSelectVisible} from "@/views/order/order/component_visible";

export default {
  name: "Order",
  components: {ProductSpecSingleSelect, ProductSingleSelect, UserSingleSelect, CustomerSingleSelect, DictDataEdit},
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
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    specParamEditable,
    addSpecVisible,
    spotSelectVisible,
    customerSelectVisible,
    async selectSpotProduct() {
      let productMap = {};
      this.orderProductList.forEach(item => {
        productMap[item.productId] = item;
      })
      this.$refs.productSpecSingleSelect.startSelect(async res => {
        let productMap = {};
        this.orderProductList.forEach(item => {
          productMap[item.id] = item;
        })
        let product = productMap[res.productId];
        if (product === undefined || product === null) {
          let response = await getProduct(res.productId);
          product = response.data;
          product.productName = product.name;
          product.specModals = JSON.parse(product.specModal);
          this.orderProductList.push(product)
        }
        this.handleSpotProduct(product, res);
      })
    },
    handleSpotProduct(product, spec) {
      let obj = spec;
      obj.specModal = product.specModal;
      obj.settleList = {};
      let settleList = JSON.parse(obj.settle);
      for (let i = 0; i < product.specModals.length; i++) {
        obj.settleList[product.specModals[i]] = settleList[product.specModals[i]];
      }
      if (product.specList === undefined || product.specList === null) {
        this.$set(product, 'specList', [])
      }
      product.checkedOrderProduct = [];
      product.specList.push(obj);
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
          product.specModals = JSON.parse(res.specModal);
        }
        this.orderProductList.push(product)
      })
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
      this.queryParams.params = {};
      if (null != this.dateRangeOrderDate && '' !== this.dateRangeOrderDate) {
        this.queryParams.params["beginOrderDate"] = this.dateRangeOrderDate[0];
        this.queryParams.params["endOrderDate"] = this.dateRangeOrderDate[1];
      }
      if (null != this.dateRangeDeliveryDate && '' !== this.dateRangeDeliveryDate) {
        this.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
        this.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
      }
      if (null != this.dateRangeInstallDate && '' !== this.dateRangeInstallDate) {
        this.queryParams.params["beginInstallDate"] = this.dateRangeInstallDate[0];
        this.queryParams.params["endInstallDate"] = this.dateRangeInstallDate[1];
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
      this.open = true;
      this.title = "添加订单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getOrder(id).then(response => {
        this.form = response.data;
        this.orderProductList = [];
        for (let j = 0; j < response.data.orderProductList.length; j++) {
          let spec = response.data.orderProductList[j];
          let product = null;
          for (let i = 0; i < this.orderProductList.length; i++) {
            if (this.orderProductList[i].productId === spec.productId) {
              product = this.orderProductList[i];
            }
          }
          if (product === null || product === undefined) {
            product = Object.assign({}, spec);
            getProduct(product.productId).then(res => {
              product.formula = res.data.operationFormula;
            })
            product.specModals = JSON.parse(spec.specModal);
            this.orderProductList.push(product);
          }
          spec.formula = product.formula;
          this.$set(spec, 'settleList', JSON.parse(spec.settle))
          if (product.specList === undefined || spec.specList === null) {
            this.$set(product, 'specList', [])
          }
          this.$set(product, 'checkedOrderProduct', [])
          product.specList.push(spec);
        }
        this.open = true;
        this.title = "修改订单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.orderProductList = [];
          for (let i = 0; i < this.orderProductList.length; i++) {
            let product = this.orderProductList[i];
            for (let j = 0; j < product.specList.length; j++) {
              let spec = product.specList[j];
              spec.settle = JSON.stringify(spec.settleList);
              this.form.orderProductList.push(product.specList[j]);
            }
          }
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
    /** 订单产品序号 */
    rowOrderProductIndex({row, rowIndex}) {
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
      product.specList.push(obj);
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
      let formula = "";
      for (let i = 0; i < this.orderProductList.length; i++) {
        if (this.orderProductList[i].productId === spec.productId) {
          formula = this.orderProductList[i].formula;
        }
      }
      calculateProductPrice(formula, spec.settleList).then(response => {
        spec.price = response.data.toFixed(2);
        this.reactProductTotalAmount(spec);
      })
    },
    reactProductTotalAmount(spec) {
      spec.totalAmount = spec.price * spec.count;
      this.reactProfit(this.form);
    },
    reactWeight(order) {
      let totalWeight = 0;
      this.orderProductList.forEach(item => {
        for (let i = 0; i < item.specList.length; i++) {
          totalWeight += (item.specList[i].weight * item.specList[i].count);
        }
      })
      order.weight = totalWeight;
    },
    reactVolume(order) {
      let totalVolume = 0;
      this.orderProductList.forEach(item => {
        for (let i = 0; i < item.specList.length; i++) {
          totalVolume += (item.specList[i].volume * item.specList[i].count);
        }
      })
      order.volume = totalVolume;
    },
    reactProfit(order) {
      let productAmount = 0;
      this.orderProductList.forEach(item => {
        for (let i = 0; i < item.specList.length; i++) {
          productAmount += item.specList[i].totalAmount;
        }
      })
      order.profit = order.totalAmount;
      order.profit -= order.transFee;
      order.profit -= order.tax;
      order.profit -= order.installFee;
      order.profit -= order.extraFee;
      order.profit -= productAmount;
    }
  }
};
</script>
