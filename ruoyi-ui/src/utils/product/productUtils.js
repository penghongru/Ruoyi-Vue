/**
 * 产品管理相关工具函数
 */

/**
 * 从产品数据中获取规格参数配置信息
 * @param {Object} product - 产品数据对象
 * @returns {Object} 解析后的规格参数配置信息
 */
export function getSpecModalFromProduct(product) {
  if (!product || !product.specModal) {
    console.warn('产品数据或规格参数配置信息不存在');
    return { params: [], priceField: '', weightField: '', volumeField: '' };
  }

  try {
    if (typeof product.specModal === 'string') {
      return JSON.parse(product.specModal);
    } else {
      return product.specModal;
    }
  } catch (error) {
    console.error('解析产品规格参数配置信息失败:', error);
    return { params: [], priceField: '', weightField: '', volumeField: '' };
  }
}

/**
 * 从规格模板中提取字段名称
 * @param {Object|Array} specModal - 规格模板数据
 * @returns {Array} 字段名称数组
 */
export function extractSpecFields(specModal) {
  if (!specModal) {
    return [];
  }

  try {
    // 如果是字符串，尝试解析
    if (typeof specModal === 'string') {
      specModal = JSON.parse(specModal);
    }

    // 处理不同的规格模板格式
    if (Array.isArray(specModal)) {
      // 如果是简单数组，直接返回
      return specModal;
    } else if (specModal.params && Array.isArray(specModal.params)) {
      // 如果是对象格式带 params 数组，返回 params
      return specModal.params;
    } else if (typeof specModal === 'object') {
      // 如果是普通对象，尝试提取字段
      const fields = [];
      for (const key in specModal) {
        if (specModal.hasOwnProperty(key) && key !== 'priceField' && key !== 'weightField' && key !== 'volumeField') {
          if (typeof specModal[key] === 'string') {
            fields.push(specModal[key]);
          } else if (typeof specModal[key] === 'object' && specModal[key].field) {
            fields.push(specModal[key].field);
          }
        }
      }
      return fields;
    }
    
    return [];
  } catch (error) {
    console.error('提取规格字段失败:', error);
    return [];
  }
}

/**
 * 从产品数据中获取运算公式配置
 * @param {Object} product - 产品数据对象
 * @returns {Array} 解析后的公式配置数组
 */
export function getOperationFormulaFromProduct(product) {
  if (!product) {
    console.warn('产品数据不存在');
    return [];
  }
  
  console.log('获取产品公式，产品ID:', product.id, '产品名称:', product.name || product.productName);
  
  // 尝试从产品直接获取operationFormula
  if (product.operationFormula) {
    try {
      if (typeof product.operationFormula === 'string') {
        const formulas = JSON.parse(product.operationFormula);
        console.log('从产品operationFormula解析到公式数量:', formulas.length);
        return formulas;
      } else if (Array.isArray(product.operationFormula)) {
        console.log('产品operationFormula已是数组，数量:', product.operationFormula.length);
        return product.operationFormula;
      }
    } catch (error) {
      console.error('解析产品运算公式配置失败:', error);
    }
  } else {
    console.log('产品中没有operationFormula属性');
  }
  
  // 尝试从产品的orderProductList中获取
  if (product.orderProductList && Array.isArray(product.orderProductList) && product.orderProductList.length > 0) {
    console.log('尝试从orderProductList中获取公式数据');
    for (const orderProduct of product.orderProductList) {
      if (orderProduct.operationFormula) {
        try {
          if (typeof orderProduct.operationFormula === 'string') {
            const formulas = JSON.parse(orderProduct.operationFormula);
            console.log('从orderProduct中解析到公式数量:', formulas.length);
            return formulas;
          } else if (Array.isArray(orderProduct.operationFormula)) {
            console.log('orderProduct中公式已是数组，数量:', orderProduct.operationFormula.length);
            return orderProduct.operationFormula;
          }
        } catch (error) {
          console.error('解析订单产品运算公式配置失败:', error);
        }
      }
    }
    console.log('在orderProductList中未找到公式数据');
  }
  
  // 尝试从产品ID获取公式（通常来自订单的产品，需要额外请求产品信息）
  // 注意：这里不执行实际的API请求，由调用此函数的组件在需要时进行处理
  if (product.productId) {
    console.log('需要从API获取产品ID为', product.productId, '的公式数据');
    // 返回一个空数组，由调用者处理API请求并更新产品数据
  } else if (product.id) {
    console.log('需要从API获取产品ID为', product.id, '的公式数据');
    // 返回一个空数组，由调用者处理API请求并更新产品数据
  }
  
  console.warn('产品数据或运算公式配置不存在');
  return [];
}

