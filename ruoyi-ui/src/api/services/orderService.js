/**
 * 订单数据处理服务
 * 负责订单数据的加载、转换和处理
 */

import { getOrder, listOrder, addOrder, updateOrder, delOrder } from "@/api/order/order";
import { getProduct } from "@/api/doc/product";
import * as productFormulaUtils from "@/utils/product/productFormulaUtils";
import * as productUtils from "@/utils/product/productUtils";

/**
 * 获取订单列表
 * @param {Object} query 查询参数
 * @returns {Promise} 订单列表
 */
export function getOrderList(query) {
  return listOrder(query);
}

/**
 * 加载订单详情
 * @param {Number} orderId 订单ID
 * @returns {Promise} 订单详情
 */
export async function loadOrderDetail(orderId) {
  try {
    const response = await getOrder(orderId);
    if (response.code !== 200) {
      throw new Error(response.msg || '获取订单失败');
    }
    
    const orderData = response.data;
    
    // 处理订单产品列表
    if (orderData.orderProductList && orderData.orderProductList.length > 0) {
      // 合并相同产品的规格
      orderData.orderProductList = mergeProductSpecs(orderData.orderProductList);
      
      // 初始化每个产品的规格
      initOrderProducts(orderData);
      
      // 加载产品公式数据
      await loadProductFormulas(orderData);
      
      // 如果是定制订单，初始化参数并计算
      if (orderData.type === '定制') {
        initOrderSpecParams(orderData);
      }
    }
    
    return orderData;
  } catch (error) {
    console.error('加载订单详情失败:', error);
    throw error;
  }
}

/**
 * 合并相同产品的规格
 * @param {Array} productList 产品列表
 * @returns {Array} 合并后的产品列表
 */
function mergeProductSpecs(productList) {
  // 按产品ID分组
  const productMap = {};
  
  productList.forEach(product => {
    const productId = product.productId;
    
    // 如果当前产品还没有添加到Map中，初始化
    if (!productMap[productId]) {
      productMap[productId] = {
        ...product,
        specList: []
      };
    }
    
    // 获取当前产品对象
    const currentProduct = productMap[productId];
    
    // 添加当前规格到产品的规格列表中
    // 如果产品已有规格列表，直接添加
    if (currentProduct.specList && Array.isArray(currentProduct.specList)) {
      // 当前产品自身是一个规格
      currentProduct.specList.push({
        id: product.id,
        productId: product.productId,
        productName: product.productName,
        name: product.name || '',
        count: product.count || 1,
        totalAmount: product.totalAmount || 0,
        params: product.params || {},
        remark: product.remark || ''
      });
    }
    // 如果规格还没有创建，为产品创建规格列表并添加当前规格
    else {
      currentProduct.specList = [{
        id: product.id,
        productId: product.productId,
        productName: product.productName,
        name: product.name || '',
        count: product.count || 1,
        totalAmount: product.totalAmount || 0,
        params: product.params || {},
        remark: product.remark || ''
      }];
    }
  });
  
  // 将Map转换回数组
  return Object.values(productMap);
}

/**
 * 初始化订单产品列表
 * @param {Object} orderData 订单数据
 */
function initOrderProducts(orderData) {
  if (!orderData.orderProductList) return;
  
  orderData.orderProductList.forEach(product => {
    // 确保每个产品都有规格列表
    if (!product.specList || product.specList.length === 0) {
      product.specList = [{
        id: Date.now(),
        productId: product.productId,
        count: 1,
        totalAmount: 0,
        remark: '',
        params: {}
      }];
    }
    
    // 如果是定制类型，解析params
    if (orderData.type === '定制') {
      product.specList.forEach(spec => {
        // 解析params字符串
        if (spec.params && typeof spec.params === 'string') {
          try {
            spec.params = JSON.parse(spec.params);
          } catch (e) {
            console.error("解析规格参数失败:", e);
            spec.params = {};
          }
        }
        
        // 确保params是对象
        if (!spec.params || typeof spec.params !== 'object') {
          spec.params = {};
        }
      });
    }
  });
}

/**
 * 加载产品公式数据
 * @param {Object} orderData 订单数据
 * @returns {Promise} 完成后的Promise
 */
