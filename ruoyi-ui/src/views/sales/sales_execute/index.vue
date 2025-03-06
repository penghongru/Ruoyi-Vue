<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="销售单编号" prop="salesOrderId">
                    <el-input
                        v-model="queryParams.salesOrderId"
                        placeholder="请输入销售单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售单号" prop="salesOrderCode">
                    <el-input
                        v-model="queryParams.salesOrderCode"
                        placeholder="请输入销售单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="箱号" prop="containerCode">
                    <el-input
                        v-model="queryParams.containerCode"
                        placeholder="请输入箱号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="南方出库单号" prop="southOutboundCode">
                    <el-input
                        v-model="queryParams.southOutboundCode"
                        placeholder="请输入南方出库单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="船名航次" prop="voyageCode">
                    <el-input
                        v-model="queryParams.voyageCode"
                        placeholder="请输入船名航次"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="目的港编号" prop="targetPortId">
                    <el-input
                        v-model="queryParams.targetPortId"
                        placeholder="请输入目的港编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="目的港名称" prop="targetPortName">
                    <el-input
                        v-model="queryParams.targetPortName"
                        placeholder="请输入目的港名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="运单号" prop="seaTransportCode">
                    <el-input
                        v-model="queryParams.seaTransportCode"
                        placeholder="请输入运单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="供货人" prop="supplierName">
                    <el-input
                        v-model="queryParams.supplierName"
                        placeholder="请输入供货人"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="采购单号" prop="purchaseOrderCode">
                    <el-input
                        v-model="queryParams.purchaseOrderCode"
                        placeholder="请输入采购单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="监装人" prop="installSupervisor">
                    <el-input
                        v-model="queryParams.installSupervisor"
                        placeholder="请输入监装人"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="北方港磅" prop="northPortPound">
                    <el-input
                        v-model="queryParams.northPortPound"
                        placeholder="请输入北方港磅"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="到达目的港日期">
                    <el-date-picker
                        v-model="dateRangeArriveTargetDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="交货日期">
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
                  <el-form-item label="箱数" prop="containerCount">
                    <el-input
                        v-model="queryParams.containerCount"
                        placeholder="请输入箱数"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="车数" prop="carCount">
                    <el-input
                        v-model="queryParams.carCount"
                        placeholder="请输入车数"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="客户磅" prop="customerPound">
                    <el-input
                        v-model="queryParams.customerPound"
                        placeholder="请输入客户磅"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="南方港/库磅" prop="southPound">
                    <el-input
                        v-model="queryParams.southPound"
                        placeholder="请输入南方港/库磅"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售结算磅" prop="salesSettlePound">
                    <el-input
                        v-model="queryParams.salesSettlePound"
                        placeholder="请输入销售结算磅"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售单价" prop="salesUnitPrice">
                    <el-input
                        v-model="queryParams.salesUnitPrice"
                        placeholder="请输入销售单价"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售金额" prop="totalSalesAmount">
                    <el-input
                        v-model="queryParams.totalSalesAmount"
                        placeholder="请输入销售金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="扣款金额" prop="deductAmount">
                    <el-input
                        v-model="queryParams.deductAmount"
                        placeholder="请输入扣款金额"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="损耗" prop="lossCount">
                    <el-input
                        v-model="queryParams.lossCount"
                        placeholder="请输入损耗"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="损耗百分比" prop="lossPercent">
                    <el-input
                        v-model="queryParams.lossPercent"
                        placeholder="请输入损耗百分比"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="损耗描述" prop="lossDesc">
                    <el-input
                        v-model="queryParams.lossDesc"
                        placeholder="请输入损耗描述"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="异常描述" prop="errorDesc">
                    <el-input
                        v-model="queryParams.errorDesc"
                        placeholder="请输入异常描述"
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
            v-hasPermi="['sales:sales_execute:add']"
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
            v-hasPermi="['sales:sales_execute:edit']"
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
            v-hasPermi="['sales:sales_execute:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['sales:sales_execute:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sales_executeList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="销售单编号" align="center" prop="salesOrderId" />
              <el-table-column label="销售单号" align="center" prop="salesOrderCode" />
              <el-table-column label="箱号" align="center" prop="containerCode" />
              <el-table-column label="南方出库单号" align="center" prop="southOutboundCode" />
              <el-table-column label="船名航次" align="center" prop="voyageCode" />
              <el-table-column label="目的港编号" align="center" prop="targetPortId" />
              <el-table-column label="目的港名称" align="center" prop="targetPortName" />
              <el-table-column label="运单号" align="center" prop="seaTransportCode" />
              <el-table-column label="供货人" align="center" prop="supplierName" />
              <el-table-column label="采购单号" align="center" prop="purchaseOrderCode" />
              <el-table-column label="监装人" align="center" prop="installSupervisor" />
              <el-table-column label="北方港磅" align="center" prop="northPortPound" />
              <el-table-column label="到达目的港日期" align="center" prop="arriveTargetDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.arriveTargetDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="交货日期" align="center" prop="deliveryDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="箱数" align="center" prop="containerCount" />
              <el-table-column label="车数" align="center" prop="carCount" />
              <el-table-column label="客户磅" align="center" prop="customerPound" />
              <el-table-column label="南方港/库磅" align="center" prop="southPound" />
              <el-table-column label="销售结算磅" align="center" prop="salesSettlePound" />
              <el-table-column label="销售单价" align="center" prop="salesUnitPrice" />
              <el-table-column label="销售金额" align="center" prop="totalSalesAmount" />
              <el-table-column label="扣款金额" align="center" prop="deductAmount" />
              <el-table-column label="损耗" align="center" prop="lossCount" />
              <el-table-column label="损耗百分比" align="center" prop="lossPercent" />
              <el-table-column label="损耗描述" align="center" prop="lossDesc" />
              <el-table-column label="异常状态" align="center" prop="errorStatus" />
              <el-table-column label="异常类型" align="center" prop="errorType" />
              <el-table-column label="异常描述" align="center" prop="errorDesc" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['sales:sales_execute:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['sales:sales_execute:remove']"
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

    <!-- 添加或修改销售单执行对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="销售单编号" prop="salesOrderId">
                              <el-input v-model="form.salesOrderId" placeholder="请输入销售单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售单号" prop="salesOrderCode">
                              <el-input v-model="form.salesOrderCode" placeholder="请输入销售单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="箱号" prop="containerCode">
                              <el-input v-model="form.containerCode" placeholder="请输入箱号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="南方出库单号" prop="southOutboundCode">
                              <el-input v-model="form.southOutboundCode" placeholder="请输入南方出库单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="船名航次" prop="voyageCode">
                              <el-input v-model="form.voyageCode" placeholder="请输入船名航次" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="目的港编号" prop="targetPortId">
                              <el-input v-model="form.targetPortId" placeholder="请输入目的港编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="目的港名称" prop="targetPortName">
                              <el-input v-model="form.targetPortName" placeholder="请输入目的港名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="运单号" prop="seaTransportCode">
                              <el-input v-model="form.seaTransportCode" placeholder="请输入运单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供货人" prop="supplierName">
                              <el-input v-model="form.supplierName" placeholder="请输入供货人" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="采购单号" prop="purchaseOrderCode">
                              <el-input v-model="form.purchaseOrderCode" placeholder="请输入采购单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="监装人" prop="installSupervisor">
                              <el-input v-model="form.installSupervisor" placeholder="请输入监装人" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="北方港磅" prop="northPortPound">
                              <el-input v-model="form.northPortPound" placeholder="请输入北方港磅" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="到达目的港日期" prop="arriveTargetDate">
                              <el-date-picker clearable
                                              v-model="form.arriveTargetDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择到达目的港日期">
                              </el-date-picker>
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
                            <el-form-item label="箱数" prop="containerCount">
                              <el-input v-model="form.containerCount" placeholder="请输入箱数" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="车数" prop="carCount">
                              <el-input v-model="form.carCount" placeholder="请输入车数" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="客户磅" prop="customerPound">
                              <el-input v-model="form.customerPound" placeholder="请输入客户磅" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="南方港/库磅" prop="southPound">
                              <el-input v-model="form.southPound" placeholder="请输入南方港/库磅" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售结算磅" prop="salesSettlePound">
                              <el-input v-model="form.salesSettlePound" placeholder="请输入销售结算磅" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售单价" prop="salesUnitPrice">
                              <el-input v-model="form.salesUnitPrice" placeholder="请输入销售单价" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售金额" prop="totalSalesAmount">
                              <el-input v-model="form.totalSalesAmount" placeholder="请输入销售金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="扣款金额" prop="deductAmount">
                              <el-input v-model="form.deductAmount" placeholder="请输入扣款金额" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="损耗" prop="lossCount">
                              <el-input v-model="form.lossCount" placeholder="请输入损耗" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="损耗百分比" prop="lossPercent">
                              <el-input v-model="form.lossPercent" placeholder="请输入损耗百分比" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="损耗描述" prop="lossDesc">
                              <el-input v-model="form.lossDesc" placeholder="请输入损耗描述" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="异常描述" prop="errorDesc">
                              <el-input v-model="form.errorDesc" placeholder="请输入异常描述" />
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
  import { listSales_execute, getSales_execute, delSales_execute, addSales_execute, updateSales_execute } from "@/api/sales/sales_execute";

  export default {
    name: "Sales_execute",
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
        // 销售单执行表格数据
        sales_executeList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeArriveTargetDate: [],
        // 删除标志时间范围
        dateRangeDeliveryDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        salesOrderId: null,
                        salesOrderCode: null,
                        containerCode: null,
                        southOutboundCode: null,
                        voyageCode: null,
                        targetPortId: null,
                        targetPortName: null,
                        seaTransportCode: null,
                        supplierName: null,
                        purchaseOrderCode: null,
                        installSupervisor: null,
                        northPortPound: null,
                        arriveTargetDate: null,
                        deliveryDate: null,
                        containerCount: null,
                        carCount: null,
                        customerPound: null,
                        southPound: null,
                        salesSettlePound: null,
                        salesUnitPrice: null,
                        totalSalesAmount: null,
                        deductAmount: null,
                        lossCount: null,
                        lossPercent: null,
                        lossDesc: null,
                        errorStatus: null,
                        errorType: null,
                        errorDesc: null,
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
      /** 查询销售单执行列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeArriveTargetDate && '' != this.dateRangeArriveTargetDate) {
          this.queryParams.params["beginArriveTargetDate"] = this.dateRangeArriveTargetDate[0];
          this.queryParams.params["endArriveTargetDate"] = this.dateRangeArriveTargetDate[1];
        }
        if (null != this.dateRangeDeliveryDate && '' != this.dateRangeDeliveryDate) {
          this.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
          this.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
        }
        listSales_execute(this.queryParams).then(response => {
          this.sales_executeList = response.rows;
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
                        salesOrderId: null,
                        salesOrderCode: null,
                        containerCode: null,
                        southOutboundCode: null,
                        voyageCode: null,
                        targetPortId: null,
                        targetPortName: null,
                        seaTransportCode: null,
                        supplierName: null,
                        purchaseOrderCode: null,
                        installSupervisor: null,
                        northPortPound: null,
                        arriveTargetDate: null,
                        deliveryDate: null,
                        containerCount: null,
                        carCount: null,
                        customerPound: null,
                        southPound: null,
                        salesSettlePound: null,
                        salesUnitPrice: null,
                        totalSalesAmount: null,
                        deductAmount: null,
                        lossCount: null,
                        lossPercent: null,
                        lossDesc: null,
                        errorStatus: null,
                        errorType: null,
                        errorDesc: null,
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
        this.dateRangeArriveTargetDate = [];
        this.dateRangeDeliveryDate = [];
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
        this.title = "添加销售单执行";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getSales_execute(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改销售单执行";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateSales_execute(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addSales_execute(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除销售单执行编号为"' + ids + '"的数据项？').then(function() {
          return delSales_execute(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('sales/sales_execute/export', {
      ...this.queryParams
    }, `sales_execute_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
