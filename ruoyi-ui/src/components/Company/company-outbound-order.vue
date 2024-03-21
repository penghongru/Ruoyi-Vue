<template>
  <div class="app-container">
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:outbound_order:add']"
          icon="el-icon-plus"
          plain
          size="mini"
          type="primary"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          v-hasPermi="['business:outbound_order:edit']"-->
<!--          :disabled="single"-->
<!--          icon="el-icon-edit"-->
<!--          plain-->
<!--          size="mini"-->
<!--          type="success"-->
<!--          @click="handleUpdate"-->
<!--        >修改-->
<!--        </el-button>-->
<!--      </el-col>-->
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:outbound_order:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >移除
        </el-button>
      </el-col>
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          v-hasPermi="['business:outbound_order:export']"-->
<!--          icon="el-icon-download"-->
<!--          plain-->
<!--          size="mini"-->
<!--          type="warning"-->
<!--          @click="handleExport"-->
<!--        >导出-->
<!--        </el-button>-->
<!--      </el-col>-->
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="outbound_orderList"
              @selection-change="handleSelectionChange"
              :row-class-name="tableRowClassName"
              @cell-click="tabClick"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="出库单ID" prop="outboundOrderId"/>
      <el-table-column align="center" label="仓库id" prop="companyId"/>
      <el-table-column align="center" label="仓库名称" prop="companyName"/>
      <el-table-column align="center" label="商品名称" prop="productName"/>
      <el-table-column align="center" label="商品数量" prop="productCount">
        <template v-slot="scope">
          <el-input type="number" v-if="scope.row.index === tabClickIndex && tabClickLabel === '商品数量'"
                    v-model="scope.row.productCount"
                    :blur="inputBlur"
                    @blur="quotationProduct(scope.row,scope.column)"
          ></el-input>
          <span v-else>{{ scope.row.count }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="出库日期" prop="outboundDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.outboundDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="入库单状态" prop="orderStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.jiayuhua_warehouse_status" :value="scope.row.orderStatus"/>
        </template>
      </el-table-column>
      <el-table-column align="center" label="费用信息" prop="feeInfo"/>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" v-if="!singleSelect">
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['business:outbound_order:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:outbound_order:remove']"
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

    <!-- 添加或修改出库单对话框 -->
    <el-dialog title="选择出库单" :visible.sync="open" append-to-body width="80vw">
      <outboundOrder ref="outboundOrderRef" :singleSelect="true" @lisOutboundOrder = "SelectStorageOrderIds"></outboundOrder>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">提交</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>


  </div>
</template>

<script>
import {
  addOutbound_order,
  delOutbound_order,
  getOutbound_order,
  listOutbound_order,
  updateOutbound_order
} from "@/api/business/outbound_order";
import outboundOrder from "@/views/business/outbound_order/index.vue";



export default {
  name: "companyOutboundOrder",
  components: {outboundOrder},
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
    outboundOrders:Array,
    singleSelectProductCount:{
      type: Boolean,
      default: false,
    }
  },
  dicts: ['jiayuhua_warehouse_status'],
  data() {
    return {

      dialog: {
        selectStorage: false,
        buttonStatus: true,
        selectProduct:false,
      },
      activeName: 'purchase',


      selectOutboundOrderList:[],

      select: {
        input: false,
        query: false,
      },

      tabClickIndex: null, // 点击的单元格
      tabClickLabel: '', // 当前点击的列名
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
      // 出库单表格数据
      outbound_orderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        companyId: null,
        companyName: null,
        outboundDate: null,
        orderStatus: null,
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
  },

  watch:{
    outboundOrders(val){
      // console.log('子组件监听父组件',val)
      this.outbound_orderList = val
    }
  },
  methods: {
    /** 查询出库单列表 */
    getList() {

      this.outbound_orderList = this.outboundOrders
      this.loading = false;
    },
    // 取消按钮
    cancel() {
      this.dialog.buttonStatus = true;
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        outboundOrderId: null,
        companyId: null,
        companyName: null,
        outboundDate: null,
        orderStatus: null,
        productCount:null,
        productId:null,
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
      this.ids = selection.map(item => item.outboundOrderId)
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
      this.title = "添加出库单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const outboundOrderId = row.outboundOrderId || this.ids
      getOutbound_order(outboundOrderId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改出库单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      let map = new Map()
      let result = this.outbound_orderList.concat(this.selectOutboundOrderList).filter(item => !map.has(item.outboundOrderId) && map.set(item.outboundOrderId, 1))
      this.outbound_orderList = result
      this.$emit('selectOutboundData',this.outbound_orderList)
      this.$refs['outboundOrderRef'].clearCheck()
      this.open = false;
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      let _that = this
      const outboundOrderIds = row.outboundOrderId || this.ids;
      _that.$modal.confirm('是否确认移除出库单编号为"' + outboundOrderIds + '"的数据项？').then(function () {
        _that.outbound_orderList = _that.outbound_orderList.filter( item => {
          return !outboundOrderIds.includes(item.outboundOrderId)
        })
        _that.$emit('selectOutboundData',_that.outbound_orderList)
      }).then(() => {

        this.$modal.msgSuccess("移除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/outbound_order/export', {
        ...this.queryParams
      }, `outbound_order_${new Date().getTime()}.xlsx`)
    },



    SelectStorageOrderIds (data){
      console.log('子组件返回数据',data)
      this.selectOutboundOrderList = data
    },

    quotationProduct(row, column) {
      row[column.id + "Show"] = false
    },

    tableRowClassName({ row, rowIndex }) {
      // 把每一行的索引放进row
      row.index = rowIndex
    },
    // 添加明细原因 row 当前行 column 当前列
    tabClick(row, column, cell, event) {
      switch (column.label) {
        case '商品数量':
          this.tabClickIndex = row.index
          this.tabClickLabel = column.label
          break
        // case '判责金额(元)':
        //   this.tabClickIndex = row.index
        //   this.tabClickLabel = column.label
        //   break
        // case '备注':
        //   this.tabClickIndex = row.index
        //   this.tabClickLabel = column.label
        //   break
        default: return
      }
      console.log('添加明细原因', this.tabClickIndex, row, column, cell, event)
    },
    // 失去焦点初始化
    inputBlur(row, event, column) {
      this.tabClickIndex = null
      this.tabClickLabel = ''
    },



  }
};
</script>
