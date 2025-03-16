<template>
  <div class="product-management">
    <!-- 产品列表组件 -->
    <product-list
      ref="productList"
      v-model="orderProductList"
      :order-type="orderType"
      @select-spot-product="selectSpotProduct"
      @select-customized-product="selectCustomizedProduct"
      @add-spec="handleAddOrderProduct"
      @delete-spec="handleDeleteSpec"
      @spec-param-change="handleSpecParamChange"
      @product-removed="handleProductRemoved">
    </product-list>
    
    <!-- 公式依赖关系图组件 -->
    <formula-viewer ref="formulaViewer"></formula-viewer>
  </div>
</template>

<script>
import ProductList from './product/ProductList';
import FormulaViewer from './product/FormulaViewer';
import { fetchProductSpecTemplate } from '../utils/productHandlingUtils';
import { handleSpotProductSelection, initProductSettleList, createProductSpec } from '../utils/productSelectionUtils';
import { calculateSpecTotalAmount } from '../utils/calculationUtils';
import { handleSpecParamChange } from '../utils/formulaUtils';

export default {
  name: 'ProductManagement',
  
  components: {
    ProductList,
    FormulaViewer
  },
  
  props: {
    // 产品列表
    value: {
      type: Array,
      default: () => []
    },
    // 订单类型
    orderType: {
      type: String,
      default: '现货'
    }
  },
  
  data() {
    return {
      orderProductList: []
    };
  },
  
  watch: {
    value: {
      handler(val) {
        if (val) {
          this.orderProductList = val;
        }
      },
      immediate: true,
      deep: true
    },
    orderProductList: {
      handler(val) {
        this.$emit('input', val);
      },
      deep: true
    }
  },
  
  methods: {
    /** 选择现货产品 */
    selectSpotProduct() {
      const productList = this.$refs.productList;
      if (!productList) {
        console.error('未找到产品列表组件');
        return;
      }
      
      const productSpecSelect = productList.getProductSpecSingleSelectRef();
      if (!productSpecSelect) {
        console.error('未找到产品规格选择组件');
        return;
      }
      
      productSpecSelect.startSelect(async spotProduct => {
        try {
          await this.handleSpotProduct(spotProduct);
        } catch (e) {
          console.error('选择现货产品失败:', e);
          this.$message.error('选择产品失败，请重试');
        }
      });
    },
    
    /** 选择现货产品回调事件 */
    async handleSpotProduct(spotProduct) {
      try {
        console.log('选择的现货产品:', spotProduct);

        // 获取产品最新规格模板信息
        const productInfo = await this.getProductSpecTemplate(spotProduct.productId);
        if (!productInfo) {
          console.error('获取产品规格模板信息失败');
          return;
        }
        
        // 处理产品选择
        const { product, isNewProduct } = handleSpotProductSelection(
          spotProduct, 
          productInfo, 
          this.orderProductList
        );
        
        // 初始化产品规格参数
        initProductSettleList(product, spotProduct);

        // 检查是否已经存在相同规格
        let existingSpecIndex = -1;
        if (!isNewProduct && product.specList && product.specList.length > 0) {
          // 对于现货产品，我们只比较产品名称和规格名称
          const specName = spotProduct.model ? spotProduct.model : spotProduct.name;
          existingSpecIndex = product.specList.findIndex(spec =>
            spec.productId === spotProduct.productId &&
            spec.name === specName
          );
        }

        if (existingSpecIndex !== -1) {
          // 如果找到相同规格，增加数量
          const existingSpec = product.specList[existingSpecIndex];
          // 将字符串转为数字，确保计算正确
          existingSpec.count = (parseFloat(existingSpec.count) || 0) + 1;

          // 重新计算总价
          this.calculateSpecTotalAmount(existingSpec);
          console.log('找到相同规格，数量+1:', existingSpec);
        } else {
          // 创建新规格
          const newSpec = createProductSpec(product, spotProduct, this.orderType);
          
          // 添加规格项到产品的规格列表顶部
          product.specList.unshift(newSpec);

          // 如果是新产品，将其添加到产品列表顶部
          if (isNewProduct) {
            this.orderProductList.unshift(product);
          }
        }
        
        console.log('成功添加现货产品:', product.productName);
        this.$emit('total-amount-changed');
      } catch (error) {
        console.error('处理现货产品选择失败:', error);
        this.$modal.msgError('处理现货产品选择失败');
      }
    },
    
    /** 选择定制产品 */
    selectCustomizedProduct() {
      try {
        const productList = this.$refs.productList;
        if (!productList) {
          console.error('未找到产品列表组件');
          this.$message.error('组件初始化错误，请刷新页面重试');
          return;
        }
        
        const productSelect = productList.getProductSingleSelectRef();
        if (!productSelect) {
          console.error('未找到产品选择组件');
          this.$message.error('产品选择组件未正确加载，请刷新页面重试');
          return;
        }
        
        // 构建产品ID映射
        const productMap = {};
        this.orderProductList.forEach(item => {
          productMap[item.productId] = item;
        });
        
        productSelect.startSelect(async res => {
          try {
            console.log('选择的定制产品:', res);
            
            // 获取产品最新规格模板信息
            const productInfo = await this.getProductSpecTemplate(res.id);
            if (!productInfo) {
              console.error('获取产品规格模板信息失败');
              return;
            }
            
            console.log('获取到产品信息:', productInfo.productName);
            
            let product = productMap[res.id];
            if (product === undefined || product === null) {
              // 产品不存在，创建新产品
              console.log('创建新产品');
              product = {
                productId: res.id,
                productName: res.name,
                formula: res.operationFormula || productInfo.operationFormula,
                specList: []
              };
              
              // 设置规格模板
              if (productInfo && productInfo.specModal) {
                console.log('产品有规格模板数据');
                product.specModal = typeof productInfo.specModal === 'string'
                  ? JSON.parse(productInfo.specModal)
                  : productInfo.specModal;
                
                // 初始化specModals字段
                const { initProductSpecModals } = require('../utils/productHandlingUtils');
                initProductSpecModals(product, productInfo);
                
                console.log('规格模板初始化完成，字段数量:', product.specModals ? product.specModals.length : 0);
              } else {
                console.warn('产品没有规格模板数据');
              }

              // 添加产品到订单产品列表
              this.orderProductList.unshift(product);
              
              console.log('新产品添加成功:', product.productName);
            }
            
            // 添加新规格
            this.handleAddOrderProduct(product);
          } catch (error) {
            console.error('处理定制产品选择失败:', error);
            this.$modal.msgError('处理定制产品选择失败');
          }
        });
      } catch (error) {
        console.error('处理定制产品选择失败:', error);
        this.$modal.msgError('处理定制产品选择失败');
      }
    },
    
    /** 获取产品规格模板 */
    getProductSpecTemplate(productId) {
      return fetchProductSpecTemplate(productId);
    },
    
    /** 添加规格到产品 */
    handleAddOrderProduct(product) {
      const { addSpecToProduct } = require('../utils/productHandlingUtils');
      const { calculateFormulas, updateSpecialFields } = require('../utils/formulaUtils');
      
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
      
      this.$emit('total-amount-changed');
    },
    
    /** 从产品中移除规格 */
    handleDeleteSpec({ product, spec }) {
      const { removeSpecFromProduct } = require('../utils/productHandlingUtils');
      removeSpecFromProduct(product, spec);
      this.$emit('spec-removed', { product, spec });
    },
    
    /** 处理产品移除 */
    handleProductRemoved(productIndex) {
      this.$emit('product-removed', productIndex);
    },
    
    /** 处理规格参数变化 */
    handleSpecParamChange({ product, spec, field }) {
      handleSpecParamChange(product, spec, field);
      this.calculateSpecTotalAmount(spec);
      this.$emit('spec-param-changed', { product, spec, field });
    },
    
    /** 计算规格总金额 */
    calculateSpecTotalAmount(spec) {
      spec.totalAmount = calculateSpecTotalAmount(spec);
      this.$emit('total-amount-changed');
    },
    
    /** 显示公式依赖图 */
    showFormulaGraph(fieldName, product) {
      this.$refs.formulaViewer.showFormulaGraph(fieldName, product);
    }
  }
};
</script>

<style scoped>
.product-management {
  margin-bottom: 20px;
}
</style> 