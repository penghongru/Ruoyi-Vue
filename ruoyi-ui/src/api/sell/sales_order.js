import request from '@/utils/request'

// 查询销售订单列表
export function listSales_order(query) {
  return request({
    url: '/sell/sales_order/list',
    method: 'get',
    params: query
  })
}

// 查询销售订单详细
export function getSales_order(id) {
  return request({
    url: '/sell/sales_order/' + id,
    method: 'get'
  })
}

// 新增销售订单
export function addSales_order(data) {
  return request({
    url: '/sell/sales_order',
    method: 'post',
    data: data
  })
}

// 修改销售订单
export function updateSales_order(data) {
  return request({
    url: '/sell/sales_order',
    method: 'put',
    data: data
  })
}

// 删除销售订单
export function delSales_order(id) {
  return request({
    url: '/sell/sales_order/' + id,
    method: 'delete'
  })
}
