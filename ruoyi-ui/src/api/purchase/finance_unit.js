import request from '@/utils/request'

// 查询融资单位列表
export function listFinance_unit(query) {
  return request({
    url: '/purchase/finance_unit/list',
    method: 'get',
    params: query
  })
}

// 查询融资单位详细
export function getFinance_unit(id) {
  return request({
    url: '/purchase/finance_unit/' + id,
    method: 'get'
  })
}

// 新增融资单位
export function addFinance_unit(data) {
  return request({
    url: '/purchase/finance_unit',
    method: 'post',
    data: data
  })
}

// 修改融资单位
export function updateFinance_unit(data) {
  return request({
    url: '/purchase/finance_unit',
    method: 'put',
    data: data
  })
}

// 删除融资单位
export function delFinance_unit(id) {
  return request({
    url: '/purchase/finance_unit/' + id,
    method: 'delete'
  })
}
