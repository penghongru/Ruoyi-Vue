/**
 * 产品处理工具函数
 * 负责产品初始化和规格处理
 */
import { getProductInfo } from '@/api/doc/product';

/**
 * 获取产品规格模板
 * @param {Number} productId 产品ID
 * @returns {Promise<Object>} 产品信息对象
 */
export function fetchProductSpecTemplate(productId) {
  return new Promise((resolve, reject) => {
    if (!productId) {
      console.error('获取产品规格模板失败：产品ID为空');
      reject(new Error('产品ID不能为空'));
      return;
    }
    
    console.log('正在获取产品规格模板:', productId);
    getProductInfo(productId).then(response => {
      if (response.data) {
        console.log('成功获取产品信息:', response.data.productName);
        resolve(response.data);
      } else {
        console.error('获取产品信息结果为空');
        reject(new Error('获取产品信息失败，无数据返回'));
      }
    }).catch(error => {
      console.error('获取产品规格模板API调用失败:', error);
      reject(error);
    });
  });
}

/**
 * 初始化产品规格模板
 * @param {Object} product 产品对象
 * @param {Object} productInfo 产品信息对象
 */
export function initProductSpecModals(product, productInfo) {
  if (!product || !productInfo) {
    console.warn('初始化产品规格模板失败：参数不完整');
    return;
  }
  
  try {
    console.log('初始化产品规格模板:', productInfo.productName);
    
    // 处理规格模板
    if (productInfo.specModal) {
      let parsedSpecModal = null;
      
      // 如果是字符串，尝试解析
      if (typeof productInfo.specModal === 'string') {
        try {
          parsedSpecModal = JSON.parse(productInfo.specModal);
        } catch (error) {
          console.error('解析规格模板失败:', error);
          parsedSpecModal = null;
        }
      } else if (typeof productInfo.specModal === 'object') {
        // 如果已经是对象，直接使用
        parsedSpecModal = productInfo.specModal;
      }
      
      // 根据不同格式处理
      if (parsedSpecModal) {
        // 检查是否包含params结构
        if (parsedSpecModal.params) {
          // 完整结构模板
          product.specModals = parsedSpecModal.params;
          product.priceField = parsedSpecModal.priceField || 'price';
          product.weightField = parsedSpecModal.weightField || 'unitWeight';
          product.volumeField = parsedSpecModal.volumeField || 'volume';
        } else if (Array.isArray(parsedSpecModal)) {
          // 数组格式
          product.specModals = parsedSpecModal;
        } else {
          // 其他格式，视为对象
          product.specModals = Object.keys(parsedSpecModal);
        }
      } else {
        product.specModals = [];
      }
    } else {
      console.warn('产品没有规格模板数据:', productInfo.productName);
      product.specModals = [];
    }
    
    console.log('产品规格模板初始化完成:', 
              product.specModals ? `${product.specModals.length}个字段` : '无字段');
  } catch (error) {
    console.error('初始化产品规格模板出错:', error);
    product.specModals = [];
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
 * @returns {Object} 创建的新规格对象
 */
export function addSpecToProduct(product) {
  if (!product) return null;
  
  try {
    // 确保specList存在
    if (!product.specList) {
      product.specList = [];
    }
    
    // 生成新规格名称
    const newSpecName = product.specList.length > 0
      ? (product.specList.length + 1).toString()
      : '1';
    
    // 创建新规格对象
    const newSpec = {
      productId: product.productId,
      productName: product.productName,
      name: newSpecName,
      count: 1,
      specModals: product.specModals,
      settleList: {},
      totalAmount: 0
    };
    
    // 设置产品配置字段
    if (product.priceField) {
      newSpec.priceField = product.priceField;
    }
    if (product.weightField) {
      newSpec.weightField = product.weightField;
    }
    if (product.volumeField) {
      newSpec.volumeField = product.volumeField;
    }
    
    // 如果有公式，添加公式到规格
    if (product.formula) {
      newSpec.formula = product.formula;
    }
    
    // 添加到规格列表顶部
    product.specList.unshift(newSpec);
    
    return newSpec;
  } catch (error) {
    console.error('添加规格到产品失败:', error);
    return null;
  }
}

/**
 * 从产品移除规格
 * @param {Object} product 产品对象
 * @param {Object} spec 规格对象
 */
export function removeSpecFromProduct(product, spec) {
  if (!product || !product.specList || !spec) return;
  
  try {
    const index = product.specList.findIndex(item => item === spec);
    if (index > -1) {
      product.specList.splice(index, 1);
      console.log('规格已从产品移除:', spec.name);
    } else {
      console.warn('未找到要移除的规格:', spec.name);
    }
  } catch (error) {
    console.error('从产品移除规格失败:', error);
  }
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