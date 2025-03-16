/**
 * 产品工具函数测试工具
 * 用于在控制台中测试产品工具函数的功能
 */
import {
  getSpecModalFromProduct,
  getOperationFormulaFromProduct,
  getSettleFromSpec,
  extractRequiredParams,
  calculateFormula,
  calculateAllFormulas,
  getSpecFieldValue
} from './productUtils';

/**
 * 测试工具对象
 */
const ProductUtilsTest = {
  /**
   * 测试从产品数据中获取规格参数配置信息
   * @param {Object} product - 产品数据对象
   */
  testGetSpecModalFromProduct(product) {
    console.group('测试 getSpecModalFromProduct');
    console.log('输入产品数据:', product);
    try {
      const result = getSpecModalFromProduct(product);
      console.log('解析结果:', result);
      console.log('测试结果: 成功');
    } catch (error) {
      console.error('测试失败:', error);
    }
    console.groupEnd();
  },

  /**
   * 测试从产品数据中获取运算公式配置
   * @param {Object} product - 产品数据对象
   */
  testGetOperationFormulaFromProduct(product) {
    console.group('测试 getOperationFormulaFromProduct');
    console.log('输入产品数据:', product);
    try {
      const result = getOperationFormulaFromProduct(product);
      console.log('解析结果:', result);
      console.log('测试结果: 成功');
    } catch (error) {
      console.error('测试失败:', error);
    }
    console.groupEnd();
  },

  /**
   * 测试从规格数据中获取规格参数值
   * @param {Object} spec - 规格数据对象
   */
  testGetSettleFromSpec(spec) {
    console.group('测试 getSettleFromSpec');
    console.log('输入规格数据:', spec);
    try {
      const result = getSettleFromSpec(spec);
      console.log('解析结果:', result);
      console.log('测试结果: 成功');
    } catch (error) {
      console.error('测试失败:', error);
    }
    console.groupEnd();
  },

  /**
   * 测试提取公式表达式中的参数
   * @param {string} expression - 公式表达式
   */
  testExtractRequiredParams(expression) {
    console.group('测试 extractRequiredParams');
    console.log('输入表达式:', expression);
    try {
      const result = extractRequiredParams(expression);
      console.log('提取参数:', result);
      console.log('测试结果: 成功');
    } catch (error) {
      console.error('测试失败:', error);
    }
    console.groupEnd();
  },

  /**
   * 测试计算单个公式的结果
   * @param {string} expression - 公式表达式
   * @param {Object} variables - 变量值对象
   */
  testCalculateFormula(expression, variables) {
    console.group('测试 calculateFormula');
    console.log('输入表达式:', expression);
    console.log('输入变量:', variables);
    try {
      const result = calculateFormula(expression, variables);
      console.log('计算结果:', result);
      console.log('测试结果: 成功');
    } catch (error) {
      console.error('测试失败:', error);
    }
    console.groupEnd();
  },

  /**
   * 测试统一计算产品规格的所有公式参数
   * @param {Object} product - 产品数据对象
   * @param {Object} spec - 规格数据对象
   */
  testCalculateAllFormulas(product, spec) {
    console.group('测试 calculateAllFormulas');
    console.log('输入产品数据:', product);
    console.log('输入规格数据:', spec);
    try {
      // 克隆规格对象，避免修改原始数据
      const specClone = JSON.parse(JSON.stringify(spec));
      const result = calculateAllFormulas(product, specClone);
      console.log('计算后的规格数据:', result);
      console.log('测试结果: 成功');
    } catch (error) {
      console.error('测试失败:', error);
    }
    console.groupEnd();
  },

  /**
   * 测试获取产品规格中特定字段的值
   * @param {Object} product - 产品数据对象
   * @param {Object} spec - 规格数据对象
   * @param {string} fieldType - 字段类型 (price, weight, volume)
   */
  testGetSpecFieldValue(product, spec, fieldType) {
    console.group(`测试 getSpecFieldValue (${fieldType})`);
    console.log('输入产品数据:', product);
    console.log('输入规格数据:', spec);
    console.log('字段类型:', fieldType);
    try {
      const result = getSpecFieldValue(product, spec, fieldType);
      console.log('字段值:', result);
      console.log('测试结果: 成功');
    } catch (error) {
      console.error('测试失败:', error);
    }
    console.groupEnd();
  },

  /**
   * 运行所有测试
   * @param {Object} product - 产品数据对象
   * @param {Object} spec - 规格数据对象
   */
  runAllTests(product, spec) {
    console.group('产品工具函数测试');
    
    this.testGetSpecModalFromProduct(product);
    this.testGetOperationFormulaFromProduct(product);
    this.testGetSettleFromSpec(spec);
    
    // 获取公式进行测试
    const formulas = getOperationFormulaFromProduct(product);
    if (formulas && formulas.length > 0) {
      const formula = formulas[0];
      this.testExtractRequiredParams(formula.expression);
      
      // 获取规格参数值进行测试
      const settleData = getSettleFromSpec(spec);
      this.testCalculateFormula(formula.expression, settleData);
    }
    
    this.testCalculateAllFormulas(product, spec);
    
    this.testGetSpecFieldValue(product, spec, 'price');
    this.testGetSpecFieldValue(product, spec, 'weight');
    this.testGetSpecFieldValue(product, spec, 'volume');
    
    console.groupEnd();
  },

  /**
   * 使用示例数据运行测试
   */
  runWithSampleData() {
    // 示例产品数据
    const sampleProduct = {
      id: 1,
      name: "横梁（合抱梁  方通梁  跨梁）",
      specModal: "{\"params\":[\"横梁长度(mm)\",\"横梁高度(mm)\",\"材料厚度(mm)\",\"价位(元)\",\"3齿梁价格 (元)\",\"3齿梁单重(kg)\",\"4齿梁价格 (元)\",\"4齿梁单重 (kg)\",\"5齿梁价格 (元)\",\"5齿梁单重 (kg)\",\"跨梁价格(元)\",\"跨梁单重(kg)\",\"横梁价格\",\"横梁数量\",\"单重(kg)\",\"单位体积\",\"单价\"],\"priceField\":\"单价\",\"weightField\":\"单重(kg)\",\"volumeField\":\"单位体积\"}",
      operationFormula: "[{\"name\":\"3齿梁价格 (元)\",\"expression\":\"(横梁长度(mm)/1000*(横梁高度(mm)+95)/1000*2*材料厚度(mm)/1000*7.85)*价位(元)+7\",\"description\":\"\"},{\"name\":\"3齿梁单重(kg)\",\"expression\":\"横梁长度(mm)/1000*(横梁高度(mm)+95)*2*材料厚度(mm)/1000*7.85+1.15\",\"description\":\"\"},{\"name\":\"4齿梁价格 (元)\",\"expression\":\"(横梁长度(mm)/1000*(横梁高度(mm)+95)/1000*2*材料厚度(mm)/1000*7.85)*价位(元)+10\",\"description\":\"\"},{\"name\":\"4齿梁单重 (kg)\",\"expression\":\"横梁长度(mm)/1000*(横梁高度(mm)+95)*2*材料厚度(mm)/1000*7.85+1.57\",\"description\":\"\"},{\"name\":\"5齿梁价格 (元)\",\"expression\":\"(横梁长度(mm)/1000*(横梁高度(mm)+95)/1000*2*材料厚度(mm)/1000*7.85)*价位(元)+12\",\"description\":\"\"},{\"name\":\"5齿梁单重 (kg)\",\"expression\":\"横梁长度(mm)/1000*(横梁高度(mm)+95)*2*材料厚度(mm)/1000*7.85+1.98\",\"description\":\"\"},{\"name\":\"跨梁价格(元)\",\"expression\":\"(横梁长度(mm)/1000*(横梁高度(mm)+95)/1000*2*材料厚度(mm)/1000*7.85)*价位(元)+6\",\"description\":\"\"},{\"name\":\"跨梁单重(kg)\",\"expression\":\"横梁长度(mm)/1000*(横梁高度(mm)+95)*2*材料厚度(mm)/1000*7.85+0.8\",\"description\":\"\"},{\"name\":\"单价\",\"expression\":\"横梁价格*横梁数量\",\"description\":\"\"}]"
    };
    
    // 示例规格数据
    const sampleSpec = {
      id: 5,
      name: "合抱梁",
      settle: "{\"横梁长度(mm)\":\"3300\",\"横梁高度(mm)\":\"120\",\"材料厚度(mm)\":\"1.5\",\"价位(元)\":\"5000\",\"3齿梁价格 (元)\":\"90.54\",\"3齿梁单重(kg)\":\"17.86\",\"4齿梁价格 (元)\":\"93.54\",\"4齿梁单重 (kg)\":\"18.28\",\"5齿梁价格 (元)\":\"95.54\",\"5齿梁单重 (kg)\":\"18.69\",\"跨梁价格(元)\":\"89.54\",\"跨梁单重(kg)\":\"17.51\",\"横梁价格\":\"100\",\"横梁数量\":\"2\",\"单重(kg)\":\"5\",\"单位体积\":\"1\",\"单价\":\"120\"}"
    };
    
    this.runAllTests(sampleProduct, sampleSpec);
  }
};

// 导出测试工具
export default ProductUtilsTest; 