/**
 * 产品数据处理服务
 * 负责产品数据的加载、转换和处理
 */

import { getProduct, listProduct, addProduct, updateProduct, delProduct } from "@/api/doc/product";
import { getProductSpec, listProductSpec, addProductSpec, updateProductSpec, delProductSpec } from "@/api/doc/product_spec";
import * as productFormulaUtils from "@/utils/product/productFormulaUtils";
import * as productUtils from "@/utils/product/productUtils";

/**
 * 获取产品列表
 * @param {Object} query 查询参数
 * @returns {Promise} 产品列表
 */
export function getProductList(query) {
  return listProduct(query);
}

/**
 * 获取产品规格列表
 * @param {Object} query 查询参数
 * @returns {Promise} 产品规格列表
 */
export function getProductSpecList(query) {
  return listProductSpec(query);
}

/**
 * 加载产品详情
 * @param {Number} productId 产品ID
 * @returns {Promise} 产品详情
 */
export async function loadProductDetail(productId) {
  try {
    const response = await getProduct(productId);
    if (response.code !== 200) {
      throw new Error(response.msg || '获取产品失败');
    }
    
    const productData = response.data;
    
    // 处理产品规格模板和公式
    processProductTemplateAndFormula(productData);
    
    return productData;
  } catch (error) {
    console.error('加载产品详情失败:', error);
    throw error;
  }
}

/**
 * 处理产品规格模板和公式
 * @param {Object} productData 产品数据
 */
function processProductTemplateAndFormula(productData) {
  try {
    // 解析规格模板
    if (productData.specModal) {
      if (typeof productData.specModal === 'string') {
        try {
          productData.specModal = JSON.parse(productData.specModal);
        } catch (e) {
          console.error('解析规格模板失败:', e);
          productData.specModal = [];
        }
      }
      
      // 提取规格模板字段
      productData.specFields = productUtils.extractSpecFields(productData.specModal);
    } else {
      productData.specFields = [];
    }
    
    // 解析操作公式
    if (productData.operationFormula) {
      if (typeof productData.operationFormula === 'string') {
        try {
          productData.operationFormula = JSON.parse(productData.operationFormula);
        } catch (e) {
          console.error('解析操作公式失败:', e);
          productData.operationFormula = [];
        }
      }
      
      // 初始化公式字段和依赖图
      const { formulaFields, dependencyGraph } = productFormulaUtils.initFormulaFields(productData);
      productData.formulaFields = formulaFields;
      productData.dependencyGraph = dependencyGraph;
    } else {
      productData.formulaFields = [];
      productData.dependencyGraph = {};
    }
    
    // 查找特殊字段
    productData.specialFields = productFormulaUtils.findSpecialFields(productData, productData.specModal);
  } catch (error) {
    console.error('处理产品规格模板和公式失败:', error);
  }
}

/**
 * 加载产品规格详情
 * @param {Number} specId 规格ID
 * @returns {Promise} 规格详情
 */
export async function loadProductSpecDetail(specId) {
  try {
    const response = await getProductSpec(specId);
    if (response.code !== 200) {
      throw new Error(response.msg || '获取产品规格失败');
    }
    
    const specData = response.data;
    
    // 加载对应的产品信息
    if (specData.productId) {
      const productResponse = await getProduct(specData.productId);
      if (productResponse.code === 200) {
        specData.product = productResponse.data;
        
        // 处理产品规格模板和公式
        processProductTemplateAndFormula(specData.product);
      }
    }
    
    // 处理规格参数
    processSpecParams(specData);
    
    return specData;
  } catch (error) {
    console.error('加载产品规格详情失败:', error);
    throw error;
  }
}

/**
 * 处理规格参数
 * @param {Object} specData 规格数据
 */
