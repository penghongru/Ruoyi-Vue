/**
 * 安全计算公式表达式工具库
 * 提供了对数学表达式的安全求值功能
 */

/**
 * 计算数学表达式
 * @param {string} expression 公式表达式
 * @param {Object} context 计算上下文（变量值）
 * @returns {number} 计算结果
 */
export function evaluate(expression, context = {}) {
  if (!expression || typeof expression !== 'string') {
    console.warn('表达式无效:', expression);
    return 0;
  }

  try {
    // 清理表达式，移除不安全的JavaScript代码
    const cleanExpression = sanitizeExpression(expression);
    
    // 替换变量
    const expressionWithValues = replaceVariables(cleanExpression, context);
    
    // 计算表达式
    const result = safeEval(expressionWithValues);
    
    // 确保结果是数字，对非数字返回0
    return typeof result === 'number' && !isNaN(result) ? result : 0;
  } catch (error) {
    console.error('计算表达式失败:', expression, error);
    return 0;
  }
}

/**
 * 清理表达式，移除不安全的代码
 * @param {string} expression 原始表达式
 * @returns {string} 清理后的表达式
 */
function sanitizeExpression(expression) {
  if (typeof expression !== 'string') return '';
  
  // 移除所有可能执行代码的JS关键字和函数
  return expression
    .replace(/[;\(\)\{\}]/g, match => {
      // 保留括号，但移除分号、花括号
      return match === ';' || match === '{' || match === '}' ? ' ' : match;
    })
    .replace(/(eval|Function|setTimeout|setInterval|new|this|window|document|global)/g, '')
    .trim();
}

/**
 * 替换表达式中的变量为实际值
 * @param {string} expression 表达式
 * @param {Object} context 变量上下文
 * @returns {string} 替换后的表达式
 */
function replaceVariables(expression, context) {
  if (!context || typeof context !== 'object') return expression;
  
  let result = expression;
  
  // 按照变量名长度降序排序，避免替换子串
  const variableNames = Object.keys(context).sort((a, b) => b.length - a.length);
  
  for (const name of variableNames) {
    // 跳过内部变量或函数
    if (name.startsWith('_') || typeof context[name] === 'function') {
      continue;
    }
    
    // 创建一个正则表达式，匹配变量名（确保不是其他变量的一部分）
    const regex = new RegExp(`\\b${escapeRegExp(name)}\\b`, 'g');
    const value = parseFloat(context[name]);
    
    // 只替换有效的数字值
    if (!isNaN(value)) {
      result = result.replace(regex, value.toString());
    } else {
      // 如果不是数字，使用0替代，避免计算错误
      result = result.replace(regex, '0');
    }
  }
  
  return result;
}

/**
 * 转义正则表达式中的特殊字符
 * @param {string} string 需要转义的字符串
 * @returns {string} 转义后的字符串
 */
function escapeRegExp(string) {
  return string.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
}

/**
 * 安全的表达式计算函数
 * @param {string} expression 要计算的表达式
 * @returns {number} 计算结果
 */
function safeEval(expression) {
  try {
    // 基本数学操作符
    const operators = {
      '+': (a, b) => a + b,
      '-': (a, b) => a - b,
      '*': (a, b) => a * b,
      '/': (a, b) => b !== 0 ? a / b : 0,
      '%': (a, b) => b !== 0 ? a % b : 0,
      '^': (a, b) => Math.pow(a, b)
    };
    
    // 数学函数
    const mathFunctions = {
      'abs': Math.abs,
      'ceil': Math.ceil,
      'floor': Math.floor,
      'round': Math.round,
      'min': Math.min,
      'max': Math.max,
      'sqrt': Math.sqrt,
      'pow': Math.pow,
      'sin': Math.sin,
      'cos': Math.cos,
      'tan': Math.tan
    };
    
    // 将所有支持的数学函数替换为函数调用
    for (const funcName in mathFunctions) {
      const regex = new RegExp(`\\b${funcName}\\s*\\(([^\\)]+)\\)`, 'g');
      expression = expression.replace(regex, (match, args) => {
        const argValues = args.split(',').map(arg => {
          const result = new Function('return ' + arg.trim())();
          return typeof result === 'number' ? result : 0;
        });
        
        return mathFunctions[funcName].apply(null, argValues).toString();
      });
    }
    
    // 计算表达式
    return new Function('return ' + expression)();
  } catch (error) {
    console.error('安全计算表达式失败:', expression, error);
    return 0;
  }
} 