export async function loadProductFormulas(orderData) {
  try {
    const productIds = [];
    
    // 收集所有不同的产品ID
    orderData.orderProductList.forEach(product => {
      if (product.productId && !productIds.includes(product.productId)) {
        productIds.push(product.productId);
      }
    });
    
    if (productIds.length === 0) {
      console.log("无需获取产品公式数据，产品ID列表为空");
      return;
    }
    
    console.log("需要获取产品公式数据的产品ID列表:", productIds);
    
    // 对每个产品ID单独请求完整信息
    const promises = productIds.map(productId => {
      return getProduct(productId).then(response => {
        if (response.code === 200) {
          return response.data;
        } else {
          console.error(`获取产品ID为 ${productId} 的信息失败:`, response.msg);
          return null;
        }
      }).catch(error => {
        console.error(`获取产品ID为 ${productId} 的信息出错:`, error);
        return null;
      });
    });
    
    // 等待所有请求完成
    const productInfos = await Promise.all(promises);
    
    // 过滤掉获取失败的产品
    const validProductInfos = productInfos.filter(info => info !== null);
    
    if (validProductInfos.length === 0) {
      console.warn("未能成功获取任何产品信息");
      return;
    }
    
    console.log("成功获取产品信息:", validProductInfos.length);
    
    // 根据获取到的产品信息更新订单产品列表
    orderData.orderProductList.forEach(orderProduct => {
      // 找到匹配的产品信息
      const productInfo = validProductInfos.find(info => info.id === orderProduct.productId);
      
      if (productInfo) {
        const productName = productInfo.name || '未命名产品';
        console.log(`正在更新产品 ${productName} 的公式数据`);
        
        // 更新主产品对象的公式数据
        orderProduct.formula = productInfo.operationFormula;
        orderProduct.specModal = productInfo.specModal;
        
        // 解析产品规格模板
        try {
          if (typeof productInfo.specModal === 'string') {
            const specModalData = JSON.parse(productInfo.specModal);
            if (specModalData.params) {
              orderProduct.specModals = specModalData.params;
            } else if (Array.isArray(specModalData)) {
              orderProduct.specModals = specModalData;
            }
          } else if (productInfo.specModal && productInfo.specModal.params) {
            orderProduct.specModals = productInfo.specModal.params;
          }
        } catch (e) {
          console.error(`解析产品 ${productName} 的规格模板失败:`, e);
        }
        
        // 解析产品公式
        try {
          if (typeof productInfo.operationFormula === 'string') {
            orderProduct.formula = JSON.parse(productInfo.operationFormula);
          } else {
            orderProduct.formula = productInfo.operationFormula;
          }
        } catch (e) {
          console.error(`解析产品 ${productName} 的公式失败:`, e);
          orderProduct.formula = productInfo.operationFormula;
        }
        
        // 更新每个规格中的公式数据
        if (orderProduct.specList && orderProduct.specList.length > 0) {
          orderProduct.specList.forEach(spec => {
            // 确保规格对象也有formula和specModals字段
            spec.formula = orderProduct.formula;
            spec.specModals = orderProduct.specModals;
            
            // 重新初始化规格参数
            if (orderProduct.specModals && orderProduct.specModals.length > 0) {
              if (!spec.settleList) {
                spec.settleList = {};
              }
              
              // 初始化每个参数
              orderProduct.specModals.forEach(field => {
                if (spec.settleList[field] === undefined) {
                  spec.settleList[field] = '';
                }
              });
              
              // 更新settle字段
              spec.settle = JSON.stringify(spec.settleList);
            }
          });
        }
        
        console.log(`产品 ${productName} 公式数据更新完成`);
      } else {
        console.warn(`未找到产品ID为 ${orderProduct.productId} 的信息`);
      }
    });
    
    // 如果是定制订单，重新初始化规格参数
    if (orderData.type === '定制') {
      // 对每个规格使用specParamForm重新初始化规格参数
      setTimeout(() => {
        try {
          const specListRefs = document.querySelectorAll('spec-list');
          if (specListRefs && specListRefs.length > 0) {
            console.log('找到SpecList组件，尝试初始化规格参数');
            // TODO: 如果需要，可以在这里添加代码来初始化规格参数
          }
        } catch (e) {
          console.error('重新初始化规格参数失败:', e);
        }
      }, 500);
    }
    
    console.log("产品公式数据获取和应用完成");
  } catch (error) {
    console.error("获取产品公式数据过程中发生错误:", error);
    throw error;
  }
}

