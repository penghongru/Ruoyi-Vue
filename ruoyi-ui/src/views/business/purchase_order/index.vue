<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small"
             v-if="QueryButtonStatus==='1'">
      <el-form-item label="采购单名" prop="purchaseOrderNo">
        <el-input
          v-model="queryParams.purchaseOrderNo"
          clearable
          placeholder="请输入采购名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="交付类型" prop="deliveryType">
        <el-select v-model="queryParams.deliveryType" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_purchase_order_delivery_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="供应商ID" prop="supplierId" v-show="false">
        <el-input
          v-model="queryParams.supplierId"
          clearable
          placeholder="请输入供应商ID"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="供应商" prop="supplierName">
        <div @click="selectSupplierClick('1')">
          <el-input
            v-model="queryParams.supplierName"
            placeholder="请选择供应商名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>


      </el-form-item>
      <el-form-item label="商品ID" prop="productId" v-show="false">
        <el-input
          v-model="queryParams.productId"
          clearable
          placeholder="请输入商品ID"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="商品名称" prop="productName">
        <div @click="selectProductClick('1')">
          <el-input
            v-model="queryParams.productName"
            placeholder="请选择商品名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>


      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8" v-if="ModifyButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:purchase_order:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:purchase_order:edit']"
          :disabled="single"
          icon="el-icon-edit"
          plain
          size="mini"
          type="success"
          @click="handleUpdate"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:purchase_order:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:purchase_order:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>
    <el-row :gutter="10" class="mb8" v-if="AddButtonStatus ==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:purchase_order:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleSelectAdd"
        >选择
        </el-button>
      </el-col>

      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:purchase_order:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleRemove"
        >移除
        </el-button>
      </el-col>
    </el-row>

    <el-table ref="multipleTable" v-loading="loading" :data="purchase_orderList"
              @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" fixed label="No." prop="purchaseOrderId"/>
      <el-table-column align="center" fixed label="采购单名称" prop="purchaseOrderNo" width="220"/>
      <el-table-column align="center" fixed label="交付类型" prop="deliveryType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_purchase_order_delivery_type"
                    :value="scope.row.deliveryType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="供应商名称" prop="supplierName" width="220"/>
      <el-table-column align="center" label="商品名称" prop="productName"/>
      <el-table-column align="center" label="结算磅" prop="settlementPoundType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_container_settlement_pound_type"
                    :value="scope.row.settlementPoundType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="北方港磅" prop="portPoundTotal"/>
      <el-table-column align="center" label="南方港磅" prop="storagePoundTotal"/>
      <el-table-column align="center" label="销售磅" prop="salesPoundTotal"/>
      <el-table-column align="center" label="出库磅" prop="deliveryPound"/>
      <el-table-column align="center" label="入库磅" prop="warehousePound"/>
      <el-table-column align="center" label="我司入库时间" prop="storageDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="签约时间" prop="signDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.signDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="交货时间" prop="deliveryDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="220"
                       v-if="ControlsButtonStatus==='1'">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:purchase_order:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:purchase_order:remove']"
            icon="el-icon-delete"
            size="mini"
            type="text"
            @click="handleDelete(scope.row)"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :limit.sync="queryParams.pageSize"
      :page.sync="queryParams.pageNum"
      :total="total"
      @pagination="getList"
    />

    <!-- 添加或修改采购单对话框 -->
    <el-dialog :visible.sync="open" append-to-body width="80vw">
      <div slot="title" class="dialog-title">
        <el-row>
          <el-col :span="12">
            <span class="dialog-title-text">{{ assetInfoDetailTitle }}</span>
            <el-tag v-if="dialog.Overtime" style="margin-left: 5px" type="danger">超时未录入!</el-tag>
          </el-col>
          <el-col :offset="9" :span="3">
            <el-button
              v-hasPermi="['business:payment_bill:add']"
              :disabled="ButtonState.paymentSlip"
              icon="el-icon-plus"
              plain
              size="mini"
              type="primary"
              @click="addPayment"
            >创建付款单
            </el-button>
          </el-col>
        </el-row>
      </div>

      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="采购单名称" prop="purchaseOrderNo">
              <el-input v-model="form.purchaseOrderNo" placeholder="请输入采购单名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品名称" prop="productName">
              <div @click="selectProductClick('0')">
                <el-input
                  v-model="form.productName"
                  placeholder="请选择商品名称"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>

          </el-col>
          <el-col :span="6">
            <el-form-item label="供应商名称" prop="supplierName">
              <div @click="selectSupplierClick('0')">
                <el-input
                  v-model="form.supplierName"
                  placeholder="请选择供应商名称"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="交付类型" prop="deliveryType">
              <el-select v-model="form.deliveryType" disabled>
                <el-option
                  v-for="dict in dict.type.jiayuhua_purchase_order_delivery_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>

          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="签约时间" prop="signDate">
              <el-date-picker v-model="form.signDate"
                              clearable
                              placeholder="请选择签约时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="交货时间" prop="deliveryDate">
              <el-date-picker v-model="form.deliveryDate"
                              clearable
                              placeholder="请选择交货时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品产地" prop="productLocation">
              <el-input v-model="form.productLocation" placeholder="请输入商品产地"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否过筛" prop="filterPass">
              <el-select v-model="form.filterPass" clearable>
                <el-option
                  v-for="dict in dict.type.sys_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="付款时间" prop="paymentDate">
              <el-input v-model="form.paymentDate" placeholder="请输入结算时间"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="结算时间" prop="settleDate">

              <el-input v-model="form.settleDate" placeholder="请输入结算时间"/>
            </el-form-item>

          </el-col>
          <el-col :span="6">
            <el-form-item label="开票时间" prop="billDate">
              <el-input v-model="form.billDate" placeholder="请输入开票时间"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="是否吹风" prop="airDry">
              <el-select v-model="form.airDry" clearable>
                <el-option
                  v-for="dict in dict.type.sys_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="出库时间" prop="supplierOutboundDate">
              <el-date-picker v-model="form.supplierOutboundDate"
                              clearable
                              placeholder="请选择供应商出库时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="我司入库时间" prop="storageDate">
              <el-date-picker v-model="form.storageDate"
                              clearable
                              placeholder="请选择我司入库时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="合同采购价" prop="contractPurchasePrice">
              <el-input-number
                v-model="form.contractPurchasePrice"
                :controls="false"
                auto-complete="off"
                placeholder="请输入合同采购价"/>
            </el-form-item>
          </el-col>
          <el-col v-show="form.deliveryType==='0'" :span="6">
            <el-form-item label="结算磅" prop="settlementPoundType">
              <el-select v-model="form.settlementPoundType" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_container_settlement_pound_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col v-show="form.deliveryType==='1'" :span="6">
            <el-form-item label="结算磅" prop="settlementPoundType">
              <el-select v-model="form.settlementPoundType" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_bulk_settlement_pound_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>

        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="集装箱总数量">
              <el-input-number :value="totalCumberContainers"
                               :controls="false"
                               :disabled="true"/>
            </el-form-item>
          </el-col>
          <el-col v-show="form.deliveryType==='0'" :span="6">
            <el-form-item label="北方港磅" prop="portPoundTotal">
              <el-input-number v-model="form.portPoundTotal"
                               :controls="false"
                               :disabled="true"/>
            </el-form-item>
          </el-col>

          <el-col v-show="form.deliveryType==='0'" :span="6">
            <el-form-item label="南方港磅" prop="storagePoundTotal">
              <el-input-number v-model="form.storagePoundTotal"
                               :controls="false"
                               :disabled="true"/>
            </el-form-item>
          </el-col>
          <el-col v-show="form.deliveryType==='0'" :span="6">
            <el-form-item label="销售磅" prop="salesPoundTotal">
              <el-input-number v-model="form.salesPoundTotal"
                               :controls="false"
                               :disabled="true"/>
            </el-form-item>
          </el-col>
          <el-col v-show="form.deliveryType==='1'||form.deliveryType==='0'" :span="6">
            <el-form-item label="出库磅" prop="deliveryPound">
              <el-input-number
                v-model="form.deliveryPound"
                :controls="false"
                :disabled="true"
              />
            </el-form-item>
          </el-col>
          <el-col v-show="form.deliveryType==='1'" :span="6">
            <el-form-item label="入库磅" prop="warehousePound">
              <el-input-number
                v-model="form.warehousePound"
                :controls="false"
                :disabled="true"
              />
            </el-form-item>
          </el-col>

        </el-row>
        <template>
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="集装箱" name="container">
              <containerOrder
                ref="containerRef"
                :AddButtonStatus="'1'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'0'"
                :originalPage="'0'"
                :poundExceptionDisplayStatus="true"
                :ContainerData='containerList'
                @selectContainerData='SelectContainerList'
              ></containerOrder>
            </el-tab-pane>
            <el-tab-pane label="入库单" name="putStorage" v-if="form.deliveryType==='1'">
              <companyStorageOrder
                :ModifyButtonStatus="'1'"
                :storageOrders='storageOrderList' @selectStorageData='SelectStorageOrderList'></companyStorageOrder>
            </el-tab-pane>
            <el-tab-pane label="融资协议" name="financeAgreement">
              <Finance_agreement
                :AddButtonStatus="'1'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'0'"
                :originalPage="'0'"
                :FinanceAgreementData='financeAgreementList'
                @selectFinanceAgreementData='SelectFinanceAgreementList'
              ></Finance_agreement>
            </el-tab-pane>
            <el-tab-pane label="费用信息" name="sumFeeInfos">
              <fee-edit ref="feeInfo" :fee-template="feeTemplate"/>
            </el-tab-pane>
            <el-tab-pane label="费用统计" name="expenseStatistics">
              <CalculateExpense ref="CalculateExpenseRef"></CalculateExpense>
            </el-tab-pane>
            <el-tab-pane label="评分">
              <el-row :gutter="20">
                <el-col :span="8">
                  <el-form-item label="评价人名称" prop="rankPersonName">
                    <div @click="selectUserClick('0')" style="width: 200px">
                      <el-input
                        v-model="form.rankPersonName"
                        placeholder="评价人名称"
                        clearable
                        readonly
                        @keyup.enter.native="handleQuery"
                      />
                    </div>
                  </el-form-item>
                </el-col>
                <el-col :span="24">
                  <el-form-item label="评价" style="width: 100%">
                    <el-input type="textarea" :rows="3" v-model="markList.evaluate"
                              clearable
                              placeholder="请输入评价"
                              @keyup.enter.native="handleQuery"
                    ></el-input>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="货物质量:">
                    <el-rate v-model="markList.qualityGoodsMark" style="margin-top: 8px"/>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="装箱设备:">
                    <el-rate v-model="markList.packingEquipmentMark" style="margin-top: 8px"/>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="装箱速度:">
                    <el-rate v-model="markList.packingPackingSpeedMark" style="margin-top: 8px"/>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="装箱人员配合:">
                    <el-rate v-model="markList.packingPersonnelCooperationMark" style="margin-top: 8px"/>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="装货诚信度:">
                    <el-rate v-model="markList.packingIntegrityRatingMark" style="margin-top: 8px"/>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="监装人员食宿:">
                    <el-rate v-model="markList.packingAccommodationMark" style="margin-top: 8px"/>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="综合:">
                    <el-rate v-model="markList.packingSynthesisMark" disabled style="margin-top: 8px"/>
                  </el-form-item>
                </el-col>
              </el-row>
            </el-tab-pane>
          </el-tabs>
        </template>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择商品" :visible.sync="dialog.selectProduct" width="60vw" append-to-body>
      <product :singleSelect="true" @onSingleSelect="onProductSelect"/>
    </el-dialog>

    <el-dialog title="选择供应商" :visible.sync="dialog.selectSupplier" width="60vw" append-to-body>
      <company :ControlsButtonStatus="'1'"
               :VisitLogStatus="'1'"
               :QueryButtonStatus="'1'"
               :ModifyButtonStatus="'1'"
               :singleSelect="true"
               @onSingleSelect="onSupplierSelect"
               type="0"/>
    </el-dialog>
    <el-dialog title="选择评价人" :visible.sync="dialog.selectUser" width="60vw" append-to-body>
      <user :singleSelect="true" @onSingleSelect="onUserSelect"/>
    </el-dialog>
    <el-dialog title="选择采购单" :visible.sync="dialog.selectPurchaseOrder" width="80vw" append-to-body>
      <Purchase_order ref='purOrder' :singleSelect="true" @listPurchaseOrder="SelectPurchaseIds"></Purchase_order>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitSelectForm">提交</el-button>
        <el-button @click="cancelSelect">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addPurchase_order,
  delPurchase_order,
  getPurchase_order,
  getPurchaseOrderTemplate,
  listPurchase_order,
  updatePurchase_order
} from "@/api/business/purchase_order";

