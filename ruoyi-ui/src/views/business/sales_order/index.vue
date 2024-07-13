<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small"
             v-if="QueryButtonStatus==='1'">
      <el-form-item label="订单名称" prop="salesOrderNo">
        <el-input
          v-model="queryParams.salesOrderNo"
          placeholder="请输入销售订单名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="销售客户id" prop="companyId" v-show="false">
        <el-input
          v-model="queryParams.companyId"
          placeholder="请输入销售客户id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="销售客户" prop="companyName">
        <div @click="selectCompanyClick('1')">
          <el-input
            v-model="queryParams.companyName"
            placeholder="请输入销售客户名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="订单状态" prop="orderStatus">
        <el-select v-model="queryParams.orderStatus" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_sales_order_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8" v-if="ModifyButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:sales_order:add']"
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
          v-hasPermi="['business:sales_order:edit']"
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
          v-hasPermi="['business:sales_order:remove']"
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
          v-hasPermi="['business:sales_order:export']"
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
    <el-row :gutter="10" class="mb8" v-if="AddButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:sales_order:add']"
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
          v-hasPermi="['business:sales_order:remove']"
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
    <el-table
      ref="multipleTable"
      v-loading="loading" :data="sales_orderList" @selection-change="handleSelectionChange"
      @row-click="onRowClick">
      <el-table-column align="center" fixed="left" type="selection" width="55"/>
      <el-table-column align="center" fixed="left" label="No." prop="salesOrderId"/>
      <el-table-column align="center" fixed="left" label="销售订单名称" prop="salesOrderNo" width="180"/>
      <el-table-column align="center" fixed="left" label="销售客户名称" prop="companyName" width="220"/>
      <el-table-column align="center" fixed="left" label="销售订单状态" prop="orderStatus" width="100">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_sales_order_status" :value="scope.row.orderStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="交完日期" align="center" prop="dischargeDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.dischargeDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>

      <el-table-column label="送货箱号" align="center" prop="boxNumber" width="180"/>
      <el-table-column label="销售合同号" align="center" prop="salesContract" width="180"/>
      <el-table-column label="合同销售价" align="center" prop="contractSalesPrice" width="180"/>
      <el-table-column label="销售客户磅" align="center" prop="salesCustomerPound" width="180"/>
      <el-table-column label="合同商品数量" align="center" prop="contractProductCount" width="180"/>
      <el-table-column label="目的港磅" align="center" prop="destinationPound" width="180"/>
      <el-table-column align="center" label="箱数" prop="cartonNumber"></el-table-column>
      <!--      <el-table-column label="港磅数量" align="center" prop="portPoundTotal"></el-table-column>-->
      <!--      <el-table-column label="销售磅数量" align="center" prop="salesPoundTotal"></el-table-column>-->
      <!--      <el-table-column label="库磅数量" align="center" prop="storagePoundTotal"></el-table-column>-->
      <el-table-column label="送货方式" align="center" prop="deliveryMethod" width="180">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_delivery_method" :value="scope.row.deliveryMethod"/>
        </template>
      </el-table-column>
      <el-table-column label="销售质量" align="center" prop="salesQualityId" width="180"/>
      <el-table-column label="扣款" align="center" prop="deduct" width="180"/>
      <el-table-column label="开票情况" align="center" prop="billStatus" width="180">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_bill_status" :value="scope.row.billStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="保险情况" align="center" prop="insuranceStatus" width="180"/>
      <el-table-column label="开票日期" align="center" prop="billDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.billDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="运费" align="center" prop="transportFee"/>
      <el-table-column label="码头价" align="center" prop="portPrice"/>
      <el-table-column label="对账日期" align="center" prop="recordDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.recordDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="回款日期" align="center" prop="refundDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.refundDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="订单日期" align="center" prop="orderDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column fixed="right" align="center" class-name="small-padding fixed-width" label="操作"
                       v-if="ControlsButtonStatus==='1'" width="180">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:sales_order:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:sales_order:remove']"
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

    <!-- 添加或修改销售订单对话框 -->
    <el-dialog :visible.sync="open" append-to-body width="80vw">
      <div slot="title" class="dialog-title">
        <el-row>
          <span class="dialog-title-text" style="padding-right: 70%">{{ assetInfoDetailTitle }}</span>
          <el-button
            :disabled="ButtonState.paymentSlip"
            v-hasPermi="['business:payment_bill:add']"
            icon="el-icon-plus"
            plain
            size="mini"
            type="primary"
            @click="addPayment"
          >创建付款单
          </el-button>
          <el-button
            :disabled="ButtonState.receiptSlip"
            v-hasPermi="['business:receive_bill:add']"
            icon="el-icon-plus"
            plain
            size="mini"
            type="success"
            @click="addReceipt"
          >创建收款单
          </el-button>

        </el-row>
      </div>

      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="订单名称" prop="salesOrderNo">
              <el-input v-model="form.salesOrderNo" placeholder="请输入销售订单名称"/>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="销售客户" prop="companyName">
              <div style="width: 220px" @click="selectCompanyClick('0')">
                <el-input
                  v-model="form.companyName"
                  placeholder="请输入销售客户名称"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="订单状态" prop="orderStatus">
              <el-select v-model="form.orderStatus" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_sales_order_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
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
        </el-row>

        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="交完日期" prop="dischargeDate">
              <el-date-picker clearable
                              v-model="form.dischargeDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择交完日期">
              </el-date-picker>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="送货方式" prop="deliveryMethod">
              <el-select v-model="form.deliveryMethod" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_delivery_method"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="交货日期" prop="deliveryDate">
              <el-date-picker clearable
                              v-model="form.deliveryDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择交货日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="开票日期" prop="billDate">
              <el-date-picker v-model="form.billDate"
                              clearable
                              placeholder="请选择开票日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="销售合同号" prop="salesContract">
              <el-input v-model="form.salesContract" placeholder="请输入销售合同号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售客户磅" prop="salesCustomerPound">
              <el-input v-model="form.salesCustomerPound" placeholder="请输入销售客户磅"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="目的港磅" prop="destinationPound">
              <el-input v-model="form.destinationPound" placeholder="请输入目的港磅"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="对账日期" prop="recordDate">
              <el-date-picker clearable
                              v-model="form.recordDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择对账日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="销售质量" prop="salesQualityId">
              <el-input v-model="form.salesQualityId" placeholder="请输入销售质量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="扣款" prop="deduct">
              <el-input v-model="form.deduct" placeholder="请输入扣款"/>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="回款日期" prop="refundDate">
              <el-date-picker clearable
                              v-model="form.refundDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择回款日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="码头价" prop="portPrice">
              <el-input v-model="form.portPrice" placeholder="请输入码头价(标记用)"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="合同商品数量" prop="contractProductCount">
              <el-input v-model="form.contractProductCount" placeholder="请输入合同商品数量"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="合同销售价" prop="contractSalesPrice">
              <el-input v-model="form.contractSalesPrice" placeholder="请输入合同销售价"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="运费" prop="transportFee">
              <el-input v-model="form.transportFee" placeholder="请输入运费(标记用)"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="箱数" prop="cartonNumber">
              <el-input v-model="form.cartonNumber" placeholder="清输入箱数"/>
            </el-form-item>
          </el-col>


        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="港磅数量" prop="portPoundTotal">
              <el-input-number v-model="form.portPoundTotal"
                               :controls="false"
                               :disabled="true"/>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="销售磅数量" prop="salesPoundTotal">
              <el-input-number v-model="form.salesPoundTotal"
                               :controls="false"
                               :disabled="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="库磅数量" prop="storagePoundTotal">
              <el-input-number v-model="form.storagePoundTotal"
                               :controls="false"
                               :disabled="true"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="结算磅" prop="settlementPoundType">
              <el-select v-model="form.settlementPoundType" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_pound_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="10">
          <el-col :span="6">
            <el-form-item label="发票状态" prop="billStatus">
              <el-radio-group v-model="form.billStatus">
                <el-radio
                  v-for="dict in dict.type.jiayuhua_bill_status"
                  :key="dict.value"
                  :label="dict.value"
                >{{ dict.label }}
                </el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="20">
            <el-form-item label="备注" prop="remark">
              <el-input
                v-model="form.remark"
                :rows="3"
                type="textarea"
                placeholder="请输入内容"
              ></el-input>
            </el-form-item>

          </el-col>

        </el-row>
        <template>
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="集装箱" name="Quality">
              <containerOrder
                ref="containerRef"
                :AddButtonStatus="'1'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'0'"
                :originalPage="'0'"
                :ContainerData='containerList'
                @selectContainerData='SelectContainerList'
              ></containerOrder>
            </el-tab-pane>
            <el-tab-pane label="入库单" name="putStorage">
              <companyStorageOrder
                :ModifyButtonStatus="'1'"
                :storageOrders='storageOrderList' @selectStorageData='SelectStorageOrderList'></companyStorageOrder>
            </el-tab-pane>
            <el-tab-pane label="出库单" name="fromStorage">
              <outboundOrder
                :AddButtonStatus="'1'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'0'"
                :originalPage="'0'"
                :outboundOrders='outboundOrderList'
                @selectOutboundData="SelectOutboundOrderList"></outboundOrder>
            </el-tab-pane>
            <el-tab-pane label="运输" name="transport">
              <Transport
                :AddButtonStatus="'0'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'0'"
                :originalPage="'0'"
                :TransportOrders='TransportList'
              ></Transport>
            </el-tab-pane>
            <el-tab-pane label="采购" name="purchase">
              <purchaseOrder
                :AddButtonStatus="'0'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'0'"
                :originalPage="'0'"
                :purchaseOrders='purchaseOrdersList'></purchaseOrder>
            </el-tab-pane>
            <el-tab-pane label="费用信息" name="sumFeeInfos">
              <feeEexpense ref="feeInfo" :fee-template="feeTemplate"/>
            </el-tab-pane>
            <el-tab-pane label="费用统计" name="expenseStatistics">
              <CalculateExpense ref="CalculateExpenseRef"></CalculateExpense>
            </el-tab-pane>
            <el-tab-pane label="销售应收货款" name="salesFeeInfo">
              <Feesell ref="salesFeeInfoRef" :fee-template="feeSalesTemplate"/>
            </el-tab-pane>
            <el-tab-pane label="应收货款统计" name="sumSalesFeeInfos">
              <CalculateExpenseSales ref="sumSalesFeeInfosRef"></CalculateExpenseSales>
            </el-tab-pane>

            <el-tab-pane label="评分">
              <el-row :gutter="20">
                <el-col :span="8">
                  <el-form-item label="评价人名称" prop="rankPersonName">
                    <div @click="selectUserClick('0')" style="width: 200px">
                      <el-input
                        v-model="markList.rankPersonName"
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
                  <el-form-item label="质量:">
                    <el-rate v-model="markList.QualityMark" style="margin-top: 8px"/>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="接货速度:">
                    <el-rate v-model="markList.ReceivingSpeedMark" style="margin-top: 8px"/>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="资金速度:">
                    <el-rate v-model="markList.SpeedFundsMark" style="margin-top: 8px"/>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="沟通情况:">
                    <el-rate v-model="markList.CommunicationSituationMark" style="margin-top: 8px"/>
                  </el-form-item>
                </el-col>
                <el-col :span="8">
                  <el-form-item label="合同执行率:">
                    <el-rate v-model="markList.ContractExecutionMark" style="margin-top: 8px"/>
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

    <el-dialog title="选择客户" :visible.sync="dialog.selectClient" width="60vw" append-to-body>
      <company ModifyButtonStatus="1"
               :singleSelect="true"
               @onSingleSelect="selectClientList" type="9"/>
    </el-dialog>
    <el-dialog title="选择评价人" :visible.sync="dialog.selectUser" width="60vw" append-to-body>
      <user :singleSelect="true" @onSingleSelect="onUserSelect"/>
    </el-dialog>
    <!-- 添加或修改销售订单对话框 -->
    <el-dialog title="选择销售订单" :visible.sync="dialog.selectSalesOrder" append-to-body width="80vw">
      <Sales_order
        ref="SalesOrderRef"
        @listSelection="SelectionData"
      ></Sales_order>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitSelectForm">提交</el-button>
        <el-button @click="cancelSelect">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addSales_order,
  delSales_order,
  getSales_order,
  listSales_order,
  updateSales_order,
  getSalesOrderTemplate,
  getSalesInfoTemplate,
} from "@/api/business/sales_order";
import Company from "@/components/Company/index.vue";
import feeEexpense from "@/components/FeeEdit/index.vue";
import Feesell from "@/components/FeeEdit/index.vue";
import FeeEdit from "@/components/FeeEdit/index.vue";
import CalculateExpense from "@/components/CalculateExpense/index.vue";
import CalculateExpenseSales from "@/components/CalculateExpense/index.vue";
import User from "@/views/system/user/index.vue";