function processSpecParams(specData) {
  try {
    // 解析params
    if (specData.params) {
      if (typeof specData.params === 'string') {
        try {
          specData.params = JSON.parse(specData.params);
        } catch (e) {
          console.error('解析规格参数失败:', e);
          specData.params = {};
        }
      }
    } else {
      specData.params = {};
    }
    
    // 如果有产品和公式，计算公式结果
    if (specData.product && Array.isArray(specData.product.operationFormula)) {
      // 计算公式
      const updatedParams = productFormulaUtils.calculateAllFormulas(
        specData.product.operationFormula, 
        specData.params
      );
      specData.params = updatedParams;
      
      // 更新特殊字段
      productFormulaUtils.updateSpecialFields(specData.product, specData, specData.params);
    }
  } catch (error) {
    console.error('处理规格参数失败:', error);
  }
}

/**
 * 创建新的空白规格
 * @param {Object} product 产品对象
 * @returns {Object} 新规格对象
 */
export function createEmptySpec(product) {
  const newSpec = {
    productId: product.id,
    productName: product.name,
    name: '',
    count: 1,
    totalAmount: 0,
    params: {},
    remark: ''
  };
  
  // 从产品规格模板中初始化参数
  if (product.specFields && product.specFields.length > 0) {
    product.specFields.forEach(field => {
      newSpec.params[field] = '';
    });
  }
  
  return newSpec;
}

/**
 * 保存产品
 * @param {Object} productData 产品数据
 * @returns {Promise} 保存结果
 */
export async function saveProduct(productData) {
  try {
    // 构建提交数据
    const submitData = buildProductSubmitData(productData);
    
    // 根据是否有ID决定是新增还是更新
    if (submitData.id) {
      const response = await updateProduct(submitData);
      return response;
    } else {
      const response = await addProduct(submitData);
      return response;
    }
  } catch (error) {
    console.error('保存产品失败:', error);
    throw error;
  }
}

/**
 * 构建产品提交数据
 * @param {Object} productData 产品数据
 * @returns {Object} 提交数据
 */
function buildProductSubmitData(productData) {
  // 创建提交数据的副本
  const submitData = { ...productData };
  
  // 确保规格模板和操作公式是字符串形式
  if (submitData.specModal && typeof submitData.specModal !== 'string') {
    submitData.specModal = JSON.stringify(submitData.specModal);
  }
  
  if (submitData.operationFormula && typeof submitData.operationFormula !== 'string') {
    submitData.operationFormula = JSON.stringify(submitData.operationFormula);
  }
  
  // 移除不需要提交的临时字段
  delete submitData.specFields;
  delete submitData.formulaFields;
  delete submitData.dependencyGraph;
  delete submitData.specialFields;
  
  return submitData;
}

/**
 * 保存产品规格
 * @param {Object} specData 规格数据
 * @returns {Promise} 保存结果
 */
export async function saveProductSpec(specData) {
  try {
    // 构建提交数据
    const submitData = buildSpecSubmitData(specData);
    
    // 根据是否有ID决定是新增还是更新
    if (submitData.id) {
      const response = await updateProductSpec(submitData);
      return response;
    } else {
      const response = await addProductSpec(submitData);
      return response;
    }
  } catch (error) {
    console.error('保存产品规格失败:', error);
    throw error;
  }
}

/**
 * 构建规格提交数据
 * @param {Object} specData 规格数据
 * @returns {Object} 提交数据
 */
function buildSpecSubmitData(specData) {
  // 创建提交数据的副本
  const submitData = { ...specData };
  
  // 确保参数是字符串形式
  if (submitData.params && typeof submitData.params !== 'string') {
    submitData.params = JSON.stringify(submitData.params);
  }
  
  // 移除临时字段
  delete submitData.product;
  
  return submitData;
}

/**
 * 删除产品
 * @param {Number|Array} ids 产品ID或ID数组
 * @returns {Promise} 删除结果
 */
export function removeProduct(ids) {
  return delProduct(ids);
}

/**
 * 删除产品规格
 * @param {Number|Array} ids 规格ID或ID数组
 * @returns {Promise} 删除结果
 */
export function removeProductSpec(ids) {
  return delProductSpec(ids);
} 