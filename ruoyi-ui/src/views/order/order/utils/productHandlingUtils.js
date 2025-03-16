/**
 * 产品处理工具函数
 * 负责产品初始化和规格处理
 */
import { getProduct } from '@/api/doc/product';

/**
 * 获取产品规格模板
 * @param {Number} productId 产品ID
 * @returns {Promise} 产品信息Promise
 */
export function fetchProductSpecTemplate(productId) {
  return new Promise((resolve, reject) => {
    getProduct(productId).then(response => {
      if (response.code === 200) {
        resolve(response.data);
      } else {
        console.error('获取产品规格模板失败:', response.msg);
        reject(new Error(response.msg));
      }
    }).catch(error => {
      console.error('获取产品规格模板失败:', error);
      reject(error);
    });
  });
}

/**
 * 初始化产品规格模态框
 * @param {Object} product 产品对象
 * @param {Object} productInfo 产品信息
 */
export function initProductSpecModals(product, productInfo) {
  try {
    if (!product.specModals) {
      product.specModals = [];
    }

    // 如果有specModal，解析为数组
    if (productInfo.specModal) {
      let specModalData;
      
      // 尝试解析specModal
      if (typeof productInfo.specModal === 'string') {
        specModalData = JSON.parse(productInfo.specModal);
      } else {
        specModalData = productInfo.specModal;
      }

      // 格式转换：如果是对象，尝试提取字段数组
      if (specModalData && typeof specModalData === 'object') {
        if (Array.isArray(specModalData)) {
          // 已经是数组，直接使用
          product.specModals = specModalData.map(item => {
            if (typeof item === 'string') {
              return item;
            } else if (typeof item === 'object' && item.field) {
              return item.field;
            }
            return null;
          }).filter(Boolean);
        } else if (specModalData.params) {
          // 参数列表格式
          product.specModals = specModalData.params;
        } else {
          // 尝试提取所有键
          product.specModals = Object.keys(specModalData);
        }
      }
    }

    // 如果仍然为空，尝试从operationFormula推断
    if (product.specModals.length === 0 && productInfo.operationFormula) {
      try {
        const formulas = JSON.parse(productInfo.operationFormula);
        if (Array.isArray(formulas)) {
          // 收集所有公式中的字段
          const fields = new Set();
          formulas.forEach(formula => {
            if (formula.variables) {
              formula.variables.forEach(variable => fields.add(variable));
            }
            if (formula.resultField) {
              fields.add(formula.resultField);
            }
          });
          product.specModals = Array.from(fields);
        }
      } catch (e) {
        console.error('从公式解析规格模态框失败:', e);
      }
    }

    console.log('初始化产品规格模态框完成，字段数:', product.specModals.length);
  } catch (error) {
    console.error('初始化产品规格模态框失败:', error);
  }
}

/**
 * 创建空规格对象
 * @param {Object} product 产品对象
 * @returns {Object} 新规格对象
 */
export function createEmptySpec(product) {
  const spec = {
    productId: product.productId,
    productName: product.productName,
    name: '',
    count: 1,
    totalAmount: 0,
    settleList: {},
    remark: '',
    specModal: product.specModal
  };

  // 初始化settleList
  if (product.specModals && product.specModals.length > 0) {
    product.specModals.forEach(field => {
      if (typeof field === 'string') {
        spec.settleList[field] = '';
      } else if (typeof field === 'object' && field.field) {
        spec.settleList[field.field] = '';
      }
    });
  }

  // 初始化特殊字段
  spec.settleList.price = '';
  spec.settleList.unitWeight = '';
  spec.settleList.volume = '';

  // 设置settle字段
  spec.settle = JSON.stringify(spec.settleList);
  
  return spec;
}

/**
 * 添加规格到产品
 * @param {Object} product 产品对象
 * @returns {Object} 添加的规格对象
 */
export function addSpecToProduct(product) {
  // 创建新规格
  const newSpec = createEmptySpec(product);
  
  // 确保产品有规格列表
  if (!product.specList) {
    product.specList = [];
  }
  
  // 添加到规格列表开头
  product.specList.unshift(newSpec);
  
  return newSpec;
}

/**
 * 从产品中移除规格
 * @param {Object} product 产品对象
 * @param {Object} spec 要移除的规格对象
 * @returns {Boolean} 是否成功移除
 */
export function removeSpecFromProduct(product, spec) {
  if (!product.specList) {
    return false;
  }
  
  const index = product.specList.findIndex(s => s === spec);
  if (index === -1) {
    return false;
  }
  
  // 移除规格
  product.specList.splice(index, 1);
  return true;
}

/**
 * 查找规格所属的产品
 * @param {Array} orderProductList 订单产品列表
 * @param {Object} spec 规格对象
 * @returns {Object|null} 找到的产品或null
 */
export function findProductBySpec(orderProductList, spec) {
  if (!spec || !spec.productId) {
    return null;
  }
  
  return orderProductList.find(product => 
    product.productId === spec.productId && 
    product.specList && 
    product.specList.some(s => s === spec)
  );
} 