<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="采购订单编码" prop="code">
                    <el-input
                        v-model="queryParams.code"
                        placeholder="请输入采购订单编码"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="供应商编号" prop="supplierId">
                    <el-input
                        v-model="queryParams.supplierId"
                        placeholder="请输入供应商编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="供应商名称" prop="supplierName">
                    <el-input
                        v-model="queryParams.supplierName"
                        placeholder="请输入供应商名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="合同签订时间">
                    <el-date-picker
                        v-model="dateRangeSignDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="计量单位" prop="unit">
                    <el-input
                        v-model="queryParams.unit"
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
                  <el-form-item label="产品编号" prop="productId">
                    <el-input
                        v-model="queryParams.productId"
                        placeholder="请输入产品编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产品名称" prop="productName">
                    <el-input
                        v-model="queryParams.productName"
                        placeholder="请输入产品名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产品年份" prop="year">
                    <el-input
                        v-model="queryParams.year"
                        placeholder="请输入产品年份"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否过筛" prop="isFilter">
                    <el-input
                        v-model="queryParams.isFilter"
                        placeholder="请输入是否过筛"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="是否吹风" prop="isWind">
                    <el-input
                        v-model="queryParams.isWind"
                        placeholder="请输入是否吹风"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="产地" prop="productionAddress">
                    <el-input
                        v-model="queryParams.productionAddress"
                        placeholder="请输入产地"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="开票时间">
                    <el-date-picker
                        v-model="dateRangeBillDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="结算尾款时间">
                    <el-date-picker
                        v-model="dateRangeSettleAmountDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="付款时间">
                    <el-date-picker
                        v-model="dateRangePayDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="是否包到港" prop="isCoverToPort">
                    <el-input
                        v-model="queryParams.isCoverToPort"
                        placeholder="请输入是否包到港"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="负责人编号" prop="chargeId">
                    <el-input
                        v-model="queryParams.chargeId"
                        placeholder="请输入负责人编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="负责人姓名" prop="chargeName">
                    <el-input
                        v-model="queryParams.chargeName"
                        placeholder="请输入负责人姓名"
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
            v-hasPermi="['business:purchase_order:add']"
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
            v-hasPermi="['business:purchase_order:edit']"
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
            v-hasPermi="['business:purchase_order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['business:purchase_order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="purchase_orderList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="采购订单编号" align="center" prop="id" />
              <el-table-column label="采购订单编码" align="center" prop="code" />
              <el-table-column label="供应商编号" align="center" prop="supplierId" />
              <el-table-column label="供应商名称" align="center" prop="supplierName" />
              <el-table-column label="合同签订时间" align="center" prop="signDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.signDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="计量单位" align="center" prop="unit" />
              <el-table-column label="箱数" align="center" prop="containerCount" />
              <el-table-column label="合同数量" align="center" prop="contractCount" />
              <el-table-column label="结算数量" align="center" prop="settleCount" />
              <el-table-column label="合同单价" align="center" prop="contractPrice" />
              <el-table-column label="交货日期" align="center" prop="deliveryDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="产品编号" align="center" prop="productId" />
              <el-table-column label="产品名称" align="center" prop="productName" />
              <el-table-column label="产品年份" align="center" prop="year" />
              <el-table-column label="是否过筛" align="center" prop="isFilter" />
              <el-table-column label="是否吹风" align="center" prop="isWind" />
              <el-table-column label="结算磅类型" align="center" prop="settlePoundType" />
              <el-table-column label="产地" align="center" prop="productionAddress" />
              <el-table-column label="税率" align="center" prop="taxRate" />
              <el-table-column label="税费" align="center" prop="taxFee" />
              <el-table-column label="总金额(不含税)" align="center" prop="totalAmount" />
              <el-table-column label="价税合计" align="center" prop="totalTax" />
              <el-table-column label="开票时间" align="center" prop="billDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.billDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="结算尾款时间" align="center" prop="settleAmountDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.settleAmountDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="拖车费类型" align="center" prop="dragFeeType" />
              <el-table-column label="其他费用信息" align="center" prop="otherFeeInfo" />
              <el-table-column label="付款时间" align="center" prop="payDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.payDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="拖车费" align="center" prop="dragFee" />
              <el-table-column label="异常状态" align="center" prop="errorStatus" />
              <el-table-column label="异常描述" align="center" prop="errorDesc" />
              <el-table-column label="是否包到港" align="center" prop="isCoverToPort" />
              <el-table-column label="合同状态" align="center" prop="status" />
              <el-table-column label="负责人编号" align="center" prop="chargeId" />
              <el-table-column label="负责人姓名" align="center" prop="chargeName" />
              <el-table-column label="质量标准" align="center" prop="qualityStand" />
              <el-table-column label="扣款信息" align="center" prop="deduceInfo" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['business:purchase_order:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['business:purchase_order:remove']"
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

    <!-- 添加或修改采购订单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="采购订单编码" prop="code">
                              <el-input v-model="form.code" placeholder="请输入采购订单编码" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供应商编号" prop="supplierId">
                              <el-input v-model="form.supplierId" placeholder="请输入供应商编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="供应商名称" prop="supplierName">
                              <el-input v-model="form.supplierName" placeholder="请输入供应商名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="合同签订时间" prop="signDate">
                              <el-date-picker clearable
                                              v-model="form.signDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择合同签订时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="计量单位" prop="unit">
                              <el-input v-model="form.unit" placeholder="请输入计量单位" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="箱数" prop="containerCount">
                              <el-input v-model="form.containerCount" placeholder="请输入箱数" />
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
                            <el-form-item label="产品编号" prop="productId">
                              <el-input v-model="form.productId" placeholder="请输入产品编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产品名称" prop="productName">
                              <el-input v-model="form.productName" placeholder="请输入产品名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产品年份" prop="year">
                              <el-input v-model="form.year" placeholder="请输入产品年份" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否过筛" prop="isFilter">
                              <el-input v-model="form.isFilter" placeholder="请输入是否过筛" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否吹风" prop="isWind">
                              <el-input v-model="form.isWind" placeholder="请输入是否吹风" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="产地" prop="productionAddress">
                              <el-input v-model="form.productionAddress" placeholder="请输入产地" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="开票时间" prop="billDate">
                              <el-date-picker clearable
                                              v-model="form.billDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择开票时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="结算尾款时间" prop="settleAmountDate">
                              <el-date-picker clearable
                                              v-model="form.settleAmountDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择结算尾款时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="其他费用信息" prop="otherFeeInfo">
                              <el-input v-model="form.otherFeeInfo" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="付款时间" prop="payDate">
                              <el-date-picker clearable
                                              v-model="form.payDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择付款时间">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="异常描述" prop="errorDesc">
                              <el-input v-model="form.errorDesc" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="是否包到港" prop="isCoverToPort">
                              <el-input v-model="form.isCoverToPort" placeholder="请输入是否包到港" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="负责人编号" prop="chargeId">
                              <el-input v-model="form.chargeId" placeholder="请输入负责人编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="负责人姓名" prop="chargeName">
                              <el-input v-model="form.chargeName" placeholder="请输入负责人姓名" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="质量标准" prop="qualityStand">
                              <el-input v-model="form.qualityStand" type="textarea" placeholder="请输入内容" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="24">
                            <el-form-item label="扣款信息" prop="deduceInfo">
                              <el-input v-model="form.deduceInfo" type="textarea" placeholder="请输入内容" />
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
  import { listPurchase_order, getPurchase_order, delPurchase_order, addPurchase_order, updatePurchase_order } from "@/api/business/purchase_order";

  export default {
    name: "Purchase_order",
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
        // 采购订单表格数据
        purchase_orderList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeSignDate: [],
        // 删除标志时间范围
        dateRangeDeliveryDate: [],
        // 删除标志时间范围
        dateRangeBillDate: [],
        // 删除标志时间范围
        dateRangeSettleAmountDate: [],
        // 删除标志时间范围
        dateRangePayDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        code: null,
                        supplierId: null,
                        supplierName: null,
                        signDate: null,
                        unit: null,
                        containerCount: null,
                        contractCount: null,
                        settleCount: null,
                        contractPrice: null,
                        deliveryDate: null,
                        productId: null,
                        productName: null,
                        year: null,
                        isFilter: null,
                        isWind: null,
                        settlePoundType: null,
                        productionAddress: null,
                        taxRate: null,
                        taxFee: null,
                        totalAmount: null,
                        totalTax: null,
                        billDate: null,
                        settleAmountDate: null,
                        dragFeeType: null,
                        otherFeeInfo: null,
                        payDate: null,
                        dragFee: null,
                        errorStatus: null,
                        errorDesc: null,
                        isCoverToPort: null,
                        status: null,
                        chargeId: null,
                        chargeName: null,
                        qualityStand: null,
                        deduceInfo: null,
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
                        code: [
                    { required: true, message: "采购订单编码不能为空", trigger: "blur" }
                  ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询采购订单列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeSignDate && '' != this.dateRangeSignDate) {
          this.queryParams.params["beginSignDate"] = this.dateRangeSignDate[0];
          this.queryParams.params["endSignDate"] = this.dateRangeSignDate[1];
        }
        if (null != this.dateRangeDeliveryDate && '' != this.dateRangeDeliveryDate) {
          this.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
          this.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
        }
        if (null != this.dateRangeBillDate && '' != this.dateRangeBillDate) {
          this.queryParams.params["beginBillDate"] = this.dateRangeBillDate[0];
          this.queryParams.params["endBillDate"] = this.dateRangeBillDate[1];
        }
        if (null != this.dateRangeSettleAmountDate && '' != this.dateRangeSettleAmountDate) {
          this.queryParams.params["beginSettleAmountDate"] = this.dateRangeSettleAmountDate[0];
          this.queryParams.params["endSettleAmountDate"] = this.dateRangeSettleAmountDate[1];
        }
        if (null != this.dateRangePayDate && '' != this.dateRangePayDate) {
          this.queryParams.params["beginPayDate"] = this.dateRangePayDate[0];
          this.queryParams.params["endPayDate"] = this.dateRangePayDate[1];
        }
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
      },
      // 表单重置
      reset() {
        this.form = {
                        id: null,
                        code: null,
                        supplierId: null,
                        supplierName: null,
                        signDate: null,
                        unit: null,
                        containerCount: null,
                        contractCount: null,
                        settleCount: null,
                        contractPrice: null,
                        deliveryDate: null,
                        productId: null,
                        productName: null,
                        year: null,
                        isFilter: null,
                        isWind: null,
                        settlePoundType: null,
                        productionAddress: null,
                        taxRate: null,
                        taxFee: null,
                        totalAmount: null,
                        totalTax: null,
                        billDate: null,
                        settleAmountDate: null,
                        dragFeeType: null,
                        otherFeeInfo: null,
                        payDate: null,
                        dragFee: null,
                        errorStatus: null,
                        errorDesc: null,
                        isCoverToPort: null,
                        status: null,
                        chargeId: null,
                        chargeName: null,
                        qualityStand: null,
                        deduceInfo: null,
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
        this.dateRangeSignDate = [];
        this.dateRangeDeliveryDate = [];
        this.dateRangeBillDate = [];
        this.dateRangeSettleAmountDate = [];
        this.dateRangePayDate = [];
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
        this.title = "添加采购订单";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getPurchase_order(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改采购订单";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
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
        const ids = row.id || this.ids;
        this.$modal.confirm('是否确认删除采购订单编号为"' + ids + '"的数据项？').then(function() {
          return delPurchase_order(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('business/purchase_order/export', {
      ...this.queryParams
    }, `purchase_order_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
