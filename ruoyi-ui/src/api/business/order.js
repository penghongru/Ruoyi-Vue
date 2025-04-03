import request from '@/utils/request'

// 检查订单编码是否重复
export function checkOrderCodeUnique(code) {
  return request({
    url: '/business/order/code/check/' + code,
    method: 'get'
  })
}

// 查询订单列表
export function listOrder(query) {
  return request({
    url: '/business/order/list',
    method: 'get',
    params: query
  })
}

// 查询订单列表 - 包含子表数据
export function listOrderWrapper(query) {
  return request({
    url: '/business/order/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询订单详细
export function getOrder(id) {
  return request({
    url: '/business/order/' + id,
    method: 'get'
  })
}

// 新增订单
export function addOrder(data) {
  return request({
    url: '/business/order',
    method: 'post',
    data: data
  })
}

// 批量新增订单
export function addOrderBatch(data) {
  return request({
    url: '/business/order/batch',
    method: 'post',
    data: data
  })
}

// 修改订单
export function updateOrder(data) {
  return request({
    url: '/business/order',
    method: 'put',
    data: data
  })
}

// 修改订单 - 不包含子表
export function updateOrderOrigin(data) {
  return request({
    url: '/business/order/origin',
    method: 'put',
    data: data
  })
}

// 批量修改订单
export function updateOrderBatch(data) {
  return request({
    url: '/business/order/batch',
    method: 'put',
    data: data
  })
}

// 删除订单 - (逻辑删除)
export function delOrder(id) {
  return request({
    url: '/business/order/' + id,
    method: 'delete'
  })
}
// 删除订单 - (物理删除)
export function delOrderReal(id) {
  return request({
    url: '/business/order/real/' + id,
    method: 'delete'
  })
}
