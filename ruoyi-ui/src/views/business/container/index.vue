<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="85px" size="small"
             v-if="QueryButtonStatus==='1'">
      <el-form-item label="集装箱名" prop="containerNo">
        <el-input
          v-model="queryParams.containerNo"
          clearable
          placeholder="请输入集装箱名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="集装箱状态" prop="containerType">
        <el-select v-model="queryParams.containerType" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_container_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="商品名称" prop="productName">
        <div @click="selectUserClick('1')">
          <el-input
            v-model="queryParams.productName"
            placeholder="请输入商品名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>

      <el-form-item label="出库订单" prop="outboundOrderName">
        <div @click="selectClick('outbound')">
          <el-input
            v-model="queryParams.outboundOrderName"
            placeholder="请输入出库订单名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="入库订单" prop="storageOrderName">
        <div @click="selectClick('storageOrder')">
          <el-input
            v-model="queryParams.storageOrderName"
            placeholder="请输入入库订单名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="销售订单" prop="salesOrderName">
        <div @click="selectClick('sales')">
          <el-input
            v-model="queryParams.salesOrderName"
            placeholder="请输入销售订单名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>

      <el-form-item label="运输订单" prop="transportOrderName">
        <div @click="selectClick('transport')">
          <el-input
            v-model="queryParams.transportOrderName"
            placeholder="请输入运输订单名称"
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
          v-hasPermi="['business:container:add']"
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
          v-hasPermi="['business:container:edit']"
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
          v-hasPermi="['business:container:remove']"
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
          v-hasPermi="['business:container:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>

      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      <el-col :span="1.5" style="float: right">
        <el-dropdown trigger="click" @command="handleCommand">
          <el-button size="mini" type="primary" v-hasPermi="['business:container:edit']">
            更多
            <el-icon class="el-icon--right">
              <arrow-down/>
            </el-icon>
          </el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item command="toLeadInto">导入</el-dropdown-item>
              <el-dropdown-item command="batchChangeStatus">批量修改状态</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </el-col>
    </el-row>
    <el-row :gutter="10" class="mb8" v-if="AddButtonStatus ==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:container:add']"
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
          v-hasPermi="['business:container:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleRemove"
        >移除
        </el-button>
      </el-col>
      <el-col :span="1.5" v-if="targetNameDisplayStatus">
        <el-button
          v-hasPermi="['business:container:remove']"
          :disabled="multiple"
          icon="el-icon-ship"
          plain
          size="mini"
          type="primary"
          @click="addDestinationPort"
        >目的港口
        </el-button>
      </el-col>

    </el-row>

    <el-table ref="multipleTable" v-loading="loading" :data="containerList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="No." prop="containerId"/>
      <el-table-column align="center" label="集装箱名称" prop="containerNo" width="220"/>
      <el-table-column align="center" label="集装箱封号" prop="sealNumber"/>
      <el-table-column align="center" label="装箱地点" prop="loadingSpot" width="200"/>
      <el-table-column align="center" label="目的港口" prop="targetName" v-if="targetNameDisplayStatus"/>
      <el-table-column v-if="poundExceptionDisplayStatus" align="center" label="磅重异常" prop="poundException">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_pound_exception" :value="scope.row.poundException"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="监装人" prop="packingSupervisor"/>
      <el-table-column align="center" label="商品名称" prop="productName"/>
      <el-table-column align="center" label="集装箱状态" prop="containerType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_container_status" :value="scope.row.containerType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="商品数量" prop="productCount"/>
      <el-table-column align="center" label="商品采购价" prop="productPurchasePrice">
        <template v-slot="scope">
          <span v-if="pageType==='Purchase' && PurchasePrice!== scope.row.productPurchasePrice"
                style="color: red">{{ scope.row.productPurchasePrice }}</span>
          <span v-else>{{
              scope.row.productPurchasePrice
            }}</span>
        </template>

      </el-table-column>
      <el-table-column align="center" label="商品销售价" prop="productSalesPrice"/>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作"
                       v-if="ControlsButtonStatus==='1'">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:container:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:container:remove']"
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

    <!-- 添加或修改集装箱对话框 -->
    <el-dialog :visible.sync="open" append-to-body width="80vw">
      <div slot="title" class="dialog-title">
        <el-row>
          <span class="dialog-title-text">{{ title }}</span>
          <el-button style="margin-left: 20px" type="primary" @click="generateNumber">生成集装箱名称</el-button>
        </el-row>
      </div>
      <el-form ref="form" :model="form" :rules="rules" label-position="right" label-width="130px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item :style="inputWidth" label="集装箱名称" prop="containerNo">
              <el-input v-model="form.containerNo" placeholder="请输入集装箱名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="封号" prop="sealNumber" :style="inputWidth">
              <el-input v-model="form.sealNumber" placeholder="请输入集装箱封号"/>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item label="商品名称" prop="productName" :style="inputWidth">
              <div @click="selectProductClick('0')">
                <el-input
                  v-model="form.productName"
                  placeholder="请输入商品名称"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="集装箱状态" prop="containerType">
              <el-select v-model="form.containerType" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_container_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>

        </el-row>
        <el-row :gutter="20">
          <!--          <el-col :span="6">-->
          <!--            <el-form-item label="采购单名称" prop="purchaseName" :style="inputWidth">-->
          <!--              <el-input v-model="form.purchaseName" :disabled="true"></el-input>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <el-col :span="6">
            <el-form-item :style="inputWidth" label="商品销售价(计算)" prop="productSalesPrice">
              <el-input-number
                v-model="form.productSalesPrice"
                :controls="false"
                auto-complete="off" placeholder="请输入商品销售价"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item :style="inputWidth" label="商品数量(计算)" prop="productCount">
              <el-input-number
                v-model="form.productCount"
                :controls="false"
                auto-complete="off" placeholder="请输入商品数量"/>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item :style="inputWidth" label="商品采购价(展示)" prop="productPurchasePrice">
              <el-input-number
                v-model="form.productPurchasePrice"
                :controls="false"
                auto-complete="off" placeholder="请输入商品采购价"/>
            </el-form-item>
          </el-col>

        </el-row>
        <el-row>
          <el-col :span="6">
            <el-form-item label="装箱日期" prop="packageDate">
              <el-date-picker v-model="form.packageDate"
                              clearable
                              placeholder="请选择我司入库时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="到港日期" prop="arrivalDate">
              <el-date-picker v-model="form.arrivalDate"
                              clearable
                              placeholder="请选择我司入库时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="提货日期" prop="pickDate">
              <el-date-picker v-model="form.pickDate"
                              clearable
                              placeholder="请选择我司入库时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <div @click="selectUserClick('0')">
              <el-form-item label="监装人" prop="packingSupervisor" :style="inputWidth">
                <el-input v-model="form.packingSupervisor" placeholder="请输入监装人"/>
              </el-form-item>
            </div>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="采购扣款" prop="purchaseDeduction" :style="inputWidth">

              <el-select v-model="form.purchaseDeduction" clearable>
                <el-option
                  v-for="dict in dict.type.sys_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
              <!--              <el-input v-model="form.purchaseDeduction" placeholder="是否采购扣款"/>-->
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="采购扣款原因" prop="purchaseDeductionReason" :style="inputWidth">
              <el-select v-model="form.purchaseDeductionReason" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_reason_deduction"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>

            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售扣款" prop="salesDeduction" :style="inputWidth">
              <el-select v-model="form.salesDeduction" clearable>
                <el-option
                  v-for="dict in dict.type.sys_yes_no"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>

            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="销售扣款原因" prop="salesDeductionReason" :style="inputWidth">
              <el-select v-model="form.salesDeductionReason" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_reason_deduction"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item :style="inputWidth" label="装货地点" prop="loadingSpot">
              <el-input v-model="form.loadingSpot" placeholder="请输入装货地点"/>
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
                placeholder="Please input"
              ></el-input>
            </el-form-item>
          </el-col>

        </el-row>

        <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
          <el-tab-pane label="采购单" name="purchase">
            <purchaseOrder
              :AddButtonStatus="'1'"
              :QueryButtonStatus="'0'"
              :ModifyButtonStatus="'0'"
              :originalPage="'0'"
              :purchaseOrders='purchaseOrdersList'
              @selectPurchaseData='SelectPurchaseList'></purchaseOrder>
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
          <el-tab-pane label="运输单" name="transport">
            <Transport
              :AddButtonStatus="'1'"
              :QueryButtonStatus="'0'"
              :ModifyButtonStatus="'0'"
              :originalPage="'0'"
              :TransportOrders='TransportList'
              @selectTransportData="SelectTransportList"
            ></Transport>
          </el-tab-pane>
          <el-tab-pane label="销售单" name="sell">
            <SalesOrder
              :AddButtonStatus="'1'"
              :QueryButtonStatus="'0'"
              :ModifyButtonStatus="'0'"
              :originalPage="'0'"
              :CompanySalesData='salesOrdersList'
              @selectSalesOrderData="SelectSalesOrderList"
            ></SalesOrder>
          </el-tab-pane>
          <el-tab-pane label="质量" name="Quality">
            <Quality ref="QualityRef"
                     :originalPage="'0'"
                     :QueryButtonStatus="'0'"
                     :AddButtonStatus="'1'"
                     :toolbarStatus="'0'"
                     :containerId="this.form.containerId"
                     :containerNo="this.form.containerNo"
                     :qualityOrders='qualityOrdersList'
            />
          </el-tab-pane>
          <el-tab-pane label="磅单" name="PoundWeight">
            <Pound ref="PoundRef"
                   :originalPage="'0'"
                   :QueryButtonStatus="'0'"
                   :AddButtonStatus="'1'"
                   :toolbarStatus="'0'"
                   :containerId="this.form.containerId"
                   :containerNo="this.form.containerNo"
                   @selectPoundOrdersData="SelectPoundOrdersListList"
            ></Pound>
          </el-tab-pane>
          <el-tab-pane label="集装箱异常" name="abnormal">
            <Container_exception ref="ContainerExceptionRef"
                                 :originalPage="'0'"
                                 :QueryButtonStatus="'0'"
                                 :ControlsButtonStatus="'0'"
                                 :ModifyButtonStatus="'0'"
                                 :containerId="this.form.containerId"
                                 :containerNo="this.form.containerNo"
            ></Container_exception>
          </el-tab-pane>
          <el-tab-pane label="费用信息" name="sumFeeInfos">
            <fee-edit ref="feeInfo" :OwnershipExpensesShow="true" :fee-template="feeTemplate"/>
          </el-tab-pane>
          <el-tab-pane label="费用统计" name="expenseStatistics">
            <CalculateExpense ref="CalculateExpenseRef"></CalculateExpense>
          </el-tab-pane>
          <!--          <el-tab-pane label="应收货款" name="receiveFeeinfo">-->
          <!--            <fee-edit ref="receiveFeeinfoRef" :fee-template="feeTemplate"/>-->
          <!--          </el-tab-pane>-->

        </el-tabs>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择商品" :visible.sync="dialog.selectProduct" width="60vw" append-to-body>
      <product :singleSelect="true" @onSingleSelect="onProductSelect"/>
    </el-dialog>
    <el-dialog title="选择出库订单" :visible.sync="dialog.selectOutboundOrder" width="60vw" append-to-body>
      <outboundOrder :singleSelect="true" @onSingleSelect="onOutboundOrderSelect"/>
    </el-dialog>
    <el-dialog title="选择销售订单" :visible.sync="dialog.selectSalesOrder" width="60vw" append-to-body>
      <SalesOrder :singleSelect="true" @onSingleSelect="onSalesOrderSelect"/>
    </el-dialog>
    <el-dialog title="选择入库订单" :visible.sync="dialog.selectStorageOrder" width="60vw" append-to-body>
      <StorageOrder :singleSelect="true" @onSingleSelect="onStorageOrderSelect"/>
    </el-dialog>
    <el-dialog title="选择运输订单" :visible.sync="dialog.selectTransport" width="60vw" append-to-body>
      <Transport :singleSelect="true" @onSingleSelect="onTransportSelect"/>
    </el-dialog>
    <el-dialog title="选择参与人" :visible.sync="dialog.selectUser" width="60vw" append-to-body>
      <user :singleSelect="true" @onSingleSelect="onUserSelect"/>
    </el-dialog>
    <el-dialog title="选择集装箱" :visible.sync="dialog.selectContainer" width="80vw" append-to-body>
      <Container ref="container" @listContainerOrder="SelectContainerOrderIds"></Container>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitSelectForm">提交</el-button>
        <el-button @click="cancelSelect">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择港口" :visible.sync="dialog.selectPort" width="78vw" append-to-body>
      <port @onSingleSelectPort="onPortSelect"></port>
    </el-dialog>
    <el-dialog title="修改集装箱状态" :visible.sync="dialog.batchChange" width="20%" append-to-body>
      <el-row :gutter="10">
        <el-col :span="24">
          <el-select v-model="ChangeContainerType" clearable>
            <el-option
              v-for="dict in dict.type.jiayuhua_container_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-col>
      </el-row>
      <template #footer>
        <div style="display: flex; justify-content: center;">
          <span class="dialog-footer">
        <el-button type="primary" @click="commitModifiedStatus">
          提交
        </el-button>
      </span>
        </div>

      </template>
    </el-dialog>

  </div>
