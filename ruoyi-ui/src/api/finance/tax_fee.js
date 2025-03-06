import request from '@/utils/request'

// 查询税费列表
export function listTax_fee(query) {
  return request({
    url: '/finance/tax_fee/list',
    method: 'get',
    params: query
  })
}

// 查询税费详细
export function getTax_fee(id) {
  return request({
    url: '/finance/tax_fee/' + id,
    method: 'get'
  })
}

// 新增税费
export function addTax_fee(data) {
  return request({
    url: '/finance/tax_fee',
    method: 'post',
    data: data
  })
}

// 批量新增税费
export function addTax_feeBatch(data) {
  return request({
    url: '/finance/tax_fee/batch',
    method: 'post',
    data: data
  })
}

// 修改税费
export function updateTax_fee(data) {
  return request({
    url: '/finance/tax_fee',
    method: 'put',
    data: data
  })
}

// 批量修改税费
export function updateTax_feeBatch(data) {
  return request({
    url: '/finance/tax_fee/batch',
    method: 'put',
    data: data
  })
}

// 删除税费
export function delTax_fee(id) {
  return request({
    url: '/finance/tax_fee/' + id,
    method: 'delete'
  })
}
