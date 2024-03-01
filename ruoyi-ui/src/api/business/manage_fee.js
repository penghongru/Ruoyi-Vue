import request from '@/utils/request'

// 查询管理费用列表
export function listManage_fee(query) {
  return request({
    url: '/business/manage_fee/list',
    method: 'get',
    params: query
  })
}

// 查询管理费用详细
export function getManage_fee(manageFeeId) {
  return request({
    url: '/business/manage_fee/' + manageFeeId,
    method: 'get'
  })
}

// 新增管理费用
export function addManage_fee(data) {
  return request({
    url: '/business/manage_fee',
    method: 'post',
    data: data
  })
}

// 批量新增管理费用
export function addManage_feeBatch(data) {
  return request({
    url: '/business/manage_fee/batch',
    method: 'post',
    data: data
  })
}

// 修改管理费用
export function updateManage_fee(data) {
  return request({
    url: '/business/manage_fee',
    method: 'put',
    data: data
  })
}

// 批量修改管理费用
export function updateManage_feeBatch(data) {
  return request({
    url: '/business/manage_fee/batch',
    method: 'put',
    data: data
  })
}

// 删除管理费用
export function delManage_fee(manageFeeId) {
  return request({
    url: '/business/manage_fee/' + manageFeeId,
    method: 'delete'
  })
}
