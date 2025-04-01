import request from '@/utils/request'

// 检查出货单编码是否重复
export function checkShipping_orderCodeUnique(code) {
  return request({
    url: '/shipping/shipping_order/code/check/' + code,
    method: 'get'
  })
}

// 查询出货单列表
export function listShipping_order(query) {
  return request({
    url: '/shipping/shipping_order/list',
    method: 'get',
    params: query
  })
}

// 查询出货单列表 - 包含子表数据
export function listShipping_orderWrapper(query) {
  return request({
    url: '/shipping/shipping_order/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询出货单详细
export function getShipping_order(id) {
  return request({
    url: '/shipping/shipping_order/' + id,
    method: 'get'
  })
}

// 新增出货单
export function addShipping_order(data) {
  return request({
    url: '/shipping/shipping_order',
    method: 'post',
    data: data
  })
}

// 批量新增出货单
export function addShipping_orderBatch(data) {
  return request({
    url: '/shipping/shipping_order/batch',
    method: 'post',
    data: data
  })
}

// 修改出货单
export function updateShipping_order(data) {
  return request({
    url: '/shipping/shipping_order',
    method: 'put',
    data: data
  })
}

// 修改出货单 - 不包含子表
export function updateShipping_orderOrigin(data) {
  return request({
    url: '/shipping/shipping_order/origin',
    method: 'put',
    data: data
  })
}

// 批量修改出货单
export function updateShipping_orderBatch(data) {
  return request({
    url: '/shipping/shipping_order/batch',
    method: 'put',
    data: data
  })
}

// 删除出货单 - (逻辑删除)
export function delShipping_order(id) {
  return request({
    url: '/shipping/shipping_order/' + id,
    method: 'delete'
  })
}

// 删除出货单 - (物理删除)
export function delShipping_orderReal(id) {
  return request({
    url: '/shipping/shipping_order/real/' + id,
    method: 'delete'
  })
}

// 根据出货单创建送货单
export function createDeliveryOrderFromShippingOrder(id) {
  return request({
    url: '/shipping/delivery_order/createFromShippingOrder/' + id,
    method: 'post'
  })
}

// 取消出货单
export function cancelShippingOrder(id) {
  return request({
    url: '/shipping/shipping_order/cancel/' + id,
    method: 'get'
  })
}
