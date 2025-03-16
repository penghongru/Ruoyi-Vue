/**
 * 公式处理工具函数
 * 负责处理公式的解析、计算和依赖关系图
 */
import * as productFormulaUtils from '@/utils/product/productFormulaUtils';
import { safeEval } from './calculationUtils';
import { evaluate } from './mathUtils';

/**
 * 计算产品规格的公式
 * @param {Object} product 产品对象
 * @param {Object} spec 规格对象
 * @param {Array} formulas 公式数组
 */
export function calculateFormulas(product, spec, formulas) {
  if (!product || !spec || !Array.isArray(formulas)) {
    console.warn('计算公式参数不完整');
    return;
  }

  // 确保settleList存在
  if (!spec.settleList) {
    spec.settleList = {};
  }

  // 按名称对formulas排序，确保依赖关系正确
  try {
    // 获取依赖关系图
    const graph = buildDependencyGraph(formulas);
    // 按照依赖顺序排序公式
    const sortedFormulas = sortFormulasByDependency(formulas, graph);
    
    // 遍历排序后的公式进行计算
    for (const formula of sortedFormulas) {
      if (!formula.resultField || !formula.expression) {
        console.warn('公式缺少resultField或expression字段:', formula);
        continue;
      }
      
      try {
        // 构建用于计算的上下文
        const context = { ...spec.settleList };
        
        // 计算表达式结果
        const result = evaluate(formula.expression, context);
        
        if (result !== undefined && !isNaN(result)) {
          // 设置结果到settleList对象
          spec.settleList[formula.resultField] = result;
          console.log(`计算公式 [${formula.name || '未命名'}] ${formula.resultField} = ${result}`);
        } else {
          console.warn(`公式 [${formula.name || '未命名'}] 计算结果无效:`, result);
        }
      } catch (error) {
        console.error(`计算公式 [${formula.name || '未命名'}] 出错:`, error);
      }
    }
  } catch (error) {
    console.error('计算公式过程中出错:', error);
  }
}

/**
 * 更新规格的特殊字段（价格、重量、体积）
 * @param {Object} product 产品对象
 * @param {Object} spec 规格对象
 */
export function updateSpecialFields(product, spec) {
  if (!product || !spec || !spec.settleList) return;

  try {
    // 更新价格字段
    if (product.priceField && spec.settleList[product.priceField]) {
      const price = parseFloat(spec.settleList[product.priceField]);
      if (!isNaN(price)) {
        spec.price = price;
        console.log(`更新规格价格: ${price}`);
      }
    }
    
    // 更新重量字段
    if (product.weightField && spec.settleList[product.weightField]) {
      const weight = parseFloat(spec.settleList[product.weightField]);
      if (!isNaN(weight)) {
        spec.unitWeight = weight;
        console.log(`更新规格单位重量: ${weight}`);
      }
    }
    
    // 更新体积字段
    if (product.volumeField && spec.settleList[product.volumeField]) {
      const volume = parseFloat(spec.settleList[product.volumeField]);
      if (!isNaN(volume)) {
        spec.volume = volume;
        console.log(`更新规格体积: ${volume}`);
      }
    }
    
    // 如果未找到特定字段，尝试根据字段名称推断
    if (!spec.price) {
      for (const key in spec.settleList) {
        if (key.toLowerCase().includes('price') || key.includes('单价') || key.includes('价格')) {
          const price = parseFloat(spec.settleList[key]);
          if (!isNaN(price)) {
            spec.price = price;
            console.log(`根据字段名称推断更新价格: ${price} (${key})`);
            break;
          }
        }
      }
    }
  } catch (error) {
    console.error('更新特殊字段时出错:', error);
  }
}

/**
 * 判断是否为公式计算的字段
 * @param {Object} product 产品对象
 * @param {String} fieldName 字段名
 * @returns {Boolean} 是否为公式计算的字段
 */
export function isFormulaCalculatedField(product, fieldName) {
  if (!product || !product.formula) {
    return false;
  }

  try {
    // 解析公式
    const formulas = JSON.parse(product.formula);
    if (!Array.isArray(formulas)) {
      return false;
    }

    // 检查字段是否是任何公式的结果字段
    return formulas.some(formula => formula.resultField === fieldName);
  } catch (e) {
    console.error('检查计算字段失败:', e);
    return false;
  }
}

/**
 * 构建依赖关系图数据
 * @param {Object} product 产品对象
 * @param {String} fieldName 字段名（可选，如果提供则只显示与此字段相关的依赖）
 * @returns {Object} 依赖图数据
 */
