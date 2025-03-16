<template>
  <div class="order-form">
    <el-form ref="form" :model="form" :rules="rules" label-width="108px">
      <!-- 订单类型选择 -->
      <el-row>
        <el-col :span="24">
          <div class="type-selector">
            <el-form-item label="订单类型" prop="type" required>
              <el-radio-group 
                v-model="form.type" 
                @change="handleTypeChange"
                :class="{ 'type-spot': form.type === '现货', 'type-custom': form.type === '定制' }">
                <el-radio label="现货">
                  <span class="radio-label-content">
                    <i class="el-icon-shopping-cart-full"></i>
                    现货订单
                  </span>
                </el-radio>
                <el-radio label="定制">
                  <span class="radio-label-content">
                    <i class="el-icon-s-tools"></i>
                    定制订单
                  </span>
                </el-radio>
              </el-radio-group>
            </el-form-item>
          </div>
        </el-col>
      </el-row>

      <!-- 基本信息 -->
      <el-row>
        <el-col :span="24">
          <div class="order-title">基本信息</div>
        </el-col>
      </el-row>

      <el-row :gutter="10">
        <el-col :span="6">
          <el-form-item label="订单编号" prop="code">
            <el-input v-model="form.code" placeholder="自动生成订单编号" disabled />
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="客户" prop="customerName" required>
            <div class="input-with-button">
              <el-input v-model="form.customerName" placeholder="请选择客户" readonly />
              <el-button size="mini" icon="el-icon-more" @click="selectCustomer(form)" />
            </div>
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="电话" prop="phone">
            <el-input v-model="form.phone" placeholder="请输入电话" />
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="业务员" prop="businessName" required>
            <div class="input-with-button">
              <el-input v-model="form.businessName" placeholder="请选择业务员" readonly />
              <el-button size="mini" icon="el-icon-more" @click="selectBusiness(form)" />
            </div>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="10">
        <el-col :span="6">
          <el-form-item label="下单日期" prop="orderDate">
            <el-date-picker 
              clearable 
              v-model="form.orderDate" 
              type="date" 
              value-format="yyyy-MM-dd"
              placeholder="请选择下单日期">
            </el-date-picker>
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="出货日期" prop="deliveryDate">
            <el-date-picker 
              clearable 
              v-model="form.deliveryDate" 
              type="date" 
              value-format="yyyy-MM-dd"
              placeholder="请选择出货日期">
            </el-date-picker>
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="安装日期" prop="installDate">
            <el-date-picker 
              clearable 
              v-model="form.installDate" 
              type="date" 
              value-format="yyyy-MM-dd"
              placeholder="请选择安装日期">
            </el-date-picker>
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="出货方式" prop="deliveryMethod">
            <el-select v-model="form.deliveryMethod" placeholder="请选择出货方式">
              <el-option 
                v-for="dict in dict.type.cw_order_delivery_method"
                :key="dict.value" 
                :label="dict.label"
                :value="dict.value">
              </el-option>
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="10">
        <el-col :span="24">
          <el-form-item label="地址" prop="address">
            <el-input v-model="form.address" type="textarea" placeholder="请输入地址" />
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 费用信息 -->
      <el-row>
        <el-col :span="24">
          <div class="order-title">费用信息</div>
        </el-col>
      </el-row>

      <el-row :gutter="10">
        <el-col :span="6">
          <el-form-item label="总金额" prop="totalAmount">
            <el-input-number 
              v-model="form.totalAmount" 
              :precision="2" 
              :step="1" 
              :min="0" 
              style="width: 100%;"
              @change="handleTotalAmountChange" />
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="运费" prop="transFee">
            <el-input-number 
              v-model="form.transFee" 
              :precision="2" 
              :step="1" 
              :min="0" 
              style="width: 100%;" />
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="税费" prop="tax">
            <el-input-number 
              v-model="form.tax" 
              :precision="2" 
              :step="1" 
              :min="0" 
              style="width: 100%;" />
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="安装费" prop="installFee">
            <el-input-number 
              v-model="form.installFee" 
              :precision="2" 
              :step="1" 
              :min="0" 
              style="width: 100%;" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="10">
        <el-col :span="6">
          <el-form-item label="总重量(kg)" prop="weight">
            <el-input-number 
              v-model="form.weight" 
              :precision="2" 
              :step="1" 
              :min="0" 
              style="width: 100%;" 
              :disabled="true" />
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="总体积(m³)" prop="volume">
            <el-input-number 
              v-model="form.volume" 
              :precision="2" 
              :step="1" 
              :min="0" 
              style="width: 100%;" 
              :disabled="true" />
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="额外费用" prop="extraFee">
            <el-input-number 
              v-model="form.extraFee" 
              :precision="2" 
              :step="1" 
              :min="0" 
              style="width: 100%;" />
          </el-form-item>
        </el-col>
        
        <el-col :span="6">
          <el-form-item label="利润" prop="profit">
            <el-input-number 
              v-model="form.profit" 
              :precision="2" 
              :step="1" 
              style="width: 100%;" 
              :disabled="true" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="10">
        <el-col :span="24">
          <el-form-item label="备注" prop="remark">
            <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>

    <!-- 引用选择组件 -->
    <customer-single-select ref="customerSingleSelect"></customer-single-select>
    <user-single-select ref="userSingleSelect"></user-single-select>
  </div>
