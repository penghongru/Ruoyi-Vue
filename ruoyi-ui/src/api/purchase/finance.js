import request from '@/utils/request'

// 查询融资公司列表
export function listFinance(query) {
  return request({
    url: '/purchase/finance/list',
    method: 'get',
    params: query
  })
}

// 查询融资公司详细
export function getFinance(id) {
  return request({
    url: '/purchase/finance/' + id,
    method: 'get'
  })
}

// 新增融资公司
export function addFinance(data) {
  return request({
    url: '/purchase/finance',
    method: 'post',
    data: data
  })
}

// 批量新增融资公司
export function addFinanceBatch(data) {
  return request({
    url: '/purchase/finance/batch',
    method: 'post',
    data: data
  })
}

// 修改融资公司
export function updateFinance(data) {
  return request({
    url: '/purchase/finance',
    method: 'put',
    data: data
  })
}

// 批量修改融资公司
export function updateFinanceBatch(data) {
  return request({
    url: '/purchase/finance/batch',
    method: 'put',
    data: data
  })
}

// 删除融资公司
export function delFinance(id) {
  return request({
    url: '/purchase/finance/' + id,
    method: 'delete'
  })
}
