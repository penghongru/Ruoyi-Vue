import request from '@/utils/request'

// 查询海运单列表
export function listSea_transport_order(query) {
  return request({
    url: '/transport/sea_transport_order/list',
    method: 'get',
    params: query
  })
}

// 查询海运单详细
export function getSea_transport_order(id) {
  return request({
    url: '/transport/sea_transport_order/' + id,
    method: 'get'
  })
}

// 新增海运单
export function addSea_transport_order(data) {
  return request({
    url: '/transport/sea_transport_order',
    method: 'post',
    data: data
  })
}

// 批量新增海运单
export function addSea_transport_orderBatch(data) {
  return request({
    url: '/transport/sea_transport_order/batch',
    method: 'post',
    data: data
  })
}

// 修改海运单
export function updateSea_transport_order(data) {
  return request({
    url: '/transport/sea_transport_order',
    method: 'put',
    data: data
  })
}

// 批量修改海运单
export function updateSea_transport_orderBatch(data) {
  return request({
    url: '/transport/sea_transport_order/batch',
    method: 'put',
    data: data
  })
}

// 删除海运单
export function delSea_transport_order(id) {
  return request({
    url: '/transport/sea_transport_order/' + id,
    method: 'delete'
  })
}
