<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">

    <el-form-item label="sku" prop="sku">
        <el-input
          v-model="queryParams.sku"
          placeholder="请输入sku"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="店铺sku" prop="storeSku">
        <el-input
          v-model="queryParams.storeSku"
          placeholder="请输入店铺sku"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单日期">
        <el-date-picker
          v-model="dateRangeOrderDate"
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
      <el-form-item label="店铺" prop="storeName">
        <div @click="onStoreSelectClick(queryParams)">
          <el-input
            v-model="queryParams.storeName"
            placeholder="请选择店铺"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </div>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="orderList">
      <el-table-column label="店铺" align="center" prop="storeName"/>
      <el-table-column label="sku" align="center" prop="sku"/>
      <el-table-column label="店铺sku" align="center" prop="storeSku"/>
      <el-table-column label="交货日期" align="center" prop="deliveryDate">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.deliveryDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="订单数量" align="center" prop="orderCount"/>
      <el-table-column label="出库数量" align="center">
        <template slot-scope="scope">
          {{ scope.row.orderCount - scope.row.preOutCount }}
        </template>
      </el-table-column>
      <el-table-column label="未完成订单数量" align="center" prop="preOutCount"/>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleViewRelatedOrders(scope.row)"
          >查看相关订单
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 选择店铺对话框 -->
    <el-dialog title="选择店铺" :visible.sync="storeSelect.open" width="80vw" append-to-body>
      <store :single-select="true" @onSingleSelect="onStoreResponse"/>
    </el-dialog>

    <!-- 选择负责人对话框 -->
    <el-dialog title="选择负责人" :visible.sync="responseSelect.open" width="80vw" append-to-body>
      <user :single-select="true" @onSingleSelect="onResponseResponse"/>
    </el-dialog>

    <!-- 选择商品对话框 -->
    <el-dialog title="选择商品" :visible.sync="productSelect.open" width="80vw" append-to-body>
      <product :single-select="true" @onSingleSelect="onProductResponse"/>
    </el-dialog>

    <!-- 相关订单列表弹窗 -->
    <el-dialog title="相关订单列表" :visible.sync="relatedOrdersDialog.open" width="80vw" append-to-body>
      <el-table v-loading="relatedOrdersDialog.loading" :data="relatedOrdersDialog.list">
        <el-table-column label="订单号" align="center" prop="orderNo" width="180"/>
        <el-table-column label="订单日期" align="center" prop="orderDate" width="100"/>
        <el-table-column label="店铺名称" align="center" prop="storeName" width="150"/>
        <el-table-column label="负责人" align="center" prop="responseName" width="100"/>
        <el-table-column label="订单类型" align="center" prop="type" width="100">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.ym_order_type" :value="scope.row.type"/>
          </template>
        </el-table-column>
        <el-table-column label="订单状态" align="center" prop="status" width="100">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.ym_order_status" :value="scope.row.status"/>
          </template>
        </el-table-column>
        <el-table-column label="完成状态" align="center" prop="isCompleted" width="100">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.ym_completed_status" :value="scope.row.isCompleted"/>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleEditOrder(scope.row)"
            >编辑
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination
        v-show="relatedOrdersDialog.total>0"
        :total="relatedOrdersDialog.total"
        :page.sync="relatedOrdersDialog.pageNum"
        :limit.sync="relatedOrdersDialog.pageSize"
        @pagination="getRelatedOrders"
      />
    </el-dialog>

    <!-- 订单编辑弹窗 - 复用订单模块的表单 -->
    <el-dialog :title="orderEditDialog.title" :visible.sync="orderEditDialog.open" width="80vw" append-to-body
               @close="handleOrderEditClose">
      <el-form ref="orderEditForm" :model="orderEditDialog.form" :rules="orderEditDialog.rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="6">
            <el-form-item label="订单日期" prop="orderDate">
              <el-date-picker clearable
                              v-model="orderEditDialog.form.orderDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择订单日期">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="单号" prop="orderNo">
              <el-input v-model="orderEditDialog.form.orderNo" placeholder="为空时自动生成"/>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="店铺" prop="storeName">
              <div @click="onStoreSelectClick(orderEditDialog.form)">
                <el-input v-model="orderEditDialog.form.storeName" placeholder="请选择店铺" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="负责人" prop="responseName">
              <div @click="onResponseSelectClick(orderEditDialog.form)">
                <el-input v-model="orderEditDialog.form.responseName" placeholder="请选择负责人" readonly/>
              </div>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="订单类型" prop="type">
              <el-select v-model="orderEditDialog.form.type" placeholder="请选择订单类型">
                <el-option
                  v-for="dict in dict.type.ym_order_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="状态" prop="status">
              <el-select v-model="orderEditDialog.form.status" placeholder="请选择状态">
                <el-option
                  v-for="dict in dict.type.ym_order_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="orderEditDialog.form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="center">订单详情信息</el-divider>
        <div class="order-detail-container">
          <el-row :gutter="10" class="mb8">
            <el-col :span="1.5">
              <el-button type="success" icon="el-icon-circle-plus-outline" size="mini" @click="selectProduct">添加产品
              </el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteOrderDetail">删除
              </el-button>
            </el-col>
          </el-row>
          <el-table :data="orderEditDialog.orderDetailList" :row-class-name="getOrderDetailRowClass"
                    @selection-change="handleOrderDetailSelectionChange" ref="orderDetail" max-height="400">
            <el-table-column type="selection" width="50" align="center"/>
            <el-table-column label="序号" align="center" prop="index" width="50"/>
            <el-table-column label="店铺SKU" prop="storeSku" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.storeSku" placeholder="请输入店铺SKU"/>
              </template>
            </el-table-column>
            <el-table-column label="sku" prop="sku" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.sku" placeholder="请输入sku"/>
              </template>
            </el-table-column>
            <el-table-column label="商品编号" prop="productNo" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.productNo" placeholder="请输入商品编号"/>
              </template>
            </el-table-column>
            <el-table-column label="单价" prop="unitPrice" width="150">
              <template slot-scope="scope">
                <el-input v-model="scope.row.unitPrice" placeholder="请输入单价"/>
              </template>
            </el-table-column>
            <el-table-column label="交货日期" prop="deliveryDate" width="230">
              <template slot-scope="scope">
                <el-date-picker clearable
                                v-model="scope.row.deliveryDate"
                                type="date"
                                value-format="yyyy-MM-dd"
                                placeholder="请选择交货日期">
                </el-date-picker>
              </template>
            </el-table-column>
            <el-table-column label="数量" prop="count" width="250">
              <template slot-scope="scope">
                <el-input-number v-model="scope.row.count" placeholder="请输入数量"/>
              </template>
            </el-table-column>
            <el-table-column label="待出库数量" prop="preOutCount" width="250">
              <template slot-scope="scope">
                <el-input-number v-model="scope.row.preOutCount" placeholder="请输入待出库数量"/>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitOrderEdit">确 定</el-button>
        <el-button @click="cancelOrderEdit">取 消</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {listOrder, listOrderByAnalyzeCondition, getOrder, updateOrder} from "@/api/order/order";
