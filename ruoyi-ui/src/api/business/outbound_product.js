import request from '@/utils/request'

// 查询出库商品列表
export function listOutbound_product(query) {
  return request({
    url: '/business/outbound_product/list',
    method: 'get',
    params: query
  })
}

// 查询出库商品详细
export function getOutbound_product(id) {
  return request({
    url: '/business/outbound_product/' + id,
    method: 'get'
  })
}

// 新增出库商品
export function addOutbound_product(data) {
  return request({
    url: '/business/outbound_product',
    method: 'post',
    data: data
  })
}

// 批量新增出库商品
export function addOutbound_productBatch(data) {
  return request({
    url: '/business/outbound_product/batch',
    method: 'post',
    data: data
  })
}

// 修改出库商品
export function updateOutbound_product(data) {
  return request({
    url: '/business/outbound_product',
    method: 'put',
    data: data
  })
}

// 批量修改出库商品
export function updateOutbound_productBatch(data) {
  return request({
    url: '/business/outbound_product/batch',
    method: 'put',
    data: data
  })
}

// 删除出库商品
export function delOutbound_product(id) {
  return request({
    url: '/business/outbound_product/' + id,
    method: 'delete'
  })
}
