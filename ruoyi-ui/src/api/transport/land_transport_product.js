import request from '@/utils/request'

// 查询陆运单商品列表
export function listLand_transport_product(query) {
  return request({
    url: '/transport/land_transport_product/list',
    method: 'get',
    params: query
  })
}

// 查询陆运单商品详细
export function getLand_transport_product(id) {
  return request({
    url: '/transport/land_transport_product/' + id,
    method: 'get'
  })
}

// 新增陆运单商品
export function addLand_transport_product(data) {
  return request({
    url: '/transport/land_transport_product',
    method: 'post',
    data: data
  })
}

// 批量新增陆运单商品
export function addLand_transport_productBatch(data) {
  return request({
    url: '/transport/land_transport_product/batch',
    method: 'post',
    data: data
  })
}

// 修改陆运单商品
export function updateLand_transport_product(data) {
  return request({
    url: '/transport/land_transport_product',
    method: 'put',
    data: data
  })
}

// 批量修改陆运单商品
export function updateLand_transport_productBatch(data) {
  return request({
    url: '/transport/land_transport_product/batch',
    method: 'put',
    data: data
  })
}

// 删除陆运单商品
export function delLand_transport_product(id) {
  return request({
    url: '/transport/land_transport_product/' + id,
    method: 'delete'
  })
}
