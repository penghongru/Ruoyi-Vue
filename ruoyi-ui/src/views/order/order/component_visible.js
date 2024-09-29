export function customerSelectVisible(type) {
  return type === 'customer_order'
}

export function spotSelectVisible(type) {
  return type === 'spot_order'
}

export function addSpecVisible(type) {
  return type === 'customer_order'
}

export function specParamEditable(type) {
  switch (type) {
    case 'spot_order':
      return true;
    default:
      return false;
  }
}
