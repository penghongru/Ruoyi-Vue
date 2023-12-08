import request from '@/utils/request'

// 查询融资协议列表
export function listFinance_agreement(query) {
  return request({
    url: '/purchase/finance_agreement/list',
    method: 'get',
    params: query
  })
}

// 查询融资协议详细
export function getFinance_agreement(id) {
  return request({
    url: '/purchase/finance_agreement/' + id,
    method: 'get'
  })
}

// 新增融资协议
export function addFinance_agreement(data) {
  return request({
    url: '/purchase/finance_agreement',
    method: 'post',
    data: data
  })
}

// 修改融资协议
export function updateFinance_agreement(data) {
  return request({
    url: '/purchase/finance_agreement',
    method: 'put',
    data: data
  })
}

// 删除融资协议
export function delFinance_agreement(id) {
  return request({
    url: '/purchase/finance_agreement/' + id,
    method: 'delete'
  })
}
