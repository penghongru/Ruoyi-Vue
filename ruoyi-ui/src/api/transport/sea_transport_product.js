import request from '@/utils/request'

// 查询海运单商品列表
export function listSea_transport_product(query) {
  return request({
    url: '/transport/sea_transport_product/list',
    method: 'get',
    params: query
  })
}

// 查询海运单商品详细
export function getSea_transport_product(id) {
  return request({
    url: '/transport/sea_transport_product/' + id,
    method: 'get'
  })
}

// 新增海运单商品
export function addSea_transport_product(data) {
  return request({
    url: '/transport/sea_transport_product',
    method: 'post',
    data: data
  })
}

// 批量新增海运单商品
export function addSea_transport_productBatch(data) {
  return request({
    url: '/transport/sea_transport_product/batch',
    method: 'post',
    data: data
  })
}

// 修改海运单商品
export function updateSea_transport_product(data) {
  return request({
    url: '/transport/sea_transport_product',
    method: 'put',
    data: data
  })
}

// 批量修改海运单商品
export function updateSea_transport_productBatch(data) {
  return request({
    url: '/transport/sea_transport_product/batch',
    method: 'put',
    data: data
  })
}

// 删除海运单商品
export function delSea_transport_product(id) {
  return request({
    url: '/transport/sea_transport_product/' + id,
    method: 'delete'
  })
}
