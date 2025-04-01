/**
 * 产品公式计算工具库
 * 用于处理产品规格参数、公式计算等功能
 */

/**
 * 评估单个公式表达式
 * @param {Object} formula 公式对象
 * @param {Object} params 参数值对象
 * @returns {*} 计算结果
 */
export function evaluateFormula(formula, params) {
  // 如果没有表达式直接返回
  if (!formula.expression) {
    return null;
  }
  
  try {
    // 创建函数表达式
    let fn = new Function(...Object.keys(params), `return ${formula.expression}`);
    // 执行函数
    return fn(...Object.values(params));
  } catch (e) {
    console.error(`评估公式 ${formula.name || formula.resultField} 出错:`, e);
    return null;
  }
}

/**
 * 计算所有公式
 * @param {Array} formulas 公式数组
 * @param {Object} params 参数值对象
 * @returns {Object} 更新后的参数对象
 */
export function calculateAllFormulas(formulas, params) {
  if (!Array.isArray(formulas) || !params) {
    return params;
  }
  
  const updatedParams = { ...params };
  
  // 按公式依赖顺序计算
  formulas.forEach(formula => {
    try {
      // 检查公式是否有结果字段
      if (!formula.resultField) {
        console.warn("公式缺少结果字段:", formula);
        return;
      }
      
      // 尝试计算公式
      let result = evaluateFormula(formula, updatedParams);
      
      // 将结果保存到参数中
      if (result !== null && result !== undefined) {
        // 对数字结果进行四舍五入保留两位小数
        if (typeof result === 'number') {
          result = Math.round(result * 100) / 100;
        }
        
        // 设置结果
        updatedParams[formula.resultField] = result;
      }
    } catch (e) {
      console.error(`计算公式 ${formula.name || JSON.stringify(formula)} 出错:`, e);
    }
  });
  
  return updatedParams;
}

/**
 * 计算特定参数依赖的公式
 * @param {Array} formulas 公式数组
 * @param {Object} params 参数值对象
 * @param {String} changedParam 变更的参数名
 * @returns {Object} 更新后的参数对象
 */
export function calculateDependentFormulas(formulas, params, changedParam) {
  if (!Array.isArray(formulas) || !params || !changedParam) {
    return params;
  }
  
  const updatedParams = { ...params };
  const dependencyGraph = buildDependencyGraph(formulas);
  
  // 找出所有受影响的公式
  const affectedFormulas = findAffectedFormulas(dependencyGraph, changedParam);
  
  // 按依赖顺序计算受影响的公式
  const sortedFormulas = topologicalSort(dependencyGraph, affectedFormulas);
  
  // 执行计算
  sortedFormulas.forEach(formulaName => {
    const formula = formulas.find(f => (f.name === formulaName || f.resultField === formulaName));
    if (formula) {
      try {
        const result = evaluateFormula(formula, updatedParams);
        if (result !== null && result !== undefined) {
          // 对数字结果进行四舍五入保留两位小数
          if (typeof result === 'number') {
            updatedParams[formula.resultField] = Math.round(result * 100) / 100;
          } else {
            updatedParams[formula.resultField] = result;
          }
        }
      } catch (e) {
        console.error(`计算依赖公式 ${formula.name || formula.resultField} 出错:`, e);
      }
    }
  });
  
  return updatedParams;
}

/**
 * 构建公式依赖图
 * @param {Array} formulas 公式数组
 * @returns {Object} 依赖图对象
 */
export function buildDependencyGraph(formulas) {
  if (!Array.isArray(formulas)) {
    return {};
  }
  
  const graph = {};
  
  // 初始化图
  formulas.forEach(formula => {
    const name = formula.name || formula.resultField;
    if (name) {
      graph[name] = {
        dependencies: [], // 此公式依赖的其他公式或参数
        dependents: []    // 依赖此公式的其他公式
      };
    }
  });
  
  // 提取依赖关系
  formulas.forEach(formula => {
    const name = formula.name || formula.resultField;
    if (!name || !formula.expression) return;
    
    // 提取表达式中引用的所有变量（简化处理，假设变量是单词形式）
    const variables = extractVariables(formula.expression);
    
    // 记录依赖关系
    variables.forEach(variable => {
      // 检查变量是否是另一个公式的结果字段
      const dependencyFormula = formulas.find(f => f.resultField === variable);
      if (dependencyFormula) {
        const dependencyName = dependencyFormula.name || dependencyFormula.resultField;
        
        // 添加依赖
        if (graph[name] && !graph[name].dependencies.includes(dependencyName)) {
          graph[name].dependencies.push(dependencyName);
        }
        
        // 添加被依赖
        if (graph[dependencyName] && !graph[dependencyName].dependents.includes(name)) {
          graph[dependencyName].dependents.push(name);
        }
      } else {
        // 这是一个普通参数，也记录为依赖
        if (graph[name] && !graph[name].dependencies.includes(variable)) {
          graph[name].dependencies.push(variable);
        }
      }
    });
  });
  
  return graph;
}