/**
 * 初始化订单规格参数并计算
 * @param {Object} orderData 订单数据
 */
function initOrderSpecParams(orderData) {
  if (!orderData.orderProductList || orderData.orderProductList.length === 0) {
    console.log("订单产品列表为空，无需初始化规格参数");
    return;
  }
  
  console.log("开始初始化订单规格参数并计算初始值");
  
  orderData.orderProductList.forEach(product => {
    if (!product.specList || product.specList.length === 0) {
      console.log(`产品 ${product.productName || '未命名'} 没有规格列表，跳过初始化`);
      return;
    }
    
    // 如果产品没有操作公式，跳过
    if (!product.operationFormula) {
      console.log(`产品 ${product.productName || '未命名'} 没有操作公式，跳过初始化`);
      return;
    }
    
    let formulas = [];
    try {
      // 尝试解析公式
      formulas = typeof product.operationFormula === 'string' 
        ? JSON.parse(product.operationFormula) 
        : product.operationFormula;
        
      if (!Array.isArray(formulas)) {
        console.warn(`产品 ${product.productName || '未命名'} 的操作公式不是数组格式`);
        return;
      }
    } catch (e) {
      console.error(`解析产品 ${product.productName || '未命名'} 的操作公式出错:`, e);
      return;
    }
    
    // 处理每个规格
    product.specList.forEach(spec => {
      // 计算所有公式
      if (formulas.length > 0) {
        console.log(`为产品 ${product.productName || '未命名'} 的规格计算公式初始值`);
        try {
          // 确保params对象存在
          if (!spec.params) {
            spec.params = {};
          }
          
          // 使用公式工具库计算初始值
          const updatedParams = productFormulaUtils.calculateAllFormulas(formulas, spec.params);
          spec.params = updatedParams;
          
          // 更新特殊字段
          productFormulaUtils.updateSpecialFields(product, spec, spec.params);
          
          // 计算总价
          spec.totalAmount = productFormulaUtils.calculateSpecTotalAmount(spec, spec.params);
        } catch (e) {
          console.error(`计算产品 ${product.productName || '未命名'} 的公式初始值出错:`, e);
        }
      }
    });
  });
  
  console.log("订单规格参数初始化和计算完成");
}

/**
 * 保存订单
 * @param {Object} orderData 订单数据
 * @returns {Promise} 保存结果
 */
export async function saveOrder(orderData) {
  try {
    // 构建提交数据
    const submitData = buildOrderSubmitData(orderData);
    
    // 根据是否有ID决定是新增还是更新
    if (submitData.id) {
      const response = await updateOrder(submitData);
      return response;
    } else {
      const response = await addOrder(submitData);
      return response;
    }
  } catch (error) {
    console.error('保存订单失败:', error);
    throw error;
  }
}

/**
 * 构建订单提交数据
 * @param {Object} orderData 订单数据
 * @returns {Object} 提交数据
 */
function buildOrderSubmitData(orderData) {
  // 创建提交数据的副本
  const submitData = { ...orderData };
  
  // 重置orderProductList，准备从规格列表构建
  submitData.orderProductList = [];
  
  // 遍历每个产品的规格列表
  if (orderData.orderProductList) {
    orderData.orderProductList.forEach(product => {
      // 确保每个产品都有规格列表
      if (!product.specList || product.specList.length === 0) {
        return;
      }
      
      // 遍历规格列表
      product.specList.forEach(spec => {
        // 确保规格参数是字符串形式
        let paramsStr = spec.params;
        if (spec.params && typeof spec.params === 'object') {
          paramsStr = JSON.stringify(spec.params);
        }
        
        // 添加规格到提交列表
        submitData.orderProductList.push({
          id: spec.id,
          orderId: orderData.id,
          productId: spec.productId || product.productId,
          productName: spec.productName || product.productName,
          name: spec.name || '',
          count: spec.count || 0,
          totalAmount: spec.totalAmount || 0,
          params: paramsStr,
          remark: spec.remark || ''
        });
      });
    });
  }
  
  return submitData;
}

/**
 * 删除订单
 * @param {Number|Array} ids 订单ID或ID数组
 * @returns {Promise} 删除结果
 */
export function removeOrder(ids) {
  return delOrder(ids);
} 