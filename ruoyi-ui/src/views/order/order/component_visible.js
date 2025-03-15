export function customerSelectVisible(type) {
  return type === 'customer_order' || type === '定制'
}

export function spotSelectVisible(type) {
  return type === 'spot_order' || type === '现货' 
}

export function addSpecVisible(type) {
  return type === 'customer_order' || type === '定制'
}

export function specParamEditable(type) {
  switch (type) {
    case 'spot_order':
    case '现货':
      return false; // 现货产品规格参数不能修改
    case 'customer_order':
    case '定制':
      return true; // 定制产品规格参数可以修改
    default:
      return false;
  }
}
