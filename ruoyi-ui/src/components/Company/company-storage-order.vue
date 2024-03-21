<template>
  <div class="app-container">

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:storage_order:add']"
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
<!--          v-hasPermi="['business:storage_order:edit']"-->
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
          v-hasPermi="['business:storage_order:remove']"
          :disabled="multiple"
          icon="el-icon-delete"
          plain
          size="mini"
          type="danger"
          @click="handleDelete"
        >移除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:storage_order:export']"
          :disabled="dialog.buttonStatus"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          @click="handleAdvanced('0')"
        >先进先出
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          :disabled="dialog.buttonStatus"
          v-hasPermi="['business:storage_order:export']"
          icon="el-icon-download"
          plain
          size="mini"
          type="warning"
          @click="handlePriceRanking('1')"
        >采购价高优先
        </el-button>
      </el-col>

      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>
    <el-table v-loading="loading" :data="storage_orderList"
              :cell-style="tableCellStyle"
              @selection-change="handleSelectionChange"
              :row-class-name="tableRowClassName"
              @cell-click="tabClick"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" type="index" label="No." />
      <el-table-column align="center" label="入库id" prop="storageOrderId"/>
      <el-table-column align="center" label="仓库名称" prop="companyName" width="220"/>
      <el-table-column align="center" label="入库日期" prop="storageDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.storageDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column align="center" label="商品数量" prop="productCount" width="120" >
        <template v-slot="scope">
            <span v-if="scope.row.index === tabClickIndex && tabClickLabel === '商品数量'">
              <el-input
                type="number"
                v-model="scope.row.productCount"
                :blur="inputBlur"

                size="mini"
                @blur="inputBlur"/>
            </span>
          <span v-else>{{ scope.row.productCount || fMoney }}</span>
        </template>
<!--        <template v-slot="scope">-->
<!--          <el-input type="number" v-if="scope.row[scope.column.id + 'Show']"-->
<!--                    v-model="scope.row.productCount"-->
<!--                    @blur="quotationProduct(scope.row,scope.column)"-->
<!--          ></el-input>-->
<!--          <span v-else>{{ scope.row.productCount }}</span>-->
<!--        </template>-->

      </el-table-column>
      <el-table-column align="center" label="入库单状态:0-待入库;1-已入库;2-已出清" prop="orderStatus"/>
      <el-table-column align="center" label="费用信息" prop="feeInfo"/>
      <el-table-column align="center" label="损耗" prop="loss"/>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" v-if="!singleSelect">
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['business:storage_order:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:storage_order:remove']"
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

    <!-- 添加或修改入库单对话框 -->
    <el-dialog title="选择入库单" :visible.sync="open" append-to-body width="80vw">
       <storageOrder ref="stoOrder" :singleSelect="true" @listStorageOrder = "SelectStorageOrderIds"></storageOrder>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">提交</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择仓储" :visible.sync="dialog.selectStorage" width="60vw" append-to-body>
      <storageCompany :single-select="true" :operatingState="true" v-on:StorageCompany = 'showStorageCompany'  />
    </el-dialog>
  </div>
</template>

<script>
import {
  addStorage_order,
  delStorage_order,
  getStorage_order,
  getRecommended,
  listStorage_order,
  updateStorage_order
} from "@/api/business/storage_order";

import storageCompany from "@/views/business/storage_company/index.vue";
import storageOrder from "@/views/business/storage_order/index.vue";