/**
 * 从表达式中提取变量
 * @param {String} expression 表达式字符串
 * @returns {Array} 变量名数组
 */
export function extractVariables(expression) {
  if (!expression || typeof expression !== 'string') return [];
  
  // 匹配所有可能的变量名（字母、数字、下划线、中文字符）
  // 排除JavaScript关键字和常见数学函数
  const jsKeywordsAndFunctions = ['Math', 'parseInt', 'parseFloat', 'Number', 
    'String', 'if', 'else', 'return', 'function', 'var', 'let', 'const',
    'sin', 'cos', 'tan', 'abs', 'round', 'ceil', 'floor', 'max', 'min'];
    
  // 提取潜在变量
  const matches = expression.match(/[a-zA-Z_\u4e00-\u9fa5][a-zA-Z0-9_\u4e00-\u9fa5]*/g) || [];
  
  // 过滤掉关键字和函数名
  return [...new Set(matches)].filter(name => !jsKeywordsAndFunctions.includes(name));
}

/**
 * 查找受参数变化影响的所有公式
 * @param {Object} graph 依赖图
 * @param {String} param 变更的参数名
 * @returns {Array} 受影响的公式名称数组
 */
export function findAffectedFormulas(graph, param) {
  const affected = new Set();
  
  // 查找直接依赖此参数的公式
  Object.keys(graph).forEach(formula => {
    if (graph[formula].dependencies.includes(param)) {
      affected.add(formula);
    }
  });
  
  // 广度优先搜索找出所有间接依赖
  const queue = [...affected];
  while (queue.length > 0) {
    const current = queue.shift();
    
    // 找出依赖当前公式的其他公式
    (graph[current]?.dependents || []).forEach(dependent => {
      if (!affected.has(dependent)) {
        affected.add(dependent);
        queue.push(dependent);
      }
    });
  }
  
  return [...affected];
}

/**
 * 对公式进行拓扑排序，确保依赖先计算
 * @param {Object} graph 依赖图
 * @param {Array} formulas 需要排序的公式名称
 * @returns {Array} 排序后的公式名称
 */
export function topologicalSort(graph, formulas) {
  const visited = new Set();
  const temp = new Set();  // 用于检测循环依赖
  const order = [];
  
  function dfs(formula) {
    // 已经访问过，跳过
    if (visited.has(formula)) return;
    
    // 检测循环依赖
    if (temp.has(formula)) {
      console.warn(`检测到循环依赖: ${formula}`);
      return;
    }
    
    temp.add(formula);
    
    // 先处理所有依赖
    (graph[formula]?.dependencies || []).forEach(dependency => {
      // 只处理公式，不处理参数
      if (graph[dependency]) {
        dfs(dependency);
      }
    });
    
    temp.delete(formula);
    visited.add(formula);
    order.push(formula);
  }
  
  // 对所有需要计算的公式进行DFS
  formulas.forEach(formula => {
    if (graph[formula] && !visited.has(formula)) {
      dfs(formula);
    }
  });
  
  return order;
}

/**
 * 计算规格总价
 * @param {Object} spec 规格对象
 * @param {Object} params 参数对象
 * @returns {Number} 总价
 */
export function calculateSpecTotalAmount(spec, params) {
  if (!spec) return 0;
  
  // 从params中获取单价
  const unitPrice = params.unitPrice || params.价格 || params.单价 || 0;
  // 获取数量
  const count = spec.count || 1;
  
  // 计算总价
  const totalAmount = unitPrice * count;
  
  return Math.round(totalAmount * 100) / 100;
}

