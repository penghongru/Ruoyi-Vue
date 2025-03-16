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
    
  </div>
</template>

<script>
import ProductList from './product/ProductList';
import { fetchProductSpecTemplate } from '../utils/productHandlingUtils';
import { handleSpotProductSelection, initProductSettleList, createProductSpec } from '../utils/productSelectionUtils';
import { calculateSpecTotalAmount } from '../utils/calculationUtils';
import { handleSpecParamChange } from '../utils/formulaUtils';

export default {
  name: 'ProductManagement',
  
  components: {
    ProductList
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
      orderProductList: [],
      _initializing: true,
      _dataProcessing: false  // 新增数据处理标志
    };
  },
  
  watch: {
    value: {
      handler(val) {
        if (val && !this._dataProcessing) {
          // 设置数据处理标志，防止循环初始化
          this._dataProcessing = true;
          console.log('收到产品列表数据:', val);
          
          // 对传入的产品列表进行预处理
          this.initializeProductData(val);
          
          // 在下一个事件循环中清除处理标志
          this.$nextTick(() => {
            this._dataProcessing = false;
          });
        }
      },
      immediate: true,
      deep: true
    },
    orderProductList: {
      handler(val) {
        // 只有在非数据处理状态下才触发input事件
        if (!this._dataProcessing && !this._initializing) {
          this.$emit('input', val);
        }
      },
      deep: true
    }
  },
  
  methods: {
    /** 
     * 初始化产品数据，处理specModal和settle数据
     * @param {Array} productList 产品列表数据 
     */
    initializeProductData(productList) {
      try {
        console.log('正在初始化产品数据类型:', Object.prototype.toString.call(productList));
        
        // 改进对Vue响应式对象的判断方法
        let inputList = null;
        
        // 检查是否为数组类型（包括响应式数组）
        if (Array.isArray(productList)) {
          // 检查数组是否有项目
          if (productList.length === 0) {
            console.warn('传入的产品列表为空数组');
            this.orderProductList = [];
            this._initializing = false;
            return;
          }
          
          console.log('检测到产品列表数组，项目数:', productList.length);
          // 创建深拷贝，避免直接修改原始数据
          inputList = JSON.parse(JSON.stringify(productList));
        } else {
          console.error('传入的产品列表不是数组:', typeof productList);
          this.orderProductList = [];
          this._initializing = false;
          return;
        }
        
        const processedList = inputList.map(product => {
          // 创建产品对象副本
          const newProduct = { ...product };
          
          // 确保产品有规格列表
          if (!newProduct.specList) {
            newProduct.specList = [];
          } else if (!Array.isArray(newProduct.specList)) {
            // 如果specList不是数组，进行转换
            newProduct.specList = [newProduct.specList];
          }
          
          // 处理产品的规格模板
          if (newProduct.specModal) {
            try {
              // 如果specModal是字符串，尝试解析
              if (typeof newProduct.specModal === 'string') {
                const parsedModal = JSON.parse(newProduct.specModal);
                // 判断是否包含params字段
                if (parsedModal && parsedModal.params) {
                  // 结构化模板，包含params、priceField等
                  newProduct.specModals = parsedModal.params;
                  newProduct.priceField = parsedModal.priceField;
                  newProduct.weightField = parsedModal.weightField;
                  newProduct.volumeField = parsedModal.volumeField;
                } else if (parsedModal && Array.isArray(parsedModal)) {
                  // 简单数组格式
                  newProduct.specModals = parsedModal;
                } else {
                  // 其他格式，假设为字段数组
                  console.warn('未识别的specModal格式:', parsedModal);
                  newProduct.specModals = parsedModal || [];
                }
              } else if (typeof newProduct.specModal === 'object') {
                // 如果已经是对象，直接使用
                newProduct.specModals = newProduct.specModal.params || newProduct.specModal || [];
              }
            } catch (error) {
              console.error('解析产品规格模板失败:', error, '原始数据:', newProduct.specModal);
              // 如果解析失败，使用空数组避免错误
              newProduct.specModals = [];
            }
          } else {
            console.warn('产品缺少specModal数据:', newProduct.productName);
            newProduct.specModals = [];
          }
          
          // 处理产品的规格列表
          if (newProduct.specList && Array.isArray(newProduct.specList)) {
            newProduct.specList = newProduct.specList.map(spec => {
              const newSpec = { ...spec };
              
              // 处理settle数据
              if (newSpec.settle && typeof newSpec.settle === 'string') {
                try {
                  newSpec.settleList = JSON.parse(newSpec.settle);
                } catch (error) {
                  console.error('解析规格settle数据失败:', error, '原始数据:', newSpec.settle);
                  newSpec.settleList = {};
                }
              } else if (!newSpec.settleList) {
                newSpec.settleList = {};
              }
              
              // 确保settleList是对象而不是null
              if (!newSpec.settleList || typeof newSpec.settleList !== 'object') {
                newSpec.settleList = {};
              }
              
              // 继承产品的规格模板
              if (!newSpec.specModals && newProduct.specModals) {
                newSpec.specModals = newProduct.specModals;
              }
              
              // 确保count字段存在且为数字
              if (!newSpec.count || isNaN(parseFloat(newSpec.count))) {
                newSpec.count = 1;
              } else {
                newSpec.count = parseFloat(newSpec.count);
              }
              
              // 重新计算总价
              this.calculateSpecTotalAmount(newSpec);
              
              return newSpec;
            });
          }
          
          // 处理产品的公式数据
          if (this.orderType === '定制') {
            // 尝试加载产品公式
            this.loadProductFormula(newProduct);
          }
          
          return newProduct;
        });
        
        console.log('产品数据初始化完成, 总产品数:', processedList.length);
        
        // 避免响应式系统的连锁反应，使用$nextTick确保DOM更新后再清除初始化标志
        this.orderProductList = processedList;
        
        // 使用$nextTick代替setTimeout，更符合Vue生命周期
        this.$nextTick(() => {
          // 使用微任务延迟标志清除，避免立即触发watch
          Promise.resolve().then(() => {
            console.log('清除初始化标志');
            this._initializing = false;
          });
        });
      } catch (error) {
        console.error('初始化产品数据失败:', error);
        this.$modal.msgError('初始化产品数据失败: ' + error.message);
        // 如果发生错误，保留原始数据，避免数据丢失
        if (Array.isArray(productList) && productList.length > 0) {
          this.orderProductList = [...productList];
        }
        this._initializing = false;
      }
    },
    
    /**
     * 加载产品公式
     * @param {Object} product 产品对象
     */
    async loadProductFormula(product) {
      if (!product || !product.productId) {
        console.warn('产品对象无效或缺少productId');
        return;
      }
      
      try {
        console.log('正在为产品加载公式数据:', product.productName, product.productId);
        
        // 如果产品已有公式数据，尝试解析
        if (product.formula) {
          try {
            // 确保公式数据是数组格式
            if (typeof product.formula === 'string') {
              product.formula = JSON.parse(product.formula);
              console.log('已从字符串解析产品公式:', product.productName);
            }
            
            // 如果公式有效，不需要再请求产品信息
            if (Array.isArray(product.formula)) {
              console.log('产品已有有效公式数据，跳过加载:', product.productName);
              return;
            }
          } catch (error) {
            console.warn('解析现有公式数据失败，将重新获取:', error);
          }
        }
        
        // 获取产品详情
        const productInfo = await this.getProductSpecTemplate(product.productId).catch(err => {
          console.error('获取产品信息API失败:', err);
          return null;
        });
        
        if (!productInfo) {
          console.warn('未找到产品信息或API请求失败:', product.productId);
          return;
        }
        
        console.log('获取到产品信息:', productInfo.productName, productInfo);
        
        // 更新公式信息
        if (productInfo.operationFormula) {
          try {
            if (typeof productInfo.operationFormula === 'string') {
              const parsedFormula = JSON.parse(productInfo.operationFormula);
              product.formula = parsedFormula;
              console.log('成功解析产品公式数据:', product.productName);
            } else if (Array.isArray(productInfo.operationFormula)) {
              product.formula = productInfo.operationFormula;
              console.log('获取到产品公式数组:', product.productName);
            } else {
              console.warn('产品公式格式无法识别:', typeof productInfo.operationFormula);
              product.formula = [];
            }
          } catch (error) {
            console.error('解析产品公式失败:', error);
            product.formula = [];
          }
        } else {
          console.warn('产品信息中不包含operationFormula字段:', product.productName);
          product.formula = [];
        }
        
        // 如果公式加载成功，且产品有规格列表，更新每个规格的公式
        if (product.formula && Array.isArray(product.specList)) {
          console.log('更新产品规格中的公式数据:', product.productName);
          product.specList.forEach(spec => {
            spec.formula = product.formula;
          });
        }
        
        console.log('产品公式数据加载完成:', product.productName, 
                   product.formula ? `共${Array.isArray(product.formula) ? product.formula.length : 0}个公式` : '无公式');
      } catch (error) {
        console.error('加载产品公式过程中出错:', error);
        product.formula = [];
      }
    },
    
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
            
            if (!res || !res.id) {
              console.error('选择的产品数据无效');
              this.$message.error('选择的产品数据无效，请重新选择');
              return;
            }
            
            // 获取产品最新规格模板信息
            try {
              const productInfo = await this.getProductSpecTemplate(res.id);
              if (!productInfo) {
                console.error('获取产品规格模板信息失败');
                this.$message.error('获取产品规格模板失败，请重试');
                return;
              }
              
              console.log('获取到产品信息:', productInfo);
              
              let product = productMap[res.id];
              if (product === undefined || product === null) {
                // 产品不存在，创建新产品
                console.log('创建新产品');
                product = {
                  productId: res.id,
                  productName: res.name || productInfo.productName,
                  formula: res.operationFormula || productInfo.operationFormula,
                  specList: []
                };
                
                // 设置规格模板
                if (productInfo && productInfo.specModal) {
                  console.log('产品有规格模板数据');
                  try {
                    product.specModal = typeof productInfo.specModal === 'string'
                      ? JSON.parse(productInfo.specModal)
                      : productInfo.specModal;
                    
                    // 初始化specModals字段
                    const { initProductSpecModals } = require('../utils/productHandlingUtils');
                    initProductSpecModals(product, productInfo);
                    
                    console.log('规格模板初始化完成，字段数量:', product.specModals ? product.specModals.length : 0);
                  } catch (error) {
                    console.error('解析规格模板数据失败:', error);
                    this.$message.warning('产品规格模板格式有误，可能影响计算结果');
                    // 继续处理，不中断流程
                  }
                } else {
                  console.warn('产品没有规格模板数据');
                  this.$message.warning('产品没有规格模板数据，可能影响计算结果');
                }

                // 确保公式存在且格式正确
                if (product.formula) {
                  try {
                    if (typeof product.formula === 'string') {
                      JSON.parse(product.formula); // 测试是否为有效的JSON
                    }
                  } catch (error) {
                    console.error('解析产品公式失败:', error);
                    this.$message.warning('产品公式格式有误，计算结果可能不准确');
                    // 不中断流程，但提示用户
                  }
                }

                // 添加产品到订单产品列表
                this.orderProductList.unshift(product);
                
                console.log('新产品添加成功:', product.productName);
              }
              
              // 添加新规格
              this.handleAddOrderProduct(product);
            } catch (apiError) {
              console.error('API请求失败:', apiError);
              this.$modal.msgError('获取产品信息失败:' + (apiError.message || '未知错误'));
            }
          } catch (selectError) {
            console.error('处理定制产品选择失败:', selectError);
            this.$modal.msgError('处理定制产品选择失败:' + (selectError.message || '未知错误'));
          }
        });
      } catch (error) {
        console.error('处理定制产品选择失败:', error);
        this.$modal.msgError('处理定制产品选择失败:' + (error.message || '未知错误'));
      }
    },
    
    /** 获取产品规格模板 */
    getProductSpecTemplate(productId) {
      return fetchProductSpecTemplate(productId);
    },
    
    /** 添加规格到产品 */
    handleAddOrderProduct(product) {
      try {
        if (!product) {
          console.error('添加规格失败: 产品对象为空');
          this.$message.error('添加规格失败: 产品数据不完整');
          return;
        }

        const { addSpecToProduct } = require('../utils/productHandlingUtils');
        const { calculateFormulas, updateSpecialFields } = require('../utils/formulaUtils');
        
        const newSpec = addSpecToProduct(product);
        if (!newSpec) {
          console.error('添加规格失败: 未能创建新规格');
          this.$message.error('添加规格失败: 产品规格创建错误');
          return;
        }
        
        // 如果有公式，计算一次初始值
        if (this.orderType === '定制' && product.formula) {
          try {
            let formulas;
            if (typeof product.formula === 'string') {
              formulas = JSON.parse(product.formula);
            } else if (Array.isArray(product.formula)) {
              formulas = product.formula;
            }
            
            if (Array.isArray(formulas)) {
              console.log('计算公式', formulas.length, '个');
              // 确保规格对象有settleList属性
              if (!newSpec.settleList) {
                newSpec.settleList = {};
                console.log('初始化settleList空对象');
              }
              
              // 计算所有公式
              calculateFormulas(product, newSpec, formulas);
              // 更新价格等特殊字段
              updateSpecialFields(product, newSpec);
              // 计算总价
              this.calculateSpecTotalAmount(newSpec);
            } else {
              console.warn('产品公式格式不正确:', product.formula);
            }
          } catch (e) {
            console.error('新规格初始化计算公式失败:', e);
            this.$message.warning('计算规格参数失败，请手动检查规格数据');
          }
        }
        
        this.$emit('total-amount-changed');
      } catch (error) {
        console.error('添加产品规格失败:', error);
        this.$modal.msgError('添加产品规格失败: ' + (error.message || '未知错误'));
      }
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
      try {
        if (!spec) {
          console.error('计算总金额失败: 规格对象为空');
          return;
        }
        
        // 确保有数量字段
        if (spec.count === undefined || spec.count === null) {
          spec.count = 1;
        }
        
        // 确保可以获取价格和单价信息
        let unitPrice = 0;
        
        // 尝试从settleList获取单价
        if (spec.settleList && typeof spec.settleList === 'object') {
          // 先尝试获取常用价格字段
          if (spec.settleList.price) {
            unitPrice = parseFloat(spec.settleList.price) || 0;
          } else if (spec.settleList.单价) {
            unitPrice = parseFloat(spec.settleList.单价) || 0;
          } else if (spec.settleList.价格) {
            unitPrice = parseFloat(spec.settleList.价格) || 0;
          }
          
          // 如果没有获取到价格，遍历所有字段尝试查找价格字段
          if (unitPrice === 0) {
            for (const key in spec.settleList) {
              if (key.toLowerCase().includes('price') || 
                  key.includes('单价') || 
                  key.includes('价格')) {
                unitPrice = parseFloat(spec.settleList[key]) || 0;
                break;
              }
            }
          }
        }
        
        // 如果从settleList未获取到，尝试使用spec本身的price字段
        if (unitPrice === 0 && spec.price) {
          unitPrice = parseFloat(spec.price) || 0;
        }
        
        // 计算总价
        const count = parseFloat(spec.count) || 0;
        const totalAmount = (unitPrice * count).toFixed(2);
        
        // 仅当新计算的总价与现有总价不同时更新，避免不必要的更新
        if (spec.totalAmount != totalAmount) {
          spec.totalAmount = totalAmount;
          // 仅在非初始化期间触发事件
          if (!this._initializing) {
            this.$emit('total-amount-changed');
          }
        }
      } catch (error) {
        console.error('计算总金额失败:', error);
        // 设置默认值避免显示错误
        if (spec) {
          spec.totalAmount = spec.totalAmount || 0;
        }
      }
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
}
</style> 