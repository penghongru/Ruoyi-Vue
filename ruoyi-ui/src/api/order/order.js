import request from '@/utils/request'

// 检查订单管理编码是否重复
export function checkOrderCodeUnique(code) {
  return request({
    url: '/order/order/code/check/' + code,
    method: 'get'
  })
}

// 查询订单管理列表
export function listOrder(query) {
  return request({
    url: '/order/order/list',
    method: 'get',
    params: query
  })
}

// 查询订单管理列表 - 包含子表数据
export function listOrderWrapper(query) {
  return request({
    url: '/order/order/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询订单管理详细
export function getOrder(id) {
  return request({
    url: '/order/order/' + id,
    method: 'get'
  })
}

// 新增订单管理
export function addOrder(data) {
  return request({
    url: '/order/order',
    method: 'post',
    data: data
  })
}

// 批量新增订单管理
export function addOrderBatch(data) {
  return request({
    url: '/order/order/batch',
    method: 'post',
    data: data
  })
}

// 修改订单管理
export function updateOrder(data) {
  return request({
    url: '/order/order',
    method: 'put',
    data: data
  })
}

// 修改订单管理 - 不包含子表
export function updateOrderOrigin(data) {
  return request({
    url: '/order/order/origin',
    method: 'put',
    data: data
  })
}

// 批量修改订单管理
export function updateOrderBatch(data) {
  return request({
    url: '/order/order/batch',
    method: 'put',
    data: data
  })
}

// 删除订单管理 - (逻辑删除)
export function delOrder(id) {
  return request({
    url: '/order/order/' + id,
    method: 'delete'
  })
}

// 删除订单管理 - (物理删除)
export function delOrderReal(id) {
  return request({
    url: '/order/order/real/' + id,
    method: 'delete'
  })
}
