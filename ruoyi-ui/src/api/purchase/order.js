import request from '@/utils/request'

// 查询采购单列表
export function listOrder(query) {
  return request({
    url: '/purchase/order/list',
    method: 'get',
    params: query
  })
}

// 查询采购单详细
export function getOrder(id) {
  return request({
    url: '/purchase/order/' + id,
    method: 'get'
  })
}
// 查询采购单成本
export function getOrderCost(id) {
  return request({
    url: '/purchase/order/cost/' + id,
    method: 'get'
  })
}

// 新增采购单
export function addOrder(data) {
  return request({
    url: '/purchase/order',
    method: 'post',
    data: data
  })
}

// 修改采购单
export function updateOrder(data) {
  return request({
    url: '/purchase/order',
    method: 'put',
    data: data
  })
}

// 删除采购单
export function delOrder(id) {
  return request({
    url: '/purchase/order/' + id,
    method: 'delete'
  })
}
