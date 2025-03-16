<template>
  <div class="order-search">
    <el-form 
      :model="queryParams" 
      ref="queryForm" 
      size="small" 
      :inline="true" 
      v-show="showSearch" 
      label-width="68px">
      
      <el-form-item label="单号" prop="code">
        <el-input 
          v-model="queryParams.code" 
          placeholder="请输入单号关键字" 
          clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      
      <el-form-item label="客户" prop="customerName">
        <el-input 
          v-model="queryParams.customerName" 
          placeholder="请输入客户关键字" 
          clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      
      <el-form-item label="电话" prop="phone">
        <el-input 
          v-model="queryParams.phone" 
          placeholder="请输入电话关键字" 
          clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      
      <el-form-item label="业务员" prop="businessName">
        <el-input 
          v-model="queryParams.businessName" 
          placeholder="请输入业务员关键字" 
          clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      
      <el-form-item label="下单人" prop="orderPeople">
        <el-input 
          v-model="queryParams.orderPeople" 
          placeholder="请输入下单人关键字" 
          clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      
      <el-form-item label="下单日期">
        <el-date-picker 
          v-model="dateRangeOrderDate" 
          style="width: 240px" 
          value-format="yyyy-MM-dd" 
          type="daterange"
          range-separator="-" 
          start-placeholder="开始日期" 
          end-placeholder="结束日期">
        </el-date-picker>
      </el-form-item>
      
      <el-form-item label="出货日期">
        <el-date-picker 
          v-model="dateRangeDeliveryDate" 
          style="width: 240px" 
          value-format="yyyy-MM-dd" 
          type="daterange"
          range-separator="-" 
          start-placeholder="开始日期" 
          end-placeholder="结束日期">
        </el-date-picker>
      </el-form-item>
      
      <el-form-item label="安装日期">
        <el-date-picker 
          v-model="dateRangeInstallDate" 
          style="width: 240px" 
          value-format="yyyy-MM-dd" 
          type="daterange"
          range-separator="-" 
          start-placeholder="开始日期" 
          end-placeholder="结束日期">
        </el-date-picker>
      </el-form-item>
      
      <el-form-item label="出货方式" prop="deliveryMethod">
        <el-select 
          v-model="queryParams.deliveryMethod" 
          placeholder="请选择出货方式" 
          clearable>
          <el-option 
            v-for="dict in dict.type.cw_order_delivery_method"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value" />
        </el-select>
      </el-form-item>
      
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
export default {
  name: 'OrderSearch',
  
  props: {
    // 是否显示搜索表单
    showSearch: {
      type: Boolean,
      default: true
    },
    // 订单类型
    orderType: {
      type: String,
      default: null
    },
    // 订单状态
    status: {
      type: String,
      default: null
    }
  },
  
  dicts: ['cw_order_delivery_method'],
  
  data() {
    return {
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: undefined,
        status: this.status, // 状态
        customerName: undefined,
        phone: undefined,
        address: undefined,
        businessId: undefined,
        businessName: undefined,
        orderPeople: undefined,
        deliveryMethod: undefined,
        type: undefined,
        orderType: this.orderType
      },
      // 日期范围
      dateRangeOrderDate: [],
      dateRangeDeliveryDate: [],
      dateRangeInstallDate: []
    };
  },
  
  watch: {
    status(val) {
      this.queryParams.status = val;
    },
    orderType(val) {
      this.queryParams.orderType = val;
    }
  },
  
  methods: {
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      
      // 处理日期范围
      if (this.dateRangeOrderDate && this.dateRangeOrderDate.length > 0) {
        this.queryParams.startOrderDate = this.dateRangeOrderDate[0];
        this.queryParams.endOrderDate = this.dateRangeOrderDate[1];
      } else {
        this.queryParams.startOrderDate = undefined;
        this.queryParams.endOrderDate = undefined;
      }
      
      if (this.dateRangeDeliveryDate && this.dateRangeDeliveryDate.length > 0) {
        this.queryParams.startDeliveryDate = this.dateRangeDeliveryDate[0];
        this.queryParams.endDeliveryDate = this.dateRangeDeliveryDate[1];
      } else {
        this.queryParams.startDeliveryDate = undefined;
        this.queryParams.endDeliveryDate = undefined;
      }
      
      if (this.dateRangeInstallDate && this.dateRangeInstallDate.length > 0) {
        this.queryParams.startInstallDate = this.dateRangeInstallDate[0];
        this.queryParams.endInstallDate = this.dateRangeInstallDate[1];
      } else {
        this.queryParams.startInstallDate = undefined;
        this.queryParams.endInstallDate = undefined;
      }
      
      // 触发查询事件
      this.$emit('query', this.queryParams);
    },
    
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRangeOrderDate = [];
      this.dateRangeDeliveryDate = [];
      this.dateRangeInstallDate = [];
      this.resetForm('queryForm');
      
      // 触发重置事件
      this.$emit('reset');
    },
    
    /**
     * 获取当前查询参数
     * @returns {Object} 查询参数
     */
    getQueryParams() {
      // 先执行一次查询以确保参数是最新的
      this.handleQuery();
      return this.queryParams;
    }
  }
};
</script>

<style scoped>
.order-search {
  margin-bottom: 20px;
}
</style> 