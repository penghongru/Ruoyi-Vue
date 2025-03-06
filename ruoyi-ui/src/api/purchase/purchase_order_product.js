import request from '@/utils/request'

// 查询采购单商品列表
export function listPurchase_order_product(query) {
  return request({
    url: '/purchase/purchase_order_product/list',
    method: 'get',
    params: query
  })
}

// 查询采购单商品详细
export function getPurchase_order_product(id) {
  return request({
    url: '/purchase/purchase_order_product/' + id,
    method: 'get'
  })
}

// 新增采购单商品
export function addPurchase_order_product(data) {
  return request({
    url: '/purchase/purchase_order_product',
    method: 'post',
    data: data
  })
}

// 批量新增采购单商品
export function addPurchase_order_productBatch(data) {
  return request({
    url: '/purchase/purchase_order_product/batch',
    method: 'post',
    data: data
  })
}

// 修改采购单商品
export function updatePurchase_order_product(data) {
  return request({
    url: '/purchase/purchase_order_product',
    method: 'put',
    data: data
  })
}

// 批量修改采购单商品
export function updatePurchase_order_productBatch(data) {
  return request({
    url: '/purchase/purchase_order_product/batch',
    method: 'put',
    data: data
  })
}

// 删除采购单商品
export function delPurchase_order_product(id) {
  return request({
    url: '/purchase/purchase_order_product/' + id,
    method: 'delete'
  })
}