import {
  addPayment_bill,
  delPayment_bill,
  getPayment_bill,
  listPayment_bill,
  updatePayment_bill,
  addPaymentOriginId
} from "@/api/business/payment_bill";
import {addPound, delPound, getPound, listPound, updatePound} from "@/api/business/pound";

import product from "@/views/business/product/index.vue"
import Company from "@/components/Company/index.vue";
import FeeEdit from "@/components/FeeEdit/index.vue";
import CalculateExpense from "@/components/CalculateExpense/index.vue";
import User from "@/views/system/user/index.vue";
import Finance_agreement from "@/views/business/finance_agreement/index.vue";
import Container from "@/views/business/container/index.vue";
import CompanyStorageOrder from "@/components/Company/company-storage-order.vue";
import {daysDistance, isNull, today} from "@/utils/validate";
import Log from "@/views/monitor/job/log.vue";

export default {
  name: "Purchase_order",
  components: {
    CompanyStorageOrder,
    Container,
    User, CalculateExpense, Company, product,
    Finance_agreement,
    containerOrder: () => import ("@/views/business/container/index.vue")
    , FeeEdit
  },
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    // 操作按钮状态 0/隐藏, 1/显示
    ControlsButtonStatus: {
      type: String,
      default: '1',
    },
    //增加按钮状态 0/隐藏, 1/显示
    AddButtonStatus: {
      type: String,
      default: '0',
    },
    //修改按钮状态 0/隐藏, 1/显示
    ModifyButtonStatus: {
      type: String,
      default: '1',
    },
    //查询按钮状态 0/隐藏, 1/显示
    QueryButtonStatus: {
      type: String,
      default: '1',
    },

    //是否是原始页面数据 0/否, 1/是
    originalPage: {
      type: String,
      default: '1'
    },

    purchaseOrders: Array,

  },
  dicts: ['sys_yes_no', 'jiayuhua_purchase_order_delivery_type', 'jiayuhua_container_settlement_pound_type', 'jiayuhua_warehouse_pound_type', 'jiayuhua_bulk_settlement_pound_type'],
  data() {
    return {
      //弹窗状态
      dialog: {
        selectProduct: false,
        selectSupplier: false,
        selectUser: false,
        selectPurchaseOrder: false,
        Overtime: false,
      },

      //按钮状态
      ButtonState: {
        paymentSlip: true,
      },
      select: {
        input: false,
        query: false,
      },
      assetInfoDetailTitle: null,

      //评分数据
      markList: {
        qualityGoodsMark: null,//货物质量评分
        packingEquipmentMark: null,//装箱设备
        packingPackingSpeedMark: null,//装箱速度
        packingPersonnelCooperationMark: null,//装箱人员配合
        packingIntegrityRatingMark: null,//装货诚信度评分
        packingAccommodationMark: null,//业务食宿
        packingSynthesisMark: null,//综合评分
        evaluate: null,//评价

      },

      feeTemplate: null,
      defaultFeeInfoList: null,
      //采购单数据
      PurchaseOrderList: [],
      //集装箱数据
      containerList: [],
      //融资协议数据
      financeAgreementList: [],

      SelectPurchaseList: [],
      // //集装箱总数量
      // totalCumberContainers: 0,
      //入库单数据
      storageOrderList: [],


      activeName: 'container',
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
      purchase_orderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        purchaseOrderNo: null,
        deliveryType: null,
        purchaseFee: null,
        supplierId: null,
        supplierName: null,
        productId: null,
        productPrice: null,
        productName: null,
        productLocation: null,
        productDate: null,
        airDry: null,
        filterPass: null,
        signDate: null,
        deliveryDate: null,
        billDate: null,
        paymentDate: null,
        settleDate: null,
        supplierOutboundDate: null,
        storageDate: null,
        portPoundTotal: null,
        contractPurchasePrice: null,
        storagePoundTotal: null,
        salesPoundTotal: null,
        deduction: null,
        rankInfo: null,
        rankPersonId: null,
        rankPersonName: null,
        feeInfo: null,
        deliveryPound: null,
        warehousePound: null,
        settlementPoundType: null,
        warehousePoundType: null,
      },
      // 表单参数
      form: {},

      // 表单校验
      rules: {
        purchaseOrderNo: [{required: true, message: "采购单编号必填", trigger: 'blur'}],
        productName: [{required: true, message: "商品名称必填", trigger: 'change'}],
        supplierName: [{required: true, message: "供应商必填", trigger: 'change'}],
        // deliveryType: [{required: true, message: "交付类型必填", trigger: 'change'}],
        contractPurchasePrice: [{required: true, message: "合同采购价必填", trigger: 'blur'}],

      }
    };
  },
  created() {
    this.getList();
    this.getTemplate()
  },
  watch: {
    //监听评分数据的
    markList: {
      handler(newVal) {
        if (newVal) {
          let sum = newVal.qualityGoodsMark + newVal.packingEquipmentMark +
            newVal.packingPackingSpeedMark + newVal.packingPersonnelCooperationMark +
            newVal.packingIntegrityRatingMark + newVal.packingAccommodationMark
          this.markList.packingSynthesisMark = sum / 6
        }

      },
      deep: true,
    },
    purchaseOrders(val) {
      this.purchase_orderList = val
    },
    containerList: {
      handler(newVal, oldVal) {
        let deliveryPound = 0 //出库磅数据
        let warehousePound = 0 //入库磅数据
        let salesPoundTotal = 0 //销售磅
        let storagePoundTotal = 0 //南方港磅
        let portPoundTotal = 0//北方港磅
        for (let i = 0; i < newVal.length; i++) {
          let queryParams = {
            containerId: newVal[i].containerId,
            containerNo: newVal[i].containerNo,
            pageNum: 1,
            pageSize: 1000,
          }
          listPound(queryParams).then(response => {
            const poundList = response.rows;
            for (let j = 0; j < poundList.length; j++) {
              // console.log(poundList[j])
              if (poundList[j].poundType === '0') {
                deliveryPound += poundList[j].poundWeight
              } else if (poundList[j].poundType === '1') {
                warehousePound += poundList[j].poundWeight
              } else if (poundList[j].poundType === '2') {
                salesPoundTotal += poundList[j].poundWeight
              } else if (poundList[j].poundType === '3') {
                storagePoundTotal += poundList[j].poundWeight
              } else if (poundList[j].poundType === '4') {
                portPoundTotal += poundList[j].poundWeight
              } else {
                return
              }
            }
            this.form.deliveryPound = deliveryPound
            this.form.warehousePound = warehousePound
            this.form.salesPoundTotal = salesPoundTotal
            this.form.storagePoundTotal = storagePoundTotal
            this.form.portPoundTotal = portPoundTotal
          });
        }

      },
      deep: true
    },


  },
  computed: {
    totalCumberContainers() {
      return this.containerList.length
    }

  },
  methods: {
    /** 查询采购单列表 */
    getList() {
      if (this.originalPage === '1') {
        this.loading = true;
        listPurchase_order(this.queryParams).then(response => {
          this.purchase_orderList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      } else {
        this.purchase_orderList = this.purchaseOrders
        this.loading = false
      }

    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
      this.dataReset()
      this.markRest()
    },
    // 表单重置
    reset() {
      this.form = {
        purchaseOrderId: null,
        purchaseOrderNo: null,
        deliveryType: null,
        purchaseFee: null,
        supplierId: null,
        supplierName: null,
        productId: null,
        productPrice: null,
        productName: null,
        productLocation: null,
        productDate: null,
        airDry: null,
        filterPass: null,
        signDate: null,
        deliveryDate: null,
        billDate: null,
        paymentDate: null,
        settleDate: null,
        supplierOutboundDate: null,
        portPoundTotal: null,
        storagePoundTotal: null,
        salesPoundTotal: null,
        storageDate: null,
        deduction: null,
        rankInfo: null,
        rankPersonId: null,
        rankPersonName: null,
        feeInfo: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        deliveryPound: null,
        warehousePound: null,
        settlementPoundType: null,
        warehousePoundType: null,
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
      this.ids = selection.map(item => item.purchaseOrderId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
      this.$emit('listPurchaseOrder', selection)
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
      this.markRest();
      this.dataReset();
      this.dialog.Overtime = false
      this.ButtonState.paymentSlip = true;
      this.open = true;
      this.assetInfoDetailTitle = '添加采购单'
      this.$nextTick(() => {
        this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
        this.$refs.CalculateExpenseRef.setSumFeeInfos(null);
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      // 获取采购订单ID
      const purchaseOrderId = row.purchaseOrderId || this.ids;

      // 调用获取采购订单的函数
      getPurchase_order(purchaseOrderId)
        .then(this.handlePurchaseOrderResponse)  // 处理成功响应
        .catch(this.handlePurchaseOrderError);   // 处理错误响应
    },

// 处理采购订单成功响应
    handlePurchaseOrderResponse(response) {
      // 获取采购订单数据
      const purchaseOrder = response.data;
      if (!isNull(purchaseOrder.storageDate)) {
        let NowDate = today()
        let numberDays = daysDistance(purchaseOrder.storageDate, NowDate)
        this.dialog.Overtime = numberDays > 2 && purchaseOrder.storagePoundTotal === 0 && purchaseOrder.portPoundTotal === 0;

      } else {
        this.dialog.Overtime = false
      }
      // 更新表单数据
      this.form = purchaseOrder;
      // 更新容器列表数据
      this.containerList = purchaseOrder.containers;
      // 更新金融协议列表数据
      this.financeAgreementList = purchaseOrder.financeAgreements;

      // 判断是否存在评分信息
      if (!purchaseOrder.rankInfo) {
        // 如果不存在排名信息，则设置默认评分信息
        this.markRest();
      } else {
        // 如果存在评分信息，则设置评分信息
        this.markAssign(JSON.parse(purchaseOrder.rankInfo));
      }

      // 判断是否存在费用信息
      if (JSON.parse(purchaseOrder.feeInfo) === null || JSON.parse(purchaseOrder.feeInfo).length === 0) {
        // 如果费用信息为空，则设置默认费用信息列表
        this.$nextTick(() => {
          this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
          this.$refs.CalculateExpenseRef.setSumFeeInfos(null);
        });
      } else {
        // 如果费用信息不为空，则设置采购订单中的费用信息列表
        this.$nextTick(() => {
          this.$refs.feeInfo.setFeeInfoList(JSON.parse(purchaseOrder.feeInfo));
          this.$refs.CalculateExpenseRef.setSumFeeInfos(purchaseOrder.sumFeeInfos);
        });
      }
      this.ButtonState.paymentSlip = false;
      this.open = true;
      this.assetInfoDetailTitle = '修改采购单'
    },


    handlePurchaseOrderError(error) {
      // 处理采购订单错误
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {

          let feeInfo = this.$refs.feeInfo.validationFeeInfoParameter()
          if (feeInfo.success) {
            this.form.feeInfo = JSON.stringify(this.$refs.feeInfo.getFeeInfo());

          } else {
            return this.$modal.alertError(feeInfo.msg)
          }
          this.form.rankInfo = JSON.stringify(this.markList)
          if (this.form.purchaseOrderId != null) {
            updatePurchase_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPurchase_order(this.form).then(response => {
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
      const purchaseOrderIds = row.purchaseOrderId || this.ids;
      this.$modal.confirm('是否确认删除采购单编号为"' + purchaseOrderIds + '"的数据项？').then(function () {
        return delPurchase_order(purchaseOrderIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/purchase_order/export', {
        ...this.queryParams
      }, `purchase_order_${new Date().getTime()}.xlsx`)
    },

    /**清除选中的数据**/
    clearCheck() {
      this.$refs.multipleTable.clearSelection();
    },

    selectProductClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectProduct = true;
    },
    selectSupplierClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectSupplier = true;
    },


    onProductSelect(row) {
      if (this.select.input) {
        this.form.productId = row.productId;
        this.form.productName = row.productName;
        this.form.deliveryType = row.productType
        this.form.settlementPoundType = null
      }
      if (this.select.query) {
        this.queryParams.productId = row.productId;
        this.queryParams.productName = row.productName;
      }
      this.dialog.selectProduct = false;
      this.select.input = false;
      this.select.query = false;
    },

    onSupplierSelect(row) {
      if (this.select.input) {
        this.form.supplierId = row.companyId;
        this.form.supplierName = row.companyName;
      }
      if (this.select.query) {
        this.queryParams.supplierId = row.companyId;
        this.queryParams.supplierName = row.companyName;
      }
      this.dialog.selectSupplier = false;
      this.select.input = false;
      this.select.query = false;
    },

    SelectContainerList(data) {
      this.form.containers = data
      this.containerList = data
    },

    SelectFinanceAgreementList(data) {
      this.form.financeAgreements = data
    },

    handleClick(tab, event) {
    },

    dataReset() {
      this.containerList = []
      this.financeAgreementList = []
    },

    /** 获取费用模版 **/
    getTemplate() {
      getPurchaseOrderTemplate().then(response => {
        this.feeTemplate = response.data
        this.defaultFeeInfoList = this.feeTemplate.feeInfoList;
      })
    },

    onUserSelect(row) {

      if (this.select.input) {
        this.form.rankPersonId = row.userId;
        this.form.rankPersonName = row.userName;
      }
      if (this.select.query) {
        this.queryParams.rankPersonId = row.userId;
        this.queryParams.rankPersonName = row.userName;
      }
      this.dialog.selectUser = false;
      this.select.input = false;
      this.select.query = false;
    },

    selectUserClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectUser = true;
    },

    markRest() {
      this.markList = {
        qualityGoodsMark: null,//货物质量评分
        packingEquipmentMark: null,//装箱设备
        packingPackingSpeedMark: null,//装箱速度
        packingPersonnelCooperationMark: null,//装箱人员配合
        packingIntegrityRatingMark: null,//装货诚信度评分
        packingAccommodationMark: null,//业务食宿
        packingSynthesisMark: null,//综合评分
        evaluate: null,//评价
      }
    },

    markAssign(data) {
      const markFields = [
        'qualityGoodsMark',
        'packingEquipmentMark',
        'packingPackingSpeedMark',
        'packingPersonnelCooperationMark',
        'packingIntegrityRatingMark',
        'packingAccommodationMark',
        'packingSynthesisMark'
      ]
      for (const field of markFields) {
        this.markList[field] = data[field];
      }
      this.markList.evaluate = data.evaluate;
    },
    // markAssign22(data) {
    //   this.markList.qualityGoodsMark = data.qualityGoodsMark
    //   this.markList.packingEquipmentMark = data.packingEquipmentMark
    //   this.markList.packingPackingSpeedMark = data.packingPackingSpeedMark
    //   this.markList.packingPersonnelCooperationMark = data.packingPersonnelCooperationMark
    //   this.markList.packingIntegrityRatingMark = data.packingIntegrityRatingMark
    //   this.markList.packingAccommodationMark = data.packingAccommodationMark
    //   this.markList.packingSynthesisMark = data.packingSynthesisMark
    //   this.markList.evaluate = data.evaluate
    // },
    addPayment() {
      let paymentData = {
        paymentType: '0',
        originId: this.form.purchaseOrderId,
      }

      addPaymentOriginId(paymentData).then(response => {
        this.$modal.msgSuccess("新增成功");
      })
    },
    handleSelectAdd() {
      this.dialog.selectPurchaseOrder = true
    },

    //移除选择
    handleRemove(row) {
      let _that = this
      const purchaseOrderIds = row.purchaseOrderId || this.ids;
      _that.$modal.confirm('是否确认移除?').then(function () {
        _that.purchase_orderList = _that.purchase_orderList.filter(item => {
          return !purchaseOrderIds.includes(item.purchaseOrderId)
        })
        _that.$emit('selectPurchaseData', _that.purchase_orderList)
      }).then(() => {

        this.$modal.msgSuccess("移除成功");
      }).catch(() => {
      });
    },

    SelectPurchaseIds(data) {
      this.SelectPurchaseList = data

    },
    SelectStorageOrderList(data) {
      this.form.storageOrders = data
    },

    //提交选中的集装箱数据
    submitSelectForm() {
      let map = new Map()
      this.purchase_orderList = this.purchase_orderList.concat(this.SelectPurchaseList).filter(item => !map.has(item.purchaseOrderId) && map.set(item.purchaseOrderId, 1))
      this.$refs['purOrder'].clearCheck()
      this.$emit('selectPurchaseData', this.purchase_orderList)
      this.dialog.selectPurchaseOrder = false
    },
    cancelSelect() {
      this.$refs['purOrder'].clearCheck()
      this.dialog.selectPurchaseOrder = false
    },


  }
};
</script>

<style scoped>
</style>
