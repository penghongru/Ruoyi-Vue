<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams" label-width="68px" size="small"
             v-if="QueryButtonStatus==='1'">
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
          @click="handleAdd"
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

      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="sales_orderList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column label="销售订单编号" align="center" prop="salesOrderNo" width="220"/>
      <el-table-column align="center" label="销售客户名称" prop="companyName"/>
      <el-table-column align="center" label="销售订单状态" prop="orderStatus">
        <template v-slot="scope">
          <dict-tag :options="dict.type.jiayuhua_sales_order_status" :value="scope.row.orderStatus"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作"
                       v-if="ControlsButtonStatus==='1'">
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
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <SalesOrder
        ref="SalesOrderRef"
        QueryButtonStatus="'0'"
        ControlsButtonStatus="'0'"
        ModifyButtonStatus="'0'"
        AddButtonStatus="'1'"
        :singleSelect="true" @listSelection="SelectionData"
      ></SalesOrder>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">提交</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="选择客户" :visible.sync="dialog.selectClient" width="60vw" append-to-body>

      <company ModifyButtonStatus="1"

               :singleSelect="true"
               @onSingleSelect="selectClientList" type="9"/>
      <!--      <product :singleSelect="true"  @onSingleSelect="onClientSelect"/>-->
    </el-dialog>
  </div>
</template>

<script>
import {
  addSales_order,
  delSales_order,
  getSales_order,
  listSales_order,
  updateSales_order
} from "@/api/business/sales_order";
import Company from "@/components/Company/index.vue";

import SalesOrder from "@/views/business/sales_order/index.vue";

export default {
  //销售订单包装组件
  name: "CompanySalesOrder",
  components: {Company, SalesOrder},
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
    CompanySalesData: Array,
  },
  dicts: ['jiayuhua_sales_order_status'],
  data() {
    return {
      dialog: {
        selectClient: false,
      },

      select: {
        input: false,
        query: false,
      },

      selectSalesOrderList: [],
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
        feeInfo: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {}
    };
  },
  watch: {
    CompanySalesData(val) {
      // console.log('子组件监听父组件',val)
      this.sales_orderList = val
    }
  },

  created() {
    this.getList();
  },
  methods: {
    /** 查询销售订单列表 */
    getList() {
      this.sales_orderList = this.CompanySalesData
      this.loading = false;
      // listSales_order(this.queryParams).then(response => {
      //   this.sales_orderList = response.rows;
      //   this.total = response.total;
      //   this.loading = false;
      // });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        salesOrderId: null,
        companyId: null,
        salesOrderNo: null,
        companyName: null,
        orderStatus: null,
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
      this.ids = selection.map(item => item.salesOrderId)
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
      this.title = "添加销售订单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const salesOrderId = row.salesOrderId || this.ids
      getSales_order(salesOrderId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改销售订单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      let map = new Map()
      let result = this.sales_orderList.concat(this.selectSalesOrderList).filter(item => !map.has(item.salesOrderId) && map.set(item.salesOrderId, 1))
      this.sales_orderList = result
      this.$emit('selectSalesOrderData', this.sales_orderList)
      this.$refs['SalesOrderRef'].clearCheck()
      this.open = false;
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

    //移除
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
      console.log('row', row)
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


    SelectionData(data) {
      this.selectSalesOrderList = data
    },

  }
};
</script>

