/**
 * 公式处理工具函数
 * 负责处理公式的解析、计算和依赖关系图
 */
import * as productFormulaUtils from '@/utils/product/productFormulaUtils';
import { safeEval } from './calculationUtils';

/**
 * 计算产品规格的公式
 * @param {Object} product 产品对象
 * @param {Object} spec 规格对象
 * @param {Array} formulas 公式数组
 */
export function calculateFormulas(product, spec, formulas) {
  if (!formulas || !Array.isArray(formulas) || !spec.settleList) {
    return;
  }

  try {
    // 使用公式工具库计算
    const updatedParams = productFormulaUtils.calculateAllFormulas(formulas, spec.settleList);
    
    // 更新规格参数
    for (const key in updatedParams) {
      spec.settleList[key] = updatedParams[key];
    }
    
    // 更新settle字符串
    spec.settle = JSON.stringify(spec.settleList);
  } catch (e) {
    console.error('计算公式失败:', e);
  }
}

/**
 * 更新规格的特殊字段（价格、重量、体积）
 * @param {Object} product 产品对象
 * @param {Object} spec 规格对象
 */
export function updateSpecialFields(product, spec) {
  if (!spec.settleList) {
    return;
  }

  // 更新价格字段
  if (spec.settleList.price) {
    spec.price = spec.settleList.price;
  }

  // 更新重量字段
  if (spec.settleList.unitWeight) {
    spec.unitWeight = spec.settleList.unitWeight;
  }

  // 更新体积字段
  if (spec.settleList.volume) {
    spec.volume = spec.settleList.volume;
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
 * @param {String} fieldName 变化的字段名
 */
export function handleSpecParamChange(product, spec, fieldName) {
  if (!product || !product.formula || !spec || !spec.settleList) {
    return;
  }

  try {
    const formulas = typeof product.formula === 'string'
      ? JSON.parse(product.formula)
      : product.formula;
    
    if (Array.isArray(formulas)) {
      // 使用公式工具库计算依赖的公式
      spec.settleList = productFormulaUtils.calculateDependentFormulas(
        formulas, 
        spec.settleList, 
        fieldName
      );
      
      // 更新特殊字段
      updateSpecialFields(product, spec);
      
      // 更新settle字段
      spec.settle = JSON.stringify(spec.settleList);
    }
  } catch (e) {
    console.error('计算依赖公式失败:', e);
  }
} 