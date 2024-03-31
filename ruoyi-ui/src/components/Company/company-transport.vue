<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small"
             v-if="QueryButtonStatus==='1'">
      <el-form-item label="运输编号" prop="transportNo">
        <el-input
          v-model="queryParams.transportNo"
          clearable
          placeholder="请输入运输编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="起点" prop="startPoint">
        <el-input
          v-model="queryParams.startPoint"
          clearable
          placeholder="请输入起点"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="终点" prop="endPoint">
        <el-input
          v-model="queryParams.endPoint"
          clearable
          placeholder="请输入终点"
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

        <!--        <el-input-->
        <!--          v-model="queryParams.companyName"-->
        <!--          clearable-->
        <!--          placeholder="请输入运输公司名称"-->
        <!--          @keyup.enter.native="handleQuery"-->
        <!--        />-->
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
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-row :gutter="10" class="mb8" v-if="AddButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:transport:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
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

      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="transportList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55" v-if="selectionStatus==='1'"/>
      <el-table-column align="center" label="运输ID" prop="transportId"/>
      <el-table-column align="center" label="运输类型" prop="transportType">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_transport_company_type" :value="scope.row.transportType"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="运输状态" prop="transportStatus">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_transport_condition" :value="scope.row.transportStatus"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="运输编号" prop="transportNo"/>
      <el-table-column align="center" label="起点" prop="startPoint"/>
      <el-table-column align="center" label="终点" prop="endPoint"/>
      <el-table-column align="center" label="运输公司id" prop="companyId"/>
      <el-table-column align="center" label="运输公司名称" prop="companyName"/>
      <el-table-column align="center" label="备注" prop="remark"/>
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
    <el-dialog title="添加运输" :visible.sync="open" append-to-body width="80vw">
      <transport ref="transportRef" :singleSelect="true" @listTransport="SelectTransportIds"></transport>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">提交</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择车队" :visible.sync="dialog.selectMotorcadeDialog" width="60vw" append-to-body>
      <fleet @onSingleSelectMotorcade="onMotorcadeSelect"/>
    </el-dialog>
    <el-dialog title="选择船务" :visible.sync="dialog.selectShippingDialog" width="60vw" append-to-body>
      <shipCompany @onSingleSelectShipping="onShippingSelect"/>
    </el-dialog>
  </div>
</template>

<script>
import {addTransport, delTransport, getTransport, listTransport, updateTransport} from "@/api/business/transport";

import fleet from "@/views/business/fleet/index.vue"
import salesCustomer from "@/views/business/sales_customer/index.vue"
import shipCompany from "@/views/business/ship_company/index.vue"
import transport from "@/views/business/transport/index.vue"


export default {
  name: "CompanyTransport",
  components: {
    fleet, shipCompany,
    companyContainer: () => import ("@/components/Company/company-container.vue"),
    companyContainerPurchase: () => import ("@/components/Company/company-container-purchase.vue"),
    salesCustomer,
    transport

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
      default: '0',
    },
    //增加按钮状态 0/隐藏, 1/显示
    AddButtonStatus: {
      type: String,
      default: '0',
    },
    //修改按钮状态 0/隐藏, 1/显示
    ModifyButtonStatus: {
      type: String,
      default: '0',
    },
    //查询按钮状态 0/隐藏, 1/显示
    QueryButtonStatus: {
      type: String,
      default: '0',
    },

    //选择框状态
    selectionStatus: {
      type: String,
      default: '1',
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
      },

      select: {
        input: false,
        query: false,
      },

      activeName: 'Quality',

      //采购单数据
      purchaseOrdersList: [],
      //集装箱数据
      containerList: [],

      //销售单数据
      salesOrders: [],


      //选中的运输单数据
      selectTransportList: [],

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
        transportType: null,
        transportStatus: null,
        transportNo: null,
        startPoint: null,
        endPoint: null,
        companyId: null,
        companyName: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  created() {
    this.getList();
  },

  watch: {
    TransportOrders(val) {
      //console.log('子组件监听父组件',val)
      this.transportList = val
    }
  },
  methods: {
    /** 查询运输列表 */
    getList() {
      this.transportList = this.TransportOrders
      this.loading = false
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        transportId: null,
        transportType: null,
        transportStatus: null,
        transportNo: null,
        startPoint: null,
        endPoint: null,
        companyId: null,
        companyName: null,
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
      this.ids = selection.map(item => item.transportId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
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
      this.title = "添加运输";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const transportId = row.transportId || this.ids
      getTransport(transportId).then(response => {
        this.form = response.data;
        console.log('运输数据', response.data)
        this.purchaseOrdersList = response.data.purchaseOrdersList
        this.containerList = response.data.containers
        this.salesOrders = response.data.salesOrders
        this.open = true;
        this.title = "修改运输";
      });
    },
    /** 提交按钮 */
    submitForm() {
      let map = new Map()
      let result = this.transportList.concat(this.selectTransportList).filter(item => !map.has(item.transportId) && map.set(item.transportId, 1))
      this.transportList = result
      this.$emit('selectTransportData', this.transportList)
      this.$refs['transportRef'].clearCheck()
      this.open = false;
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

    //移除
    handleRemove(row) {

      let _that = this
      const rowOrderIds = row.transportId || this.ids;
      _that.$modal.confirm('是否确认移除出库单编号为"' + rowOrderIds + '"的数据项？').then(function () {
        _that.transportList = _that.transportList.filter(item => {
          return !rowOrderIds.includes(item.transportId)
        })
        _that.$emit('selectTransportData', _that.transportList)
      }).then(() => {

        this.$modal.msgSuccess("移除成功");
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
    },
    handleClick(tab, event) {
      //console.log(tab, event);
    },

    SelectTransportIds(data) {
      //console.log('子组件返回数据',data)
      this.selectTransportList = data
    },

  }
};
</script>
