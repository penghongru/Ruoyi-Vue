/**
 * 产品管理模块工具函数
 */

/**
 * 格式化产品规格参数，用于显示
 * @param {Object} param - 规格参数对象
 * @returns {String} - 格式化的参数字符串（如：长度 (cm)）
 */
export function formatParamDisplay(param) {
  if (!param) {
    return '';
  }

  return param.unit
    ? `${param.name} (${param.unit})`
    : param.name;
}

/**
 * 解析参数数据为键值对对象
 * @param {Array} params - 参数数组 [{name:'', unit:''}]
 * @param {Object} values - 参数值对象 {name1: value1, name2: value2}
 * @returns {Array} - 格式化后的参数列表 [{name:'', unit:'', value:''}]
 */
export function parseParamValues(params, values) {
  if (!params || !Array.isArray(params)) {
    return [];
  }

  return params.map(param => ({
    ...param,
    value: values && values[param.name] ? values[param.name] : ''
  }));
}

/**
 * 验证公式语法是否正确
 * @param {String} formula - 公式字符串
 * @param {Array} params - 可用参数列表
 * @returns {Object} - {valid: 是否有效, error: 错误信息}
 */
export function validateFormula(formula, params) {
  if (!formula || !formula.trim()) {
    return { valid: false, error: '公式不能为空' };
  }

  // 简单语法检查，可以根据需求扩展
  try {
    // 创建一个包含所有参数的对象，值设为1用于测试公式
    const testParams = {};
    if (params && Array.isArray(params)) {
      params.forEach(param => {
        testParams[param.name] = 1;
      });
    }

    // 对公式中的变量进行预处理
    let processedFormula = formula;

    // 先处理可能被正则匹配遗漏的中文和带空格的参数名
    if (params && Array.isArray(params)) {
      params.forEach(param => {
        if (param.name && (param.name.includes(' ') || /[\u4e00-\u9fa5]/.test(param.name))) {
          // 将中文和带空格的参数名替换为对象属性访问形式
          const regex = new RegExp(param.name.replace(/[-\/\\^$*+?.()|[\]{}]/g, '\\$&'), 'g');
          processedFormula = processedFormula.replace(regex, `testParams['${param.name}']`);
        }
      });
    }

    // 然后再处理剩余的英文变量名
    const testFormula = processedFormula.replace(/[a-zA-Z_][a-zA-Z0-9_]*/g, match => {
      // 确保不替换Math对象的方法
      if (match.startsWith('Math')) {
        return match;
      }
      return testParams.hasOwnProperty(match) ? `testParams['${match}']` : match;
    });

    // 尝试计算公式，看是否有语法错误
    new Function('testParams', `return ${testFormula}`)(testParams);

    return { valid: true, error: '' };
  } catch (e) {
    return { valid: false, error: `公式语法错误: ${e.message}` };
  }
}

/**
 * 计算公式结果
 * @param {String} formula - 公式字符串
 * @param {Object} values - 参数值对象 {name1: value1, name2: value2}
 * @returns {Object} - {value: 计算结果, error: 错误信息}
 */
export function calculateFormula(formula, values) {
  if (!formula || !values) {
    return { value: null, error: '参数不完整' };
  }

  try {
    // 对公式中的变量进行预处理
    let processedFormula = formula;

    // 先处理中文和带空格的参数名
    for (const paramName in values) {
      if (values.hasOwnProperty(paramName) && (paramName.includes(' ') || /[\u4e00-\u9fa5]/.test(paramName))) {
        // 将中文和带空格的参数名替换为对象属性访问形式
        const regex = new RegExp(paramName.replace(/[-\/\\^$*+?.()|[\]{}]/g, '\\$&'), 'g');
        processedFormula = processedFormula.replace(regex, `values['${paramName}']`);
      }
    }

    // 然后再处理剩余的英文变量名
    const calcFormula = processedFormula.replace(/[a-zA-Z_][a-zA-Z0-9_]*/g, match => {
      // 确保不替换Math对象的方法
      if (match.startsWith('Math')) {
        return match;
      }
      return values.hasOwnProperty(match) ? `values['${match}']` : match;
    });

    // 计算公式结果
    let result = new Function('values', `return ${calcFormula}`)(values);

    // 如果结果是数字，保留两位小数
    if (typeof result === 'number') {
      result = Number(result.toFixed(2));
    }

    return { value: result, error: '' };
  } catch (e) {
    return { value: null, error: `计算错误: ${e.message}` };
  }
}

/**
 * 更新公式中的字段引用
 * @param {String} formula - 原公式
 * @param {String} oldName - 旧字段名
 * @param {String} newName - 新字段名
 * @returns {String} - 更新后的公式
 */
export function updateFormulaReferences(formula, oldName, newName) {
  if (!formula || !oldName || !newName) {
    return formula;
  }

  // 正则表达式匹配变量边界，确保只替换完整的字段名
  const regex = new RegExp(`\\b${oldName}\\b`, 'g');
  return formula.replace(regex, newName);
}

/**
 * 检查产品数据是否完整
 * @param {Object} product - 产品对象
 * @returns {Object} - {valid: 是否有效, errors: 错误信息数组}
 */
export function validateProduct(product) {
  const errors = [];

  if (!product) {
    return { valid: false, errors: ['产品数据不存在'] };
  }

  // 基本信息验证
  // 产品编码由系统自动生成，无需验证

  if (!product.name) {
    errors.push('产品名称不能为空');
  }

  // 规格模板验证
  if (product.specModal) {
    let specModal;
    try {
      specModal = typeof product.specModal === 'string'
        ? JSON.parse(product.specModal)
        : product.specModal;

      if (!specModal.params || !Array.isArray(specModal.params) || specModal.params.length === 0) {
        errors.push('规格模板至少需要一个参数');
      }

      // 验证特殊字段
      if (!specModal.price) {
        errors.push('规格模板中的价格字段不能为空');
      }

      if (!specModal.weight) {
        errors.push('规格模板中的重量字段不能为空');
      }

      if (!specModal.volume) {
        errors.push('规格模板中的体积字段不能为空');
      }
    } catch (e) {
      errors.push('规格模板格式无效');
    }
  }

  // 验证运算公式
  if (product.operationFormula) {
    let formulas;
    try {
      formulas = typeof product.operationFormula === 'string'
        ? JSON.parse(product.operationFormula)
        : product.operationFormula;

      // 检查公式是否都已验证通过
      if (Array.isArray(formulas) && formulas.length > 0) {
        const unverifiedFormulas = formulas.filter(formula => !formula.isValidated);
        if (unverifiedFormulas.length > 0) {
          errors.push(`存在${unverifiedFormulas.length}个未验证的公式`);
        }
      }
    } catch (e) {
      errors.push('运算公式格式无效');
    }
  }

  return {
    valid: errors.length === 0,
    errors
  };
}

/**
 * 格式化产品状态
 * @param {String} status - 状态值
 * @returns {Object} - {text: 状态文本, type: 状态类型}
 */
export function formatProductStatus(status) {
  const statusMap = {
    '正常': { text: '正常', type: 'success' },
    '禁用': { text: '禁用', type: 'info' }
  };

  return statusMap[status] || { text: status, type: 'default' };
}
