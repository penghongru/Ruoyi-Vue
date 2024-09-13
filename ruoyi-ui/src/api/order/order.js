import request from '@/utils/request'

// 查询订单列表
export function listOrder(query) {
  return request({
    url: '/order/order/list',
    method: 'get',
    params: query
  })
}

// 查询订单详细
export function getOrder(id) {
  return request({
    url: '/order/order/' + id,
    method: 'get'
  })
}

// 新增订单
export function addOrder(data) {
  return request({
    url: '/order/order',
    method: 'post',
    data: data
  })
}

// 批量新增订单
export function addOrderBatch(data) {
  return request({
    url: '/order/order/batch',
    method: 'post',
    data: data
  })
}

// 修改订单
export function updateOrder(data) {
  return request({
    url: '/order/order',
    method: 'put',
    data: data
  })
}

// 批量修改订单
export function updateOrderBatch(data) {
  return request({
    url: '/order/order/batch',
    method: 'put',
    data: data
  })
}

// 删除订单
export function delOrder(id) {
  return request({
    url: '/order/order/' + id,
    method: 'delete'
  })
}

// 计算订单产品价格
export function calculateProductPrice(formula, params) {
  return request({
    url: '/order/order/product/price/calculate',
    method: 'post',
    data: {
      formula: formula,
      params: params
    }
  })
}
