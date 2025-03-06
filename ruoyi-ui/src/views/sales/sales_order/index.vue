<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="销售单号" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入销售单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售日期">
                    <el-date-picker
                        v-model="dateRangeSalesDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="客户编号" prop="customerId">
                    <el-input
                        v-model="queryParams.customerId"
                        placeholder="请输入客户编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="客户名称" prop="customerName">
                    <el-input
                        v-model="queryParams.customerName"
                        placeholder="请输入客户名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品编号" prop="productId">
                    <el-input
                        v-model="queryParams.productId"
                        placeholder="请输入商品编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品名称" prop="productName">
                    <el-input
                        v-model="queryParams.productName"
                        placeholder="请输入商品名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="计量单位" prop="valuateUnit">
                    <el-input
                        v-model="queryParams.valuateUnit"
                        placeholder="请输入计量单位"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="箱数" prop="containerCount">
                    <el-input
                        v-model="queryParams.containerCount"
                        placeholder="请输入箱数"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="合同数量" prop="contractCount">
                    <el-input
                        v-model="queryParams.contractCount"
                        placeholder="请输入合同数量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="合同单价" prop="contractUnitPrice">
                    <el-input
                        v-model="queryParams.contractUnitPrice"
                        placeholder="请输入合同单价"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="总金额" prop="totalAmount">
                    <el-input
                        v-model="queryParams.totalAmount"
                        placeholder="请输入总金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="不含税金额" prop="outTaxAmount">
                    <el-input
                        v-model="queryParams.outTaxAmount"
                        placeholder="请输入不含税金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="税额" prop="taxAmount">
                    <el-input
                        v-model="queryParams.taxAmount"
                        placeholder="请输入税额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="合同交货日期">
                    <el-date-picker
                        v-model="dateRangeContractDeliveryDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="结算方式" prop="settleMethod">
                    <el-input
                        v-model="queryParams.settleMethod"
                        placeholder="请输入结算方式"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="预付款利息" prop="prePayInterest">
                    <el-input
                        v-model="queryParams.prePayInterest"
                        placeholder="请输入预付款利息"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="预付款质量扣除" prop="preQualityDeduce">
                    <el-input
                        v-model="queryParams.preQualityDeduce"
                        placeholder="请输入预付款质量扣除"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="付款天数" prop="payDays">
                    <el-input
                        v-model="queryParams.payDays"
                        placeholder="请输入付款天数"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="商品执行数量" prop="executeCount">
                    <el-input
                        v-model="queryParams.executeCount"
                        placeholder="请输入商品执行数量"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售结算重量合计" prop="salesPoundSum">
                    <el-input
                        v-model="queryParams.salesPoundSum"
                        placeholder="请输入销售结算重量合计"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="运费" prop="transportFee">
                    <el-input
                        v-model="queryParams.transportFee"
                        placeholder="请输入运费"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="折算运费" prop="discountTransportFee">
                    <el-input
                        v-model="queryParams.discountTransportFee"
                        placeholder="请输入折算运费"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="码头价" prop="portFee">
                    <el-input
                        v-model="queryParams.portFee"
                        placeholder="请输入码头价"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="实际码头价" prop="actualPortFee">
                    <el-input
                        v-model="queryParams.actualPortFee"
                        placeholder="请输入实际码头价"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="预水分差" prop="preMoisture">
                    <el-input
                        v-model="queryParams.preMoisture"
                        placeholder="请输入预水分差"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="预毒素差" prop="preVomit">
                    <el-input
                        v-model="queryParams.preVomit"
                        placeholder="请输入预毒素差"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="预损耗" prop="preLoss">
                    <el-input
                        v-model="queryParams.preLoss"
                        placeholder="请输入预损耗"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="负责人编号" prop="chargerId">
                    <el-input
                        v-model="queryParams.chargerId"
                        placeholder="请输入负责人编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="负责人名称" prop="chargerName">
                    <el-input
                        v-model="queryParams.chargerName"
                        placeholder="请输入负责人名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售货款金额" prop="salesProductAmount">
                    <el-input
                        v-model="queryParams.salesProductAmount"
                        placeholder="请输入销售货款金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="总扣款金额" prop="totalDeduceAmount">
                    <el-input
                        v-model="queryParams.totalDeduceAmount"
                        placeholder="请输入总扣款金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="应收款金额" prop="receiveAmount">
                    <el-input
                        v-model="queryParams.receiveAmount"
                        placeholder="请输入应收款金额"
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
            v-hasPermi="['sales:sales_order:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="success"
            plain
            icon="el-icon-edit"
            size="mini"
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['sales:sales_order:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="danger"
            plain
            icon="el-icon-delete"
            size="mini"
            :disabled="multiple"
            @click="handleDelete"
            v-hasPermi="['sales:sales_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['sales:sales_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sales_orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="销售单号" align="center" prop="code" />
              <el-table-column label="销售日期" align="center" prop="salesDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.salesDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="客户编号" align="center" prop="customerId" />
              <el-table-column label="客户名称" align="center" prop="customerName" />
              <el-table-column label="商品编号" align="center" prop="productId" />
              <el-table-column label="商品名称" align="center" prop="productName" />
              <el-table-column label="计量单位" align="center" prop="valuateUnit" />
              <el-table-column label="箱数" align="center" prop="containerCount" />
              <el-table-column label="合同数量" align="center" prop="contractCount" />
              <el-table-column label="合同单价" align="center" prop="contractUnitPrice" />
              <el-table-column label="总金额" align="center" prop="totalAmount" />
              <el-table-column label="不含税金额" align="center" prop="outTaxAmount" />
              <el-table-column label="税额" align="center" prop="taxAmount" />
              <el-table-column label="合同交货日期" align="center" prop="contractDeliveryDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.contractDeliveryDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="附件" align="center" prop="appendix" />
              <el-table-column label="结算方式" align="center" prop="settleMethod" />
              <el-table-column label="预付款利息" align="center" prop="prePayInterest" />
              <el-table-column label="预付款质量扣除" align="center" prop="preQualityDeduce" />
              <el-table-column label="付款天数" align="center" prop="payDays" />
              <el-table-column label="商品执行数量" align="center" prop="executeCount" />
              <el-table-column label="销售结算重量合计" align="center" prop="salesPoundSum" />
              <el-table-column label="运费" align="center" prop="transportFee" />
              <el-table-column label="折算运费" align="center" prop="discountTransportFee" />
              <el-table-column label="码头价" align="center" prop="portFee" />
              <el-table-column label="实际码头价" align="center" prop="actualPortFee" />
              <el-table-column label="预水分差" align="center" prop="preMoisture" />
              <el-table-column label="预毒素差" align="center" prop="preVomit" />
              <el-table-column label="预损耗" align="center" prop="preLoss" />
              <el-table-column label="负责人编号" align="center" prop="chargerId" />
              <el-table-column label="负责人名称" align="center" prop="chargerName" />
              <el-table-column label="执行状态" align="center" prop="executeStatus" />
              <el-table-column label="销售货款金额" align="center" prop="salesProductAmount" />
              <el-table-column label="总扣款金额" align="center" prop="totalDeduceAmount" />
              <el-table-column label="应收款金额" align="center" prop="receiveAmount" />
              <el-table-column label="对账状态" align="center" prop="reconciliationStatus" />
              <el-table-column label="开票状态" align="center" prop="billStatus" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['sales:sales_order:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['sales:sales_order:remove']"
          >删除</el-button>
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

    <!-- 添加或修改销售单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="销售单号" prop="code">
                              <el-input v-model="form.code" placeholder="请输入销售单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售日期" prop="salesDate">
                              <el-date-picker clearable
                                              v-model="form.salesDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择销售日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户编号" prop="customerId">
                              <el-input v-model="form.customerId" placeholder="请输入客户编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户名称" prop="customerName">
                              <el-input v-model="form.customerName" placeholder="请输入客户名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品编号" prop="productId">
                              <el-input v-model="form.productId" placeholder="请输入商品编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品名称" prop="productName">
                              <el-input v-model="form.productName" placeholder="请输入商品名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="计量单位" prop="valuateUnit">
                              <el-input v-model="form.valuateUnit" placeholder="请输入计量单位" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="箱数" prop="containerCount">
                              <el-input v-model="form.containerCount" placeholder="请输入箱数" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="合同数量" prop="contractCount">
                              <el-input v-model="form.contractCount" placeholder="请输入合同数量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="合同单价" prop="contractUnitPrice">
                              <el-input v-model="form.contractUnitPrice" placeholder="请输入合同单价" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="总金额" prop="totalAmount">
                              <el-input v-model="form.totalAmount" placeholder="请输入总金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="不含税金额" prop="outTaxAmount">
                              <el-input v-model="form.outTaxAmount" placeholder="请输入不含税金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="税额" prop="taxAmount">
                              <el-input v-model="form.taxAmount" placeholder="请输入税额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="合同交货日期" prop="contractDeliveryDate">
                              <el-date-picker clearable
                                              v-model="form.contractDeliveryDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择合同交货日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="附件" prop="appendix">
                              <file-upload v-model="form.appendix"/>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="结算方式" prop="settleMethod">
                              <el-input v-model="form.settleMethod" placeholder="请输入结算方式" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="预付款利息" prop="prePayInterest">
                              <el-input v-model="form.prePayInterest" placeholder="请输入预付款利息" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="预付款质量扣除" prop="preQualityDeduce">
                              <el-input v-model="form.preQualityDeduce" placeholder="请输入预付款质量扣除" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款天数" prop="payDays">
                              <el-input v-model="form.payDays" placeholder="请输入付款天数" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="商品执行数量" prop="executeCount">
                              <el-input v-model="form.executeCount" placeholder="请输入商品执行数量" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售结算重量合计" prop="salesPoundSum">
                              <el-input v-model="form.salesPoundSum" placeholder="请输入销售结算重量合计" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="运费" prop="transportFee">
                              <el-input v-model="form.transportFee" placeholder="请输入运费" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="折算运费" prop="discountTransportFee">
                              <el-input v-model="form.discountTransportFee" placeholder="请输入折算运费" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="码头价" prop="portFee">
                              <el-input v-model="form.portFee" placeholder="请输入码头价" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="实际码头价" prop="actualPortFee">
                              <el-input v-model="form.actualPortFee" placeholder="请输入实际码头价" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="预水分差" prop="preMoisture">
                              <el-input v-model="form.preMoisture" placeholder="请输入预水分差" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="预毒素差" prop="preVomit">
                              <el-input v-model="form.preVomit" placeholder="请输入预毒素差" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="预损耗" prop="preLoss">
                              <el-input v-model="form.preLoss" placeholder="请输入预损耗" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="负责人编号" prop="chargerId">
                              <el-input v-model="form.chargerId" placeholder="请输入负责人编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="负责人名称" prop="chargerName">
                              <el-input v-model="form.chargerName" placeholder="请输入负责人名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售货款金额" prop="salesProductAmount">
                              <el-input v-model="form.salesProductAmount" placeholder="请输入销售货款金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="总扣款金额" prop="totalDeduceAmount">
                              <el-input v-model="form.totalDeduceAmount" placeholder="请输入总扣款金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="应收款金额" prop="receiveAmount">
                              <el-input v-model="form.receiveAmount" placeholder="请输入应收款金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="备注" prop="remark">
                              <el-input v-model="form.remark" placeholder="请输入备注" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="删除标志" prop="delFlag">
                              <el-input v-model="form.delFlag" placeholder="请输入删除标志" />
                            </el-form-item>
                          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  import { listSales_order, getSales_order, delSales_order, addSales_order, updateSales_order } from "@/api/sales/sales_order";

  export default {
    name: "Sales_order",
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
        // 非单个禁用
        single: true,
        // 非多个禁用
        multiple: true,
        // 显示搜索条件
        showSearch: true,
        // 总条数
        total: 0,
        // 销售单表格数据
        sales_orderList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeSalesDate: [],
        // 删除标志时间范围
        dateRangeContractDeliveryDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        salesDate: null,
                        customerId: null,
                        customerName: null,
                        productId: null,
                        productName: null,
                        valuateUnit: null,
                        containerCount: null,
                        contractCount: null,
                        contractUnitPrice: null,
                        totalAmount: null,
                        outTaxAmount: null,
                        taxAmount: null,
                        contractDeliveryDate: null,
                        appendix: null,
                        settleMethod: null,
                        prePayInterest: null,
                        preQualityDeduce: null,
                        payDays: null,
                        executeCount: null,
                        salesPoundSum: null,
                        transportFee: null,
                        discountTransportFee: null,
                        portFee: null,
                        actualPortFee: null,
                        preMoisture: null,
                        preVomit: null,
                        preLoss: null,
                        chargerId: null,
                        chargerName: null,
                        executeStatus: null,
                        salesProductAmount: null,
                        totalDeduceAmount: null,
                        receiveAmount: null,
                        reconciliationStatus: null,
                        billStatus: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询销售单列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeSalesDate && '' != this.dateRangeSalesDate) {
          this.queryParams.params["beginSalesDate"] = this.dateRangeSalesDate[0];
          this.queryParams.params["endSalesDate"] = this.dateRangeSalesDate[1];
        }
        if (null != this.dateRangeContractDeliveryDate && '' != this.dateRangeContractDeliveryDate) {
          this.queryParams.params["beginContractDeliveryDate"] = this.dateRangeContractDeliveryDate[0];
          this.queryParams.params["endContractDeliveryDate"] = this.dateRangeContractDeliveryDate[1];
        }
        listSales_order(this.queryParams).then(response => {
          this.sales_orderList = response.rows;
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
                        code: null,
                        salesDate: null,
                        customerId: null,
                        customerName: null,
                        productId: null,
                        productName: null,
                        valuateUnit: null,
                        containerCount: null,
                        contractCount: null,
                        contractUnitPrice: null,
                        totalAmount: null,
                        outTaxAmount: null,
                        taxAmount: null,
                        contractDeliveryDate: null,
                        appendix: null,
                        settleMethod: null,
                        prePayInterest: null,
                        preQualityDeduce: null,
                        payDays: null,
                        executeCount: null,
                        salesPoundSum: null,
                        transportFee: null,
                        discountTransportFee: null,
                        portFee: null,
                        actualPortFee: null,
                        preMoisture: null,
                        preVomit: null,
                        preLoss: null,
                        chargerId: null,
                        chargerName: null,
                        executeStatus: null,
                        salesProductAmount: null,
                        totalDeduceAmount: null,
                        receiveAmount: null,
                        reconciliationStatus: null,
                        billStatus: null,
                        remark: null,
                        delFlag: null,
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
        this.dateRangeSalesDate = [];
        this.dateRangeContractDeliveryDate = [];
        this.resetForm("queryForm");
        this.handleQuery();
      },
      // 多选框选中数据
      handleSelectionChange(selection) {
        this.selection = selection;
        this.ids = selection.map(item => item.id)
        this.single = selection.length!==1
        this.multiple = !selection.length
      },
      onRowClick(row){
        if (!this.singleSelect) {
          return;
        }
        this.$emit('onSingleSelect',row)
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
        this.title = "添加销售单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getSales_order(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改销售单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateSales_order(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addSales_order(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除销售单编号为"' + ids + '"的数据项？').then(function() {
          return delSales_order(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('sales/sales_order/export', {
      ...this.queryParams
    }, `sales_order_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
