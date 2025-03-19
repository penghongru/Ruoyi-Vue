export function deleteProductSpec(productSpec, form, orderProductList) {
  this.$confirm('此操作将删除产品数据, 是否继续?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    let index = -1;
    for (let i = 0; i < orderProductList; i++) {
      let item = orderProductList[i];
      if (item.productId === productSpec.productId && item.name === productSpec.name) {
        index = i;
        break;
      }
    }
    productSpec.count = 0;
    reactProductCountChange(productSpec, form, orderProductList)
    orderProductList.splice(index, 1);
    this.$message({
      type: 'success',
      message: '删除成功!',
    });
  }).catch(() => {
    this.$message({
      type: 'info',
      message: '已取消删除'
    });
  });
}


export function reactProductCountChange(productSpec, form, orderProductList) {
  // 重新获取最新的价格、重量和体积值
  const price = getProductSepcPrice(productSpec);
  const weight = getProductSpecWeight(productSpec);
  const volume = getProductSpecVolume(productSpec);
  const count = productSpec.count;
  const origTotalAmount = productSpec.totalAmount;

  console.log(`reactProductCountChange调用前的产品数据:`, JSON.stringify({
    id: productSpec.id,
    productId: productSpec.productId,
    name: productSpec.name,
    price,
    count,
    totalAmount: origTotalAmount
  }));

  // 计算新的总额
  const newTotalAmount = price * count;

  console.log(`计算的新总额: ${newTotalAmount}, 格式化后: ${newTotalAmount.toFixed(2)}`);

  // 更新产品规格中的总额、总重量和总体积 - 使用数字类型存储
  productSpec.totalAmount = Number((price * count).toFixed(2));
  productSpec.weight = Number((weight * count).toFixed(2));
  productSpec.volume = Number((volume * count).toFixed(2));

  console.log(`totalAmount更新结果: 原值=${origTotalAmount}, 新值=${productSpec.totalAmount}, 类型=${typeof productSpec.totalAmount}`);

  // 查找产品在orderProductList中的位置并更新
  const productInList = findProductInList(productSpec, orderProductList);
  if (productInList) {
    console.log('找到orderProductList中的对应产品，更新它的totalAmount');
    productInList.totalAmount = productSpec.totalAmount;
    console.log(`orderProductList中产品的totalAmount: ${productInList.totalAmount}`);
  } else {
    console.warn('未在orderProductList中找到对应产品，无法同步更新totalAmount');
  }

  // 更新订单表单数据
  reactWeightChange(form, orderProductList);
  reactVolumeChange(form, orderProductList);
  reactProfit(form, orderProductList);
}

// 帮助函数：在orderProductList中查找指定产品
function findProductInList(productSpec, orderProductList) {
  if (!orderProductList || !Array.isArray(orderProductList)) {
    console.warn('orderProductList不是有效数组');
    return null;
  }

  for (let i = 0; i < orderProductList.length; i++) {
    const item = orderProductList[i];
    if (item.productId === productSpec.productId && item.name === productSpec.name) {
      return item;
    }
  }

  return null;
}

/**
 * 计算产品利润
 * @param form
 * @param orderProductList
 */
export function reactProfit(form, orderProductList) {
  // 先将form.profit设置为0
  form.profit = 0;

  // 计算总营收减去各种费用
  let profitValue = Number.parseFloat(form.totalAmount || 0)
    - Number.parseFloat(form.transFee || 0)
    - Number.parseFloat(form.installFee || 0)
    - Number.parseFloat(form.tax || 0)
    - Number.parseFloat(form.extraFee || 0);

  // 减去产品成本
  orderProductList.forEach(item => {
    profitValue -= Number.parseFloat(item.totalAmount || 0);
  });

  // 格式化为两位小数并转回数字类型
  form.profit = Number(profitValue.toFixed(2));

  console.log(`计算利润: ${form.profit} (类型:${typeof form.profit})`);
}

/**
 * 响应数据中产品数量改变时，更新表单中的体积
 * @param form
 * @param orderProductList
 */
export function reactVolumeChange(form, orderProductList) {
  // 先将form.volume设置为0
  form.volume = 0;

  // 累加所有产品的体积
  let totalVolume = 0;
  orderProductList.forEach(item => {
    const itemVolume = Number.parseFloat(item.count * getProductSpecVolume(item) || 0);
    totalVolume += itemVolume;
  });

  // 格式化为两位小数并转回数字类型
  form.volume = Number(totalVolume.toFixed(2));

  console.log(`计算总体积: ${form.volume} (类型:${typeof form.volume})`);
}