import Store from "@/views/doc/store/index.vue";
import User from "@/views/system/user/index.vue";
import Product from "@/views/doc/product/index.vue";
import {orderAnalyze, orderStatistics} from "@/api/business";

export default {
  name: "Order_analyze",
  components: {Product, User, Store},
  dicts: ['ym_order_status', 'ym_order_type', 'ym_completed_status'],
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false,
    },
  },
  data() {
    return {
      storeSelect: {
        open: false,
        current: {},
      },
      responseSelect: {
        open: false,
        current: {},
      },
      productSelect: {
        open: false,
        current: {},
      },
      // 相关订单列表弹窗
      relatedOrdersDialog: {
        open: false,
        loading: false,
        list: [],
        total: 0,
        pageNum: 1,
        pageSize: 10,
        queryParams: {}
      },
      // 订单编辑弹窗
      orderEditDialog: {
        open: false,
        title: "编辑订单",
        form: {},
        orderDetailList: [],
        highlightCondition: {}, // 用于高亮匹配的商品行
        rules: {
          orderDate: [
            {required: true, message: "订单日期不能为空", trigger: "blur"}
          ],
          storeName: [
            {required: true, message: "店铺不能为空", trigger: "blur"}
          ],
          responseName: [
            {required: true, message: "负责人不能为空", trigger: "blur"}
          ],
          type: [
            {required: true, message: "订单类型不能为空", trigger: "change"}
          ],
          status: [
            {required: true, message: "状态不能为空", trigger: "change"}
          ]
        }
      },
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedOrderDetail: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 订单表格数据
      orderList: [],
      // 订单详情表格数据
      orderDetailList: [],
      // 弹出层标题
      title: "",
      // 更新时间时间范围
      dateRangeOrderDate: [],
      // 更新时间时间范围
      dateRangeDeliveryDate: [],
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderDate: null,
        orderNo: null,
        deliveryDate: null,
        storeId: null,
        storeName: null,
        responseId: null,
        responseName: null,
        type: null,
        status: null,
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
    onStoreSelectClick(row) {
      this.storeSelect.current = row;
      this.storeSelect.open = true;
    },
    onStoreResponse(data) {
      this.storeSelect.current.storeId = data.id;
      this.storeSelect.current.storeName = data.name;
      this.storeSelect.open = false;
    },
    onResponseSelectClick(row) {
      this.responseSelect.current = row;
      this.responseSelect.open = true;
    },
    onResponseResponse(data) {
      this.responseSelect.current.responseId = data.userId;
      this.responseSelect.current.responseName = data.nickName;
      this.responseSelect.open = false;
    },
    onProductSelectClick(row) {
      this.productSelect.current = row;
      this.productSelect.open = true;
    },
    onProductResponse(data) {
      // 添加产品到订单编辑表单
      const newDetail = {
        categoryId: data.categoryId,
        categoryName: data.categoryName,
        productId: data.id,
        img: data.img,
        jan: data.jan,
        productNo: data.productNo,
        sku: data.sku,
        storeSku: data.storeSku,
        typeId: data.typeId,
        typeName: data.typeName,
        unitPrice: data.unitPrice,
        year: data.year,
        count: 1,
        preOutCount: 1,
        deliveryDate: null
      };
      this.orderEditDialog.orderDetailList.push(newDetail);
      this.productSelect.open = false;
    },
    /** 查询订单列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.dateRangeOrderDate && '' != this.dateRangeOrderDate) {
        this.queryParams.params["beginOrderDate"] = this.dateRangeOrderDate[0];
        this.queryParams.params["endOrderDate"] = this.dateRangeOrderDate[1];
      }
      if (null != this.dateRangeDeliveryDate && '' != this.dateRangeDeliveryDate) {
        this.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
        this.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
      }
      orderAnalyze(this.queryParams).then(response => {
        this.orderList = response.data;
        this.total = response.data.length;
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
        orderDate: null,
        orderNo: null,
        deliveryDate: null,
        storeId: null,
        storeName: null,
        responseId: null,
        responseName: null,
        type: null,
        status: null,
        remark: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.orderDetailList = [];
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
    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row)
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('index/order/analyze/export', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    },
    /** 查看相关订单 */
    handleViewRelatedOrders(row) {
      // 保存查询条件
      this.relatedOrdersDialog.queryParams = {
        sku: row.sku,
        storeSku: row.storeSku,
        storeName: this.queryParams.storeName,
        params: {}
      };
      if (null != this.dateRangeOrderDate && '' != this.dateRangeOrderDate) {
        this.relatedOrdersDialog.queryParams.params["beginOrderDate"] = this.dateRangeOrderDate[0];
        this.relatedOrdersDialog.queryParams.params["endOrderDate"] = this.dateRangeOrderDate[1];
      }
      if (null != this.dateRangeDeliveryDate && '' != this.dateRangeDeliveryDate) {
        this.relatedOrdersDialog.queryParams.params["beginDeliveryDate"] = this.dateRangeDeliveryDate[0];
        this.relatedOrdersDialog.queryParams.params["endDeliveryDate"] = this.dateRangeDeliveryDate[1];
      }
      // 重置分页
      this.relatedOrdersDialog.pageNum = 1;
      this.relatedOrdersDialog.pageSize = 10;
      // 打开弹窗
      this.relatedOrdersDialog.open = true;
      // 加载数据
      this.getRelatedOrders();
    },
    /** 获取相关订单列表 */
    getRelatedOrders() {
      this.relatedOrdersDialog.loading = true;
      const params = {
        ...this.relatedOrdersDialog.queryParams,
        pageNum: this.relatedOrdersDialog.pageNum,
        pageSize: this.relatedOrdersDialog.pageSize
      };
      listOrderByAnalyzeCondition(params).then(response => {
        this.relatedOrdersDialog.list = response.rows;
        this.relatedOrdersDialog.total = response.total;
        this.relatedOrdersDialog.loading = false;
      });
    },
    /** 编辑订单 */
    handleEditOrder(row) {
      // 保存当前的查询条件,用于高亮匹配的商品行
      this.orderEditDialog.highlightCondition = {
        sku: this.relatedOrdersDialog.queryParams.sku,
        storeSku: this.relatedOrdersDialog.queryParams.storeSku
      };

      getOrder(row.id).then(response => {
        this.orderEditDialog.form = response.data;
        this.orderEditDialog.orderDetailList = response.data.orderDetailList || [];
        this.orderEditDialog.open = true;

        // 等待DOM更新后,滚动到匹配的行
        this.$nextTick(() => {
          this.scrollToMatchedRow();
        });
      });
    },
    /** 提交订单编辑 */
    submitOrderEdit() {
      this.$refs["orderEditForm"].validate(valid => {
        if (valid) {
          this.orderEditDialog.form.orderDetailList = this.orderEditDialog.orderDetailList;
          updateOrder(this.orderEditDialog.form).then(response => {
            this.$modal.msgSuccess("修改成功");
            this.orderEditDialog.open = false;
            // 刷新相关订单列表
            this.getRelatedOrders();
            // 刷新订单分析数据
            this.getList();
          }).catch(error => {
            console.error("更新订单失败:", error);
            this.$modal.msgError("修改失败,请检查数据是否正确");
          });
        } else {
          this.$modal.msgError("请完善必填信息");
          return false;
        }
      });
    },
    /** 取消订单编辑 */
    cancelOrderEdit() {
      this.orderEditDialog.open = false;
      this.resetOrderEditForm();
    },
    /** 关闭订单编辑弹窗 */
    handleOrderEditClose() {
      this.resetOrderEditForm();
    },
    /** 重置订单编辑表单 */
    resetOrderEditForm() {
      this.orderEditDialog.form = {};
      this.orderEditDialog.orderDetailList = [];
      this.orderEditDialog.highlightCondition = {};
      this.checkedOrderDetail = [];
      this.$nextTick(() => {
        if (this.$refs.orderEditForm) {
          this.$refs.orderEditForm.resetFields();
        }
      });
    },
    /** 获取订单详情行的class */
    getOrderDetailRowClass({row, rowIndex}) {
      // 设置序号
      row.index = rowIndex + 1;

      // 检查是否匹配查询条件
      const condition = this.orderEditDialog.highlightCondition;
      if (!condition || Object.keys(condition).length === 0) {
        return '';
      }

      // 匹配逻辑:任意一个条件匹配即高亮
      let isMatch = false;
      if (condition.sku && row.sku && row.sku.includes(condition.sku)) {
        isMatch = true;
      }
      if (condition.storeSku && row.storeSku && row.storeSku.includes(condition.storeSku)) {
        isMatch = true;
      }

      return isMatch ? 'highlight-row' : '';
    },
    /** 滚动到匹配的行 */
    scrollToMatchedRow() {
      const condition = this.orderEditDialog.highlightCondition;
      if (!condition || Object.keys(condition).length === 0) {
        return;
      }

      // 查找第一个匹配的行索引
      const matchedIndex = this.orderEditDialog.orderDetailList.findIndex(item => {
        if (condition.sku && item.sku && item.sku.includes(condition.sku)) {
          return true;
        }
        if (condition.storeSku && item.storeSku && item.storeSku.includes(condition.storeSku)) {
          return true;
        }
        return false;
      });

      if (matchedIndex !== -1) {
        // 使用setTimeout确保表格已经渲染完成
        setTimeout(() => {
          const table = this.$refs.orderDetail;
          if (table && table.$el) {
            // 找到匹配行的DOM元素
            const rows = table.$el.querySelectorAll('.el-table__body-wrapper tbody tr');
            if (rows[matchedIndex]) {
              // 滚动到该行
              rows[matchedIndex].scrollIntoView({
                behavior: 'smooth',
                block: 'center'
              });
            }
          }
        }, 300);
      }
    },
    /** 添加产品 */
    selectProduct() {
      this.productSelect.open = true;
    },
    /** 删除订单详情 */
    handleDeleteOrderDetail() {
      if (this.checkedOrderDetail.length == 0) {
        this.$modal.msgError("请先选择要删除的订单详情数据");
      } else {
        const orderDetailList = this.orderEditDialog.orderDetailList;
        const checkedOrderDetail = this.checkedOrderDetail;
        this.orderEditDialog.orderDetailList = orderDetailList.filter(function (item) {
          return checkedOrderDetail.indexOf(item) == -1
        });
      }
    },
    /** 订单详情选择 */
    handleOrderDetailSelectionChange(selection) {
      this.checkedOrderDetail = selection;
    }
  }
};
</script>

<style scoped>
/* 订单详情容器 - 固定高度并内部滚动 */
.order-detail-container {
  max-height: 450px;
  overflow-y: auto;
  padding-right: 10px;
}

/* 高亮匹配的订单详情行 */
::v-deep .el-table .highlight-row {
  background-color: #ecf5ff !important;
  font-weight: bold;
}

::v-deep .el-table .highlight-row:hover > td {
  background-color: #d9ecff !important;
}
</style>
