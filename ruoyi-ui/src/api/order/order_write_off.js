import request from '@/utils/request'

// 查询订单冲销列表
export function listOrder_write_off(query) {
  return request({
    url: '/order/order_write_off/list',
    method: 'get',
    params: query
  })
}

// 查询订单冲销详细
export function getOrder_write_off(id) {
  return request({
    url: '/order/order_write_off/' + id,
    method: 'get'
  })
}

// 新增订单冲销
export function addOrder_write_off(data) {
  return request({
    url: '/order/order_write_off',
    method: 'post',
    data: data
  })
}

// 批量新增订单冲销
export function addOrder_write_offBatch(data) {
  return request({
    url: '/order/order_write_off/batch',
    method: 'post',
    data: data
  })
}

// 修改订单冲销
export function updateOrder_write_off(data) {
  return request({
    url: '/order/order_write_off',
    method: 'put',
    data: data
  })
}

// 批量修改订单冲销
export function updateOrder_write_offBatch(data) {
  return request({
    url: '/order/order_write_off/batch',
    method: 'put',
    data: data
  })
}

// 删除订单冲销
export function delOrder_write_off(id) {
  return request({
    url: '/order/order_write_off/' + id,
    method: 'delete'
  })
}
