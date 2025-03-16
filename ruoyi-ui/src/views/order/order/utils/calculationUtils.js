/**
 * 订单计算相关工具函数
 */

/**
 * 计算产品规格总金额
 * @param {Object} spec 产品规格对象
 * @returns {Number} 计算后的总金额
 */
export function calculateSpecTotalAmount(spec) {
  // 确保数量为数值类型
  const count = parseFloat(spec.count) || 0;

  // 从规格参数中获取价格
  let price = 0;

  // 如果有settleList，尝试从中获取价格
  if (spec.settleList) {
    price = parseFloat(spec.settleList.price) || 0;
  }

  // 计算总价并返回
  return (price * count).toFixed(2);
}

/**
 * 计算订单总重量
 * @param {Array} orderProductList 订单产品列表
 * @returns {Number} 总重量
 */
export function calculateTotalWeight(orderProductList) {
  let totalWeight = 0;
  orderProductList.forEach(item => {
    // 检查产品是否有规格列表
    if (item.specList && Array.isArray(item.specList)) {
      for (let i = 0; i < item.specList.length; i++) {
        const spec = item.specList[i];
        // 获取数量
        const count = parseFloat(spec.count) || 0;

        // 从settleList中获取单重
        let unitWeight = 0;
        if (spec.settleList && spec.settleList.unitWeight) {
          unitWeight = parseFloat(spec.settleList.unitWeight) || 0;
        }

        // 计算此规格的总重量
        totalWeight += (unitWeight * count);
      }
    }
  });

  return totalWeight;
}

/**
 * 计算订单总体积
 * @param {Array} orderProductList 订单产品列表
 * @returns {Number} 总体积
 */
export function calculateTotalVolume(orderProductList) {
  let totalVolume = 0;
  orderProductList.forEach(item => {
    // 检查产品是否有规格列表
    if (item.specList && Array.isArray(item.specList)) {
      for (let i = 0; i < item.specList.length; i++) {
        const spec = item.specList[i];
        // 获取数量
        const count = parseFloat(spec.count) || 0;

        // 从settleList中获取体积
        let volume = 0;
        if (spec.settleList && spec.settleList.volume) {
          volume = parseFloat(spec.settleList.volume) || 0;
        }

        // 计算此规格的总体积
        totalVolume += (volume * count);
      }
    }
  });

  return totalVolume;
}

/**
 * 计算订单利润
 * @param {Object} order 订单对象
 * @param {Array} orderProductList 订单产品列表
 * @returns {Number} 计算后的利润
 */
export function calculateProfit(order, orderProductList) {
  let productAmount = 0;
  orderProductList.forEach(item => {
    // 添加对specList的存在性检查
    if (item.specList && Array.isArray(item.specList)) {
      for (let i = 0; i < item.specList.length; i++) {
        if (item.specList[i] && item.specList[i].totalAmount) {
          productAmount += Number(item.specList[i].totalAmount) || 0;
        }
      }
    }
  });

  // 确保所有金额字段都转换为数字，防止NaN
  const totalAmount = parseFloat(order.totalAmount) || 0;
  const transFee = parseFloat(order.transFee) || 0;
  const tax = parseFloat(order.tax) || 0;
  const installFee = parseFloat(order.installFee) || 0;
  const extraFee = parseFloat(order.extraFee) || 0;

  // 计算利润
  let profit = totalAmount;
  profit -= transFee;
  profit -= tax;
  profit -= installFee;
  profit -= extraFee;
  profit -= productAmount;

  // 返回利润值，保留两位小数
  return profit.toFixed(2);
}

/**
 * 安全执行公式计算
 * @param {String} formula 公式字符串
 * @param {Object} context 计算上下文
 * @returns {String} 计算结果
 */
export function safeEval(formula, context) {
  try {
    // 构建参数字符串
    const argNames = Object.keys(context);
    const argValues = argNames.map(name => context[name]);
    
    // 创建函数体
    const functionBody = `return ${formula}`;
    
    // 创建动态函数
    const fn = new Function(...argNames, functionBody);
    
    // 执行函数
    const result = fn(...argValues);
    return result !== undefined ? result.toString() : '';
  } catch (e) {
    console.error('公式计算失败:', e);
    return '';
  }
} 