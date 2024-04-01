<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small">
      <el-form-item label="采购单号" prop="purchaseOrderNo">
        <el-input
          v-model="queryParams.purchaseOrderNo"
          clearable
          placeholder="请输入采购单号"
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
      <el-form-item label="供应商名称" prop="supplierName">
        <div @click="selectSupplierClick('1')">
          <el-input
            v-model="queryParams.supplierName"
            placeholder="请输入商品名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>

        <!--        <el-input-->
        <!--          v-model="queryParams.supplierName"-->
        <!--          clearable-->
        <!--          placeholder="请输入供应商名称"-->
        <!--          @keyup.enter.native="handleQuery"-->
        <!--        />-->
      </el-form-item>
      <el-form-item label="商品ID" prop="productId" v-show="false">
        <el-input
          v-model="queryParams.productId"
          clearable
          placeholder="请输入商品ID"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!--      <el-form-item label="商品采购价" prop="productPrice">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.productPrice"-->
      <!--          clearable-->
      <!--          placeholder="请输入商品采购价"-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <el-form-item label="商品名称" prop="productName">
        <div @click="selectProductClick('1')">
          <el-input
            v-model="queryParams.productName"
            placeholder="请输入商品名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>

      </el-form-item>
      <el-form-item label="商品产地" prop="productLocation">
        <el-input
          v-model="queryParams.productLocation"
          clearable
          placeholder="请输入商品产地"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品生产日期" prop="productDate">
        <el-date-picker v-model="queryParams.productDate"
                        clearable
                        placeholder="请选择商品生产日期"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="吹风" prop="airDry">
        <el-select v-model="queryParams.airDry" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
        <!--        <el-input-->
        <!--          v-model="queryParams.airDry"-->
        <!--          clearable-->
        <!--          placeholder="请输入吹风: 0-否;1-是"-->
        <!--          @keyup.enter.native="handleQuery"-->
        <!--        />-->
      </el-form-item>
      <el-form-item label="过筛" prop="filterPass">
        <el-select v-model="queryParams.filterPass" clearable>
          <el-option
            v-for="dict in dict.type.sys_yes_no"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="签约时间" prop="signDate">
        <el-date-picker v-model="queryParams.signDate"
                        clearable
                        placeholder="请选择签约时间"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="交货时间" prop="deliveryDate">
        <el-date-picker v-model="queryParams.deliveryDate"
                        clearable
                        placeholder="请选择交货时间"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="开票时间" prop="billDate">
        <el-date-picker v-model="queryParams.billDate"
                        clearable
                        placeholder="请选择开票时间"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="付款时间" prop="paymentDate">
        <el-date-picker v-model="queryParams.paymentDate"
                        clearable
                        placeholder="请选择付款时间"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="结算时间" prop="settleDate">
        <el-date-picker v-model="queryParams.settleDate"
                        clearable
                        placeholder="请选择结算时间"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="供应商出库时间" prop="supplierOutboundDate">
        <el-date-picker v-model="queryParams.supplierOutboundDate"
                        clearable
                        placeholder="请选择供应商出库时间"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="我司入库时间" prop="storageDate">
        <el-date-picker v-model="queryParams.storageDate"
                        clearable
                        placeholder="请选择我司入库时间"
                        type="date"
                        value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="不符合质量标准扣费" prop="deduction">
        <el-input
          v-model="queryParams.deduction"
          clearable
          placeholder="请输入不符合质量标准扣费"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="评分信息" prop="rankInfo">
        <el-input
          v-model="queryParams.rankInfo"
          clearable
          placeholder="请输入评分信息"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="评价人ID" prop="rankPersonId">
        <el-input
          v-model="queryParams.rankPersonId"
          clearable
          placeholder="请输入评价人ID"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="评价人名称" prop="rankPersonName">
        <el-input
          v-model="queryParams.rankPersonName"
          clearable
          placeholder="请输入评价人名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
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

    <el-table ref="multipleTable" v-loading="loading" :data="purchase_orderList"
              @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="采购单ID" prop="purchaseOrderId" width="220px"/>
      <el-table-column align="center" label="采购单号" prop="purchaseOrderNo" width="220px"/>
      <el-table-column align="center" label="交付类型" prop="deliveryType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_purchase_order_delivery_type"
                    :value="scope.row.deliveryType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="采购费用信息" prop="purchaseFee" width="220px"/>
      <el-table-column align="center" label="供应商ID" prop="supplierId"/>
      <el-table-column align="center" label="供应商名称" prop="supplierName" width="220px"/>
      <el-table-column align="center" label="商品ID" prop="productId"/>
      <!--      <el-table-column align="center" label="商品采购价" prop="productPrice"/>-->
      <el-table-column align="center" label="商品名称" prop="productName"/>
      <el-table-column align="center" label="商品产地" prop="productLocation"/>
      <el-table-column align="center" label="商品生产日期" prop="productDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.productDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="吹风" prop="airDry">
        <template v-slot="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.airDry"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="过筛" prop="filterPass">
        <template v-slot="scope">
          <dict-tag :options="dict.type.sys_yes_no" :value="scope.row.filterPass"/>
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
      <el-table-column align="center" label="开票时间" prop="billDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.billDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="付款时间" prop="paymentDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.paymentDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="结算时间" prop="settleDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.settleDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="供应商出库时间" prop="supplierOutboundDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.supplierOutboundDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="我司入库时间" prop="storageDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="不符合质量标准扣费" prop="deduction" width="220px"/>
      <el-table-column align="center" label="评分信息" prop="rankInfo"/>
      <el-table-column align="center" label="评价人ID" prop="rankPersonId"/>
      <el-table-column align="center" label="评价人名称" prop="rankPersonName" width="220"/>
      <!--      <el-table-column align="center" label="费用信息" prop="feeInfo"/>-->
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" width="320px"
                       v-if="!singleSelect">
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
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="采购单号" prop="purchaseOrderNo">
              <el-input v-model="form.purchaseOrderNo" placeholder="请输入采购单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="采购费用信息" prop="purchaseFee">
              <el-input v-model="form.purchaseFee" placeholder="请输入内容" type="textarea"/>
            </el-form-item>
          </el-col>
          <!--          <el-col :span="6">-->
          <!--            <el-form-item label="供应商ID" prop="supplierId">-->
          <!--              <el-input v-model="form.supplierId" placeholder="请输入供应商ID"/>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <el-col :span="6">
            <el-form-item label="供应商名称" prop="supplierName">
              <div @click="selectSupplierClick('0')" style="width: 200px">
                <el-input
                  v-model="form.supplierName"
                  placeholder="请输入商品名称"
                  clearable
                  readonly
                  @keyup.enter.native="handleQuery"
                />
              </div>
            </el-form-item>
          </el-col>
          <!--          <el-col :span="6">-->
          <!--            <el-form-item label="商品ID" prop="productId">-->
          <!--              <el-input v-model="form.productId" placeholder="请输入商品ID"/>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <!--          <el-col :span="6">-->
          <!--            <el-form-item label="商品采购价" prop="productPrice">-->
          <!--              <el-input v-model="form.productPrice" placeholder="请输入商品采购价"/>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <el-col :span="6">
            <el-form-item label="商品名称" prop="productName">
              <div @click="selectProductClick('0')" style="width: 200px">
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
            <el-form-item label="商品产地" prop="productLocation">
              <el-input v-model="form.productLocation" placeholder="请输入商品产地"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品生产日期" prop="productDate">
              <el-date-picker v-model="form.productDate"
                              clearable
                              placeholder="请选择商品生产日期"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="交付类型">
              <el-select v-model="form.deliveryType" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_purchase_order_delivery_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="吹风" prop="airDry">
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
          <el-col :span="6">
            <el-form-item label="过筛" prop="filterPass">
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
            <el-form-item label="开票时间" prop="billDate">
              <el-date-picker v-model="form.billDate"
                              clearable
                              placeholder="请选择开票时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="付款时间" prop="paymentDate">
              <el-date-picker v-model="form.paymentDate"
                              clearable
                              placeholder="请选择付款时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="结算时间" prop="settleDate">
              <el-date-picker v-model="form.settleDate"
                              clearable
                              placeholder="请选择结算时间"
                              type="date"
                              value-format="yyyy-MM-dd">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="供应商出库时间" prop="supplierOutboundDate">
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
            <el-form-item label="不符合质量标准扣费" prop="deduction">
              <el-input v-model="form.deduction" placeholder="请输入不符合质量标准扣费"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="评分信息" prop="rankInfo">
              <el-input v-model="form.rankInfo" placeholder="请输入评分信息"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="评价人ID" prop="rankPersonId">
              <el-input v-model="form.rankPersonId" placeholder="请输入评价人ID"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="评价人名称" prop="rankPersonName">
              <el-input v-model="form.rankPersonName" placeholder="请输入评价人名称"/>
            </el-form-item>
          </el-col>
          <!--          <el-col :span="24">-->
          <!--            <el-form-item label="费用信息" prop="feeInfo">-->
          <!--              <el-input v-model="form.feeInfo" placeholder="请输入内容" type="textarea"/>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
        </el-row>
        <template>
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="集装箱" name="Quality">
              <companyContainer
                :AddButtonStatus="'1'"
                :ContainerData='containerList'
                @selectContainerData='SelectContainerList'
              ></companyContainer>
            </el-tab-pane>

            <el-tab-pane label="融资协议" name="financeAgreement">
              <companyFinanceAgreement
                :FinanceAgreementData='financeAgreementList'
                :ControlsButtonStatus="'0'"
                @selectFinanceAgreementData='SelectFinanceAgreementList'
              ></companyFinanceAgreement>
            </el-tab-pane>
            <el-tab-pane label="费用信息" name="sumFeeInfos">
              <fee-edit ref="feeInfo" :fee-template="feeTemplate"/>
            </el-tab-pane>
            <el-tab-pane label="费用统计">
              <el-descriptions :column="3" border>
                <template v-for="(item, index) in form.sumFeeInfos">
                  <el-descriptions-item label="费用名称">
                    {{item.feeName}}
                  </el-descriptions-item>
                  <el-descriptions-item label="结算单位">
                    {{item.originName}}
                  </el-descriptions-item>
                  <el-descriptions-item label="费用">
                    {{item.value}}
                  </el-descriptions-item>
                </template>
              </el-descriptions>
            </el-tab-pane>
            <el-tab-pane label="评分">
              <el-row :gutter="20">
                <el-col :span="12">
                  条目名称:
                  <el-rate/>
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


