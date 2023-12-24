<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="合同号" prop="orderNum">
        <el-input
          v-model="queryParams.orderNum"
          placeholder="请输入合同号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商" prop="supplierId">
        <supplier-select v-model="queryParams.supplierId"/>
      </el-form-item>
      <el-form-item label="负责人" prop="principal">
        <user-select v-model="queryParams.principal"/>
      </el-form-item>
      <el-form-item label="类型" prop="type">
        <el-select v-model="queryParams.type" placeholder="请选择类型" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_purchase_order_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="商品" prop="productId">
        <product-select v-model="queryParams.productId"/>
      </el-form-item>
      <el-form-item label="结算磅" prop="settlePound">
        <el-select v-model="queryParams.settlePound" placeholder="请选择结算磅" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_settle_pound"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="包到港" prop="delivery">
        <el-select v-model="queryParams.delivery" placeholder="请选择包到港" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="开票" prop="invoicing">
        <el-select v-model="queryParams.invoicing" placeholder="请选择开票" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="归属" prop="belongs">
        <el-select v-model="queryParams.belongs" placeholder="请选择归属" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_belong"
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
          v-hasPermi="['purchase:order:add']"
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
          v-hasPermi="['purchase:order:edit']"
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
          v-hasPermi="['purchase:order:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5" v-if="false">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['purchase:order:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="orderList" @row-click="handleInfoDisplay"
              @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="合同号" align="center" prop="orderNum"/>
      <el-table-column label="供应商" align="center" prop="supplierInfo.name"/>
      <el-table-column label="我司负责人" align="center" prop="principalInfo.userName"/>
      <el-table-column label="类型" align="center" prop="type">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_purchase_order_type" :value="scope.row.type"/>
        </template>
      </el-table-column>
      <el-table-column label="商品" align="center" prop="productInfo.name"/>
      <el-table-column label="单价" align="center" prop="unitPrice"/>
      <el-table-column label="包到港" align="center" prop="delivery">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.delivery"/>
        </template>
      </el-table-column>
      <el-table-column label="开票" align="center" prop="invoicing">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_yes_no" :value="scope.row.invoicing"/>
        </template>
      </el-table-column>
      <el-table-column label="开始交货时间" align="center" prop="deliveryStartDate" width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryStartDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="截止交货时间" align="center" prop="deliveryEndDate" width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryEndDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="付款时间" align="center" prop="paymentDate" width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.paymentDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="采购成本" align="center" prop="cost" width="160">
        <template slot-scope="scope">
          <el-tag type="success">{{parseNum(scope.row.cost)}}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="归属" align="center" prop="belongs">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_belong" :value="scope.row.belongs"/>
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


    <!-- 采购单信息对话框 -->
    <el-dialog :visible.sync="infoDisplay.open" width="70vw"
               append-to-body>
      <el-descriptions style="margin-top: 20px" title="采购单信息" :column="4" border>
        <template slot="extra">
          <el-button type="primary" size="small" @click="handleStorage(form)">入库</el-button>
          <el-button type="primary" size="small" @click="handleOutbound(form)">出库</el-button>
          <el-button type="primary" size="small" @click="handleRate(form)">采购评分</el-button>
          <el-button type="primary" size="small" @click="handleUpdate(form)">修改</el-button>
          <el-button type="primary" size="small" @click="handleDelete(form)">删除</el-button>
        </template>
        <el-descriptions-item label="合同号">
          {{ form.orderNum }}
        </el-descriptions-item>
        <el-descriptions-item label="供应商">
          {{ checkParam(form.supplierInfo) ? '' : form.supplierInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item label="我司负责人">
          {{ checkParam(form.principalInfo) ? '' : form.principalInfo.userName }}
        </el-descriptions-item>
        <el-descriptions-item label="类型">
          {{ form.type }}
        </el-descriptions-item>
        <el-descriptions-item label="商品">
          {{ checkParam(form.productInfo) ? '' : form.productInfo.name }}
        </el-descriptions-item>
        <el-descriptions-item label="单价">
          {{ form.unitPrice }}
        </el-descriptions-item>
        <el-descriptions-item label="数量">
          {{ form.count }}
        </el-descriptions-item>
        <el-descriptions-item label="结算磅">
          {{ form.settlePound }}
        </el-descriptions-item>
        <el-descriptions-item label="箱数">
          {{ form.boxCount }}
        </el-descriptions-item>
        <el-descriptions-item label="包到港">
          {{ form.delivery }}
        </el-descriptions-item>
        <el-descriptions-item label="开票">
          {{ form.invoicing }}
        </el-descriptions-item>
        <el-descriptions-item label="开始交货时间">
          {{ parseTime(form.deliveryStartDate, '{y}-{m}-{d}') }}
        </el-descriptions-item>
        <el-descriptions-item label="截止交货时间">
          {{ parseTime(form.deliveryEndDate, '{y}-{m}-{d}') }}
        </el-descriptions-item>
        <el-descriptions-item label="付款时间">
          {{ parseTime(form.paymentDate, '{y}-{m}-{d}') }}
        </el-descriptions-item>
        <el-descriptions-item label="归属">
          {{ form.belongs }}
        </el-descriptions-item>
        <el-descriptions-item label="备注">
          {{ form.remark }}
        </el-descriptions-item>
      </el-descriptions>
      <el-descriptions style="margin-top: 20px" title="成本信息" :column="4" border>
        <el-descriptions-item label="商品采购成本">
          {{ parseNum(form.productCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="融资利息">
          {{ parseNum(form.interestCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="融资租金">
          {{ parseNum(form.rentCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="融资利润">
          {{ parseNum(form.profitCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="融资仓储">
          {{ parseNum(form.storeCost) }}
        </el-descriptions-item>
        <el-descriptions-item label="总成本">
          {{ parseNum(form.cost) }}
        </el-descriptions-item>
      </el-descriptions>
      <el-divider>融资协议</el-divider>
      <el-table ref="fromSelectedAgreementTable" :data="form.financeAgreementList" style="margin-top: 20px">
        <el-table-column label="融资商品数量" align="center" prop="count">
          <template slot-scope="scope">
            <el-tag type="success">{{scope.row.count}}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="协议号" align="center" prop="protocolNum"/>
        <el-table-column label="合同号" align="center" prop="agreementNum"/>
        <el-table-column label="融资公司" align="center" prop="financeUnitInfo.name"/>
        <el-table-column label="付款委托到期时间" align="center" prop="paymentOrderExpires" width="180">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.paymentOrderExpires, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="协议开始时间" align="center" prop="agreementStartDate" width="180">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.agreementStartDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="协议结束时间" align="center" prop="agreementEndDate" width="180">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.agreementEndDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="利息" align="center" prop="interest"/>
        <el-table-column label="利息类型" align="center" prop="interestType">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.interestType"/>
          </template>
        </el-table-column>
        <el-table-column label="租金" align="center" prop="rent"/>
        <el-table-column label="租金类型" align="center" prop="rentType">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.rentType"/>
          </template>
        </el-table-column>
        <el-table-column label="利润" align="center" prop="profit"/>
        <el-table-column label="利润类型" align="center" prop="profitType">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.profitType"/>
          </template>
        </el-table-column>
        <el-table-column label="仓储费" align="center" prop="store"/>
        <el-table-column label="仓储费用" align="center" prop="storeType">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.storeType"/>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>

    <!-- 添加或修改采购单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="60vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="合同号" prop="orderNum">
              <el-input v-model="form.orderNum" placeholder="请输入合同号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="供应商" prop="supplierId">
              <supplier-select v-model="form.supplierId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="负责人" prop="principal">
              <user-select v-model="form.principal"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="类型" prop="type">
              <el-select v-model="form.type" placeholder="请选择类型">
                <el-option
                  v-for="dict in dict.type.jiayuhua_purchase_order_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品" prop="productId">
              <product-select v-model="form.productId"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单价" prop="unitPrice">
              <el-input v-model="form.unitPrice" placeholder="请输入单价"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="数量" prop="count">
              <el-input v-model="form.count" placeholder="请输入数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="结算磅" prop="settlePound">
              <el-select v-model="form.settlePound" placeholder="请选择结算磅">
                <el-option
                  v-for="dict in dict.type.jiayuhua_settle_pound"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="箱数" prop="boxCount">
              <el-input v-model="form.boxCount" placeholder="请输入箱数"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="包到港" prop="delivery">
              <el-select v-model="form.delivery" placeholder="请选择包到港">
                <el-option
                  v-for="dict in dict.type.jiayuhua_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开票" prop="invoicing">
              <el-select v-model="form.invoicing" placeholder="请选择开票">
                <el-option
                  v-for="dict in dict.type.jiayuhua_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开始交货时间" prop="deliveryStartDate">
              <el-date-picker clearable
                              v-model="form.deliveryStartDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择开始交货时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="截止交货时间" prop="deliveryEndDate">
              <el-date-picker clearable
                              v-model="form.deliveryEndDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择截止交货时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款时间" prop="paymentDate">
              <el-date-picker clearable
                              v-model="form.paymentDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择付款时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="归属" prop="belongs">
              <el-select v-model="form.belongs" placeholder="请选择归属">
                <el-option
                  v-for="dict in dict.type.jiayuhua_belong"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入备注"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <el-divider>融资协议</el-divider>
      <el-row :gutter="20">
        <el-col :span="1.5">
          <el-button type="primary" @click="handleAgreementSelect">添加</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="danger" @click="handleDeleteAgreement">删除</el-button>
        </el-col>
      </el-row>
      <el-table ref="fromSelectedAgreementTable" :data="form.financeAgreementList" style="margin-top: 20px">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="融资商品数量" align="center" prop="count" width="100">
          <template slot-scope="scope">
            <el-input v-model="scope.row.count"  placeholder="请输入融资商品数量"/>
          </template>
        </el-table-column>
        <el-table-column label="协议号" align="center" prop="protocolNum"/>
        <el-table-column label="合同号" align="center" prop="agreementNum"/>
        <el-table-column label="融资公司" align="center" prop="financeUnitInfo.name"/>
        <el-table-column label="利息" align="center" prop="interest"/>
        <el-table-column label="利息类型" align="center" prop="interestType">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.interestType"/>
          </template>
        </el-table-column>
        <el-table-column label="租金" align="center" prop="rent"/>
        <el-table-column label="租金类型" align="center" prop="rentType">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.rentType"/>
          </template>
        </el-table-column>
        <el-table-column label="利润" align="center" prop="profit"/>
        <el-table-column label="利润类型" align="center" prop="profitType">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.profitType"/>
          </template>
        </el-table-column>
        <el-table-column label="仓储费" align="center" prop="store"/>
        <el-table-column label="仓储费用" align="center" prop="storeType">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.jiayuhua_finance_fee_type" :value="scope.row.storeType"/>
          </template>
        </el-table-column>
      </el-table>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 采购评分对话框 -->
    <el-dialog title="采购评分" :visible.sync="rateDisplay.open" width="60vw" append-to-body>
      <purchase-rate-table v-model="rateDisplay.purchaseOrderId" :dialog="true"/>
    </el-dialog>
    <!-- 入库单对话框 -->
    <el-dialog title="入库单" :visible.sync="storageDisplay.open" width="60vw" append-to-body>
      <store-storage-table :purchase-order-id="storageDisplay.purchaseOrderId" :dialog="true"/>
    </el-dialog>
    <!-- 出库单对话框 -->
    <el-dialog title="出库单" :visible.sync="outboundDisplay.open" width="60vw" append-to-body>
      <store-outbound-table :purchase-order-id="outboundDisplay.purchaseOrderId" :dialog="true"/>
    </el-dialog>
    <!-- 选择融资协议对话框 -->
    <el-dialog title="选择融资协议" :visible.sync="agreementSelect.open" width="60vw" append-to-body>
      <finance-agreement-table-select @addResponse="handleAgreementSelectResponse"
                                      :select-finance-agreement="agreementSelect.selectAgreement"/>
    </el-dialog>
  </div>
</template>

<script>
import {listOrder, getOrder, delOrder, addOrder, updateOrder} from "@/api/purchase/order";
import ProductSelect from "@/components/Product/ProductSelect.vue";
import UserSelect from "@/components/SysUser/UserSelect.vue";
import SupplierSelect from "@/components/supplier/SupplierSelect.vue";
import PurchaseRateTable from "@/components/PurchaseRate/PurchaseRateTable.vue";
import StoreStorageTable from "@/components/StoreStorage/StoreStorageTable.vue";
import StoreOutboundTable from "@/components/StoreOutbound/StoreOutboundTable.vue";
import FinanceAgreementTable from "@/components/FinanceAgreement/FinanceAgreementTable.vue";
import FinanceAgreementTableSelect from "@/components/FinanceAgreement/FinanceAgreementTableSelect.vue";
import {checkParam, parseNum} from "../../../utils/ruoyi";

export default {
  name: "Order",
  components: {
    FinanceAgreementTableSelect,
    FinanceAgreementTable,
    StoreOutboundTable, StoreStorageTable, PurchaseRateTable, SupplierSelect, UserSelect, ProductSelect
  },
  dicts: ['jiayuhua_purchase_order_type', 'jiayuhua_settle_pound', 'jiayuhua_yes_no', 'jiayuhua_belong','jiayuhua_finance_fee_type'],
  data() {
    return {
      agreementSelect: {
        open: false,
        selectAgreement: [],
      },
      rateDisplay: {
        open: false,
        purchaseOrderId: null,
      },
      storageDisplay: {
        open: false,
        purchaseOrderId: null,
      },
      outboundDisplay: {
        open: false,
        purchaseOrderId: null,
      },
      // 信息弹窗
      infoDisplay: {
        open: false,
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
      // 采购单表格数据
      orderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNum: null,
        supplierId: null,
        principal: null,
        type: null,
        productId: null,
        unitPrice: null,
        count: null,
        settlePound: null,
        boxCount: null,
        delivery: null,
        invoicing: null,
        deliveryStartDate: null,
        deliveryEndDate: null,
        paymentDate: null,
      },
      // 表单参数
      form: {
      },
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },
  methods: {
    checkParam,
    parseNum,
    /** 查询采购单列表 */
    getList() {
      this.loading = true;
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
        orderNum: null,
        supplierId: null,
        principal: null,
        type: null,
        productId: null,
        unitPrice: null,
        count: null,
        settlePound: null,
        boxCount: null,
        delivery: null,
        invoicing: null,
        deliveryStartDate: null,
        deliveryEndDate: null,
        paymentDate: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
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
    /** 行点击按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加采购单";
    },
    /** 修改按钮操作 */
    handleInfoDisplay(row) {
      this.reset();
      const id = row.id || this.ids
      getOrder(id).then(response => {
        this.form = response.data;
        this.infoDisplay.open = true;
      });
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.open = true;
      this.title = "修改采购单";
    },
    /** 采购评分弹窗 */
    handleAgreementSelect() {
      this.agreementSelect.selectAgreement.slice(0, this.agreementSelect.selectAgreement.length)
      this.agreementSelect.open = true;
    },
    handleDeleteAgreement() {
      let ids = this.$refs.fromSelectedAgreementTable.selection.map(item => item.id);
      let temp = this.form.financeAgreementList;
      while (this.form.financeAgreementList.length > 0) {
        this.form.financeAgreementList.shift();
      }
      for (let i = 0; i < temp.length; i++) {
        if (ids.indexOf(temp[i].id) === -1) {
          this.form.financeAgreementList.push(temp[i])
        }
      }
    },
    handleAgreementSelectResponse() {
      if (this.form.financeAgreementList === undefined || this.form.financeAgreementList === null) {
        this.form.financeAgreementList = [];
      }
      let ids = this.form.financeAgreementList.map(item => item.id);
      this.agreementSelect.selectAgreement.forEach(agreement => {
        ids.indexOf(agreement.id) === -1 && this.form.financeAgreementList.push(agreement)
      })
      this.agreementSelect.open = false;
    },
    /** 采购评分弹窗 */
    handleRate(row) {
      this.rateDisplay.open = true;
      this.rateDisplay.purchaseOrderId = row.id;
    },
    /** 入库弹窗 */
    handleStorage(row) {
      this.storageDisplay.open = true;
      this.storageDisplay.purchaseOrderId = row.id;
    },
    /** 出库弹窗 */
    handleOutbound(row) {
      this.outboundDisplay.open = true;
      this.outboundDisplay.purchaseOrderId = row.id;
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOrder(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              getOrder(this.form.id).then(response => {
                this.form = response.data;
              });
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
      this.$modal.confirm('是否确认删除采购单编号为"' + ids + '"的数据项？').then(function () {
        return delOrder(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
        this.infoDisplay.open = false;
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('purchase/order/export', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
