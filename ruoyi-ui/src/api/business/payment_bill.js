import request from '@/utils/request'

// 查询付款单列表
export function listPayment_bill(query) {
  return request({
    url: '/business/payment_bill/list',
    method: 'get',
    params: query
  })
}

// 查询付款单详细
export function getPayment_bill(paymentBillId) {
  return request({
    url: '/business/payment_bill/' + paymentBillId,
    method: 'get'
  })
}

// 新增付款单
export function addPayment_bill(data) {
  return request({
    url: '/business/payment_bill',
    method: 'post',
    data: data
  })
}

// 批量新增付款单
export function addPayment_billBatch(data) {
  return request({
    url: '/business/payment_bill/batch',
    method: 'post',
    data: data
  })
}

// 修改付款单
export function updatePayment_bill(data) {
  return request({
    url: '/business/payment_bill',
    method: 'put',
    data: data
  })
}

// 批量修改付款单
export function updatePayment_billBatch(data) {
  return request({
    url: '/business/payment_bill/batch',
    method: 'put',
    data: data
  })
}

// 删除付款单
export function delPayment_bill(paymentBillId) {
  return request({
    url: '/business/payment_bill/' + paymentBillId,
    method: 'delete'
  })
}

// 根据单创建付款单
export function addPaymentOriginId(data) {

  return request({
    url: '/business/payment_bill/from/order/' + data.paymentType + '/' + data.originId,
    method: 'post'
  })
}
