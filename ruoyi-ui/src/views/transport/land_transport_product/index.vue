<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="陆运单编号" prop="landTransportOrderId">
                    <el-input
                        v-model="queryParams.landTransportOrderId"
                        placeholder="请输入陆运单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="陆运单号" prop="landTransportOrderCode">
                    <el-input
                        v-model="queryParams.landTransportOrderCode"
                        placeholder="请输入陆运单号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="集装箱箱号" prop="containerCode">
                    <el-input
                        v-model="queryParams.containerCode"
                        placeholder="请输入集装箱箱号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="装箱日期">
                    <el-date-picker
                        v-model="dateRangeLoadDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="装货地址" prop="loadAddress">
                    <el-input
                        v-model="queryParams.loadAddress"
                        placeholder="请输入装货地址"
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
                  <el-form-item label="目的仓库编号" prop="targetStorehouseId">
                    <el-input
                        v-model="queryParams.targetStorehouseId"
                        placeholder="请输入目的仓库编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="目的仓库名称" prop="targetStorehouseName">
                    <el-input
                        v-model="queryParams.targetStorehouseName"
                        placeholder="请输入目的仓库名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="车牌号" prop="carCode">
                    <el-input
                        v-model="queryParams.carCode"
                        placeholder="请输入车牌号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="封号" prop="titleCode">
                    <el-input
                        v-model="queryParams.titleCode"
                        placeholder="请输入封号"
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
                  <el-form-item label="北方库磅" prop="northStorehousePound">
                    <el-input
                        v-model="queryParams.northStorehousePound"
                        placeholder="请输入北方库磅"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="采购价格" prop="purchasePrice">
                    <el-input
                        v-model="queryParams.purchasePrice"
                        placeholder="请输入采购价格"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="融资费用" prop="financeAmount">
                    <el-input
                        v-model="queryParams.financeAmount"
                        placeholder="请输入融资费用"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="船公司编号" prop="shipCompanyId">
                    <el-input
                        v-model="queryParams.shipCompanyId"
                        placeholder="请输入船公司编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="船公司名称" prop="shipCompanyName">
                    <el-input
                        v-model="queryParams.shipCompanyName"
                        placeholder="请输入船公司名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="物流公司编号" prop="logisticsId">
                    <el-input
                        v-model="queryParams.logisticsId"
                        placeholder="请输入物流公司编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="物流公司名称" prop="logisticsName">
                    <el-input
                        v-model="queryParams.logisticsName"
                        placeholder="请输入物流公司名称"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="船期">
                    <el-date-picker
                        v-model="dateRangeShipDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="船名航次" prop="voyageCode">
                    <el-input
                        v-model="queryParams.voyageCode"
                        placeholder="请输入船名航次"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="提货日期">
                    <el-date-picker
                        v-model="dateRangePickDate"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
                  <el-form-item label="销售订单编号" prop="salesOrderId">
                    <el-input
                        v-model="queryParams.salesOrderId"
                        placeholder="请输入销售订单编号"
                        clearable
                        @keyup.enter.native="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="销售订单编码" prop="salesOrderCode">
                    <el-input
                        v-model="queryParams.salesOrderCode"
                        placeholder="请输入销售订单编码"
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
            v-hasPermi="['transport:land_transport_product:add']"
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
            v-hasPermi="['transport:land_transport_product:edit']"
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
            v-hasPermi="['transport:land_transport_product:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['transport:land_transport_product:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="land_transport_productList" @selection-change="handleSelectionChange" @row-click="onRowClick">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="陆运单编号" align="center" prop="landTransportOrderId" />
              <el-table-column label="陆运单号" align="center" prop="landTransportOrderCode" />
              <el-table-column label="集装箱箱号" align="center" prop="containerCode" />
              <el-table-column label="装箱日期" align="center" prop="loadDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.loadDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="装货地址" align="center" prop="loadAddress" />
              <el-table-column label="目的地类型" align="center" prop="targetType" />
              <el-table-column label="目的港编号" align="center" prop="targetPortId" />
              <el-table-column label="目的港名称" align="center" prop="targetPortName" />
              <el-table-column label="目的仓库编号" align="center" prop="targetStorehouseId" />
              <el-table-column label="目的仓库名称" align="center" prop="targetStorehouseName" />
              <el-table-column label="车牌号" align="center" prop="carCode" />
              <el-table-column label="封号" align="center" prop="titleCode" />
              <el-table-column label="北方港磅" align="center" prop="northPortPound" />
              <el-table-column label="北方库磅" align="center" prop="northStorehousePound" />
              <el-table-column label="采购价格" align="center" prop="purchasePrice" />
              <el-table-column label="融资费用" align="center" prop="financeAmount" />
              <el-table-column label="船公司编号" align="center" prop="shipCompanyId" />
              <el-table-column label="船公司名称" align="center" prop="shipCompanyName" />
              <el-table-column label="物流公司编号" align="center" prop="logisticsId" />
              <el-table-column label="物流公司名称" align="center" prop="logisticsName" />
              <el-table-column label="船期" align="center" prop="shipDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.shipDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="船名航次" align="center" prop="voyageCode" />
              <el-table-column label="提货日期" align="center" prop="pickDate" width="180">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.pickDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="销售订单编号" align="center" prop="salesOrderId" />
              <el-table-column label="销售订单编码" align="center" prop="salesOrderCode" />
              <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['transport:land_transport_product:edit']"
          >修改</el-button>
          <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['transport:land_transport_product:remove']"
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

    <!-- 添加或修改陆运单商品对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
                          <el-col :span="6">
                            <el-form-item label="陆运单编号" prop="landTransportOrderId">
                              <el-input v-model="form.landTransportOrderId" placeholder="请输入陆运单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="陆运单号" prop="landTransportOrderCode">
                              <el-input v-model="form.landTransportOrderCode" placeholder="请输入陆运单号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="集装箱箱号" prop="containerCode">
                              <el-input v-model="form.containerCode" placeholder="请输入集装箱箱号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="装箱日期" prop="loadDate">
                              <el-date-picker clearable
                                              v-model="form.loadDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择装箱日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="装货地址" prop="loadAddress">
                              <el-input v-model="form.loadAddress" placeholder="请输入装货地址" />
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
                            <el-form-item label="目的仓库编号" prop="targetStorehouseId">
                              <el-input v-model="form.targetStorehouseId" placeholder="请输入目的仓库编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="目的仓库名称" prop="targetStorehouseName">
                              <el-input v-model="form.targetStorehouseName" placeholder="请输入目的仓库名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="车牌号" prop="carCode">
                              <el-input v-model="form.carCode" placeholder="请输入车牌号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="封号" prop="titleCode">
                              <el-input v-model="form.titleCode" placeholder="请输入封号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="北方港磅" prop="northPortPound">
                              <el-input v-model="form.northPortPound" placeholder="请输入北方港磅" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="北方库磅" prop="northStorehousePound">
                              <el-input v-model="form.northStorehousePound" placeholder="请输入北方库磅" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="采购价格" prop="purchasePrice">
                              <el-input v-model="form.purchasePrice" placeholder="请输入采购价格" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="融资费用" prop="financeAmount">
                              <el-input v-model="form.financeAmount" placeholder="请输入融资费用" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="船公司编号" prop="shipCompanyId">
                              <el-input v-model="form.shipCompanyId" placeholder="请输入船公司编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="船公司名称" prop="shipCompanyName">
                              <el-input v-model="form.shipCompanyName" placeholder="请输入船公司名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="物流公司编号" prop="logisticsId">
                              <el-input v-model="form.logisticsId" placeholder="请输入物流公司编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="物流公司名称" prop="logisticsName">
                              <el-input v-model="form.logisticsName" placeholder="请输入物流公司名称" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="船期" prop="shipDate">
                              <el-date-picker clearable
                                              v-model="form.shipDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择船期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="船名航次" prop="voyageCode">
                              <el-input v-model="form.voyageCode" placeholder="请输入船名航次" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="提货日期" prop="pickDate">
                              <el-date-picker clearable
                                              v-model="form.pickDate"
                                              type="date"
                                              value-format="yyyy-MM-dd"
                                              placeholder="请选择提货日期">
                              </el-date-picker>
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售订单编号" prop="salesOrderId">
                              <el-input v-model="form.salesOrderId" placeholder="请输入销售订单编号" />
                            </el-form-item>
                          </el-col>
                          <el-col :span="6">
                            <el-form-item label="销售订单编码" prop="salesOrderCode">
                              <el-input v-model="form.salesOrderCode" placeholder="请输入销售订单编码" />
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
  import { listLand_transport_product, getLand_transport_product, delLand_transport_product, addLand_transport_product, updateLand_transport_product } from "@/api/transport/land_transport_product";

  export default {
    name: "Land_transport_product",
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
        // 陆运单商品表格数据
        land_transport_productList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 删除标志时间范围
        dateRangeLoadDate: [],
        // 删除标志时间范围
        dateRangeShipDate: [],
        // 删除标志时间范围
        dateRangePickDate: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
                        landTransportOrderId: null,
                        landTransportOrderCode: null,
                        containerCode: null,
                        loadDate: null,
                        loadAddress: null,
                        targetType: null,
                        targetPortId: null,
                        targetPortName: null,
                        targetStorehouseId: null,
                        targetStorehouseName: null,
                        carCode: null,
                        titleCode: null,
                        northPortPound: null,
                        northStorehousePound: null,
                        purchasePrice: null,
                        financeAmount: null,
                        shipCompanyId: null,
                        shipCompanyName: null,
                        logisticsId: null,
                        logisticsName: null,
                        shipDate: null,
                        voyageCode: null,
                        pickDate: null,
                        salesOrderId: null,
                        salesOrderCode: null,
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
      /** 查询陆运单商品列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.dateRangeLoadDate && '' != this.dateRangeLoadDate) {
          this.queryParams.params["beginLoadDate"] = this.dateRangeLoadDate[0];
          this.queryParams.params["endLoadDate"] = this.dateRangeLoadDate[1];
        }
        if (null != this.dateRangeShipDate && '' != this.dateRangeShipDate) {
          this.queryParams.params["beginShipDate"] = this.dateRangeShipDate[0];
          this.queryParams.params["endShipDate"] = this.dateRangeShipDate[1];
        }
        if (null != this.dateRangePickDate && '' != this.dateRangePickDate) {
          this.queryParams.params["beginPickDate"] = this.dateRangePickDate[0];
          this.queryParams.params["endPickDate"] = this.dateRangePickDate[1];
        }
        listLand_transport_product(this.queryParams).then(response => {
          this.land_transport_productList = response.rows;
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
                        landTransportOrderId: null,
                        landTransportOrderCode: null,
                        containerCode: null,
                        loadDate: null,
                        loadAddress: null,
                        targetType: null,
                        targetPortId: null,
                        targetPortName: null,
                        targetStorehouseId: null,
                        targetStorehouseName: null,
                        carCode: null,
                        titleCode: null,
                        northPortPound: null,
                        northStorehousePound: null,
                        purchasePrice: null,
                        financeAmount: null,
                        shipCompanyId: null,
                        shipCompanyName: null,
                        logisticsId: null,
                        logisticsName: null,
                        shipDate: null,
                        voyageCode: null,
                        pickDate: null,
                        salesOrderId: null,
                        salesOrderCode: null,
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
        this.dateRangeLoadDate = [];
        this.dateRangeShipDate = [];
        this.dateRangePickDate = [];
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
        this.title = "添加陆运单商品";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getLand_transport_product(id).then(response => {
          this.form = response.data;
          this.open = true;
          this.title = "修改陆运单商品";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.id != null) {
              updateLand_transport_product(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addLand_transport_product(this.form).then(response => {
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
        this.$modal.confirm('是否确认删除陆运单商品编号为"' + ids + '"的数据项？').then(function() {
          return delLand_transport_product(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
  /** 导出按钮操作 */
  handleExport() {
    this.download('transport/land_transport_product/export', {
      ...this.queryParams
    }, `land_transport_product_${new Date().getTime()}.xlsx`)
  }
  }
  };
</script>
