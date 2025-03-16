/**
 * 产品选择相关工具函数
 */
import { initProductSpecModals } from './productHandlingUtils';
import { calculateFormulas, updateSpecialFields } from './formulaUtils';
import { calculateSpecTotalAmount } from './calculationUtils';

/**
 * 处理选择的现货产品
 * @param {Object} spotProduct 选择的现货产品
 * @param {Object} productInfo 产品信息
 * @param {Array} orderProductList 订单产品列表
 * @returns {Object} 处理后的产品对象
 */
export function handleSpotProductSelection(spotProduct, productInfo, orderProductList) {
  // 检查产品是否已存在于列表中
  const existingProductIndex = orderProductList.findIndex(p => p.productId === spotProduct.productId);
  let product;
  const isNewProduct = existingProductIndex === -1;

  if (isNewProduct) {
    // 如果是新产品，创建产品对象
    product = {
      productId: spotProduct.productId,
      productName: spotProduct.name,
      price: spotProduct.price,
      weight: spotProduct.weight,
      volume: spotProduct.volume,
      remark: spotProduct.remark,
      // 确保产品对象有specList属性，初始化为空数组
      specList: []
    };
  } else {
    // 如果产品已存在，使用已有产品
    product = orderProductList[existingProductIndex];
  }
  
  // 设置规格模板
  if (productInfo && productInfo.specModal) {
    product.specModal = typeof productInfo.specModal === 'string'
      ? JSON.parse(productInfo.specModal)
      : productInfo.specModal;

    // 初始化specModals字段，这对定制类型产品很重要
    initProductSpecModals(product, productInfo);
  }

  // 设置公式（定制类型订单）
  if (productInfo.operationFormula && !product.formula) {
    product.formula = productInfo.operationFormula;
  }
  
  return { product, isNewProduct };
}

/**
 * 初始化产品规格参数
 * @param {Object} product 产品对象
 * @param {Object} spotProduct 选择的现货产品
 * @returns {Object} 更新后的产品对象
 */
export function initProductSettleList(product, spotProduct) {
  try {
    // 如果有settle数据，解析它
    if (spotProduct.settle) {
      const settle = typeof spotProduct.settle === 'string'
        ? JSON.parse(spotProduct.settle)
        : spotProduct.settle;

      // 确保settle是一个有效的对象
      if (settle && typeof settle === 'object') {
        product.settleList = { ...settle };

        // 确保价格、重量、体积字段有初始值
        if (!product.settleList.price && product.price) {
          product.settleList.price = product.price;
        }
        if (!product.settleList.weight && product.weight) {
          product.settleList.weight = product.weight;
        }
        if (!product.settleList.volume && product.volume) {
          product.settleList.volume = product.volume;
        }

        // 更新settle字段
        product.settle = JSON.stringify(product.settleList);
      } else {
        // 如果settle不是有效对象，初始化为空对象
        product.settleList = {};
      }
    } else {
      // 如果没有settle数据，初始化为空对象
      product.settleList = {};
    }
  } catch (error) {
    console.error('初始化产品settleList失败:', error);
    // 初始化基本字段
    product.settleList = {
      price: product.price || 0,
      weight: product.weight || 0,
      volume: product.volume || 0
    };
    product.settle = JSON.stringify(product.settleList);
  }
  
  // 如果有规格模板但没有设置规格参数，初始化默认值
  if (product.specModal && product.specModal.length > 0 &&
    (!product.settleList || Object.keys(product.settleList).length === 0)) {
    product.settleList = {};
    
    // 遍历规格模板，设置默认值
    if (Array.isArray(product.specModal)) {
      product.specModal.forEach(modal => {
        if (modal.field && modal.label) {
          product.settleList[modal.field] = '';
        }
      });
    }
    
    // 设置特殊字段默认值
    product.settleList.price = product.price || 0;
    product.settleList.weight = product.weight || 0;
    product.settleList.volume = product.volume || 0;

    // 更新settle字段
    product.settle = JSON.stringify(product.settleList);
  }
  
  return product;
}

/**
 * 创建产品规格
 * @param {Object} product 产品对象
 * @param {Object} spotProduct 选择的现货产品
 * @param {String} orderType 订单类型
 * @returns {Object} 创建的规格对象
 */
export function createProductSpec(product, spotProduct, orderType) {
  // 使用型号作为规格名称，如果没有型号则使用产品名称
  const specName = spotProduct.model ? spotProduct.model : spotProduct.name;
  
  // 创建默认规格项
  const defaultSpec = {
    productId: product.productId,
    productName: product.productName,
    name: specName,
    count: 1,
    price: product.price || 0,
    unitWeight: product.weight || 0,
    volume: product.volume || 0,
    totalAmount: 0,
    settleList: { ...product.settleList },
    settle: product.settle,
    remark: product.remark || '',
    specModal: product.specModal
  };
  
  // 如果是定制类型订单且有公式，计算一次初始值
  if (orderType === '定制' && product.formula) {
    try {
      const formulas = JSON.parse(product.formula);
      if (Array.isArray(formulas)) {
        // 计算所有公式
        calculateFormulas(product, defaultSpec, formulas);
        // 更新价格等特殊字段
        updateSpecialFields(product, defaultSpec);
      }
    } catch (e) {
      console.error('新规格初始化计算公式失败:', e);
    }
  }
  
  // 计算总价
  defaultSpec.totalAmount = calculateSpecTotalAmount(defaultSpec);
  
  return defaultSpec;
} 