import request from '@/utils/request'

// 查询陆运单费用列表
export function listLand_transport_fee(query) {
  return request({
    url: '/transport/land_transport_fee/list',
    method: 'get',
    params: query
  })
}

// 查询陆运单费用详细
export function getLand_transport_fee(id) {
  return request({
    url: '/transport/land_transport_fee/' + id,
    method: 'get'
  })
}

// 新增陆运单费用
export function addLand_transport_fee(data) {
  return request({
    url: '/transport/land_transport_fee',
    method: 'post',
    data: data
  })
}

// 批量新增陆运单费用
export function addLand_transport_feeBatch(data) {
  return request({
    url: '/transport/land_transport_fee/batch',
    method: 'post',
    data: data
  })
}

// 修改陆运单费用
export function updateLand_transport_fee(data) {
  return request({
    url: '/transport/land_transport_fee',
    method: 'put',
    data: data
  })
}

// 批量修改陆运单费用
export function updateLand_transport_feeBatch(data) {
  return request({
    url: '/transport/land_transport_fee/batch',
    method: 'put',
    data: data
  })
}

// 删除陆运单费用
export function delLand_transport_fee(id) {
  return request({
    url: '/transport/land_transport_fee/' + id,
    method: 'delete'
  })
}
