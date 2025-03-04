import request from '@/utils/request'

// 查询海运公司启运港固定费用列表
export function listShip_company_fee(query) {
  return request({
    url: '/transport/ship_company_fee/list',
    method: 'get',
    params: query
  })
}

// 查询海运公司启运港固定费用详细
export function getShip_company_fee(id) {
  return request({
    url: '/transport/ship_company_fee/' + id,
    method: 'get'
  })
}

// 新增海运公司启运港固定费用
export function addShip_company_fee(data) {
  return request({
    url: '/transport/ship_company_fee',
    method: 'post',
    data: data
  })
}

// 批量新增海运公司启运港固定费用
export function addShip_company_feeBatch(data) {
  return request({
    url: '/transport/ship_company_fee/batch',
    method: 'post',
    data: data
  })
}

// 修改海运公司启运港固定费用
export function updateShip_company_fee(data) {
  return request({
    url: '/transport/ship_company_fee',
    method: 'put',
    data: data
  })
}

// 批量修改海运公司启运港固定费用
export function updateShip_company_feeBatch(data) {
  return request({
    url: '/transport/ship_company_fee/batch',
    method: 'put',
    data: data
  })
}

// 删除海运公司启运港固定费用
export function delShip_company_fee(id) {
  return request({
    url: '/transport/ship_company_fee/' + id,
    method: 'delete'
  })
}
