import request from '@/utils/request'

// 查询销售订单列表
export function listSales_order(query) {
  return request({
    url: '/business/sales_order/list',
    method: 'get',
    params: query
  })
}

// 查询销售订单详细
export function getSales_order(salesOrderId) {
  return request({
    url: '/business/sales_order/' + salesOrderId,
    method: 'get'
  })
}

// 新增销售订单
export function addSales_order(data) {
  return request({
    url: '/business/sales_order',
    method: 'post',
    data: data
  })
}

// 批量新增销售订单
export function addSales_orderBatch(data) {
  return request({
    url: '/business/sales_order/batch',
    method: 'post',
    data: data
  })
}

// 修改销售订单
export function updateSales_order(data) {
  return request({
    url: '/business/sales_order',
    method: 'put',
    data: data
  })
}

// 批量修改销售订单
export function updateSales_orderBatch(data) {
  return request({
    url: '/business/sales_order/batch',
    method: 'put',
    data: data
  })
}

// 删除销售订单
export function delSales_order(salesOrderId) {
  return request({
    url: '/business/sales_order/' + salesOrderId,
    method: 'delete'
  })
}

//获取销售费用模版
export function getSalesOrderTemplate() {
  return request({
    url: '/business/sales_order/feeInfo/template',
    method: 'get',
  })
}

//获取销售收入费用模版
export function getSalesInfoTemplate() {
  return request({
    url: '/business/sales_order/salesInfo/template',
    method: 'get',
  })
}
