import request from '@/utils/request'

// 查询融资协议列表
export function listFinance_contract(query) {
  return request({
    url: '/business/finance_contract/list',
    method: 'get',
    params: query
  })
}

// 查询融资协议详细
export function getFinance_contract(id) {
  return request({
    url: '/business/finance_contract/' + id,
    method: 'get'
  })
}

// 新增融资协议
export function addFinance_contract(data) {
  return request({
    url: '/business/finance_contract',
    method: 'post',
    data: data
  })
}

// 批量新增融资协议
export function addFinance_contractBatch(data) {
  return request({
    url: '/business/finance_contract/batch',
    method: 'post',
    data: data
  })
}

// 修改融资协议
export function updateFinance_contract(data) {
  return request({
    url: '/business/finance_contract',
    method: 'put',
    data: data
  })
}

// 批量修改融资协议
export function updateFinance_contractBatch(data) {
  return request({
    url: '/business/finance_contract/batch',
    method: 'put',
    data: data
  })
}

// 删除融资协议
export function delFinance_contract(id) {
  return request({
    url: '/business/finance_contract/' + id,
    method: 'delete'
  })
}