/**
 * 初始化公式字段
 * @param {Object} product 产品对象
 * @returns {Array} 公式字段名称数组
 */
export function initFormulaFields(product) {
  const formulaFields = [];
  const dependencyGraph = {};
  
  try {
    if (!product || !product.operationFormula) {
      return { formulaFields, dependencyGraph };
    }
    
    // 解析公式数据
    const formulas = typeof product.operationFormula === 'string' 
      ? JSON.parse(product.operationFormula) 
      : product.operationFormula;
      
    if (!Array.isArray(formulas)) {
      return { formulaFields, dependencyGraph };
    }
    
    // 构建依赖图
    const graph = buildDependencyGraph(formulas);
    
    // 提取公式结果字段
    formulas.forEach(formula => {
      if (formula.resultField) {
        formulaFields.push(formula.resultField);
      } else if (formula.name) {
        // 兼容旧格式
        formulaFields.push(formula.name);
      }
    });
    
    return { formulaFields, dependencyGraph: graph };
  } catch (e) {
    console.error('初始化公式字段失败:', e);
    return { formulaFields, dependencyGraph };
  }
}

/**
 * 查找与产品规格相关的特殊字段
 * @param {Object} product 产品对象
 * @param {Object} specModal 规格模板
 * @returns {Object} 特殊字段映射
 */
export function findSpecialFields(product, specModal) {
  const fields = {
    priceField: null,
    weightField: null,
    volumeField: null
  };
  
  try {
    if (!specModal) {
      return fields;
    }
    
    // 尝试从规格模板中找出特殊字段
    if (typeof specModal === 'object' && !Array.isArray(specModal)) {
      // 新格式规格模板
      fields.priceField = specModal.priceField || null;
      fields.weightField = specModal.weightField || null;
      fields.volumeField = specModal.volumeField || null;
    } else if (Array.isArray(specModal) && specModal.length > 0) {
      // 旧格式，使用约定：第一个字段是价格，如果有特定名称的字段也认为是特殊字段
      specModal.forEach(field => {
        const fieldName = typeof field === 'string' ? field : field.field;
        if (!fieldName) return;
        
        // 价格相关字段
        if (['价格', '单价', 'price', 'unitPrice'].includes(fieldName)) {
          fields.priceField = fields.priceField || fieldName;
        }
        // 重量相关字段
        else if (['重量', '单重', 'weight', 'unitWeight'].includes(fieldName)) {
          fields.weightField = fields.weightField || fieldName;
        }
        // 体积相关字段
        else if (['体积', 'volume'].includes(fieldName)) {
          fields.volumeField = fields.volumeField || fieldName;
        }
      });
      
      // 如果没有找到价格字段，就使用第一个字段
      if (!fields.priceField && specModal.length > 0) {
        const firstField = typeof specModal[0] === 'string' ? specModal[0] : specModal[0].field;
        if (firstField) {
          fields.priceField = firstField;
        }
      }
    }
    
    return fields;
  } catch (e) {
    console.error('查找特殊字段失败:', e);
    return fields;
  }
}

/**
 * 更新特殊字段（价格、重量、体积）
 * @param {Object} product 产品对象
 * @param {Object} spec 规格对象
 * @param {Object} params 参数对象
 * @returns {Object} 更新后的规格对象
 */
export function updateSpecialFields(product, spec, params) {
  try {
    const specParams = params || (spec.settleList || spec.params || {});
    const specModal = product.specModal || {};
    
    // 查找特殊字段
    const specialFields = findSpecialFields(product, specModal);
    
    // 更新价格
    if (specialFields.priceField && specParams[specialFields.priceField]) {
      spec.price = parseFloat(specParams[specialFields.priceField]) || 0;
    }
    
    // 更新重量
    if (specialFields.weightField && specParams[specialFields.weightField]) {
      spec.weight = parseFloat(specParams[specialFields.weightField]) || 0;
      spec.unitWeight = spec.weight;
    }
    
    // 更新体积
    if (specialFields.volumeField && specParams[specialFields.volumeField]) {
      spec.volume = parseFloat(specParams[specialFields.volumeField]) || 0;
    }
    
    return spec;
  } catch (e) {
    console.error('更新特殊字段失败:', e);
    return spec;
  }
} 