import request from '@/utils/request'

// 查询采购单列表
export function listPurchase_order(query) {
  return request({
    url: '/business/purchase_order/list',
    method: 'get',
    params: query
  })
}

// 查询采购单详细
export function getPurchase_order(purchaseOrderId) {
  return request({
    url: '/business/purchase_order/' + purchaseOrderId,
    method: 'get'
  })
}

// 新增采购单
export function addPurchase_order(data) {
  return request({
    url: '/business/purchase_order',
    method: 'post',
    data: data
  })
}

// 批量新增采购单
export function addPurchase_orderBatch(data) {
  return request({
    url: '/business/purchase_order/batch',
    method: 'post',
    data: data
  })
}

// 修改采购单
export function updatePurchase_order(data) {
  return request({
    url: '/business/purchase_order',
    method: 'put',
    data: data
  })
}

// 批量修改采购单
export function updatePurchase_orderBatch(data) {
  return request({
    url: '/business/purchase_order/batch',
    method: 'put',
    data: data
  })
}

// 删除采购单
export function delPurchase_order(purchaseOrderId) {
  return request({
    url: '/business/purchase_order/' + purchaseOrderId,
    method: 'delete'
  })
}

//获取采购单费用模版
export function getPurchaseOrderTemplate() {
  
  return request({
    url: '/business/purchase_order/feeInfo/template',
    method: 'get',
  })
}
