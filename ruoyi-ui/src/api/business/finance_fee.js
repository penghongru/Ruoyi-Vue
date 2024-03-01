import request from '@/utils/request'

// 查询财务费用列表
export function listFinance_fee(query) {
  return request({
    url: '/business/finance_fee/list',
    method: 'get',
    params: query
  })
}

// 查询财务费用详细
export function getFinance_fee(financeFeeId) {
  return request({
    url: '/business/finance_fee/' + financeFeeId,
    method: 'get'
  })
}

// 新增财务费用
export function addFinance_fee(data) {
  return request({
    url: '/business/finance_fee',
    method: 'post',
    data: data
  })
}

// 批量新增财务费用
export function addFinance_feeBatch(data) {
  return request({
    url: '/business/finance_fee/batch',
    method: 'post',
    data: data
  })
}

// 修改财务费用
export function updateFinance_fee(data) {
  return request({
    url: '/business/finance_fee',
    method: 'put',
    data: data
  })
}

// 批量修改财务费用
export function updateFinance_feeBatch(data) {
  return request({
    url: '/business/finance_fee/batch',
    method: 'put',
    data: data
  })
}

// 删除财务费用
export function delFinance_fee(financeFeeId) {
  return request({
    url: '/business/finance_fee/' + financeFeeId,
    method: 'delete'
  })
}
