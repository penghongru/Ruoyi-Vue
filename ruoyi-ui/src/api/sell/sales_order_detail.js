import request from '@/utils/request'

// 查询销售订单详情列表
export function listSales_order_detail(query) {
  return request({
    url: '/sell/sales_order_detail/list',
    method: 'get',
    params: query
  })
}

// 查询销售订单详情详细
export function getSales_order_detail(id) {
  return request({
    url: '/sell/sales_order_detail/' + id,
    method: 'get'
  })
}
// 查询销售订单详情账本
export function getSales_order_detail_ledger(id) {
  return request({
    url: '/sell/sales_order_detail/ledger/' + id,
    method: 'get'
  })
}

// 导入
export function importInfo(data) {
  return request({
    url: '/sell/sales_order_detail/import',
    method: 'post',
    data: data
  })
}
// 新增销售订单详情
export function addSales_order_detail(data) {
  return request({
    url: '/sell/sales_order_detail',
    method: 'post',
    data: data
  })
}

// 修改销售订单详情
export function updateSales_order_detail(data) {
  return request({
    url: '/sell/sales_order_detail',
    method: 'put',
    data: data
  })
}

// 删除销售订单详情
export function delSales_order_detail(id) {
  return request({
    url: '/sell/sales_order_detail/' + id,
    method: 'delete'
  })
}
