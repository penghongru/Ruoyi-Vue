import request from '@/utils/request'

// 查询销售单列表
export function listSales_order(query) {
  return request({
    url: '/sales/sales_order/list',
    method: 'get',
    params: query
  })
}

// 查询销售单详细
export function getSales_order(id) {
  return request({
    url: '/sales/sales_order/' + id,
    method: 'get'
  })
}

// 新增销售单
export function addSales_order(data) {
  return request({
    url: '/sales/sales_order',
    method: 'post',
    data: data
  })
}

// 批量新增销售单
export function addSales_orderBatch(data) {
  return request({
    url: '/sales/sales_order/batch',
    method: 'post',
    data: data
  })
}

// 修改销售单
export function updateSales_order(data) {
  return request({
    url: '/sales/sales_order',
    method: 'put',
    data: data
  })
}

// 批量修改销售单
export function updateSales_orderBatch(data) {
  return request({
    url: '/sales/sales_order/batch',
    method: 'put',
    data: data
  })
}

// 删除销售单
export function delSales_order(id) {
  return request({
    url: '/sales/sales_order/' + id,
    method: 'delete'
  })
}
