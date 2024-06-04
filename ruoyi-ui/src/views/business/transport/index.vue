<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small"
             v-if="QueryButtonStatus==='1'">
      <el-form-item label="运输单名" prop="transportNo">
        <el-input
          v-model="queryParams.transportNo"
          clearable
          placeholder="请输入运输名称"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="运输类型" prop="transportType">
        <el-select v-model="queryParams.transportType" clearable>
          <el-option
            v-for="dict in dict.type.jiayuhua_transport_company_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="运输公司" prop="companyName">
        <div @click="selectQueryParamsClick">
          <el-input
            v-model="queryParams.companyName"
            placeholder="请输入运输公司名称"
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
          v-hasPermi="['business:transport:add']"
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
          v-hasPermi="['business:transport:edit']"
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
          v-hasPermi="['business:transport:remove']"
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
          v-hasPermi="['business:transport:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :columns="columns" :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-row :gutter="10" class="mb8" v-if="AddButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:transport:add']"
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
          v-hasPermi="['business:transport:remove']"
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

    <el-table v-loading="loading"
              ref="multipleTable"
              :data="transportList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="No." prop="transportId"/>
      <el-table-column v-if="columns[0].visible" align="center" label="运输单名称" prop="transportNo" width="200"/>

      <el-table-column v-if="columns[1].visible" align="center" label="运输类型" prop="transportType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_transport_company_type" :value="scope.row.transportType"/>
        </template>
      </el-table-column>
      <el-table-column v-if="columns[2].visible" align="center" label="运输状态" prop="transportStatus">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_transport_condition" :value="scope.row.transportStatus"/>
        </template>
      </el-table-column>

      <el-table-column v-if="columns[3].visible" align="center" label="起点" prop="startPoint"/>
      <el-table-column v-if="columns[4].visible" align="center" label="终点" prop="endPoint"/>
      <el-table-column v-if="columns[5].visible" align="center" label="启运时间" prop="startDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.startDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column v-if="columns[6].visible" align="center" label="到达时间" prop="endDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.endDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column v-if="columns[7].visible" align="center" label="运输公司名称" prop="companyName"/>
      <el-table-column v-if="columns[8].visible" align="center" label="运价报备" prop="priceReport"/>
      <el-table-column v-if="columns[9].visible" align="center" label="订舱数量" prop="bookContainerCount"/>
      <el-table-column v-if="columns[10].visible" align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作"
                       v-if="ControlsButtonStatus==='1'">
        <template v-slot="scope">
          <el-button
            v-hasPermi="['business:transport:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:transport:remove']"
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

    <!-- 添加或修改运输对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="82vw">
      <div slot="title" class="dialog-title">
        <el-row>
          <span class="dialog-title-text" style="padding-right: 80%">{{ assetInfoDetailTitle }}</span>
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

        </el-row>
      </div>

      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="运输单" prop="transportNo">
              <el-input v-model="form.transportNo" placeholder="请输入运输名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="起点名称" prop="startPoint">
              <el-input v-model="form.startPoint" placeholder="请输入起点"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="终点名称" prop="endPoint">
              <el-input v-model="form.endPoint" placeholder="请输入终点"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="运输状态" prop="transportStatus">
              <el-select v-model="form.transportStatus" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_transport_condition"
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
            <el-form-item label="运价报备" prop="priceReport">
              <el-input v-model="form.priceReport" placeholder="请输入运价报备"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="订舱数量" prop="bookContainerCount">
              <el-input v-model.number="form.bookContainerCount" :min="0" placeholder="请输入订舱数量" type="number"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="启运时间" prop="startDate">
              <el-date-picker clearable
                              v-model="form.startDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择启运时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="到达时间" prop="endDate">
              <el-date-picker clearable
                              v-model="form.endDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择到达时间">
              </el-date-picker>
            </el-form-item>
          </el-col>


        </el-row>
        <el-row :gutter="20">

          <el-col :span="6">
            <el-form-item label="运输类型" prop="transportType">
              <el-select v-model="form.transportType" clearable>
                <el-option
                  v-for="dict in dict.type.jiayuhua_transport_company_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="运输公司" prop="companyName">
              <el-input
                v-model="form.companyName"
                clearable
                placeholder="请输入运输公司名称"
                @focus="selectFormClick"
              />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="订舱完成数量">
              <el-input-number v-model="quantityBookingCompleted"
                               :controls="false"
                               :disabled="true"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutte="20">
          <el-col :span="6" v-if="form.transportType ==='0'">
            <el-form-item label="车号" prop="carPlate">
              <el-input v-model="form.carPlate" placeholder="请输入车号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6" v-if="form.transportType ==='1'">
            <el-form-item label="船名" prop="shipName">
              <el-input v-model="form.shipName" placeholder="请输入船名"/>
            </el-form-item>
          </el-col>
          <el-col :span="6" v-if="form.transportType ==='1'">
            <el-form-item label="航次" prop="voyage">
              <el-input v-model="form.voyage" placeholder="请输入航次"/>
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
                :targetNameDisplayStatus="true"
                :AddButtonStatus="'1'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'0'"
                :originalPage="'0'"
                :ContainerData='containerList'
                @selectContainerData='SelectContainerList'
              ></containerOrder>
            </el-tab-pane>

            <el-tab-pane label="销售订单" name="fromStorage">
              <SalesOrder
                :AddButtonStatus="'0'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'1'"
                :originalPage="'0'"
                :CompanySalesData='salesOrdersList'></SalesOrder>
            </el-tab-pane>
            <el-tab-pane label="采购订单" name="purchase">
              <purchaseOrder
                :AddButtonStatus="'0'"
                :QueryButtonStatus="'0'"
                :ModifyButtonStatus="'1'"
                :originalPage="'0'"
                :purchaseOrders='purchaseOrdersList'></purchaseOrder>
            </el-tab-pane>
            <el-tab-pane label="费用信息" name="sumFeeInfos">
              <fee-edit ref="feeInfo" :fee-template="feeTemplate"/>
            </el-tab-pane>
            <el-tab-pane label="费用统计" name="expenseStatistics">
              <CalculateExpense ref="CalculateExpenseRef"></CalculateExpense>
            </el-tab-pane>

          </el-tabs>
        </template>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择车队" :visible.sync="dialog.selectMotorcadeDialog" width="60vw" append-to-body>
      <fleet @onSingleSelectMotorcade="onMotorcadeSelect"/>
    </el-dialog>
    <el-dialog title="选择船务" :visible.sync="dialog.selectShippingDialog" width="60vw" append-to-body>
      <shipCompany @onSingleSelectShipping="onShippingSelect"/>
    </el-dialog>

    <!-- 添加或修改运输对话框 -->
    <el-dialog title="添加运输" :visible.sync="dialog.selectTransport" append-to-body width="80vw">
      <transport ref="transportRef" :singleSelect="true" @listTransport="SelectTransportIds"></transport>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitSelectForm">提交</el-button>
        <el-button @click="cancelSelect">取 消</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {
  addTransport, delTransport, getTransport, listTransport, updateTransport,
  getTransportTemplate
} from "@/api/business/transport";