</template>

<script>
import CustomerSingleSelect from '@/views/doc/customer/customer-single-select.vue';
import UserSingleSelect from '@/views/system/user/user-single-select.vue';
import { calculateProfit } from '../utils/calculationUtils';

export default {
  name: 'OrderForm',
  
  components: {
    CustomerSingleSelect,
    UserSingleSelect
  },
  
  props: {
    // 表单数据
    value: {
      type: Object,
      required: true
    },
    // 订单产品列表
    orderProductList: {
      type: Array,
      default: () => []
    }
  },
  
  dicts: ['cw_order_delivery_method'],
  
  data() {
    return {
      // 表单对象
      form: {},
      // 表单校验规则
      rules: {
        type: [
          { required: true, message: '请选择订单类型', trigger: 'change' }
        ],
        customerName: [
          { required: true, message: '客户不能为空', trigger: 'blur' }
        ],
        businessName: [
          { required: true, message: '业务员不能为空', trigger: 'blur' }
        ]
      }
    };
  },
  
  watch: {
    value: {
      handler(val) {
        if (val) {
          this.form = JSON.parse(JSON.stringify(val));
        }
      },
      immediate: true,
      deep: true
    },
    'form.transFee': function() {
      this.updateProfit();
    },
    'form.tax': function() {
      this.updateProfit();
    },
    'form.installFee': function() {
      this.updateProfit();
    },
    'form.extraFee': function() {
      this.updateProfit();
    },
    'form.totalAmount': function() {
      this.updateProfit();
    }
  },
  
  methods: {
    // 处理订单类型变更
    handleTypeChange(val) {
      this.$emit('type-change', val);
    },
    
    // 选择业务员
    selectBusiness(data) {
      this.$refs.userSingleSelect.startSelectUser(res => {
        data.businessId = res.userId;
        data.businessName = res.nickName;
        this.$emit('input', this.form);
      });
    },
    
    // 选择客户
    selectCustomer(data) {
      this.$refs.customerSingleSelect.startSelect(res => {
        data.customerId = res.id;
        data.customerName = res.name;
        this.$emit('input', this.form);
      });
    },
    
    // 处理总金额变更
    handleTotalAmountChange() {
      this.$emit('input', this.form);
    },
    
    // 更新利润
    updateProfit() {
      this.form.profit = calculateProfit(this.form, this.orderProductList);
      this.$emit('input', this.form);
    },
    
    // 验证表单
    validate() {
      return new Promise((resolve, reject) => {
        this.$refs.form.validate(valid => {
          if (valid) {
            resolve(this.form);
          } else {
            reject(new Error('表单验证失败'));
          }
        });
      });
    },
    
    // 重置表单
    reset() {
      this.$refs.form.resetFields();
    },
    
    // 获取表单数据
    getFormData() {
      return this.form;
    }
  }
};
</script>

<style scoped>
.order-form {
  margin-bottom: 20px;
}

.order-title {
  font-size: 16px;
  font-weight: bold;
  margin: 15px 0;
  padding-left: 10px;
  border-left: 3px solid #409EFF;
}

.type-selector {
  margin: 10px 0;
  text-align: center;
}

.type-selector .el-radio-group {
  display: flex;
  justify-content: center;
  margin: 10px 0;
}

.type-selector .el-radio {
  margin-right: 30px;
  padding: 10px 20px;
  border: 1px solid #DCDFE6;
  border-radius: 4px;
  transition: all 0.3s;
}

.type-selector .el-radio:hover {
  background-color: #f5f7fa;
}

.type-selector .type-spot .el-radio:first-child {
  background-color: #ecf5ff;
  border-color: #409EFF;
}

.type-selector .type-custom .el-radio:last-child {
  background-color: #ecf5ff;
  border-color: #409EFF;
}

.radio-label-content {
  display: flex;
  align-items: center;
  font-size: 14px;
}

.radio-label-content i {
  margin-right: 5px;
  font-size: 18px;
}

.input-with-button {
  display: flex;
}

.input-with-button .el-input {
  flex: 1;
}

.input-with-button .el-button {
  margin-left: 5px;
}
</style> 