import product from "@/views/business/product/index.vue"
import Company from "@/components/Company/index.vue";
import companyContainer from "@/components/Company/company-container.vue";
import FeeEdit from "@/components/FeeEdit/index.vue";
import companyFinanceAgreement from "@/components/Company/company-finance-agreement.vue";
import CalculateExpense from "@/components/CalculateExpense/index.vue";

export default {
  name: "Purchase_order",
  components: {CalculateExpense, Company, product, companyContainer, companyFinanceAgreement, FeeEdit},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  dicts: ['sys_yes_no', 'jiayuhua_purchase_order_delivery_type'],
  data() {
    return {
      dialog: {
        selectProduct: false,
        selectSupplier: false,
      },
      select: {
        input: false,
        query: false,
      },

      feeTemplate: null,
      defaultFeeInfoList: null,
      //采购单数据
      PurchaseOrderList: [],
      //集装箱数据
      containerList: [],
      //融资协议数据
      financeAgreementList: [],


      activeName: 'Quality',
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
        deduction: null,
        rankInfo: null,
        rankPersonId: null,
        rankPersonName: null,
        feeInfo: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
    this.getTemplate()
  },
  methods: {
    /** 查询采购单列表 */
    getList() {
      this.loading = true;
      listPurchase_order(this.queryParams).then(response => {
        this.purchase_orderList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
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
        updateTime: null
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
      this.open = true;
      this.title = "添加采购单";
      this.$nextTick(() => {
        this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const purchaseOrderId = row.purchaseOrderId || this.ids
      getPurchase_order(purchaseOrderId).then(response => {
        this.form = response.data;
        console.log('采购单数据', response.data)
        this.containerList = response.data.containers
        this.financeAgreementList = response.data.financeAgreements


        console.log('this.form.feeDetail', this.form.feeInfo)
        if (this.form.feeInfo === null) {
          this.$nextTick(() => {
            this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
          })
        } else {
          this.$nextTick(() => {
            console.log('JSON', JSON.parse(this.form.feeInfo))
            this.$refs.feeInfo.setFeeInfoList(JSON.parse(this.form.feeInfo));
          })
        }
        this.open = true;
        this.title = "修改采购单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.feeInfo = JSON.stringify(this.$refs.feeInfo.getFeeInfo());
          console.log('feeInfo', this.$refs.feeInfo.getFeeInfo())
          if (this.form.purchaseOrderId != null) {
            updatePurchase_order(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              this.dataReset()
            });
          } else {
            addPurchase_order(this.form).then(response => {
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
      // console.log(row)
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

    onSupplierSelect(row) {
      //console.log(row)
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
    },

    SelectFinanceAgreementList(data) {
      this.form.financeAgreements = data
    },

    handleClick(tab, event) {
      //console.log(tab, event);
    },

    dataReset() {
      this.containerList = []
      this.financeAgreementList = []

    },

    /** 获取费用模版 **/
    getTemplate() {
      getPurchaseOrderTemplate().then(response => {
        this.feeTemplate = response.data
        console.log('费用模板', response.data)
        this.defaultFeeInfoList = this.feeTemplate.feeInfoList;
      })
    },

  }
};
</script>
