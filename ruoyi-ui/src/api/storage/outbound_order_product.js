import request from '@/utils/request'

// 查询出库商品列表
export function listOutbound_order_product(query) {
  return request({
    url: '/storage/outbound_order_product/list',
    method: 'get',
    params: query
  })
}

// 查询出库商品详细
export function getOutbound_order_product(id) {
  return request({
    url: '/storage/outbound_order_product/' + id,
    method: 'get'
  })
}

// 新增出库商品
export function addOutbound_order_product(data) {
  return request({
    url: '/storage/outbound_order_product',
    method: 'post',
    data: data
  })
}

// 批量新增出库商品
export function addOutbound_order_productBatch(data) {
  return request({
    url: '/storage/outbound_order_product/batch',
    method: 'post',
    data: data
  })
}

// 修改出库商品
export function updateOutbound_order_product(data) {
  return request({
    url: '/storage/outbound_order_product',
    method: 'put',
    data: data
  })
}

// 批量修改出库商品
export function updateOutbound_order_productBatch(data) {
  return request({
    url: '/storage/outbound_order_product/batch',
    method: 'put',
    data: data
  })
}

// 删除出库商品
export function delOutbound_order_product(id) {
  return request({
    url: '/storage/outbound_order_product/' + id,
    method: 'delete'
  })
}
