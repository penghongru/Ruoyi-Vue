<template>
  <div class="app-container">
    <el-form v-show="showSearch" ref="queryForm" :inline="true" :model="queryParams"  label-width="85px" size="small" v-if="QueryButtonStatus==='1'">
      <el-form-item label="集装箱编号" prop="containerNo">
        <el-input
          v-model="queryParams.containerNo"
          clearable
          placeholder="请输入集装箱编号"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="商品名称" prop="productName">

        <div @click="selectUserClick('1')">
          <el-input
            v-model="queryParams.productName"
            placeholder="请输入商品名称"
            clearable
            readonly
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item label="商品数量" prop="productCount">
        <el-input
          v-model="queryParams.productCount"
          clearable
          placeholder="请输入商品数量"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品采购价" prop="productPurchasePrice">
        <el-input
          v-model="queryParams.productPurchasePrice"
          clearable
          placeholder="请输入商品采购价"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品销售价" prop="productSalesPrice">
        <el-input
          v-model="queryParams.productSalesPrice"
          clearable
          placeholder="请输入商品销售价"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button icon="el-icon-search" size="mini" type="primary" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8" v-if="ModifyButtonStatus==='1'">
      <el-col :span="1.5">
        <el-button
          v-hasPermi="['business:container:add']"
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
          v-hasPermi="['business:container:edit']"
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
          v-hasPermi="['business:container:remove']"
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
          v-hasPermi="['business:container:export']"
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

    <el-table ref="multipleTable" v-loading="loading" :data="containerList" @selection-change="handleSelectionChange"
              @row-click="onRowClick">
      <el-table-column align="center" type="selection" width="55"/>
      <el-table-column align="center" label="集装箱编号" prop="containerNo"/>
      <el-table-column align="center" label="商品名称" prop="productName"/>
      <el-table-column align="center" label="商品数量" prop="productCount"/>
      <el-table-column align="center" label="商品采购价" prop="productPurchasePrice"/>
      <el-table-column align="center" label="商品销售价" prop="productSalesPrice"/>
      <el-table-column align="center" label="备注" prop="remark"/>
      <el-table-column align="center" class-name="small-padding fixed-width" label="操作" v-if="ControlsButtonStatus==='1'">
        <template slot-scope="scope">
          <el-button
            v-hasPermi="['business:container:edit']"
            icon="el-icon-edit"
            size="mini"
            type="text"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            v-hasPermi="['business:container:remove']"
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

    <!-- 添加或修改集装箱对话框 -->
    <el-dialog :title="title" :visible.sync="open" append-to-body width="80vw">
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="集装箱编号" prop="containerNo">
              <el-input v-model="form.containerNo" placeholder="请输入集装箱编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品名称" prop="productName">
              <div @click="selectUserClick('0')">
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
            <el-form-item label="商品数量" prop="productCount">
              <el-input-number v-model="form.productCount"  :min="0" :precision="0" placeholder="请输入商品数量"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="商品采购价" prop="productPurchasePrice">
              <el-input-number v-model="form.productPurchasePrice" :precision="2" :min="0"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="商品销售价" prop="productSalesPrice">
              <el-input-number v-model="form.productSalesPrice" :precision="2" :min="0"/>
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
                placeholder="Please input"
              ></el-input>
            </el-form-item>

          </el-col>

        </el-row>
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="采购" name="purchase">
              <companyContainerPurchase


                :AddButtonStatus="'1'"
                :purchaseOrders = 'purchaseOrdersList'
                @selectPurchaseData = 'SelectPurchaseList'></companyContainerPurchase>
            </el-tab-pane>

            <el-tab-pane label="入库" name="putStorage">
              <companyStorageOrder
                :ModifyButtonStatus="'1'"
                :storageOrders = 'storageOrderList' @selectStorageData = 'SelectStorageOrderList'></companyStorageOrder>
            </el-tab-pane>


            <el-tab-pane label="出库" name="fromStorage">
              <companyOutboundOrder
                :AddButtonStatus="'1'"
                :outboundOrders = 'outboundOrderList' @selectOutboundData="SelectOutboundOrderList" ></companyOutboundOrder>
            </el-tab-pane>
            <el-tab-pane label="运输" name="transport">
              <CompanyTransport
                :TransportOrders = 'TransportList'
                @selectTransportData="SelectTransportList"
                :AddButtonStatus="'1'"></CompanyTransport>
            </el-tab-pane>
            <el-tab-pane label="销售" name="sell">
              <CompanySalesOrder
                                    :CompanySalesData = 'salesOrdersList'
                                    @selectSalesOrderData="SelectSalesOrderList"
                                    :AddButtonStatus="'1'"></CompanySalesOrder>
            </el-tab-pane>
            <el-tab-pane label="质量" name="Quality">
              <quality :container-quality="true" :container-id="form.containerId" :container-no="form.containerNo"/>
            </el-tab-pane>
            <el-tab-pane label="磅重" name="PoundWeight">Task</el-tab-pane>
            <el-tab-pane label="成本" name="cost">Task</el-tab-pane>
            <el-tab-pane label="异常" name="abnormal">Task</el-tab-pane>
          </el-tabs>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog title="选择商品" :visible.sync="dialog.selectProduct" width="60vw" append-to-body>
      <product :singleSelect="true"  @onSingleSelect="onProductSelect"/>
    </el-dialog>