/**
 * 从规格数据中获取规格参数值
 * @param {Object} spec - 规格数据对象
 * @returns {Object} 解析后的规格参数值对象
 */
export function getSettleFromSpec(spec) {
  if (!spec || !spec.settle) {
    console.warn('规格数据或规格参数值不存在');
    return {};
  }

  try {
    if (typeof spec.settle === 'string') {
      return JSON.parse(spec.settle);
    } else {
      return spec.settle;
    }
  } catch (error) {
    console.error('解析规格参数值失败:', error);
    return {};
  }
}

/**
 * 提取公式表达式中的参数
 * @param {string} expression - 公式表达式
 * @returns {Array} 表达式中的参数数组
 */
export function extractRequiredParams(expression) {
  if (!expression) return [];

  // 匹配公式中的参数名称 - 假设参数名称由中文、字母、数字和特定符号组成，如"横梁长度(mm)"
  const regex = /[^\+\-\*\/\(\)\s\d\.]+[\u4e00-\u9fa5a-zA-Z0-9\(\)\u4e00-\u9fa5\s\_\-\%]*/g;
  const matches = expression.match(regex) || [];

  // 过滤掉可能的数学函数名和常量
  const mathFunctions = ['Math', 'sin', 'cos', 'tan', 'max', 'min', 'abs', 'floor', 'ceil', 'round'];
  return matches.filter(param => !mathFunctions.includes(param.trim()));
}

/**
 * 计算单个公式的结果
 * @param {string} expression - 公式表达式
 * @param {Object} variables - 变量值对象
 * @returns {number|null} 计算结果或null（计算失败）
 */
export function calculateFormula(expression, variables) {
  if (!expression) return null;

  try {
    // 创建表达式计算函数
    let functionBody = 'try {';
    
    // 添加变量
    for (const key in variables) {
      if (variables.hasOwnProperty(key)) {
        const value = parseFloat(variables[key]) || 0;
        functionBody += `const ${key.replace(/[^\w$]/g, '_')} = ${value};\n`;
      }
    }

    // 处理表达式中的特殊字符
    let processedExpression = expression;
    for (const key in variables) {
      if (variables.hasOwnProperty(key)) {
        // 使用正则表达式替换变量名称，确保完全匹配
        const escapedKey = key.replace(/[-\/\\^$*+?.()|[\]{}]/g, '\\$&');
        const regex = new RegExp(escapedKey, 'g');
        processedExpression = processedExpression.replace(regex, key.replace(/[^\w$]/g, '_'));
      }
    }

    // 添加计算和返回语句
    functionBody += `return ${processedExpression};\n`;
    functionBody += '} catch (e) { console.error("计算公式出错:", e); return null; }';

    // 创建并执行函数
    const calculateFn = new Function(functionBody);
    const result = calculateFn();

    // 确保结果是数字
    return (result !== null && !isNaN(result)) ? result : null;
  } catch (error) {
    console.error('计算公式失败:', error, expression);
    return null;
  }
}

/**
 * 统一计算产品规格的所有公式参数
 * @param {Object} product - 产品数据对象
 * @param {Object} spec - 规格数据对象
 * @returns {Object} 更新后的规格数据对象
 */
