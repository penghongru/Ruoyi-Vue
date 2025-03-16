<template>
  <div class="spec-param-form" :class="customClass">
    <slot name="before-form" :spec="spec" :params="specParams" :settle-data="settleData"></slot>
    <el-form label-width="120px" size="small">
      <el-row :gutter="5">
        <slot name="before-params" :spec="spec" :params="specParams" :settle-data="settleData"></slot>
        
        <!-- 规格参数使用栅格布局 -->
        <template v-for="(param, index) in specParams">
          <el-col :span="paramColSpan" :key="index">
            <slot :name="`param-${param}`" :param="param" :value="settleData[param]" :disabled="isParamFieldDisabled(param)">
              <el-form-item>
                <template slot="label">
                  <el-tooltip :content="param" placement="top" :disabled="param.length < 8">
                    <span>{{ getParamLabel(param) }}</span>
                  </el-tooltip>
                </template>
                <el-input 
                  v-model="settleData[param]" 
                  placeholder="请输入参数"
                  :disabled="isParamFieldDisabled(param)"
                  @input="handleParamChange(param)"
                  v-if="isNumberField(param)"
                  type="number"
                  step="0.01">
                </el-input>
                <el-input 
                  v-else
                  v-model="settleData[param]" 
                  placeholder="请输入参数"
                  :disabled="isParamFieldDisabled(param)"
                  @input="handleParamChange(param)">
                </el-input>
              </el-form-item>
            </slot>
          </el-col>
        </template>
        
        <slot name="after-params" :spec="spec" :params="specParams" :settle-data="settleData"></slot>
        
        <!-- 特殊字段：数量和总价 -->
        <el-col :span="paramColSpan" v-if="showQuantity">
          <slot name="count-field">
            <el-form-item label="数量">
              <el-input 
                v-model="spec.count" 
                placeholder="请输入数量" 
                :disabled="isReadOnly && orderType === '现货'"
                @input="handleCountChange"
                type="number"
                step="1"
                min="1">
              </el-input>
            </el-form-item>
          </slot>
        </el-col>
        <el-col :span="paramColSpan" v-if="showTotal">
          <slot name="total-amount-field">
            <el-form-item label="总价">
              <el-input 
                v-model="spec.totalAmount" 
                placeholder="总价" 
                :disabled="true"
                @input="handleTotalAmountChange"
                type="number"
                step="0.01">
              </el-input>
            </el-form-item>
          </slot>
        </el-col>
        <el-col :span="24" v-if="showRemark">
          <slot name="remark-field">
            <el-form-item label="备注">
              <el-input 
                v-model="spec.remark" 
                placeholder="请输入备注" 
                type="textarea" 
                :rows="2"
                :disabled="isReadOnly">
              </el-input>
            </el-form-item>
          </slot>
        </el-col>
        
        <slot name="extra-fields" :spec="spec" :settle-data="settleData"></slot>
      </el-row>
    </el-form>
    <slot name="after-form" :spec="spec" :params="specParams" :settle-data="settleData"></slot>
  </div>
</template>

<script>
import { calculateAllFormulas, getOperationFormulaFromProduct, extractRequiredParams, getSpecModalFromProduct } from '@/utils/product/productUtils';