export default {
  components: {storageCompany,storageOrder},
  name: "Storage_order",
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },

    singleSelectProduct:{
      type: Boolean,
      default: false,
    },
    storageOrders: Array,
    // 入库单表格数据
    //storage_orderList: Array,

    companyId: {
      type: Number,
      default: 0
    },
    productId: {
      type: Number,
      default: 0
    },
    productTotal:{
      type: Number,
      default: 0
    }

  },
  data() {
    return {

      dialog: {
        selectStorage: false,
        selectStorageAgreement:false,
        buttonStatus: true,
      },

      select: {
        input: false,
        query: false,
      },
      fMoney: '0',
      tabClickIndex: null, // 点击的单元格
      tabClickLabel: '', // 当前点击的列名
      selectStorageOrderList:[],

      storageOrderNoMap:[],
      randomKey: Math.random(),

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
      // 入库单表格数据
      storage_orderList: [],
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
        storageDate: null,
        orderStatus: null,
        feeInfo: null,
        loss: null,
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


  computed:{
    query(){
      return[this.productId,this.companyId]
    }
  },
  watch:{
    storageOrders(val){
      // console.log('子组件监听父组件',val)
      this.storage_orderList = val
    },
      query:{
      handler(val){
        console.log('val',val)
        if (val[0]!==0 && val[1]!==0){
          this.dialog.buttonStatus = false
        }else {
          this.dialog.buttonStatus = true
        }
      },
        deep:true,
        immediate:true
    }
  },
  methods: {


    setCompanyId(companyId) {
     // console.log('接受仓库id',companyId)
      this.companyId = companyId;
    },


    /** 查询入库单列表 */
    getList() {

        this.storage_orderList = this.storageOrders
        this.loading = false;
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        storageOrderId: null,
        companyId: null,
        companyName: null,
        storageDate: null,
        orderStatus: null,
        feeInfo: null,
        loss: null,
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
      this.ids = selection.map(item => item.storageOrderId)
      console.log('xua',selection)
      //this.storageOrderNoMap = selection.map(item=>item.purchaseOrderNo)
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
      this.title = "添加入库单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const storageOrderId = row.storageOrderId || this.ids
      getStorage_order(storageOrderId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改入库单";
      });
    },
    /** 提交按钮 */
    submitForm() {
      let map = new Map()
      let result = this.storage_orderList.concat(this.selectStorageOrderList).filter(item => !map.has(item.storageOrderId) && map.set(item.storageOrderId, 1))
      this.storage_orderList = result
      this.$emit('selectStorageData',this.storage_orderList)
      this.$refs['stoOrder'].clearCheck()

      this.open = false;
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      let _that = this
      const storageOrderIds = row.storageOrderId || _that.ids;
      _that.$modal.confirm('是否确认移除入库单编号为"' + storageOrderIds + '"的数据项？').then(function () {
        _that.storage_orderList = _that.storage_orderList.filter( item => {
          return !storageOrderIds.includes(item.storageOrderId)
        })
        _that.$emit('selectStorageData',_that.storage_orderList)
      }).then(() => {
        //this.getList();
        this.$modal.msgSuccess("移除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/storage_order/export', {
        ...this.queryParams
      }, `storage_order_${new Date().getTime()}.xlsx`)
    },
    selectCompanyClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectStorage = true;
    },

    onSelectStorageAgreementClick(type){
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectStorageAgreement = true;
    },
    // onRowClick(row) {
    //   if (!this.singleSelect) {
    //     return;
    //   }
    //
    //   this.$emit('onSingleSelect', row)
    // },


    showStorageCompany(row){
      if (this.select.input) {
        this.form.companyId = row.companyId;
        this.form.companyName = row.companyName;
      }
      if (this.select.query) {
        this.queryParams.companyId = row.companyId;
        this.queryParams.companyName = row.companyName;
      }
      this.dialog.selectStorage = false;
      this.select.input = false;
      this.select.query = false;
    },

    SelectStorageOrderIds (data){
      //console.log('data222',data)
      this.selectStorageOrderList = data
    },

    tableRowClassName({ row, rowIndex }) {
      // 把每一行的索引放进row
      row.index = rowIndex
    },
    // 添加明细原因 row 当前行 column 当前列
    tabClick(row, column, cell, event) {
      switch (column.label) {
        // case '原因说明':
        //   this.tabClickIndex = row.index
        //   this.tabClickLabel = column.label
        //   break
        case '商品数量':
          this.tabClickIndex = row.index
          this.tabClickLabel = column.label
          break
        // case '备注':
        //   this.tabClickIndex = row.index
        //   this.tabClickLabel = column.label
        //   break
        // default: return
      }
      //console.log('添加明细原因', this.tabClickIndex, row, column, cell, event)

    },
    // 失去焦点初始化
    inputBlur(row, event, column) {
      this.tabClickIndex = null
      this.tabClickLabel = ''
    },

    tableCellStyle({row, column}) {
      if (column.label === '单价' || column.label === '商品数量') {
        return {background: 'yellow'}
      }
    },
    handleAdvanced(suggestType){
      console.log('productTotal',this.productTotal)
      if (this.productTotal<=0){

        return this.$modal.msgError('请选择商品总数量')
      }
      let data = []
      data.companyId = this.companyId
      data.productId = this.productId
      data.suggestType = suggestType
      data.productTotal = this.productTotal
      getRecommended(data).then(response=>{
        console.log('推荐信息',response)
      })


      console.log('2222',this.companyId,this.productId)
    },
    handlePriceRanking(suggestType){

    },

  }
};
</script>