/**
 * 响应数据中产品重量改变时，更新表单中的重量
 * @param form
 * @param orderProductList
 */
export function reactWeightChange(form, orderProductList) {
  // 先将form.weight设置为0
  form.weight = 0;

  // 累加所有产品的重量
  let totalWeight = 0;
  orderProductList.forEach(item => {
    const itemWeight = Number.parseFloat(item.count * (getProductSpecWeight(item) || 0));
    totalWeight += itemWeight;
  });

  // 格式化为两位小数并转回数字类型
  form.weight = Number(totalWeight.toFixed(2));

  console.log(`计算总重量: ${form.weight} (类型:${typeof form.weight})`);
}

/**
 * 获取参数单位
 * @param productSpec
 * @param param
 * @returns {*|string}
 */
export function getParamUnit(productSpec, param) {
  if (productSpec && productSpec.specModalObj && productSpec.specModalObj.params) {
    for (let i = 0; i < productSpec.specModalObj.params.length; i++) {
      let item = productSpec.specModalObj.params[i];
      if (item.name === param) {
        return item.unit
      }
    }
    return ''
  }
}

/**
 * 获取产品价格（修正拼写错误的别名函数）
 * @param productSpec
 * @returns {*}
 */
export function getProductSpecPrice(productSpec) {
  return getProductSepcPrice(productSpec);
}

/**
 * 获取产品价格
 * @param productSpec
 * @returns {*}
 */
export function getProductSepcPrice(productSpec) {
  if (!productSpec || !productSpec.specModalObj || !productSpec.specModalObj.price) {
    console.warn('获取价格失败：产品规格或价格字段未定义');
    return 0;
  }

  const priceField = productSpec.specModalObj.price;
  let price = 0;

  if (productSpec.settleObj instanceof Map) {
    price = productSpec.settleObj.get(priceField);
  } else {
    price = productSpec.settleObj[priceField];
  }

  if (price === undefined || price === null || isNaN(Number(price))) {
    console.warn(`产品 ${productSpec.name} 的价格字段 ${priceField} 值无效: ${price}`);
    return 0;
  }

  console.log(`获取产品价格: ${price}`);
  return Number(price);
}

/**
 * 获取产品重量
 * @param productSpec
 * @returns {*}
 */
export function getProductSpecWeight(productSpec) {
  if (!productSpec || !productSpec.specModalObj || !productSpec.specModalObj.weight) {
    console.warn('获取重量失败：产品规格或重量字段未定义');
    return 0;
  }

  const weightField = productSpec.specModalObj.weight;
  let weight = 0;

  if (productSpec.settleObj instanceof Map) {
    weight = productSpec.settleObj.get(weightField);
  } else {
    weight = productSpec.settleObj[weightField];
  }

  if (weight === undefined || weight === null || isNaN(Number(weight))) {
    console.warn(`产品 ${productSpec.name} 的重量字段 ${weightField} 值无效: ${weight}`);
    return 0;
  }

  console.log(`获取产品重量: ${weight}`);
  return Number(weight);
}

/**
 * 获取产品体积
 * @param productSpec
 * @returns {*}
 */
export function getProductSpecVolume(productSpec) {
  if (!productSpec || !productSpec.specModalObj || !productSpec.specModalObj.volume) {
    console.warn('获取体积失败：产品规格或体积字段未定义');
    return 0;
  }

  const volumeField = productSpec.specModalObj.volume;
  let volume = 0;

  if (productSpec.settleObj instanceof Map) {
    volume = productSpec.settleObj.get(volumeField);
  } else {
    volume = productSpec.settleObj[volumeField];
  }

  if (volume === undefined || volume === null || isNaN(Number(volume))) {
    console.warn(`产品 ${productSpec.name} 的体积字段 ${volumeField} 值无效: ${volume}`);
    return 0;
  }

  console.log(`获取产品体积: ${volume}`);
  return Number(volume);
}

/**
 * 获取产品总价
 * @param productSpec
 * @returns {number}
 */
export function getProductSpecAmount(productSpec) {
  return Number.parseFloat(getProductSepcPrice(productSpec)) * Number.parseFloat(productSpec.count)
}