export function calculateAllFormulas(product, spec) {
  try {
    // 获取产品公式
    const formulas = getOperationFormulaFromProduct(product);
    if (!Array.isArray(formulas) || formulas.length === 0) {
      console.log('产品无有效公式定义');
      return spec;
    }

    // 确保spec有settleList属性
    if (!spec.settleList) {
      if (spec.settle) {
        spec.settleList = getSettleFromSpec(spec);
      } else {
        spec.settleList = {};
      }
    }

    // 构建依赖关系图
    const dependencyGraph = {};
    const resultFields = [];

    // 构建公式依赖图
    formulas.forEach((formula) => {
      if (formula.name && formula.expression) {
        resultFields.push(formula.name);
        dependencyGraph[formula.name] = {
          formula: formula,
          expression: formula.expression,
          depends: extractRequiredParams(formula.expression)
        };
      }
    });

    // 确定计算顺序
    const calculationOrder = determineCalculationOrder(dependencyGraph, resultFields);

    // 收集变量
    const variables = {};
    for (const param in spec.settleList) {
      if (spec.settleList.hasOwnProperty(param) && !resultFields.includes(param)) {
        variables[param] = parseFloat(spec.settleList[param]) || 0;
      }
    }

    // 按顺序计算公式
    let updated = false;
    for (const field of calculationOrder) {
      const formula = dependencyGraph[field]?.formula;
      const expression = formula?.expression;

      if (expression) {
        try {
          const result = calculateFormula(expression, variables);
          if (result !== null) {
            // 更新变量，供后续公式使用
            variables[field] = result;
            // 更新规格参数值
            spec.settleList[field] = result;
            updated = true;
          }
        } catch (error) {
          console.error(`计算公式 ${field} 失败:`, error);
        }
      }
    }

    // 如果有更新，更新settle字段
    if (updated) {
      spec.settle = JSON.stringify(spec.settleList);
    }

    return spec;
  } catch (error) {
    console.error('计算所有公式失败:', error);
    return spec;
  }
}

/**
 * 确定公式计算顺序，处理依赖关系
 * @param {Object} dependencyGraph - 依赖关系图
 * @param {Array} fieldsToCalculate - 需要计算的字段数组
 * @returns {Array} 计算顺序数组
 */
function determineCalculationOrder(dependencyGraph, fieldsToCalculate) {
  // 创建依赖计数对象
  const dependencyCounts = {};
  // 创建边集合
  const edges = {};

  // 初始化
  fieldsToCalculate.forEach(field => {
    dependencyCounts[field] = 0;
    edges[field] = [];
  });

  // 构建有向图
  fieldsToCalculate.forEach(field => {
    const depends = dependencyGraph[field]?.depends || [];
    depends.forEach(depend => {
      // 如果依赖项也是需要计算的字段
      if (fieldsToCalculate.includes(depend)) {
        edges[depend].push(field);
        dependencyCounts[field]++;
      }
    });
  });

  // 拓扑排序
  const result = [];
  const queue = fieldsToCalculate.filter(field => dependencyCounts[field] === 0);

  while (queue.length > 0) {
    const field = queue.shift();
    result.push(field);

    edges[field].forEach(dependent => {
      dependencyCounts[dependent]--;
      if (dependencyCounts[dependent] === 0) {
        queue.push(dependent);
      }
    });
  }

  // 检查是否存在循环依赖
  if (result.length !== fieldsToCalculate.length) {
    console.warn('检测到循环依赖，可能导致计算不准确');
    // 添加未处理的字段
    fieldsToCalculate.forEach(field => {
      if (!result.includes(field)) {
        result.push(field);
      }
    });
  }

  return result;
}

/**
 * 获取产品规格中特定字段的值
 * @param {Object} product - 产品数据对象
 * @param {Object} spec - 规格数据对象
 * @param {string} fieldType - 字段类型 (price, weight, volume)
 * @returns {number} 对应字段的值
 */
export function getSpecFieldValue(product, spec, fieldType) {
  try {
    // 获取规格参数配置
    const specModal = getSpecModalFromProduct(product);
    
    // 获取规格参数值
    const settleData = getSettleFromSpec(spec);
    
    // 确定要获取的字段名
    let fieldName = '';
    switch (fieldType) {
      case 'price':
        fieldName = specModal.priceField || '';
        break;
      case 'weight':
        fieldName = specModal.weightField || '';
        break;
      case 'volume':
        fieldName = specModal.volumeField || '';
        break;
    }
    
    // 获取字段值
    if (fieldName && settleData[fieldName] !== undefined) {
      return parseFloat(settleData[fieldName]) || 0;
    }
    
    return 0;
  } catch (error) {
    console.error(`获取规格${fieldType}字段值失败:`, error);
    return 0;
  }
} 