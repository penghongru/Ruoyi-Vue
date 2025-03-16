<template>
  <div class="specification-manager">
    <!-- 规格管理逻辑 -->
  </div>
</template>

<script>
import { calculateFormulas, updateSpecialFields, handleSpecParamChange } from '../../utils/formulaUtils';
import { calculateSpecTotalAmount } from '../../utils/calculationUtils';
import { addSpecToProduct, removeSpecFromProduct } from '../../utils/productHandlingUtils';

export default {
  name: 'SpecificationManager',
  
  props: {
    // 订单类型
    orderType: {
      type: String,
      default: '现货'
    }
  },
  
  data() {
    return {
      debounceTimer: null
    };
  },
  
  methods: {
    /**
     * 添加规格到产品
     * @param {Object} product 产品对象
     * @returns {Object} 新添加的规格对象
     */
    addSpecToProduct(product) {
      const newSpec = addSpecToProduct(product);
      
      // 如果有公式，计算一次初始值
      if (this.orderType === '定制' && product.formula) {
        try {
          const formulas = JSON.parse(product.formula);
          if (Array.isArray(formulas)) {
            // 计算所有公式
            calculateFormulas(product, newSpec, formulas);
            // 更新价格等特殊字段
            updateSpecialFields(product, newSpec);
            // 计算总价
            this.calculateSpecTotalAmount(newSpec);
          }
        } catch (e) {
          console.error('新规格初始化计算公式失败:', e);
        }
      }
      
      return newSpec;
    },
    
    /**
     * 从产品中移除规格
     * @param {Object} product 产品对象
     * @param {Object} spec 规格对象
     * @returns {Boolean} 是否成功移除
     */
    removeSpecFromProduct(product, spec) {
      return removeSpecFromProduct(product, spec);
    },
    
    /**
     * 处理规格参数变化
     * @param {Object} product 产品对象
     * @param {Object} spec 规格对象
     * @param {String} fieldName 变更的字段名
     */
    handleSpecParamChange(product, spec, fieldName) {
      handleSpecParamChange(product, spec, fieldName);
      this.calculateSpecTotalAmount(spec);
      return { product, spec, field: fieldName };
    },
    
    /**
     * 处理规格数量变化
     * @param {Object} spec 规格对象
     */
    handleSpecCountChange(spec) {
      // 清除之前的定时器
      if (this.debounceTimer) {
        clearTimeout(this.debounceTimer);
      }

      // 设置防抖定时器，300ms内只执行一次
      this.debounceTimer = setTimeout(() => {
        console.log(`数量值变更为: ${spec.count}`);

        // 确保数量是数值类型
        spec.count = parseFloat(spec.count) || 0;

        // 更新计算后的总金额
        this.calculateSpecTotalAmount(spec);
      }, 300);
    },
    
    /**
     * 计算规格总金额
     * @param {Object} spec 规格对象
     * @returns {Number} 总金额
     */
    calculateSpecTotalAmount(spec) {
      spec.totalAmount = calculateSpecTotalAmount(spec);
      return spec.totalAmount;
    },
    
    /**
     * 计算规格价格
     * @param {Object} spec 规格对象
     * @param {Array} productList 产品列表
     */
    calculatePrice(spec, productList) {
      // 通过产品ID查找产品
      const product = productList.find(p => p.productId === spec.productId);
      
      if (!product || !product.formula) {
        console.log("无公式或产品无效，跳过计算");
        return;
      }

      if (this.orderType === '现货') {
        // 如果已经有价格，先用已有价格计算总价
        if (spec.settleList && spec.settleList.price) {
          this.calculateSpecTotalAmount(spec);
        }
      } else {
        // 定制类型订单
        try {
          // 检查公式格式
          if (typeof product.formula === 'string') {
            const formulas = JSON.parse(product.formula);
            if (Array.isArray(formulas)) {
              // 计算所有公式
              calculateFormulas(product, spec, formulas);

              // 更新价格、重量、体积字段
              updateSpecialFields(product, spec);

              // 重新计算总价
              this.calculateSpecTotalAmount(spec);
            }
          }
        } catch (e) {
          console.error('解析公式失败:', e);
          this.$message.error('解析公式失败，请检查公式格式');
        }
      }
    }
  }
};
</script>

<style scoped>
.specification-manager {
  margin-bottom: 20px;
}
</style> 