import request from '@/utils/request'

// 查询海运公司启运港固定费用列表
export function listSea_transport_fee(query) {
  return request({
    url: '/business/sea_transport_fee/list',
    method: 'get',
    params: query
  })
}

// 查询海运公司启运港固定费用详细
export function getSea_transport_fee(id) {
  return request({
    url: '/business/sea_transport_fee/' + id,
    method: 'get'
  })
}

// 新增海运公司启运港固定费用
export function addSea_transport_fee(data) {
  return request({
    url: '/business/sea_transport_fee',
    method: 'post',
    data: data
  })
}

// 批量新增海运公司启运港固定费用
export function addSea_transport_feeBatch(data) {
  return request({
    url: '/business/sea_transport_fee/batch',
    method: 'post',
    data: data
  })
}

// 修改海运公司启运港固定费用
export function updateSea_transport_fee(data) {
  return request({
    url: '/business/sea_transport_fee',
    method: 'put',
    data: data
  })
}

// 批量修改海运公司启运港固定费用
export function updateSea_transport_feeBatch(data) {
  return request({
    url: '/business/sea_transport_fee/batch',
    method: 'put',
    data: data
  })
}

// 删除海运公司启运港固定费用
export function delSea_transport_fee(id) {
  return request({
    url: '/business/sea_transport_fee/' + id,
    method: 'delete'
  })
}
