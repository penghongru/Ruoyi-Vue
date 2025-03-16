<template>
  <div class="app-container">
    <!-- 搜索区域 -->
    <order-search 
      ref="orderSearch"
      :show-search="showSearch"
      :order-type="orderType"
      :status="status"
      @query="handleQuery"
      @reset="resetQuery">
    </order-search>

    <!-- 按钮工具栏 -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button 
          type="primary" 
          plain 
          icon="el-icon-plus" 
          size="mini" 
          @click="handleAdd"
          v-hasPermi="['order:' + orderType + ':add']">新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button 
          type="success" 
          plain 
          icon="el-icon-edit" 
          size="mini" 
          :disabled="single" 
          @click="handleUpdate"
          v-hasPermi="['order:' + orderType + ':edit']">修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button 
          type="danger" 
          plain 
          icon="el-icon-delete" 
          size="mini" 
          :disabled="multiple" 
          @click="handleDelete"
          v-hasPermi="['order:' + orderType + ':remove']">删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button 
          type="warning" 
          plain 
          icon="el-icon-download" 
          size="mini" 
          @click="handleExport"
          v-hasPermi="['order:' + orderType + ':export']">导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="handleRefresh"></right-toolbar>
    </el-row>

    <!-- 订单列表 -->
    <el-table
      v-loading="loading"
      :data="orderList"
      @selection-change="handleSelectionChange"
      @row-click="onRowClick"
      border
      style="width: 100%"
      :table-layout="'fixed'">
      <el-table-column type="selection" width="45" align="center" />
      <el-table-column label="编号" align="center" prop="id" width="60" />
      <el-table-column label="订单类型" align="center" prop="type" min-width="80" show-overflow-tooltip>
        <template slot-scope="scope">
          <el-tag 
            :type="getOrderTypeType(scope.row.type)" 
            size="mini"
            effect="plain">
            {{ getOrderTypeLabel(scope.row.type) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="单号" align="center" prop="code" min-width="160" show-overflow-tooltip />
      <el-table-column label="客户" align="center" prop="customerName" min-width="120" show-overflow-tooltip />
      <el-table-column label="电话" align="center" prop="phone" min-width="120" show-overflow-tooltip />
      <el-table-column label="业务员" align="center" prop="businessName" min-width="100" show-overflow-tooltip />
      <el-table-column label="下单人" align="center" prop="orderPeople" min-width="100" show-overflow-tooltip />
      <el-table-column label="下单日期" align="center" prop="orderDate" min-width="100" show-overflow-tooltip />
      <el-table-column label="出货日期" align="center" prop="deliveryDate" min-width="100" show-overflow-tooltip />
      <el-table-column label="出货方式" align="center" prop="deliveryMethod" min-width="100" show-overflow-tooltip>
        <template slot-scope="scope">
          <el-tag 
            :type="getDeliveryMethodType(scope.row.deliveryMethod)" 
            size="mini"
            effect="plain">
            {{ getDeliveryMethodLabel(scope.row.deliveryMethod) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="总金额" align="center" prop="totalAmount" min-width="90" show-overflow-tooltip class-name="el-table-column--money">
        <template slot-scope="scope">
          {{ scope.row.totalAmount | numberFormat }}
        </template>
      </el-table-column>
      <el-table-column label="利润" align="center" prop="profit" min-width="90" show-overflow-tooltip class-name="el-table-column--money">
        <template slot-scope="scope">
          {{ scope.row.profit | numberFormat }}
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" min-width="120" show-overflow-tooltip>
        <template slot-scope="scope">
          <span v-if="scope.row.remark" class="remark-content">{{ scope.row.remark }}</span>
          <span v-else class="remark-empty">暂无备注</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" min-width="150" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['order:' + orderType + ':edit']">修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['order:' + orderType + ':remove']">删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 多选按钮 -->
    <el-row v-if="multipleSelect" class="mb8" style="margin-top: 15px;">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-check" size="mini" @click="onMultipleSelectSure">确定</el-button>
      </el-col>
    </el-row>

    <!-- 分页 -->
    <pagination
      v-if="!multipleSelect"
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList" />

    <!-- 添加或修改订单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="80vw" append-to-body>
      <el-form :model="form" class="order-editor-form">
        <!-- 订单表单 -->
        <order-form 
          ref="orderForm" 
          v-model="form"
          :order-product-list="orderProductList"
          @type-change="handleTypeChange">
        </order-form>

        <!-- 产品管理 -->
        <product-management 
          ref="productManagement" 
          v-model="orderProductList"
          :order-type="form.type"
          @total-amount-changed="updateOrderTotals"
          @spec-param-changed="handleSpecParamChange"
          @product-removed="updateOrderTotals"
          @spec-removed="updateOrderTotals">
        </product-management>
      </el-form>
      
      <!-- 对话框底部按钮 -->
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import OrderSearch from './components/OrderSearch';
import OrderForm from './components/OrderForm';
import ProductManagement from './components/ProductManagement';
import { getOrder } from '@/api/order/order';
import { loadOrderDetail, saveOrder, getOrderList, removeOrder } from '@/api/services/orderService';
import { calculateTotalWeight, calculateTotalVolume, calculateProfit } from './utils/calculationUtils';

export default {
  name: 'Order',
  
  components: {
    OrderSearch,
    OrderForm,
    ProductManagement
  },
  
  props: {
    // 数量限制
    singleSelect: {
      type: Boolean,
      default: false
    },
    multipleSelect: {
      type: Boolean,
      default: false
    },
    orderType: {
      type: String,
      default: null
    },
    status: {
      type: String,
      default: null
    }
    },
  
  dicts: ['cw_order_delivery_method'],
  
  // 添加过滤器
  filters: {
    /**
     * 数字格式化过滤器，将数字格式化为带千分位的字符串
     * @param {Number} value 要格式化的数字
     * @returns {String} 格式化后的字符串
     */
    numberFormat(value) {
      if (!value && value !== 0) return '';
      
      // 确保是数字
      const num = Number(value);
      if (isNaN(num)) return value;
      
      // 格式化为两位小数的千分位格式
      return num.toLocaleString('zh-CN', {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
      });
    }
  },
  
  data() {
    return {
      // 遮罩层
      loading: false,
      // 选中数组
      selection: [],
      // 选中的ID
      ids: [],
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
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 订单产品列表
      orderProductList: [],
      // 表单参数
      form: {},
      // 查询参数
      queryParams: {},
      // 刷新按钮锁
      refreshLock: false,
      // 刷新按钮计时器
      refreshTimer: null
    };
  },
  
  created() {
    this.getList();
  },

  beforeDestroy() {
    // 在组件销毁前清除计时器
    if (this.refreshTimer) {
      clearTimeout(this.refreshTimer);
      this.refreshTimer = null;
    }
  },
  
  methods: {
    /** 查询订单列表 */
    getList() {
      // 如果已经在请求中，则不重复请求
      if (this.loading) {
        console.log('数据加载中，请稍候...');
          return;
        }

      this.loading = true;
      
      try {
        // 直接使用当前查询参数，不再触发OrderSearch组件的事件
        let params = { ...this.queryParams };
        
        // 如果有引用到orderSearch组件，直接从组件获取表单数据而不调用组件方法
        if (this.$refs.orderSearch) {
          const searchForm = this.$refs.orderSearch.form || {};
          params = {
            pageNum: params.pageNum || 1,
            pageSize: params.pageSize || 10,
            ...searchForm
          };
        }
        
        // 保存查询参数
        this.queryParams = params;
        
        // 调用API获取数据
        getOrderList(params).then(response => {
        this.orderList = response.rows;
        this.total = response.total;
        this.loading = false;
        }).catch(error => {
          console.error('获取订单列表失败:', error);
          this.$message.error('获取数据失败，请重试');
          this.loading = false;
      });
      } catch (error) {
        console.error('查询过程发生错误:', error);
        this.$message.error('发生未知错误，请刷新页面重试');
        this.loading = false;
      }
    },
    
    /** 查询单个订单详细信息 */
    async getOrder(id) {
      return new Promise((resolve, reject) => {
        getOrder(id).then(response => {
          if (response.code === 200) {
            this.form = response.data;

            // 设置订单类型（如果不存在）
            if (!this.form.type) {
              this.form.type = this.form.orderType === '1' ? '定制' : '现货';
            }

            // 处理订单产品列表
            if (this.form.orderProductList) {
              // 直接使用后端返回的处理好的产品列表
              this.orderProductList = this.form.orderProductList;
                resolve();
            } else if (this.form.orderProducts) {
              // 向下兼容，使用旧的字段名
              this.orderProductList = this.form.orderProducts;
                resolve();
            } else {
              resolve();
            }
          } else {
            this.$modal.msgError(response.msg);
            reject(new Error(response.msg));
          }
        }).catch(error => {
          console.error('获取订单详情失败:', error);
          this.$modal.msgError('获取订单详情失败');
          reject(error);
        });
      });
    },
    
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    
    // 表单重置
    reset() {
      // 先重置orderProductList，避免与form重置交叉影响
      this.orderProductList = [];
      
      this.form = {
        id: null,
        code: '',
        type: '现货',
        customerId: null,
        customerName: null,
        phone: null,
        address: null,
        businessId: null,
        businessName: null,
        orderDate: null,
        deliveryDate: null,
        installDate: null,
        deliveryMethod: null,
        totalAmount: 0,
        transFee: 0,
        tax: 0,
        installFee: 0,
        extraFee: 0,
        profit: 0,
        weight: 0,
        volume: 0,
        shelvesType: null,
        paymentCertificate: null,
        remark: null,
        refund: null,
        status: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      
      this.resetForm('form');
    },
    
    /** 搜索按钮操作 */
    handleQuery(queryParams) {
      // 更新查询参数，但不直接调用getList
      this.queryParams = queryParams;
      // 调用getList，但不通过OrderSearch组件获取查询参数
      this.getList();
    },
    
    /** 重置按钮操作 */
    resetQuery() {
      // 重置之后重新获取列表
      this.getList();
    },
    
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.selection = selection;
      this.ids = selection.map(item => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },

    onRowClick(row) {
      if (!this.singleSelect) {
        return;
      }
      this.$emit('onSingleSelect', row);
    },

    onMultipleSelectSure() {
      if (!this.multipleSelect) {
        return;
      }
      this.$emit('onMultipleSelect', this.selection);
    },
    
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      // 默认选择现货类型，但用户可以在界面上修改
      this.form.type = '现货';
      this.open = true;
      this.title = '添加订单';
    },
    
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      this.loading = true;
      const orderId = row.id || this.ids;
      loadOrderDetail(orderId).then(response => {
        // 设置表单数据（不含产品列表）
        const { orderProductList, ...formData } = response;
        this.form = formData;
        
        // 单独处理订单产品列表，避免重复更新
        console.log('接口返回的orderProductList:', response.orderProductList);
        if (response.orderProductList && Array.isArray(response.orderProductList)) {
          // 创建一个全新的数组引用，避免Vue响应式系统追踪中间状态
          const processedList = response.orderProductList.map(item => ({ ...item }));
          
          // 一次性设置产品列表
          this.$nextTick(() => {
            this.orderProductList = processedList;
            console.log('设置orderProductList完成, 长度:', this.orderProductList.length);
          });
        } else {
          console.warn('接口返回的orderProductList无效:', response.orderProductList);
          this.orderProductList = [];
        }
        
        // 打开对话框
        this.open = true;
        this.title = '修改订单';
        this.loading = false;
      }).catch(err => {
        console.error('加载订单详情失败:', err);
        this.loading = false;
        this.$message.error('加载订单详情失败，请重试');
      });
    },
    
    /** 提交按钮 */
    submitForm() {
      // 验证订单表单
      this.$refs.orderForm.validate().then(form => {
        // 保存订单产品列表
        form.orderProductList = this.orderProductList;
        // 调用接口保存订单
        saveOrder(form).then(response => {
          this.$modal.msgSuccess('操作成功');
              this.open = false;
              this.getList();
            });
      }).catch(error => {
        console.error('表单验证失败:', error);
      });
    },
    
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除订单编号为"' + ids + '"的数据项？').then(function() {
        return removeOrder(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess('删除成功');
      }).catch(() => {});
    },
    
    /** 导出按钮操作 */
    handleExport() {
      this.download('order/order/export', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`);
    },
    
    /** 处理订单类型变更 */
    handleTypeChange(val) {
      console.log('订单类型变更为:', val);
      // 更新订单类型
      this.form.type = val;
    },
    
    /** 处理规格参数变更，更新总计 */
    handleSpecParamChange() {
      this.updateOrderTotals();
    },
    
    /** 更新订单统计数据（总重量、总体积、利润） */
    updateOrderTotals() {
      // 计算总重量
      this.form.weight = calculateTotalWeight(this.orderProductList);
      // 计算总体积
      this.form.volume = calculateTotalVolume(this.orderProductList);
      // 计算利润
      this.form.profit = calculateProfit(this.form, this.orderProductList);
    },
    
    /** 显示公式依赖图 */
    showFormulaGraph() {
      // 委托给产品管理组件处理
      if (this.$refs.productManagement && this.orderProductList.length > 0) {
        const product = this.orderProductList[0];
        this.$refs.productManagement.showFormulaGraph('', product);
        } else {
        this.$message.warning('没有可用的产品数据来显示公式依赖图');
      }
    },

    /** 获取出货方式标签类型 */
    getDeliveryMethodType(deliveryMethod) {
      // 根据出货方式文本返回不同的类型
      switch (deliveryMethod) {
        case '自提':
          return 'success';
        case '装柜':
          return 'primary';
        case '待定':
          return 'warning';
        default:
          return 'info'; // 默认为info类型
      }
    },

    /** 获取出货方式标签文本 */
    getDeliveryMethodLabel(deliveryMethod) {
      // 直接返回文本值，因为值本身就是文本
      return deliveryMethod || '未知';
    },

    /** 获取订单类型标签类型 */
    getOrderTypeType(type) {
      // 根据订单类型返回不同的标签类型
      switch (type) {
        case '定制':
          return 'primary';
        case '现货':
          return 'success';
        default:
          return 'info'; // 默认为info类型
      }
    },

    /** 获取订单类型标签文本 */
    getOrderTypeLabel(type) {
      // 直接返回类型文本，如果为空则显示未知
      return type || '未知';
    },

    /** 处理刷新按钮点击事件 */
    handleRefresh() {
      // 如果已经在刷新中，直接返回
      if (this.refreshLock) {
        console.log('刷新操作已在进行中，请稍候...');
        return;
      }

      // 设置锁定状态
      this.refreshLock = true;
      console.log('执行刷新操作');
      
      // 执行查询，但不通过OrderSearch组件获取查询参数
      this.getList();
      
      // 延迟解锁，防止短时间内连续触发
      this.refreshTimer = setTimeout(() => {
        this.refreshLock = false;
        console.log('刷新操作已完成，解除锁定');
      }, 800);
    }
  }
};
</script>

<style scoped>
.order-editor-form {
  padding: 10px 10px 0px 10px;
}

/* 表格布局优化 */
.el-table {
  margin-bottom: 15px;
}

.el-table::before {
  height: 0;
}

/* 使表格行在悬停时有背景色 */
/deep/ .el-table__body tr:hover > td {
  background-color: #f0f9eb !important;
}

/* 优化表格单元格内容布局 */
/deep/ .el-table .cell {
  padding-left: 10px;
  padding-right: 10px;
}

/* 固定列样式优化 */
/deep/ .el-table .is-right-fixed {
  background-color: #fff;
  box-shadow: -2px 0 8px rgba(0, 0, 0, 0.12);
}

/* 优化数字类型列的显示 */
/deep/ .el-table-column--money .cell {
  text-align: right !important;
  font-family: "Arial", sans-serif;
  padding-right: 20px;
  color: #606266;
  font-weight: 500;
}

/* 正数显示为黑色 */
/deep/ .el-table-column--money .cell {
  color: #303133;
}

/* 负数显示为红色 */
/deep/ .el-table-column--money .cell:not(:empty):not(:only-child) {
  color: #f56c6c;
}

/* 设置表格列高 */
/deep/ .el-table td, 
/deep/ .el-table th {
  padding: 10px 0;
  height: 45px;
}

/* 表格标题样式 */
/deep/ .el-table th {
  background-color: #f5f7fa;
  color: #606266;
  font-weight: bold;
}

/* 修复表格宽度变化时的显示问题 */
/deep/ .el-table__body {
  width: 100% !important;
}

/* 确保单元格内容不会被截断 */
/deep/ .show-overflow-tooltip {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.product-management {
  margin-bottom: 5px !important;
}

.dialog-footer {
  margin-top: 0;
}
</style>