/**
 * 初始化产品规格数据
 * @param productSpec
 * @returns {{productId, productName, name, settle, specModal: string, specModalObj: (null|[]|string|*), settleObj: Map<any, any>, count: number, metadata, unitMap: {}}}
 */
export function formatProductSpec(productSpec) {
  let metadata = tryParseJSON(productSpec.metadata);
  console.log('原始settle:', productSpec.settle);
  console.log('原始metadata:', metadata);

  // 确保specModal正确解析 - 可能需要两次解析
  let specModalObj = metadata.specModal;
  if (typeof specModalObj === 'string') {
    specModalObj = tryParseJSON(specModalObj);
    console.log('二次解析specModal:', specModalObj);
  }

  productSpec = {
    productId: productSpec.productId,
    productName: productSpec.productName,
    name: productSpec.name,
    settle: productSpec.settle,
    specModal: JSON.stringify(metadata.specModal),
    specModalObj: specModalObj, // 使用正确解析的对象
    settleObj: tryParseJSON(productSpec.settle),
    formulas: tryParseJSON(metadata.operationFormula),
    count: productSpec.count || 1,
    metadata: productSpec.metadata,
    unitMap: {},
  };

  // 确保特殊字段已被正确定义
  console.log('特殊字段定义检查 - 价格字段:', productSpec.specModalObj.price,
    '重量字段:', productSpec.specModalObj.weight,
    '体积字段:', productSpec.specModalObj.volume);

  productSpec.formulaMap = generateFormulaMap(productSpec);
  return productSpec;
}

// 安全解析 JSON 的辅助函数
function tryParseJSON(jsonString) {
  try {
    return typeof jsonString === 'string' ? JSON.parse(jsonString) : jsonString;
  } catch (e) {
    return null;
  }
}

/**
 * 初始化产品数据
 * @param product
 */
export function formatProduct(product) {
  product = {
    productId: product.id,
    productName: product.name,
    name: '',
    specModal: product.specModal,
    specModalObj: tryParseJSON(product.specModal),
    count: 1,
    metadata: JSON.stringify({
      "operationFormula": product.operationFormula,
      "specModal": product.specModal
    }),
    unitMap: {},
  };
  product.settleObj = new Map();
  for (let i = 0; i < product.specModalObj.params.length; i++) {
    let item = product.specModalObj.params[i];
    product.settleObj.set(item.name, 0);
  }
  product.settle = JSON.stringify(product.settleObj)
  return product;
}

export function tranSettle(orderProductList) {
  for (let i = 0; i < orderProductList.length; i++) {
    const item = orderProductList[i];

    // 检查settleObj类型并相应处理
    if (item.settleObj instanceof Map) {
      // 如果是Map，使用entries()方法
      item.settle = '{' + Array.from(item.settleObj.entries())
        .map(([k, v]) => `"${k}":${v}`)
        .join(", ") + '}';
    } else if (typeof item.settleObj === 'object' && item.settleObj !== null) {
      // 如果是普通对象，直接使用JSON.stringify
      item.settle = JSON.stringify(item.settleObj);
    } else {
      // 记录错误信息
      console.warn(`无法转换settleObj到字符串，类型为: ${typeof item.settleObj}`, item);
      // 确保item.settle始终有值
      item.settle = item.settle || '{}';
    }

    console.log(`转换后的settle: ${item.settle}`);
  }
}

export function isParamEditable(productSpec, param) {
  let paramsEditCache = productSpec.paramsEditCache;
  if (paramsEditCache === null || paramsEditCache === undefined) {
    paramsEditCache = new Map();
    productSpec.paramsEditCache = paramsEditCache;
  }
  if (!paramsEditCache.has(param)) {
    let result = false;
    for (let i = 0; i < productSpec.formulas.length; i++) {
      let formula = productSpec.formulas[i];
      if (formula.result === param) {
        result = true;
      }
    }
    console.log(`${param}是否禁止编辑:`, result);
    paramsEditCache.set(param, result)
  }
  return paramsEditCache.get(param);
}

export function generateFormulaMap(productSpec) {
  let formulaMap = new Map();
  let params = tryParseJSON(productSpec.specModalObj).params;
  let formulas = productSpec.formulas;
  for (let i = 0; i < formulas.length; i++) {
    let formula = formulas[i];
    let formal = formula.formal;
    let result = formula.result;
    formulaMap.set(result, {
      "formal": formal,
      'args': getFormalArgs(formal, params)
    })
  }
  return formulaMap;
}

