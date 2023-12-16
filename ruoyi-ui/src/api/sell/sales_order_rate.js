import request from '@/utils/request'

// 查询销售评分列表
export function listSales_order_rate(query) {
  return request({
    url: '/sell/sales_order_rate/list',
    method: 'get',
    params: query
  })
}

// 查询销售评分详细
export function getSales_order_rate(id) {
  return request({
    url: '/sell/sales_order_rate/' + id,
    method: 'get'
  })
}

// 新增销售评分
export function addSales_order_rate(data) {
  return request({
    url: '/sell/sales_order_rate',
    method: 'post',
    data: data
  })
}

// 修改销售评分
export function updateSales_order_rate(data) {
  return request({
    url: '/sell/sales_order_rate',
    method: 'put',
    data: data
  })
}

// 删除销售评分
export function delSales_order_rate(id) {
  return request({
    url: '/sell/sales_order_rate/' + id,
    method: 'delete'
  })
}