export function buildDependencyGraph(product, fieldName) {
  if (!product || !product.formula) {
    return { nodes: [], links: [] };
  }

  try {
    const formulas = typeof product.formula === 'string' 
      ? JSON.parse(product.formula)
      : product.formula;
    
    return productFormulaUtils.buildDependencyGraph(formulas, fieldName);
  } catch (e) {
    console.error('构建公式依赖图失败:', e);
    return { nodes: [], links: [] };
  }
}

/**
 * 处理规格参数变化
 * @param {Object} product 产品对象
 * @param {Object} spec 规格对象
 * @param {String} field 变化的字段
 */
export function handleSpecParamChange(product, spec, field) {
  if (!product || !spec) {
    console.warn('处理规格参数变化时，产品或规格对象为空');
    return;
  }

  try {
    // 如果没有公式或字段不存在，则跳过
    if (!product.formula || !field) return;

    // 确保公式是数组
    let formulas = [];
    if (typeof product.formula === 'string') {
      try {
        formulas = JSON.parse(product.formula);
      } catch (error) {
        console.error('解析公式JSON失败:', error);
        return;
      }
    } else if (Array.isArray(product.formula)) {
      formulas = product.formula;
    } else {
      console.warn('公式格式无法识别:', typeof product.formula);
      return;
    }

    // 如果公式为空，则跳过
    if (!Array.isArray(formulas) || formulas.length === 0) {
      console.log('没有可用的公式数据');
      return;
    }

    console.log(`处理字段[${field}]变化，将重新计算${formulas.length}个公式`);

    // 获取依赖于当前字段的公式
    const dependentFormulas = findDependentFormulas(formulas, field);
    if (dependentFormulas.length === 0) {
      console.log(`没有依赖于字段[${field}]的公式`);
      return;
    }

    // 计算依赖的公式
    calculateFormulas(product, spec, dependentFormulas);
    
    // 更新特殊字段
    updateSpecialFields(product, spec);
  } catch (error) {
    console.error('处理规格参数变化时出错:', error);
  }
}

/**
 * 寻找依赖于指定字段的所有公式
 * @param {Array} formulas 公式列表
 * @param {String} field 字段名称
 * @returns {Array} 依赖于该字段的公式列表
 */
export function findDependentFormulas(formulas, field) {
  if (!Array.isArray(formulas) || !field) return [];

  return formulas.filter(formula => {
    if (!formula || !formula.expression) return false;
    
    // 检查公式表达式中是否包含该字段
    return formula.expression.includes(field);
  });
}

/**
 * 按依赖关系排序公式
 * @param {Array} formulas 公式列表
 * @param {Object} graph 依赖关系图
 * @returns {Array} 排序后的公式列表
 */
export function sortFormulasByDependency(formulas, graph) {
  if (!Array.isArray(formulas) || !graph) {
    return formulas || [];
  }
  
  const visited = {};
  const temp = {};
  const order = [];
  let hasCycle = false;
  
  // 深度优先搜索
  function dfs(node) {
    if (temp[node]) {
      // 检测到循环依赖
      hasCycle = true;
      return;
    }
    if (visited[node]) return;
    
    temp[node] = true;
    
    if (graph[node]) {
      graph[node].forEach(neighbor => dfs(neighbor));
    }
    
    temp[node] = false;
    visited[node] = true;
    order.push(node);
  }
  
  // 遍历所有节点
  Object.keys(graph).forEach(node => {
    if (!visited[node]) {
      dfs(node);
    }
  });
  
  if (hasCycle) {
    console.warn('检测到公式循环依赖，将按原顺序处理');
    return formulas;
  }
  
  // 按依赖顺序排序公式
  const resultFieldToFormula = {};
  formulas.forEach(formula => {
    if (formula && formula.resultField) {
      resultFieldToFormula[formula.resultField] = formula;
    }
  });
  
  // 反转顺序，确保依赖项先计算
  order.reverse();
  
  // 根据排序后的结果字段顺序获取公式
  const sortedFormulas = order
    .map(resultField => resultFieldToFormula[resultField])
    .filter(formula => formula !== undefined);
  
  // 添加未在依赖图中的公式
  formulas.forEach(formula => {
    if (formula && !sortedFormulas.includes(formula)) {
      sortedFormulas.push(formula);
    }
  });
  
  return sortedFormulas;
} 