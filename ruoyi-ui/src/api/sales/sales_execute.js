import request from '@/utils/request'

// 查询销售单执行列表
export function listSales_execute(query) {
  return request({
    url: '/sales/sales_execute/list',
    method: 'get',
    params: query
  })
}

// 查询销售单执行详细
export function getSales_execute(id) {
  return request({
    url: '/sales/sales_execute/' + id,
    method: 'get'
  })
}

// 新增销售单执行
export function addSales_execute(data) {
  return request({
    url: '/sales/sales_execute',
    method: 'post',
    data: data
  })
}

// 批量新增销售单执行
export function addSales_executeBatch(data) {
  return request({
    url: '/sales/sales_execute/batch',
    method: 'post',
    data: data
  })
}

// 修改销售单执行
export function updateSales_execute(data) {
  return request({
    url: '/sales/sales_execute',
    method: 'put',
    data: data
  })
}

// 批量修改销售单执行
export function updateSales_executeBatch(data) {
  return request({
    url: '/sales/sales_execute/batch',
    method: 'put',
    data: data
  })
}

// 删除销售单执行
export function delSales_execute(id) {
  return request({
    url: '/sales/sales_execute/' + id,
    method: 'delete'
  })
}
