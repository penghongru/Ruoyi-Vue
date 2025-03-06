import request from '@/utils/request'

// 查询采购单列表
export function listPurchase_order(query) {
  return request({
    url: '/purchase/purchase_order/list',
    method: 'get',
    params: query
  })
}

// 查询采购单详细
export function getPurchase_order(id) {
  return request({
    url: '/purchase/purchase_order/' + id,
    method: 'get'
  })
}

// 新增采购单
export function addPurchase_order(data) {
  return request({
    url: '/purchase/purchase_order',
    method: 'post',
    data: data
  })
}

// 批量新增采购单
export function addPurchase_orderBatch(data) {
  return request({
    url: '/purchase/purchase_order/batch',
    method: 'post',
    data: data
  })
}

// 修改采购单
export function updatePurchase_order(data) {
  return request({
    url: '/purchase/purchase_order',
    method: 'put',
    data: data
  })
}

// 批量修改采购单
export function updatePurchase_orderBatch(data) {
  return request({
    url: '/purchase/purchase_order/batch',
    method: 'put',
    data: data
  })
}

// 删除采购单
export function delPurchase_order(id) {
  return request({
    url: '/purchase/purchase_order/' + id,
    method: 'delete'
  })
}