export default {
  name: "SpecParamForm",
  props: {
    // 产品数据
    product: {
      type: Object,
      required: true
    },
    // 规格数据
    spec: {
      type: Object,
      required: true
    },
    // 是否只读模式
    isReadOnly: {
      type: Boolean,
      default: false
    },
    // 是否所有字段都只读（用于现货产品）
    allFieldsReadOnly: {
      type: Boolean,
      default: false
    },
    // 自动计算公式
    autoCalculate: {
      type: Boolean,
      default: true
    },
    // 参数列宽度
    paramColSpan: {
      type: Number,
      default: 4
    },
    // 自定义类名
    customClass: {
      type: String,
      default: ''
    },
    // 参数标签映射
    paramLabels: {
      type: Object,
      default: () => ({})
    },
    // 是否显示数量字段
    showQuantity: {
      type: Boolean,
      default: true
    },
    // 是否显示总价字段
    showTotal: {
      type: Boolean,
      default: true
    },
    // 是否显示备注字段
    showRemark: {
      type: Boolean,
      default: true
    },
    // 订单类型
    orderType: {
      type: String,
      default: '现货'
    }
  },
  data() {
    return {
      // 本地规格参数数据
      settleData: {},
      // 公式字段集合
      formulaFields: [],
      // 公式依赖关系
      dependencyGraph: {}
    };
  },
  computed: {
    // 规格参数列表
    specParams() {
      if (this.product && this.product.specModal) {
        try {
          const specModal = typeof this.product.specModal === 'string' 
            ? JSON.parse(this.product.specModal) 
            : this.product.specModal;
          return specModal.params || [];
        } catch (error) {
          console.error('解析规格参数配置失败:', error);
          return [];
        }
      }
      return [];
    }
  },
  watch: {
    // 监听产品变化
    product: {
      handler(newVal) {
        if (newVal) {
          this.initFormulaFields();
        }
      },
      immediate: true,
      deep: true
    },
    // 监听规格数据变化
    spec: {
      handler(newVal) {
        if (newVal) {
          this.initSettleData();
        }
      },
      immediate: true,
      deep: true
    }
  },
  methods: {
    // 初始化规格参数数据
    initSettleData() {
      try {
        if (this.spec) {
          if (this.spec.settleList) {
            this.settleData = { ...this.spec.settleList };
          } else if (this.spec.settle) {
            try {
              const settleData = typeof this.spec.settle === 'string' 
                ? JSON.parse(this.spec.settle) 
                : this.spec.settle;
              this.settleData = { ...settleData };
              // 同步到spec对象
              this.$set(this.spec, 'settleList', this.settleData);
            } catch (error) {
              console.error('解析规格参数数据失败:', error);
              this.settleData = {};
            }
          } else {
            this.settleData = {};
            // 初始化空的settleList
            this.$set(this.spec, 'settleList', {});
          }
        }
      } catch (error) {
        console.error('初始化规格参数数据失败:', error);
        this.settleData = {};
      }
    },
    // 初始化公式字段
    initFormulaFields() {
      try {
        console.log('开始初始化公式字段，产品数据:', this.product ? this.product.id : 'undefined');
        
        // 清空公式字段集合
        this.formulaFields = [];
        this.dependencyGraph = {};
        
        // 获取产品公式 - 从产品数据或者订单产品数据中获取
        let formulas = [];
        
        // 检查直接从产品获取的公式
        if (this.product) {
          // 尝试从产品的operationFormula属性获取
          if (this.product.operationFormula) {
            try {
              formulas = typeof this.product.operationFormula === 'string'
                ? JSON.parse(this.product.operationFormula)
                : this.product.operationFormula;
              console.log('从产品直接获取到运算公式:', formulas.length);
            } catch (e) {
              console.error('解析产品公式失败:', e);
            }
          } else {
            console.log('产品中没有直接定义operationFormula');
          }
          
          // 如果没有直接可用的公式数据，尝试使用工具函数获取
          if (!formulas || formulas.length === 0) {
            try {
              console.log('尝试使用工具函数获取产品公式');
              formulas = getOperationFormulaFromProduct(this.product) || [];
              console.log('工具函数获取到的公式数量:', formulas.length);
            } catch (e) {
              console.error('使用工具函数获取产品公式失败:', e);
            }
          }
        } else {
          console.warn('产品数据为空，无法初始化公式字段');
        }
        
        // 处理公式字段
        if (Array.isArray(formulas) && formulas.length > 0) {
          // 创建公式字段数组副本，避免使用响应式对象
          const formulaFieldsArray = [];
          
          formulas.forEach((formula, index) => {
            console.log(`处理第${index+1}个公式:`, JSON.stringify(formula));
            
            // 新格式公式：使用resultField作为计算结果字段
            if (formula.resultField) {
              formulaFieldsArray.push(formula.resultField);
              console.log(`添加resultField公式字段: ${formula.resultField}`);
            }
            // 旧格式公式：使用name作为计算结果字段
            else if (formula.name && formula.expression) {
              formulaFieldsArray.push(formula.name);
              console.log(`添加name公式字段: ${formula.name}`);
            } else {
              console.warn('公式缺少必要的属性:', formula);
            }
          });
          
          // 将处理好的数组赋值给formulaFields
          this.formulaFields = formulaFieldsArray;
          console.log('公式字段初始化完成，总数:', this.formulaFields.length);
        } else {
          console.warn('没有找到有效的公式配置');
        }
        
        // 使用JSON.stringify可以去除Vue响应式包装
        console.log('初始化公式计算字段:', JSON.stringify(this.formulaFields));
      } catch (error) {
        console.error('初始化公式字段失败:', error);
      }
    },
    // 判断是否为公式计算字段
    isFormulaField(param) {
      const result = this.formulaFields.includes(param);
      if (result) {
        console.log(`字段 ${param} 是公式计算字段`);
      }
      return result;
    },
    // 判断参数字段是否应该被禁用
    isParamFieldDisabled(param) {
      // 数量和备注字段始终可编辑
      const alwaysEditableFields = ['count', 'remark'];
      if (alwaysEditableFields.includes(param)) {
        return false;
      }
      
      // 1. 在全局只读模式下，除了数量和备注外，所有字段都禁用编辑
      if (this.isReadOnly) {
        return true;
      }
      
      // 2. 在allFieldsReadOnly模式(现货产品)下，除特殊字段外都禁用编辑
      if (this.allFieldsReadOnly) {
        return true;
      }
      
      // 3. 定制产品中，公式计算字段禁用编辑
      if (this.isFormulaField(param) && this.autoCalculate) {
        console.log(`禁用公式字段 ${param} 的编辑`);
        return true;
      }
      
      return false;
    },
    // 判断字段是否为数值类型
    isNumberField(param) {
      // 这些字段通常是数值类型
      const numberFields = ['price', 'weight', 'volume', 'unitWeight', 'width', 'height', 'length', 'diameter'];
      return numberFields.includes(param) || 
             param.toLowerCase().includes('price') || 
             param.toLowerCase().includes('weight') ||
             param.toLowerCase().includes('size') ||
             param.toLowerCase().includes('volume') ||
             param.toLowerCase().includes('quantity') ||
             param.toLowerCase().includes('amount') ||
             param.toLowerCase().includes('number');
    },
    // 处理参数变更
    handleParamChange(param) {
      // 如果字段是只读的或公式字段，不处理变更
      if (this.isParamFieldDisabled(param)) {
        return;
      }
      
      // 同步到spec对象
      if (this.spec.settleList) {
        this.$set(this.spec.settleList, param, this.settleData[param]);
      } else {
        this.$set(this.spec, 'settleList', { ...this.settleData });
      }
      
      // 更新settle字段
      this.spec.settle = JSON.stringify(this.settleData);
      
      // 如果开启自动计算且不是公式字段，则触发公式计算
      if (this.autoCalculate && !this.isFormulaField(param)) {
        this.calculateFormulas();
      }
      
      // 触发参数变更事件
      this.$emit('param-change', param, this.settleData[param], this.spec);
    },
    // 计算公式
    calculateFormulas() {
      try {
        // 使用工具函数计算所有公式
        const updatedSpec = calculateAllFormulas(this.product, this.spec);
        
        // 更新本地数据
        if (updatedSpec.settleList) {
          this.settleData = { ...updatedSpec.settleList };
        }
        
        // 触发计算完成事件
        this.$emit('formulas-calculated', updatedSpec);
      } catch (error) {
        console.error('计算公式失败:', error);
      }
    },
    // 手动触发计算
    triggerCalculate() {
      this.calculateFormulas();
    },
    // 获取当前规格参数数据
    getSettleData() {
      return { ...this.settleData };
    },
    // 处理数量变更
    handleCountChange() {
      // 确保数量是有效的数字
      if (isNaN(parseFloat(this.spec.count)) || parseFloat(this.spec.count) <= 0) {
        this.spec.count = 1;
      } else {
        // 强制转换为数字并保留整数
        this.spec.count = parseInt(this.spec.count, 10) || 1;
      }
      
      // 触发数量变更事件
      this.$emit('count-change', this.spec.count);
    },
    // 处理总价变更
    handleTotalAmountChange() {
      // 确保总价是有效的数字
      if (isNaN(parseFloat(this.spec.totalAmount))) {
        this.spec.totalAmount = 0;
      } else {
        // 转换为数字并保留两位小数
        this.spec.totalAmount = parseFloat(this.spec.totalAmount).toFixed(2);
      }
      
      // 触发总价变更事件
      this.$emit('total-amount-change', this.spec.totalAmount);
    },
    // 获取参数标签
    getParamLabel(param) {
      return this.paramLabels[param] || param;
    }
  }
};
</script>

<style scoped>
.spec-param-form {
  margin-bottom: 20px;
}
</style> 