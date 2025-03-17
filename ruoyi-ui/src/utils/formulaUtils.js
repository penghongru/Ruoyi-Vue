/**
 * 公式计算相关工具函数
 */

/**
 * 安全地执行数学表达式
 * @param {String} expression 表达式
 * @param {Object} context 变量上下文
 * @returns {Object} 计算结果，包含value和error字段
 */
function safeEval(expression, context) {
  // 创建一个沙箱环境，只允许使用以下数学函数和运算符
  const sandbox = {
    // 常用数学常量
    PI: Math.PI,
    E: Math.E,
    // 基本数学函数
    abs: Math.abs,
    ceil: Math.ceil,
    floor: Math.floor,
    round: Math.round,
    max: Math.max,
    min: Math.min,
    pow: Math.pow,
    sqrt: Math.sqrt,
    // 三角函数
    sin: Math.sin,
    cos: Math.cos,
    tan: Math.tan,
    asin: Math.asin,
    acos: Math.acos,
    atan: Math.atan,
    // 对数
    log: Math.log,
    log10: Math.log10,
    // 自定义函数
    ifThen: (condition, trueValue, falseValue) => condition ? trueValue : falseValue,
    // 添加变量上下文
    ...context
  };

  try {
    // 替换变量，将变量名转换为对象属性访问
    let processedExpression = expression.replace(/'([^']+)'/g, (match, p1) => {
      // 检查变量是否存在于上下文中
      if (context[p1] === undefined) {
        console.warn(`变量 '${p1}' 在计算公式中未定义，将被视为 0`);
        context[p1] = 0;
      }
      return `context['${p1}']`;
    });

    // 使用 Function 构造函数创建一个安全的计算函数
    const keys = Object.keys(sandbox);
    const values = keys.map(key => sandbox[key]);
    const fn = new Function(...keys, `"use strict"; try { return ${processedExpression}; } catch (e) { throw new Error("计算表达式错误: " + e.message); }`);

    // 执行函数
    return {
      value: fn(...values),
      error: null
    };
  } catch (e) {
    console.error(`计算表达式 "${expression}" 失败:`, e);
    return {
      value: null,
      error: e.message
    };
  }
}

/**
 * 计算数学公式
 * @param {String} expression 公式表达式
 * @param {Object} variables 变量值对象
 * @returns {Object} 计算结果，包含value和error字段
 */
export function calculateFormula(expression, variables = {}) {
  if (!expression) {
    return { value: null, error: '表达式为空' };
  }

  try {
    // 处理公式中的字段引用，例如 '字段1' * '字段2'
    const result = safeEval(expression, variables);
    
    // 如果结果是NaN或Infinity，视为错误
    if (isNaN(result.value) || !isFinite(result.value)) {
      return {
        value: null,
        error: '计算结果无效：' + (isNaN(result.value) ? 'NaN' : 'Infinity')
      };
    }
    
    // 将结果保留指定小数位数，默认2位小数
    if (result.value !== null && !result.error) {
      result.value = Number(result.value.toFixed(2));
    }
    
    return result;
  } catch (e) {
    return {
      value: null,
      error: '计算失败：' + e.message
    };
  }
}

/**
 * 提取公式中引用的字段名
 * @param {String} formula 公式表达式
 * @returns {Array} 字段名数组
 */
export function extractFields(formula) {
  if (!formula || typeof formula !== 'string') {
    return [];
  }
  
  // 匹配所有被单引号包围的字符串
  const regex = /'([^']+)'/g;
  const fields = [];
  let match;
  
  while ((match = regex.exec(formula)) !== null) {
    fields.push(match[1]);
  }
  
  return fields;
}

/**
 * 构建公式依赖关系图
 * @param {Array} formulas 公式数组
 * @returns {Object} 包含 formulaMap 和 dependencyGraph 的对象
 */
export function buildFormulaGraph(formulas) {
  const formulaMap = new Map(); // 公式映射：结果字段名 -> 公式对象
  const dependencyGraph = new Map(); // 依赖图：字段名 -> 依赖于它的公式结果字段列表
  
  // 确保formulas是数组
  if (!Array.isArray(formulas) || formulas.length === 0) {
    return { formulaMap, dependencyGraph };
  }
  
  // 构建依赖关系
  formulas.forEach(formula => {
    if (!formula.formal || !formula.result) return;
    
    // 将公式添加到映射中
    formulaMap.set(formula.result, formula);
    
    // 分析公式中引用的字段
    const fields = extractFields(formula.formal);
    
    // 为每个字段建立依赖关系
    fields.forEach(field => {
      if (!dependencyGraph.has(field)) {
        dependencyGraph.set(field, []);
      }
      // 添加依赖：field被formula.result引用
      dependencyGraph.get(field).push(formula.result);
    });
  });
  
  return { formulaMap, dependencyGraph };
}

/**
 * 计算所有相关公式
 * @param {Object} data 数据对象
 * @param {String} changedField 变更的字段名
 * @param {Map} dependencyGraph 依赖图
 * @param {Map} formulaMap 公式映射
 * @returns {Array} 计算结果数组
 */
export function calculateAllFormulas(data, changedField, dependencyGraph, formulaMap) {
  // 记录计算结果
  const calculationResults = [];
  // 已计算过的字段集合，避免循环依赖
  const calculatedFields = new Set();
  
  // 执行计算，处理链式依赖
  const calculateDependentFormulas = (field) => {
    // 获取依赖于此字段的所有公式
    const dependentFields = dependencyGraph.get(field) || [];
    
    // 计算所有依赖公式
    dependentFields.forEach(resultField => {
      // 避免重复计算
      if (calculatedFields.has(resultField)) return;
      
      const formula = formulaMap.get(resultField);
      if (!formula) return;
      
      // 计算此公式
      const result = calculateFormula(formula.formal, data);
      
      // 如果计算成功，应用结果
      if (!result.error && result.value !== null) {
        const oldValue = data[resultField];
        const newValue = result.value;
        
        // 更新值
        data[resultField] = newValue;
        
        // 记录计算结果
        calculationResults.push({
          formulaName: formula.name || formula.result,
          resultField: formula.result,
          value: newValue,
          changed: oldValue !== newValue
        });
        
        // 标记为已计算
        calculatedFields.add(resultField);
        
        // 如果值发生变化，则继续链式更新
        if (oldValue !== newValue) {
          calculateDependentFormulas(resultField);
        }
      } else if (result.error) {
        console.error(`计算公式"${formula.name || formula.result}"出错: ${result.error}`);
      }
    });
  };
  
  // 从修改的字段开始计算
  calculateDependentFormulas(changedField);
  
  return calculationResults;
} 