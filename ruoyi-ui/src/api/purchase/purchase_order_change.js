import request from '@/utils/request'

// 查询采购单变更记录列表
export function listPurchase_order_change(query) {
  return request({
    url: '/purchase/purchase_order_change/list',
    method: 'get',
    params: query
  })
}

// 查询采购单变更记录详细
export function getPurchase_order_change(id) {
  return request({
    url: '/purchase/purchase_order_change/' + id,
    method: 'get'
  })
}

// 新增采购单变更记录
export function addPurchase_order_change(data) {
  return request({
    url: '/purchase/purchase_order_change',
    method: 'post',
    data: data
  })
}

// 批量新增采购单变更记录
export function addPurchase_order_changeBatch(data) {
  return request({
    url: '/purchase/purchase_order_change/batch',
    method: 'post',
    data: data
  })
}

// 修改采购单变更记录
export function updatePurchase_order_change(data) {
  return request({
    url: '/purchase/purchase_order_change',
    method: 'put',
    data: data
  })
}

// 批量修改采购单变更记录
export function updatePurchase_order_changeBatch(data) {
  return request({
    url: '/purchase/purchase_order_change/batch',
    method: 'put',
    data: data
  })
}

// 删除采购单变更记录
export function delPurchase_order_change(id) {
  return request({
    url: '/purchase/purchase_order_change/' + id,
    method: 'delete'
  })
}