export function getFormalArgs(formal, params) {
  let result = [];
  for (let i = 0; i < params.length; i++) {
    let param = params[i];
    if (formal.indexOf(param.name) !== -1) {
      result.push(param.name)
    }
  }
  return result;
}

export function reactParamChange(productSpec, param, form, orderProductList) {
  try {
    // 获取公式映射
    let formulaMap = productSpec.formulaMap;
    console.log(`参数 ${param} 发生变化，查找相关公式...`);

    // 记录找到的依赖此参数的公式
    const relatedFormulas = [];

    // 遍历formulaMap查找依赖于当前参数的所有公式
    if (formulaMap instanceof Map) {
      // Map类型的formulaMap
      formulaMap.forEach((formula, resultField) => {
        if (formula && formula.args && formula.args.includes(param)) {
          relatedFormulas.push({
            resultField, // 结果字段
            formula      // 公式信息
          });
          console.log(`找到依赖参数 ${param} 的公式: ${resultField} = ${formula.formal}`);
        }
      });
    } else {
      // 对象类型的formulaMap (兼容性处理)
      for (const resultField in formulaMap) {
        const formula = formulaMap[resultField];
        if (formula && formula.args && formula.args.includes(param)) {
          relatedFormulas.push({
            resultField,
            formula
          });
          console.log(`找到依赖参数 ${param} 的公式: ${resultField} = ${formula.formal}`);
        }
      }
    }

    console.log(`共找到 ${relatedFormulas.length} 个相关公式`);

    // 记录特殊字段是否变化
    let priceChanged = false;
    let weightChanged = false;
    let volumeChanged = false;

    // 特殊字段定义
    const priceField = productSpec.specModalObj.price;
    const weightField = productSpec.specModalObj.weight;
    const volumeField = productSpec.specModalObj.volume;

    console.log(`特殊字段定义 - 价格字段: "${priceField}", 重量字段: "${weightField}", 体积字段: "${volumeField}"`);

    // 第二步：计算公式结果
    if (relatedFormulas.length > 0) {
      console.log('开始计算公式结果...');

      // 记录计算过的字段
      const calculatedFields = [];

      // 计算每个相关公式
      relatedFormulas.forEach(item => {
        const {resultField, formula} = item;

        // 构建计算表达式：将公式中的参数名替换为实际值
        let expression = formula.formal;
        let hasAllValues = true;

        // 替换公式中的参数为实际值
        formula.args.forEach(argName => {
          let paramValue;

          // 从settleObj获取参数值
          if (productSpec.settleObj instanceof Map) {
            paramValue = productSpec.settleObj.get(argName);
          } else {
            paramValue = productSpec.settleObj[argName];
          }

          // 检查参数值是否有效
          if (paramValue === undefined || paramValue === null) {
            console.warn(`公式 ${resultField} 的参数 ${argName} 值缺失`);
            hasAllValues = false;
            return;
          }

          // 确保参数值是数字
          if (typeof paramValue !== 'number') {
            paramValue = Number(paramValue);
            if (isNaN(paramValue)) {
              console.warn(`公式 ${resultField} 的参数 ${argName} 值不是有效数字`);
              hasAllValues = false;
              return;
            }
          }

          // 将公式中的参数名替换为参数值
          const regex = new RegExp(argName, 'g');
          expression = expression.replace(regex, paramValue);
        });

        // 只有当所有参数都有有效值时才执行计算
        if (hasAllValues) {
          try {
            // 安全地计算表达式
            console.log(`计算表达式: ${expression}`);
            // 检查表达式是否只包含合法字符
            if (/^[0-9+\-*/().%\s]+$/.test(expression)) {
              // 计算表达式结果
              // eslint-disable-next-line no-new-func
              const result = Function(`"use strict"; return (${expression});`)();
              console.log(`公式 ${resultField} 计算结果: ${result}`);

              // 更新计算结果
              if (!isNaN(result) && isFinite(result)) {
                // 保留两位小数
                const formattedResult = parseFloat(result.toFixed(2));

                // 更新结果到settleObj
                if (productSpec.settleObj instanceof Map) {
                  productSpec.settleObj.set(resultField, formattedResult);
                } else {
                  productSpec.settleObj[resultField] = formattedResult;
                }

                // 记录已计算的字段
                calculatedFields.push(resultField);

                // 检查是否影响特殊字段
                console.log(`检查结果字段"${resultField}"是否为特殊字段`);
                console.log(`比较: "${resultField}" === "${priceField}" 结果: ${resultField === priceField}`);

                if (resultField === priceField) {
                  priceChanged = true;
                  console.log(`价格字段 ${priceField} 已更新: ${formattedResult}`);
                } else if (resultField === weightField) {
                  weightChanged = true;
                  console.log(`重量字段 ${weightField} 已更新: ${formattedResult}`);
                } else if (resultField === volumeField) {
                  volumeChanged = true;
                  console.log(`体积字段 ${volumeField} 已更新: ${formattedResult}`);
                }

                console.log(`已更新字段 ${resultField} 的值: ${formattedResult}`);
              } else {
                console.error(`计算结果不是有效数字: ${result}`);
              }
            } else {
              console.error(`表达式包含非法字符: ${expression}`);
            }
          } catch (error) {
            console.error(`计算公式时出错:`, error);
          }
        }
      });
    }

    console.log("========== 公式计算完成，开始第三步：处理统计数据 ==========");

    // 第三步：处理特殊字段变化，更新订单统计信息
    console.log(`检查form和orderProductList: form存在=${!!form}, orderProductList存在=${!!orderProductList}, orderProductList是数组=${Array.isArray(orderProductList)}`);

    // 无论如何，先直接更新productSpec对象本身
    const price = getProductSepcPrice(productSpec);
    const count = productSpec.count || 1;
    const newTotalAmount = Number((price * count).toFixed(2)); // 确保是数值类型

    console.log(`计算新的totalAmount: ${newTotalAmount} (单价${price} * 数量${count})`);

    // 确保字段是响应式的，尝试删除后重新添加
    console.log(`更新前: totalAmount=${productSpec.totalAmount} (类型:${typeof productSpec.totalAmount})`);

    // 删除旧属性
    if ('totalAmount' in productSpec) {
      try {
        // 尝试使用Vue的响应式API更新（如果可用）
        if (typeof Vue !== 'undefined' && Vue.set) {
          console.log('使用Vue.set更新totalAmount');
          Vue.set(productSpec, 'totalAmount', newTotalAmount);
        } else {
          // 否则直接设置
          productSpec.totalAmount = newTotalAmount;
        }
      } catch (e) {
        // 如果上面的方法失败，直接设置
        productSpec.totalAmount = newTotalAmount;
        console.warn('无法使用Vue.set, 直接设置totalAmount');
      }
    } else {
      // 如果之前不存在，直接添加
      productSpec.totalAmount = newTotalAmount;
    }

    console.log(`更新后: totalAmount=${productSpec.totalAmount} (类型:${typeof productSpec.totalAmount})`);

    // 如果form和orderProductList有效，更新订单级数据
    if (form && orderProductList && Array.isArray(orderProductList)) {
      try {
        // 更新orderProductList中的相应产品
        const productInList = findProductInList(productSpec, orderProductList);
        if (productInList) {
          console.log(`更新orderProductList中的产品: ${productInList.totalAmount} -> ${newTotalAmount}`);
          productInList.totalAmount = newTotalAmount;
        }

        // 触发表单级别的数据更新
        console.log('开始更新订单表单数据');
        reactWeightChange(form, orderProductList);
        reactVolumeChange(form, orderProductList);
        reactProfit(form, orderProductList);
        console.log('完成更新订单表单数据');
      } catch (error) {
        console.error('更新订单数据时出错:', error.message);
      }
    } else {
      console.warn('缺少form或orderProductList，跳过订单数据更新');
    }

    // 更新settle字符串表示
    if (productSpec.settleObj instanceof Map) {
      productSpec.settle = '{' + Array.from(productSpec.settleObj.entries())
        .map(([k, v]) => `"${k}":${v}`)
        .join(", ") + '}';
    } else {
      productSpec.settle = JSON.stringify(productSpec.settleObj);
    }

    console.log("========== reactParamChange执行完成，返回totalAmount ==========");

    // 返回totalAmount，让调用方可以直接使用
    return {
      settleObj: productSpec.settleObj,
      totalAmount: newTotalAmount,
      price: price,
      count: count,
      changed: priceChanged || weightChanged || volumeChanged
    };
  } catch (error) {
    console.error('reactParamChange执行出错:', error);

    // 即使出错也尝试返回有用的信息
    return {
      settleObj: productSpec.settleObj,
      totalAmount: productSpec.totalAmount || 0,
      error: error.message
    };
  }
}

