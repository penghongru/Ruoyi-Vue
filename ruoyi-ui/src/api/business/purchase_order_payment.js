import request from '@/utils/request'

// 查询采购订单付款明细列表
export function listPurchase_order_payment(query) {
  return request({
    url: '/business/purchase_order_payment/list',
    method: 'get',
    params: query
  })
}

// 查询采购订单付款明细详细
export function getPurchase_order_payment(id) {
  return request({
    url: '/business/purchase_order_payment/' + id,
    method: 'get'
  })
}

// 新增采购订单付款明细
export function addPurchase_order_payment(data) {
  return request({
    url: '/business/purchase_order_payment',
    method: 'post',
    data: data
  })
}

// 批量新增采购订单付款明细
export function addPurchase_order_paymentBatch(data) {
  return request({
    url: '/business/purchase_order_payment/batch',
    method: 'post',
    data: data
  })
}

// 修改采购订单付款明细
export function updatePurchase_order_payment(data) {
  return request({
    url: '/business/purchase_order_payment',
    method: 'put',
    data: data
  })
}

// 批量修改采购订单付款明细
export function updatePurchase_order_paymentBatch(data) {
  return request({
    url: '/business/purchase_order_payment/batch',
    method: 'put',
    data: data
  })
}

// 删除采购订单付款明细
export function delPurchase_order_payment(id) {
  return request({
    url: '/business/purchase_order_payment/' + id,
    method: 'delete'
  })
}