import {
  addPayment_bill,
  delPayment_bill,
  getPayment_bill,
  listPayment_bill,
  updatePayment_bill,
  addPaymentOriginId
} from "@/api/business/payment_bill";

import {
  addReceive_bill,
  delReceive_bill,
  getReceive_bill,
  listReceive_bill,
  updateReceive_bill,
  addReceiptOriginId
} from "@/api/business/receive_bill";
import outboundOrder from "@/views/business/outbound_order/index.vue";
import {listPound} from "@/api/business/pound";

export default {
  name: "Sales_order",
  components: {
    outboundOrder,
    purchaseOrder: () => import ("@/views/business/purchase_order/index.vue"),
    User,
    CalculateExpense,
    CalculateExpenseSales,
    feeEexpense,
    Feesell,
    FeeEdit,
    Company,
    containerOrder: () => import ("@/views/business/container/index.vue"),
    companyStorageOrder: () => import ("@/components/Company/company-storage-order.vue"),
    Transport: () => import ("@/views/business/transport/index.vue"),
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
    CompanySalesData: Array,
  },
  dicts: ['jiayuhua_sales_order_status', 'jiayuhua_delivery_method', 'jiayuhua_bill_status', 'jiayuhua_pound_type'],
  data() {
    return {
      dialog: {
        selectClient: false,
        selectUser: false,
        selectSalesOrder: false,
      },

      select: {
        input: false,
        query: false,
      },
      activeName: 'Quality',
      //按钮状态
      ButtonState: {
        paymentSlip: true,
        receiptSlip: true,
      },
      assetInfoDetailTitle: null,

      feeTemplate: null,
      defaultFeeInfoList: null,

      feeSalesTemplate: null,
      defaultFeeSalesInfoList: null,

      //采购单数据
      purchaseOrdersList: [],
      //集装箱数据
      containerList: [],
      //运输单数据
      TransportList: [],
      //出库单数据
      outboundOrderList: [],
      //入库单数据
      storageOrderList: [],

      //评分数据
      markList: {
        rankPersonName: null,//评价人
        rankPersonId: null,//评价人id
        QualityMark: null,//质量评分
        ReceivingSpeedMark: null,//接货速度评分
        SpeedFundsMark: null,//资金速度评分
        CommunicationSituationMark: null,//沟通情况评分
        ContractExecutionMark: null,//合同执行率评分
        packingSynthesisMark: null,//综合评分
        evaluate: null,//评价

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
      // 销售订单表格数据
      sales_orderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        salesOrderNo: null,
        companyId: null,
        companyName: null,
        orderStatus: null,
        contractSalesPrice: null,
        feeInfo: null,
        salesFeeInfo: null,
        rankInfo: null,
        dischargeDate: null,
        deliveryDate: null,
        boxNumber: null,
        salesContract: null,
        salesCustomerPound: null,
        destinationPound: null,
        deliveryMethod: null,
        salesQualityId: null,
        deduct: null,
        billStatus: null,
        billDate: null,
        insuranceStatus: null,
        contractProductCount: null,
        targetPortId: null,
        targetPortName: null,
        transportFee: null,
        portPrice: null,
        recordDate: null,
        refundDate: null,
        orderDate: null,
        portPoundTotal: null,
        salesPoundTotal: null,
        storagePoundTotal: null,
        settlementPoundType: null,
        cartonNumber: null,//箱数
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        salesOrderNo: [{required: true, message: "销售订单名称必填", trigger: 'blur'}],
        companyName: [{required: true, message: "销售客户名称必填", trigger: 'change'}],
        orderStatus: [{required: true, message: "订单状态必填", trigger: 'change'}],
        deliveryMethod: [{required: true, message: "送货方式必填", trigger: 'change'}],
        contractProductCount: [{required: true, message: "合同商品数量必填", trigger: 'blur'}],
        contractSalesPrice: [{required: true, message: "合同销售价必填", trigger: 'blur'}],
        orderDate: [{
          required: true,
          message: '请选择订单日期',
          trigger: 'change'
        }],
        dischargeDate: [{
          required: true,
          message: '请选择交完日期',
          trigger: 'change'
        }],
        billStatus: [
          {required: true, message: '请选择发票状态', trigger: 'change'}
        ],

      }
    };
  },
  created() {
    this.getList();
    this.getTemplate();
    this.getSalesTemplate();
  },


  watch: {
    //监听评分数据的
    markList: {
      handler(newVal) {
        if (newVal) {
          let sum = newVal.QualityMark + newVal.ReceivingSpeedMark +
            newVal.SpeedFundsMark + newVal.CommunicationSituationMark +
            newVal.ContractExecutionMark
          this.markList.packingSynthesisMark = sum / 5
        }
      },
      deep: true,
    },
    CompanySalesData(val) {
      this.sales_orderList = val
    },
    containerList: {
      handler(newVal) {
        let deliveryPound = 0; // 出库磅数据
        let warehousePound = 0; // 入库磅数据
        let salesPoundTotal = 0; // 销售磅
        let storagePoundTotal = 0; // 南方港磅
        let portPoundTotal = 0; // 北方港磅
        async function handleContainer(container) {
          try {
            const queryParams = {
              containerId: container.containerId,
              containerNo: container.containerNo,
              pageNum: 1,
              pageSize: 1000,
            };
            const response = await listPound(queryParams);
            const poundList = response.rows;

            poundList.forEach((item) => {
              const poundWeight = Number(item.poundWeight);
              if (isNaN(poundWeight)) return; // 检查数据有效性
              switch (item.poundType) {
                case '0':
                  deliveryPound += poundWeight;
                  break;
                case '1':
                  warehousePound += poundWeight;
                  break;
                case '2':
                  storagePoundTotal += poundWeight;
                  break;
                case '3':
                  portPoundTotal += poundWeight;
                  break;
                case '4':
                  salesPoundTotal += poundWeight;
                  break;
                default:
                  // 静默处理未知类型
                  break;
              }
            });
          } catch (error) {
            // console.error('Error fetching pound data for container:', error);
            // 可以在这里添加错误处理逻辑，例如用户提示
          }
        }

        const promises = newVal.map(handleContainer);
        Promise.all(promises)
          .then(() => {

            this.form.storagePoundTotal = deliveryPound.toFixed(2);
            this.form.salesPoundTotal = salesPoundTotal.toFixed(2);
            this.form.portPoundTotal = portPoundTotal.toFixed(2);

          })
          .catch((error) => {
            //console.error('Error processing containers:', error);
            // 可以在这里添加错误处理逻辑，例如用户提示
          });
      },
      deep: true,
    },

  },

  methods: {
    /** 查询销售订单列表 */
    getList() {
      if (this.originalPage === '1') {
        this.loading = true;
        listSales_order(this.queryParams).then(response => {
          this.sales_orderList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      } else {
        this.sales_orderList = this.CompanySalesData
        this.loading = false
      }

    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.dataReset()
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        salesOrderId: null,
        salesOrderNo: null,
        companyId: null,
        companyName: null,
        orderStatus: null,
        contractSalesPrice: null,
        feeInfo: null,
        salesFeeInfo: null,
        rankInfo: null,
        dischargeDate: null,
        deliveryDate: null,
        boxNumber: null,
        salesContract: null,
        salesCustomerPound: null,
        destinationPound: null,
        deliveryMethod: null,
        salesQualityId: null,
        deduct: null,
        billStatus: null,
        billDate: null,
        insuranceStatus: null,
        contractProductCount: null,
        targetPortId: null,
        targetPortName: null,
        transportFee: null,
        portPrice: null,
        recordDate: null,
        refundDate: null,
        orderDate: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        portPoundTotal: null,
        salesPoundTotal: null,
        storagePoundTotal: null,
        settlementPoundType: null,
        cartonNumber: null,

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
      this.ids = selection.map(item => item.salesOrderId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
      this.$emit('listSelection', selection)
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
      this.markRest()

      this.$nextTick(() => {
        this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
        this.$refs.CalculateExpenseRef.setSumFeeInfos(null);
        this.$refs.salesFeeInfoRef.setFeeInfoList(this.defaultFeeSalesInfoList);
        this.$refs.sumSalesFeeInfosRef.setSumFeeInfos(null);
      })

      this.open = true;
      this.ButtonState.paymentSlip = true;
      this.ButtonState.receiptSlip = true;
      this.assetInfoDetailTitle = '添加销售订单'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      this.markRest();
      const salesOrderId = row.salesOrderId || this.ids;
      getSales_order(salesOrderId).then(response => {
        let _that = this
        _that.form = response.data;
        console.log('form', _that.form)
        _that.containerList = response.data.containers;
        _that.purchaseOrdersList = response.data.purchaseOrders;
        _that.transportList = response.data.transports;
        // 如果rankInfo字段不存在，则将所有字段标记为已修改状态
        if (!_that.form.rankInfo) {
          this.markRest();
        } else {
          // 将字符串类型的rankInfo字段解析为JSON对象，并将所有字段标记为已分配状态
          this.markAssign(JSON.parse(_that.form.rankInfo));
        }

        // 如果feeInfo字段不存在，则将默认的费用信息列表赋值给费用信息组件

        if (JSON.parse(_that.form.feeInfo) === null || JSON.parse(_that.form.feeInfo).length === 0) {
          this.$nextTick(() => {
            this.$refs.feeInfo.setFeeInfoList(_that.defaultFeeInfoList);
            this.$refs.CalculateExpenseRef.setSumFeeInfos(null);
          });
        } else {
          // 将字符串类型的feeInfo字段解析为JSON对象，并赋值给费用信息组件
          _that.$nextTick(() => {
            this.$refs.feeInfo.setFeeInfoList(JSON.parse(_that.form.feeInfo));
            this.$refs.CalculateExpenseRef.setSumFeeInfos(_that.form.sumFeeInfos);
          });
        }

        if (JSON.parse(_that.form.salesFeeInfo) === null || JSON.parse(_that.form.salesFeeInfo).length === 0) {
          this.$nextTick(() => {
            this.$refs.salesFeeInfoRef.setFeeInfoList(_that.defaultFeeSalesInfoList);
            this.$refs.sumSalesFeeInfosRef.setSumFeeInfos(null);
          });
        } else {
          // 将字符串类型的salesFeeInfo字段解析为JSON对象，并赋值给销售费用信息组件
          this.$nextTick(() => {
            this.$refs.salesFeeInfoRef.setFeeInfoList(JSON.parse(_that.form.salesFeeInfo));
            this.$refs.sumSalesFeeInfosRef.setSumFeeInfos(_that.form.sumSalesFeeInfos);
          });
        }


        _that.ButtonState.paymentSlip = false;
        _that.ButtonState.receiptSlip = false;
        _that.open = true;
        _that.assetInfoDetailTitle = '修改销售订单'

      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          let feeInfo = this.$refs.feeInfo.validationFeeInfoParameter();
          if (feeInfo.success) {
            let feeInfoValue = this.$refs.feeInfo.getFeeInfo();
            if (feeInfoValue) {
              this.form.feeInfo = JSON.stringify(feeInfoValue);
            } else {
              return this.$modal.alertError('费用信息页签里不存在费用信息');
            }
          } else {
            return this.$modal.alertError('费用信息页签里' + feeInfo.msg);
          }

          let salesFeeInfo = this.$refs.salesFeeInfoRef.validationFeeInfoParameter();
          if (salesFeeInfo.success) {
            let salesFeeInfoValue = this.$refs.salesFeeInfoRef.getFeeInfo();
            if (salesFeeInfoValue) {
              this.form.salesFeeInfo = JSON.stringify(salesFeeInfoValue);
            } else {
              return this.$modal.alertError('费用收入页签里不存在费用信息');
            }
          } else {
            return this.$modal.alertError('费用收入页签里' + salesFeeInfo.msg);
          }


          this.form.rankInfo = JSON.stringify(this.markList);
          if (this.form.salesOrderId) {
            updateSales_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.dataReset();
              this.getList();
            });
          } else {
            addSales_order(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.dataReset();
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const salesOrderIds = row.salesOrderId || this.ids;
      this.$modal.confirm('是否确认删除销售订单编号为"' + salesOrderIds + '"的数据项？').then(function () {
        return delSales_order(salesOrderIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/sales_order/export', {
        ...this.queryParams
      }, `sales_order_${new Date().getTime()}.xlsx`)
    },
    selectCompanyClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectClient = true;
    },

    selectClientList(row) {
      if (this.select.input) {
        this.form.companyId = row.companyId;
        this.form.companyName = row.companyName;

      }
      if (this.select.query) {
        this.queryParams.companyId = row.companyId;
        this.queryParams.companyName = row.companyName;
      }
      this.dialog.selectClient = false;
      this.select.input = false;
      this.select.query = false;

    },
    /**清除选中的数据**/
    clearCheck() {
      this.$refs.multipleTable.clearSelection();
    },

    SelectContainerList(data) {
      this.form.containers = data
      this.containerList = data
    },

    SelectOutboundOrderList(data) {
      this.form.outboundOrders = data
    },
    SelectStorageOrderList(data) {
      this.form.storageOrders = data
    },

    handleClick(tab, event) {

    },

    dataReset() {
      this.containerList = []
      this.purchaseOrdersList = []
      this.TransportList = []
    },

    /** 获取费用模版 **/
    getTemplate() {
      getSalesOrderTemplate().then(response => {
        this.feeTemplate = response.data
        this.defaultFeeInfoList = this.feeTemplate.feeInfoList;
      })
    },

    /** 获取费用收入模版 **/
    getSalesTemplate() {
      getSalesInfoTemplate().then(response => {
        this.feeSalesTemplate = response.data
        this.defaultFeeSalesInfoList = this.feeSalesTemplate.feeInfoList;
      })
    },

    selectUserClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectUser = true;
    },

    onUserSelect(row) {
      if (this.select.input) {
        this.markList.rankPersonId = row.userId;
        this.markList.rankPersonName = row.userName;
      }
      if (this.select.query) {
        this.markList.rankPersonId = row.userId;
        this.markList.rankPersonName = row.userName;
      }
      this.dialog.selectUser = false;
      this.select.input = false;
      this.select.query = false;
    },

    markRest() {
      this.markList = {
        rankPersonName: null,//评价人
        rankPersonId: null,//评价人id
        QualityMark: null,//质量评分
        ReceivingSpeedMark: null,//接货速度评分
        SpeedFundsMark: null,//资金速度评分
        CommunicationSituationMark: null,//沟通情况评分
        ContractExecutionMark: null,//合同执行率评分
        packingSynthesisMark: null,//综合评分
        evaluate: null,//评价
      }
    },

    markAssign(data) {
      this.markList.rankPersonName = data.rankPersonName
      this.markList.rankPersonId = data.rankPersonId
      this.markList.QualityMark = data.QualityMark
      this.markList.ReceivingSpeedMark = data.ReceivingSpeedMark
      this.markList.SpeedFundsMark = data.SpeedFundsMark
      this.markList.CommunicationSituationMark = data.CommunicationSituationMark
      this.markList.ContractExecutionMark = data.ContractExecutionMark
      this.markList.packingSynthesisMark = data.packingSynthesisMark
      this.markList.evaluate = data.evaluate
    },


    //创建付款单
    addPayment() {
      let _that = this
      let paymentData = {
        paymentType: '1',
        originId: _that.form.salesOrderId,
      }
      addPaymentOriginId(paymentData).then(response => {
        _that.$modal.msgSuccess("创建付款单次数:" + response.data.createCount + "," + "刷新付款单次数:" + response.data.refreshCount);
      })
    },

    //创建收款单
    addReceipt() {
      let _that = this
      let originId = this.form.salesOrderId
      addReceiptOriginId(originId).then(response => {
        _that.$modal.msgSuccess("创建收款单次数:" + response.data.createCount + "," + "刷新收款单次数:" + response.data.refreshCount);
      })


    },

    SelectionData(data) {
      this.selectSalesOrderList = data
    },
    //提交选中
    submitSelectForm() {
      let map = new Map()
      this.sales_orderList = this.sales_orderList.concat(this.selectSalesOrderList).filter(item => !map.has(item.salesOrderId) && map.set(item.salesOrderId, 1))
      this.$emit('selectSalesOrderData', this.sales_orderList)
      this.$refs['SalesOrderRef'].clearCheck()
      this.dialog.selectSalesOrder = false
    },
    cancelSelect() {
      this.$refs['SalesOrderRef'].clearCheck()
      this.dialog.selectSalesOrder = false
    },
    handleSelectAdd() {
      this.dialog.selectSalesOrder = true
    },
    //移除选择的集装箱
    handleRemove(row) {
      let _that = this
      const rowOrderIds = row.salesOrderId || this.ids;
      _that.$modal.confirm('是否确认移除出库单编号为"' + rowOrderIds + '"的数据项？').then(function () {
        _that.sales_orderList = _that.sales_orderList.filter(item => {
          return !rowOrderIds.includes(item.salesOrderId)
        })
        _that.$emit('selectSalesOrderData', _that.sales_orderList)
      }).then(() => {

        this.$modal.msgSuccess("移除成功");
      }).catch(() => {
      });
    },

  }
};
</script>
