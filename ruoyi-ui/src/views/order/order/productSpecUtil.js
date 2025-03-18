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
  let price = getProductSepcPrice(productSpec);
  let weight = getProductSpecWeight(productSpec);
  let volume = getProductSpecVolume(productSpec);
  let count = productSpec.count;
  productSpec.totalAmount = (price * count).toFixed(2);
  productSpec.weight = (weight * count).toFixed(2);
  productSpec.volume = (volume * count).toFixed(2);
  reactWeightChange(form, orderProductList);
  reactVolumeChange(form, orderProductList);
  reactProfit(form, orderProductList);
}

/**
 * 计算产品利润
 * @param form
 * @param orderProductList
 */
export function reactProfit(form, orderProductList) {
  form.profit = 0;
  form.profit = Number.parseFloat(form.totalAmount || 0)
    - Number.parseFloat(form.transFee || 0)
    - Number.parseFloat(form.installFee || 0)
    - Number.parseFloat(form.tax || 0)
    - Number.parseFloat(form.extraFee || 0);

  orderProductList.forEach(item => {
    form.profit -= Number.parseFloat(item.totalAmount || 0)
  })
}

/**
 * 响应数据中产品数量改变时，更新表单中的体积
 * @param form
 * @param orderProductList
 */
export function reactVolumeChange(form, orderProductList) {
  form.volume = 0;
  orderProductList.forEach(item => {
    form.volume += Number.parseFloat(item.count * getProductSpecVolume(item) || 0)
  })
}

/**
 * 响应数据中产品重量改变时，更新表单中的重量
 * @param form
 * @param orderProductList
 */
export function reactWeightChange(form, orderProductList) {
  form.weight = 0;
  orderProductList.forEach(item => {
    form.weight += Number.parseFloat(item.count * (getProductSpecWeight(item) || 0))
  })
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
 * 获取产品价格
 * @param productSpec
 * @returns {*}
 */
export function getProductSepcPrice(productSpec) {
  return productSpec.settleObj[productSpec.specModalObj.price]
}

/**
 * 获取产品重量
 * @param productSpec
 * @returns {*}
 */
export function getProductSpecWeight(productSpec) {
  return productSpec.settleObj[productSpec.specModalObj.weight]
}

/**
 * 获取产品体积
 * @param productSpec
 * @returns {*}
 */
export function getProductSpecVolume(productSpec) {
  return productSpec.settleObj[productSpec.specModalObj.volume]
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
  console.log(productSpec.settle)
  productSpec = {
    productId: productSpec.productId,
    productName: productSpec.productName,
    name: productSpec.name,
    settle: productSpec.settle,
    specModal: JSON.stringify(metadata.specModal),
    specModalObj: metadata.specModal,
    settleObj: tryParseJSON(productSpec.settle),
    formulas: tryParseJSON(metadata.operationFormula),
    count: productSpec.count || 1,
    metadata: productSpec.metadata,
    unitMap: {},
  };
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
    let item = orderProductList[i];
    item.settle = '{' + Array.from(item.settleObj.entries())
      .map(([k, v]) => `"${k}":${v}`)
      .join(", ") + '}';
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

let paramChangeFlag = 0

export function reactParamChange(productSpec, param) {
  // if (paramChangeFlag === 1) {
  //   return;
  // }
  paramChangeFlag = 1;
  let formulaMap = productSpec.formulaMap;
  let formulaMapElement = formulaMap[param];
  console.log(`变动参数${param}的公式`, formulaMapElement)


  // paramChangeFlag = 0;
}

