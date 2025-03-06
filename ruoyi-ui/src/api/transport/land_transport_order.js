import request from '@/utils/request'

// 查询陆运单列表
export function listLand_transport_order(query) {
  return request({
    url: '/transport/land_transport_order/list',
    method: 'get',
    params: query
  })
}

// 查询陆运单详细
export function getLand_transport_order(id) {
  return request({
    url: '/transport/land_transport_order/' + id,
    method: 'get'
  })
}

// 新增陆运单
export function addLand_transport_order(data) {
  return request({
    url: '/transport/land_transport_order',
    method: 'post',
    data: data
  })
}

// 批量新增陆运单
export function addLand_transport_orderBatch(data) {
  return request({
    url: '/transport/land_transport_order/batch',
    method: 'post',
    data: data
  })
}

// 修改陆运单
export function updateLand_transport_order(data) {
  return request({
    url: '/transport/land_transport_order',
    method: 'put',
    data: data
  })
}

// 批量修改陆运单
export function updateLand_transport_orderBatch(data) {
  return request({
    url: '/transport/land_transport_order/batch',
    method: 'put',
    data: data
  })
}

// 删除陆运单
export function delLand_transport_order(id) {
  return request({
    url: '/transport/land_transport_order/' + id,
    method: 'delete'
  })
}