import fleet from "@/views/business/fleet/index.vue"
import shipCompany from "@/views/business/ship_company/index.vue"
import purchaseOrder from "@/views/business/purchase_order";
import Company from "@/components/Company/index.vue";
import FeeEdit from "@/components/FeeEdit/index.vue";
import {getStorageAgreementTemplate} from "@/api/business/storage_agreement";
import CalculateExpense from "@/components/CalculateExpense/index.vue";
import {addPaymentOriginId} from "@/api/business/payment_bill";


export default {
  name: "Transport",
  components: {
    CalculateExpense,
    FeeEdit, fleet, shipCompany,
    purchaseOrder,
    SalesOrder: () => import("@/views/business/sales_order/index.vue"),
    containerOrder: () => import ("@/views/business/container/index.vue"),
    Company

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
    TransportOrders: Array,

  },
  dicts: ['jiayuhua_transport_company_type', 'jiayuhua_transport_condition'],
  data() {
    return {

      dialog: {
        //车队弹窗
        selectMotorcadeDialog: false,
        //船务弹窗
        selectShippingDialog: false,
        selectTransport: false,
        selectPort: false,
      },

      select: {
        input: false,
        query: false,
      },
      //按钮状态
      ButtonState: {
        paymentSlip: true,
      },
      assetInfoDetailTitle: null,
      quantityBookingCompleted: null,//订舱完成数量
      //选中的运输单数据
      selectTransportList: [],
      activeName: 'Quality',
      feeTemplate: null,
      defaultFeeInfoList: null,
      //采购单数据
      purchaseOrdersList: [],
      //集装箱数据
      containerList: [],

      //销售单数据
      salesOrdersList: [],
      // 列信息
      columns: [
        {key: 0, label: `运输名称`, visible: true},
        {key: 1, label: `运输类型`, visible: true},
        {key: 2, label: `运输状态`, visible: true},
        {key: 3, label: `起点`, visible: true},
        {key: 4, label: `终点`, visible: true},
        {key: 5, label: `启运时间`, visible: true},
        {key: 6, label: `到达时间`, visible: true},
        {key: 7, label: `运输公司名称`, visible: true},
        {key: 8, label: `运价报备`, visible: true},
        {key: 9, label: `订舱数量`, visible: true},
        {key: 10, label: `备注`, visible: true}

      ],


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
      // 运输表格数据
      transportList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        targetName: null,
        targetId: null,
        transportType: null,
        transportStatus: null,
        transportNo: null,
        startPoint: null,
        endPoint: null,
        startDate: null,
        endDate: null,
        companyId: null,
        companyName: null,
        priceReport: null,
        bookContainerCount: null,
        feeInfo: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        transportNo: [{required: true, message: "运输名称必填", trigger: 'blur'}],
        startPoint: [{required: true, message: "起点名称必填", trigger: 'blur'}],
        endPoint: [{required: true, message: "终点名称必填", trigger: 'blur'}],
        transportStatus: [{required: true, message: "运输状态必填", trigger: 'change'}],
        priceReport: [{required: true, message: "运价报备必填", trigger: 'blur'}],
        bookContainerCount: [{required: true, message: "订舱数量必填", trigger: 'blur'}],
        transportType: [{required: true, message: "运输类型必填", trigger: 'change'}],
      }
    };
  },
  created() {
    this.getList();
    this.getTemplate()
  },

  watch: {
    TransportOrders(val) {

      this.transportList = val
    },

    containerList: {
      handler(newVal, oldVal) {

        this.quantityBookingCompleted = newVal.length
      },
      deep: true
    }
  },
  methods: {
    /** 查询运输列表 */
    getList() {
      if (this.originalPage === '1') {
        this.loading = true;
        listTransport(this.queryParams).then(response => {
          this.transportList = response.rows;
          this.total = response.total;
          this.loading = false;
        });
      } else {
        this.transportList = this.TransportOrders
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
        transportId: null,
        transportType: null,
        transportStatus: null,
        transportNo: null,
        carPlate: null,
        shipName: null,
        voyage: null,
        startPoint: null,
        endPoint: null,
        startDate: null,
        endDate: null,
        companyId: null,
        companyName: null,
        targetName: null,
        targetId: null,
        priceReport: null,
        bookContainerCount: null,
        feeInfo: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        feeInfoList: [],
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
      this.ids = selection.map(item => item.transportId)
      this.single = selection.length !== 1
      this.multiple = !selection.length

      this.$emit('listTransport', selection)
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
      this.ButtonState.paymentSlip = true;
      this.assetInfoDetailTitle = '添加运输'
      this.$nextTick(() => {
        this.$refs.feeInfo.setFeeInfoList(this.defaultFeeInfoList);
      })
      this.$nextTick(() => {

        this.$refs.CalculateExpenseRef.setSumFeeInfos(null);
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const transportId = row.transportId || this.ids
      getTransport(transportId).then(response => {
        this.form = response.data;

        //this.form.feeInfoList = JSON.parse(this.form.feeInfo);


        this.purchaseOrdersList = response.data.purchaseOrders
        this.containerList = response.data.containers
        this.salesOrdersList = response.data.salesOrders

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
        this.ButtonState.paymentSlip = false;
        this.open = true;
        this.assetInfoDetailTitle = '修改运输'

      });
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
          if (this.form.transportId != null) {
            updateTransport(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              this.dataReset()
            });
          } else {
            addTransport(this.form).then(response => {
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
      const transportIds = row.transportId || this.ids;
      this.$modal.confirm('是否确认删除运输编号为"' + transportIds + '"的数据项？').then(function () {
        return delTransport(transportIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/transport/export', {
        ...this.queryParams
      }, `transport_${new Date().getTime()}.xlsx`)
    },

    selectQueryParamsClick() {
      this.select.query = true;
      if (this.queryParams.transportType === '0') {
        this.dialog.selectMotorcadeDialog = true;
      } else if (this.queryParams.transportType === '1') {
        this.dialog.selectShippingDialog = true;
      } else {
        return this.$modal.msgError("请先选择运输类型")
      }
    },
    selectFormClick() {

      this.select.input = true;
      if (this.form.transportType === '0') {
        this.dialog.selectMotorcadeDialog = true;
      } else if (this.form.transportType === '1') {
        this.dialog.selectShippingDialog = true;
      } else {
        return this.$modal.msgError("请先选择运输类型")
      }
    },
    onMotorcadeSelect(row) {
      if (this.select.input) {
        this.form.companyId = row.companyId;
        this.form.companyName = row.companyName;

      }
      if (this.select.query) {
        this.queryParams.companyId = row.companyId;
        this.queryParams.companyName = row.companyName;
      }
      this.dialog.selectMotorcadeDialog = false;
      this.select.input = false;
      this.select.query = false;
    },
    onShippingSelect(row) {
      if (this.select.input) {
        this.form.companyId = row.companyId;
        this.form.companyName = row.companyName;

      }
      if (this.select.query) {
        this.queryParams.companyId = row.companyId;
        this.queryParams.companyName = row.companyName;
      }
      this.dialog.selectShippingDialog = false;
      this.select.input = false;
      this.select.query = false;
    },
    SelectContainerList(data) {
      this.form.containers = data
      this.containerList = data
    },
    handleClick(tab, event) {

    },
    /**清除选中的数据**/
    clearCheck() {
      this.$refs.multipleTable.clearSelection();
    },

    dataReset() {
      this.purchaseOrdersList = []
      this.containerList = []
      this.salesOrdersList = []

    },

    /** 获取费用模版 **/
    getTemplate() {
      getTransportTemplate().then(response => {
        this.feeTemplate = response.data
        this.defaultFeeInfoList = this.feeTemplate.feeInfoList;
      })
    },

    addPayment() {
      let _that = this
      let paymentData = {
        paymentType: '3',
        originId: _that.form.transportId,
      }
      addPaymentOriginId(paymentData).then(response => {
        _that.$modal.msgSuccess("新增成功");
      })


    },

    SelectTransportIds(data) {
      this.selectTransportList = data
    },
    //提交选中
    submitSelectForm() {
      let map = new Map()
      this.transportList = this.transportList.concat(this.selectTransportList).filter(item => !map.has(item.transportId) && map.set(item.transportId, 1))
      this.$emit('selectTransportData', this.transportList)
      this.$refs['transportRef'].clearCheck()
      this.dialog.selectTransport = false
    },
    cancelSelect() {
      this.$refs['transportRef'].clearCheck()
      this.dialog.selectTransport = false
    },

    handleSelectAdd() {
      this.dialog.selectTransport = true
    },
    //移除选择
    handleRemove(row) {
      let _that = this
      const rowOrderIds = row.transportId || this.ids;
      _that.$modal.confirm('是否确认移除运输单数据？').then(function () {
        _that.transportList = _that.transportList.filter(item => {
          return !rowOrderIds.includes(item.transportId)
        })
        _that.$emit('selectTransportData', _that.transportList)
      }).then(() => {
        this.$modal.msgSuccess("移除成功");
      }).catch(() => {
      });
    },


  }
};
</script>
