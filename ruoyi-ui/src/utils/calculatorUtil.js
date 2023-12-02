/**
 *  计算采购单成本
 * @param purchase
 */
export function calculatorPurchaseCost(purchase) {
  var cost = 0;
  cost += calculatorPurchaseFinancingCost(purchase.financingInfo1)
  cost += calculatorPurchaseFinancingCost(purchase.financingInfo2)
  for (let i = 0; i < purchase.products.length; i++) {
    cost += calculatorPurchaseProductCost(purchase.products[i])
  }
  return cost.toFixed(2);
}

/**
 * 计算采购融资成本
 * @param financing
 * @returns {number}
 */
function calculatorPurchaseFinancingCost(financing) {
  if (financing === undefined || financing === null || financing === '') {
    return 0;
  }
  var cost = 0;
  // 基本费用计算
  if (!isNaN(Number(financing.rent))){
    cost += Number(financing.rent);
  }
  if (!isNaN(Number(financing.storageFee))){
    cost += Number(financing.storageFee);
  }
  if (!isNaN(Number(financing.fee1))){
    cost += Number(financing.fee1);
  }
  if (!isNaN(Number(financing.fee2))){
    cost += Number(financing.fee2);
  }
  // 利息计算
  // 计算年利
  if (!isNaN(Number(financing.amount)) && !isNaN(Number(financing.interest))){
    var annualInterest = Number(financing.amount) * (Number(financing.interest) / 100);
    //计算融资时间
    var date1_timeStamp = new Date(financing.agreementStartDate) - 0
    var date2_timeStamp = new Date(financing.agreementEndDate) - 0
    var max = '', min = ''
    if(date1_timeStamp>date2_timeStamp){
      max = date1_timeStamp
      min = date2_timeStamp
    }else{
      max = date2_timeStamp
      min = date1_timeStamp
    }
    var days =  (max-min)/(24*60*60*1000)
    cost += (annualInterest) * (days / 365);
  }
  return cost;
}

/**
 * 计算采购商品成本
 * @param product
 * @returns {number}
 */
function calculatorPurchaseProductCost(product) {
  if (product === undefined || product === null || product === '') {
    return 0;
  }
  var cost = 0;
  if (!isNaN(Number(product.unitPrice)) && !isNaN(Number(product.weight))){
    cost += product.unitPrice * product.weight;
  }
  return cost;
}
