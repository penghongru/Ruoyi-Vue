import request from '@/utils/request'

// 查询销售执行费用列表
export function listSales_execute_fee(query) {
  return request({
    url: '/sales/sales_execute_fee/list',
    method: 'get',
    params: query
  })
}

// 查询销售执行费用详细
export function getSales_execute_fee(id) {
  return request({
    url: '/sales/sales_execute_fee/' + id,
    method: 'get'
  })
}

// 新增销售执行费用
export function addSales_execute_fee(data) {
  return request({
    url: '/sales/sales_execute_fee',
    method: 'post',
    data: data
  })
}

// 批量新增销售执行费用
export function addSales_execute_feeBatch(data) {
  return request({
    url: '/sales/sales_execute_fee/batch',
    method: 'post',
    data: data
  })
}

// 修改销售执行费用
export function updateSales_execute_fee(data) {
  return request({
    url: '/sales/sales_execute_fee',
    method: 'put',
    data: data
  })
}

// 批量修改销售执行费用
export function updateSales_execute_feeBatch(data) {
  return request({
    url: '/sales/sales_execute_fee/batch',
    method: 'put',
    data: data
  })
}

// 删除销售执行费用
export function delSales_execute_fee(id) {
  return request({
    url: '/sales/sales_execute_fee/' + id,
    method: 'delete'
  })
}