<!--    <el-dialog title="添加销售" :visible.sync="dialog.selectSalesCustomer" width="60vw" append-to-body>-->
<!--      <product :singleSelect="true"  @onSingleSelect="onProductSelect"/>-->
<!--    </el-dialog>-->
  </div>
</template>

<script>
import {addContainer, delContainer, getContainer, listContainer, updateContainer} from "@/api/business/container";



export default {
  name: "Container",
  components: {Quality:()=>import ("@/components/Company/company-container.vue"),
      product:()=>import ("@/views/business/product/index.vue"),
  companyContainerPurchase:()=>import ("@/components/Company/company-container-purchase.vue"),
  companyStorageOrder:()=>import ("@/components/Company/company-storage-order.vue"),
    companyOutboundOrder:()=>import ("@/components/Company/company-outbound-order.vue"),
    CompanyTransport:()=>import ("@/components/Company/company-transport.vue"),
    CompanySalesOrder:()=>import ("@/components/Company/company-sales-order.vue"),
    headOfficeCompany:()=>import("@/components/Company/headOfficeCompany.vue")
  },
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },

    // 操作按钮状态 0/隐藏, 1/显示
    ControlsButtonStatus:{
      type: String,
      default: '1',
    },
    //增加按钮状态 0/隐藏, 1/显示
    AddButtonStatus:{
      type: String,
      default: '0',
    },
    //修改按钮状态 0/隐藏, 1/显示
    ModifyButtonStatus:{
      type: String,
      default: '1',
    },
    //查询按钮状态 0/隐藏, 1/显示
    QueryButtonStatus:{
      type: String,
      default: '1',
    },
  },
  data() {
    return {
      dialog: {
        selectProduct: false,
        selectSalesCustomer:false,
      },
      select: {
        input: false,
        query: false,
      },
      //采购单数据
      purchaseOrdersList:[],
      //入库单数据
      storageOrderList:[],
      //出库单数据
      outboundOrderList:[],
      //运输单数据
      TransportList:[],
      //销售订单数据
      salesOrdersList:[],
      //公司数据
      CompanyList:[],

      activeName: 'purchase',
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
      // 集装箱表格数据
      containerList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        containerNo: null,
        productId: null,
        productName: null,
        productCount: null,
        productPurchasePrice: null,
        productSalesPrice: null,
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
  methods: {
    /** 查询集装箱列表 */
    getList() {
      this.loading = true;
      listContainer(this.queryParams).then(response => {
        this.containerList = response.rows;
        this.total = response.total;
        this.loading = false;
      }).then(()=>{
        this.queryParams = {
          pageNum: 1,
          pageSize: 10,
          containerNo: null,
          productId: null,
          productName: null,
          productCount: null,
          productPurchasePrice: null,
          productSalesPrice: null,
        }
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
        containerId: null,
        containerNo: null,
        productId: null,
        productName: null,
        productCount: null,
        productPurchasePrice: null,
        productSalesPrice: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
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
      this.ids = selection.map(item => item.containerId)
      this.single = selection.length !== 1
      this.multiple = !selection.length

      this.$emit('listContainerOrder',selection)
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
      this.title = "添加集装箱";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const containerId = row.containerId || this.ids
      getContainer(containerId).then(response => {
        this.form = response.data;
        //console.log('集装箱数据',response.data)
        this.purchaseOrdersList = response.data.purchaseOrders
        this.storageOrderList = response.data.storageOrders
        this.outboundOrderList = response.data.outboundOrders
        this.TransportList = response.data.transports
        this.salesOrdersList = response.data.salesOrders
        this.open = true;
        this.title = "修改集装箱";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        //console.log('集装箱提交数据',this.form)
        if (valid) {
          if (this.form.containerId != null) {
            updateContainer(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
              this.dataReset()
            });
          } else {
            addContainer(this.form).then(response => {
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
      const containerIds = row.containerId || this.ids;
      this.$modal.confirm('是否确认删除集装箱编号为"' + row.containerNo + '"的数据项？').then(function () {
        return delContainer(containerIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('business/container/export', {
        ...this.queryParams
      }, `container_${new Date().getTime()}.xlsx`)
    },

    selectUserClick(type) {
      if (type === '0') {
        this.select.input = true;
      } else if (type === '1') {
        this.select.query = true;
      }
      this.dialog.selectProduct = true;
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
    handleClick(tab, event) {
      console.log(tab, event);
    },

    SelectPurchaseList(data){
      this.form.purchaseOrders = data
    },

    SelectStorageOrderList(data){
      this.form.storageOrders = data
    },
    SelectOutboundOrderList(data){
      this.form.outboundOrders = data
    },

    SelectTransportList(data){
      this.form.transports = data
    },
    SelectSalesOrderList(data){

       this.form.salesOrders = data
    },

    /**清除选中的数据**/
    clearCheck(){
      this.$refs.multipleTable.clearSelection();
    },

    dataReset(){
      this.purchaseOrdersList = []
      this.storageOrderList = []
      this.outboundOrderList = []
      this.TransportList = []
      this.salesOrdersList = []
    },

  }
};
</script>