</template>

<script>
import {
  addContainer, delContainer, getContainer, listContainer, updateContainer,
  getContainerTemplate,
  updateContainerBatchStatus
} from "@/api/business/container";
import {delPoundContainerIds} from "@/api/business/pound";
import FeeEdit from "@/components/FeeEdit/index.vue";
import CalculateExpense from "@/components/CalculateExpense/index.vue";
import outboundOrder from "@/views/business/outbound_order/index.vue";
import StorageOrder from "@/views/business/storage_order/index.vue";
import User from "@/views/system/user/index.vue";
import port from "@/views/business/port/index.vue";
import {getNewDate, isNull, randomNum} from "@/utils/validate";
import log from "@/views/monitor/job/log.vue";


export default {
  name: "Container",
  components: {
    port,
    User,
    CalculateExpense, FeeEdit,
    StorageOrder,
    outboundOrder,
    SalesOrder: () => import("@/views/business/sales_order/index.vue"),
    purchaseOrder: () => import ("@/views/business/purchase_order"),
    Quality: () => import ("@/views/business/quality/index.vue"),
    product: () => import ("@/views/business/product/index.vue"),
    companyStorageOrder: () => import ("@/components/Company/company-storage-order.vue"),
    companyOutboundOrder: () => import ("@/components/Company/company-outbound-order.vue"),
    Transport: () => import ("@/views/business/transport/index.vue"),
    CompanySalesOrder: () => import ("@/components/Company/company-sales-order.vue"),
    headOfficeCompany: () => import("@/components/Company/headOfficeCompany.vue"),
    Pound: () => import ("@/views/business/pound/index.vue"),
    Container_exception: () => import ("@/views/business/container_exception/index.vue")
  },
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },

    targetNameDisplayStatus: {
      type: Boolean,
      default: false,
    },
    poundExceptionDisplayStatus: {
      type: Boolean,
      default: true,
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
    pageType: {
      type: String,
      default: ''
    },

    PurchasePrice: {
      type: Number,
      default: 0
    },

    ContainerData: Array,

  },
  dicts: ['jiayuhua_container_status', 'jiayuhua_reason_deduction', 'sys_yes_no', 'jiayuhua_pound_exception'],
  data() {
    return {
      dialog: {
        selectUser: false,
        selectProduct: false,
        selectOutboundOrder: false,
        selectSalesOrder: false,
        selectStorageOrder: false,
        selectTransport: false,
        selectContainer: false,
        selectPort: false,
        batchChange: false,
      },

      //质量组件状态显示
      qualityDisplayStatus: {
        ControlsButtonStatus: '0',
        AddButtonStatus: '0',
        ModifyButtonStatus: '0',
        QueryButtonStatus: '0',
      },


      //磅单组件状态显示
      poundDisplayStatus: {
        ControlsButtonStatus: '0',
        AddButtonStatus: '0',
        ModifyButtonStatus: '0',
        QueryButtonStatus: '0',
      },


      //集装箱异常状态显示
      ContainerExceptionStatus: {
        ControlsButtonStatus: '0',
        AddButtonStatus: '0',
        ModifyButtonStatus: '0',
        QueryButtonStatus: '0',
      },


      select: {
        input: false,
        query: false,
      },
      inputWidth: {width: '300px'},
      feeTemplate: null,
      defaultFeeInfoList: null,
      //选中的集装箱数据
      SelectContainerList: [],
      //采购单数据
      purchaseOrdersList: [],
      //入库单数据
      storageOrderList: [],
      //出库单数据
      outboundOrderList: [],
      //运输单数据
      TransportList: [],
      //销售订单数据
      salesOrdersList: [],
      //公司数据
      CompanyList: [],
      //质量数据
      qualityOrdersList: [],
      //磅单数据
      poundOrdersList: [],
      //批量修改状态
      ChangeContainerType: null,
      activeName: 'purchase',
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      //选中名称数据
      containerNos: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 集装箱表格数据
      containerList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      settlementPoundType: '10000',//结算磅类型
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        containerNo: null,
        containerId: null,
        containerType: null,
        productId: null,
        outboundOrderId: null,//出库单id
        outboundOrderName: null,
        salesOrderId: null,//销售订单id
        salesOrderName: null,
        storageOrderId: null,//	入库单id
        storageOrderName: null,
        transportOrderId: null,//运输id
        transportOrderName: null,
        sealNumber: null,//封号
        packingSupervisorId: null,//监装人id
        packingSupervisor: null,//监装人
        loadingSpotId: null,//装货地点id
        loadingSpot: null,//装货地点
        productName: null,
        productCount: null,
        productPurchasePrice: null,
        productSalesPrice: null,
        purchaseName: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        containerNo: [{required: true, message: "集装箱编号必填", trigger: 'blur'}],
        productCount: [{required: true, message: "商品数量必填", trigger: 'blur'}],
        containerType: [{required: true, message: "集装箱状态必填", trigger: 'change'}],
        productPurchasePrice: [{required: true, message: "商品采购价必填", trigger: 'blur'}],
        productName: [{required: true, message: "商品名称必填", trigger: 'change'}],
      }
    };
  },
  created() {
    this.getList();
    this.getTemplate();
  },
  watch: {
    ContainerData(val) {
      this.containerList = val
    },
    purchaseOrdersList: {

      handler(newVal, oldVal) {
        if (newVal.length >= 1) {
          this.form.purchaseName = newVal[0].purchaseOrderNo
          this.settlementPoundType = newVal[0].settlementPoundType
        }
      }

    },
    poundOrdersList: {
      handler(newVal) {
        let productCount = 0
        for (let i = 0; i < newVal.length; i++) {
          if (this.settlementPoundType === newVal[i].poundType) {
            productCount += newVal[i].poundWeight
          }
        }
        this.form.productCount = productCount
      }
    }

  },


  methods: {
    /** 查询集装箱列表 */
    getList() {
      if (this.originalPage === '1') {
        this.loading = true;
        listContainer(this.queryParams).then(response => {
          this.containerList = response.rows;
          this.total = response.total;
          this.loading = false;
        })
      } else {
        this.containerList = this.ContainerData
        this.loading = false
      }


    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
      this.dataReset()
    },
    // 表单重置
    reset() {
      this.form = {
        containerId: null,
        containerNo: null,
        productId: null,
        productName: null,
        productCount: null,
        containerType: null,
        productPurchasePrice: null,
        productSalesPrice: null,
        sealNumber: null,//封号
        packingSupervisorId: null,//监装人id
        packingSupervisor: null,//监装人
        loadingSpotId: null,//装货地点id
        loadingSpot: null,//装货地点
        purchaseDeduction: null,//	是否采购扣款
        purchaseDeductionReason: null,//	采购扣款原因
        salesDeduction: null,//是否销售扣款
        salesDeductionReason: null,//销售扣款原因
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        packageDate: null,
        arrivalDate: null,
        pickDate: null,
        purchaseName: null,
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
      this.ids = selection.map(item => item.containerId)
      this.containerNos = selection.map(item => item.containerNo)
      this.single = selection.length !== 1
      this.multiple = !selection.length

      this.$emit('listContainerOrder', selection)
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
      // this.restPoundStatus('0')
      // this.restContainerExceptionStatus('0')
      this.$nextTick(() => {
        this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
        this.$refs.CalculateExpenseRef.setSumFeeInfos(null);
        this.$refs.QualityRef.handleDeleteAllDetails();
        this.$refs.PoundRef.handleDeleteAllDetails()
        this.$refs.ContainerExceptionRef.handleDeleteAllDetails()
      })
      this.open = true;
      this.title = "添加集装箱";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const containerId = row.containerId || this.ids
      getContainer(containerId).then(response => {
        this.form = response.data;
        this.purchaseOrdersList = response.data.purchaseOrders
        this.storageOrderList = response.data.storageOrders
        this.outboundOrderList = response.data.outboundOrders
        this.TransportList = response.data.transports
        this.salesOrdersList = response.data.salesOrders
        this.$nextTick(() => {
          this.$refs.QualityRef.getContainerRelevance()
        })
        this.$nextTick(() => {
          this.$refs.PoundRef.getPoundRelevance()
        })
        this.$nextTick(() => {
          this.$refs.ContainerExceptionRef.getContainerExceptionRelevance()
        })
        if (JSON.parse(this.form.feeInfo) === null || JSON.parse(this.form.feeInfo).length === 0) {
          this.$nextTick(() => {
            this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
            this.$refs.CalculateExpenseRef.setSumFeeInfos(null);
          })
        } else {
          this.$nextTick(() => {
            this.$refs.feeInfo.setFeeInfoList(JSON.parse(this.form.feeInfo));
            this.$refs.CalculateExpenseRef.setSumFeeInfos(this.form.sumFeeInfos);
          })
        }
        this.open = true;
        this.title = "修改集装箱";
      });
    },

    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        let feeInfo = this.$refs.feeInfo.validationFeeInfoParameter()
        let receiveFeeinfo = this.$refs.receiveFeeinfoRef.validationFeeInfoParameter()
        if (feeInfo.success) {
          this.form.feeInfo = JSON.stringify(this.$refs.feeInfo.getFeeInfo());
        } else {
          return this.$modal.alertError('费用信息页签里' + feeInfo.msg)
        }
        if (receiveFeeinfo.success) {
          this.form.receiveFeeinfo = JSON.stringify(this.$refs.receiveFeeinfoRef.getFeeInfo());
        } else {
          return this.$modal.alertError('应收货款' + receiveFeeinfo.msg)
        }
        if (valid) {
          if (this.form.containerId != null) {
            updateContainer(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              this.dataReset()
            });
          } else {
            addContainer(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
              this.dataReset()
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const containerIds = row.containerId || this.ids;
      const containerNos = row.containerNo || this.containerNos
      console.log('containerIds', containerIds)
      this.$modal.confirm('是否确认删除集装箱名称为"' + containerNos + '"的数据项？').then(function () {
        delPoundContainerIds(containerIds)
        return delContainer(containerIds);
      }).then(() => {

        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/container/export', {
        ...this.queryParams
      }, `container_${new Date().getTime()}.xlsx`)
    },

    selectProductClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectProduct = true;
    },

    onProductSelect(row) {
      if (this.select.input) {
        this.form.productId = row.productId;
        this.form.productName = row.productName;
      }
      if (this.select.query) {
        this.queryParams.productId = row.productId;
        this.queryParams.productName = row.productName;
      }
      this.dialog.selectProduct = false;
      this.select.input = false;
      this.select.query = false;
    },
    handleClick(tab, event) {
    },

    SelectPurchaseList(data) {
      this.form.purchaseOrders = data
      this.purchaseOrdersList = data
    },

    SelectStorageOrderList(data) {
      this.form.storageOrders = data
    },
    SelectOutboundOrderList(data) {
      this.form.outboundOrders = data
    },

    SelectTransportList(data) {
      this.form.transports = data
    },
    SelectSalesOrderList(data) {

      this.form.salesOrders = data
    },

    SelectPoundOrdersListList(data) {
      this.poundOrdersList = data

    },

    /**清除选中的数据**/
    clearCheck() {
      this.$refs.multipleTable.clearSelection();
    },
    dataReset() {
      this.purchaseOrdersList = []
      this.storageOrderList = []
      this.outboundOrderList = []
      this.TransportList = []
      this.salesOrdersList = []
    },

    /** 获取费用模版 **/
    getTemplate() {
      getContainerTemplate().then(response => {
        this.feeTemplate = response.data
        this.defaultFeeInfoList = this.feeTemplate.feeInfoList;
      })
    },

    selectClick(type) {
      if (type === 'outbound') {
        this.dialog.selectOutboundOrder = true
      }
      if (type === 'sales') {
        this.dialog.selectSalesOrder = true;
      }
      if (type === 'storageOrder') {
        this.dialog.selectStorageOrder = true
      }
      if (type === 'transport') {
        this.dialog.selectTransport = true
      }
    },

    onOutboundOrderSelect(row) {
      this.queryParams.outboundOrderId = row.outboundOrderId;
      this.queryParams.outboundOrderName = row.outboundOrderNo;
      this.dialog.selectOutboundOrder = false;
    },
    onSalesOrderSelect(row) {

      this.queryParams.salesOrderId = row.salesOrderId;
      this.queryParams.salesOrderName = row.salesOrderNo;
      this.dialog.selectSalesOrder = false;
    },
    onStorageOrderSelect(row) {
      this.queryParams.storageOrderId = row.storageOrderId;
      this.queryParams.storageOrderName = row.storageOrderNo;
      this.dialog.selectStorageOrder = false;
    },

    onTransportSelect(row) {
      this.queryParams.transportOrderId = row.transportId;
      this.queryParams.transportOrderName = row.transportNo;
      this.dialog.selectTransport = false;
    },

    //移除选择的集装箱
    handleRemove(row) {
      let _that = this
      const containerIdIds = row.containerId || this.ids;
      _that.$modal.confirm('是否确认移除?').then(function () {
        _that.containerList = _that.containerList.filter(item => {
          return !containerIdIds.includes(item.containerId)
        })
        _that.$emit('selectContainerData', _that.containerList)
      }).then(() => {

        this.$modal.msgSuccess("移除成功");
      }).catch(() => {
      });
    },
    //添加目的港
    addDestinationPort(row) {
      this.dialog.selectPort = true
    },


    handleSelectAdd() {
      this.dialog.selectContainer = true
    },

    //提交选中的集装箱数据
    submitSelectForm() {
      let map = new Map()
      this.containerList = this.containerList.concat(this.SelectContainerList).filter(item => !map.has(item.containerId) && map.set(item.containerId, 1))
      this.$emit('selectContainerData', this.containerList)
      this.$refs['container'].clearCheck()
      this.dialog.selectContainer = false
    },
    cancelSelect() {
      this.$refs['container'].clearCheck()
      this.dialog.selectContainer = false
    },

    //获取子组件返回的集装箱数据
    SelectContainerOrderIds(data) {
      this.SelectContainerList = data
    },
    onUserSelect(row) {
      if (this.select.input) {
        this.form.packingSupervisorId = row.userId;
        this.form.packingSupervisor = row.userName;
      }
      if (this.select.query) {
        this.queryParams.packingSupervisorId = row.userId;
        this.queryParams.packingSupervisor = row.userName;
      }
      this.dialog.selectUser = false;
      this.select.input = false;
      this.select.query = false;
    },
    onPortSelect(row) {
      let _that = this
      const containerIdIds = this.ids;
      let filterArr = this.containerList.filter(item => {
        return containerIdIds.includes(item.containerId)
      })
      filterArr.forEach(item => {
        item.targetName = row.companyName
        item.targetId = row.companyId
      })

      this.dialog.selectPort = false
      this.clearCheck()
      _that.$emit('selectContainerData', this.containerList)

    },
    selectUserClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectUser = true;
    },

    //生成随机集装箱编号
    generateNumber() {
      let NowDate = getNewDate()
      let num = randomNum(1, 1000001)
      this.form.containerNo = 'SEKU' + num + NowDate
    },
    handleCommand(command) {
      if (command === 'toLeadInto') {
        // console.log('导入')
      } else {
        if (this.ids.length === 0) {
          this.$message.error('请选择相关集装箱')
        } else if (command === 'batchChangeStatus' && this.ids.length !== 0) {
          this.dialog.batchChange = true
          this.ChangeContainerType = null
        }
      }

    },

    commitModifiedStatus() {
      let data = {
        'ids': this.ids,
        'status': this.ChangeContainerType
      }
      updateContainerBatchStatus(data).then(response => {
        this.$modal.msgSuccess("修改成功");
        this.dialog.batchChange = false;
        this.getList();
      });
    }


  }
};
</script>
