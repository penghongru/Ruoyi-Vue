import request from '@/utils/request'

// 检查送货单编码是否重复
export function checkDelivery_orderCodeUnique(code) {
  return request({
    url: '/shipping/delivery_order/code/check/' + code,
    method: 'get'
  })
}

// 查询送货单列表
export function listDelivery_order(query) {
  return request({
    url: '/shipping/delivery_order/list',
    method: 'get',
    params: query
  })
}

// 查询送货单列表 - 包含子表数据
export function listDelivery_orderWrapper(query) {
  return request({
    url: '/shipping/delivery_order/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询送货单详细
export function getDelivery_order(id) {
  return request({
    url: '/shipping/delivery_order/' + id,
    method: 'get'
  })
}

// 新增送货单
export function addDelivery_order(data) {
  return request({
    url: '/shipping/delivery_order',
    method: 'post',
    data: data
  })
}

// 批量新增送货单
export function addDelivery_orderBatch(data) {
  return request({
    url: '/shipping/delivery_order/batch',
    method: 'post',
    data: data
  })
}

// 修改送货单
export function updateDelivery_order(data) {
  return request({
    url: '/shipping/delivery_order',
    method: 'put',
    data: data
  })
}

// 修改送货单 - 不包含子表
export function updateDelivery_orderOrigin(data) {
  return request({
    url: '/shipping/delivery_order/origin',
    method: 'put',
    data: data
  })
}

// 批量修改送货单
export function updateDelivery_orderBatch(data) {
  return request({
    url: '/shipping/delivery_order/batch',
    method: 'put',
    data: data
  })
}

// 删除送货单 - (逻辑删除)
export function delDelivery_order(id) {
  return request({
    url: '/shipping/delivery_order/' + id,
    method: 'delete'
  })
}

// 删除送货单 - (物理删除)
export function delDelivery_orderReal(id) {
  return request({
    url: '/shipping/delivery_order/real/' + id,
    method: 'delete'
  })
}

// 取消送货单
export function cancelDeliveryOrder(id) {
  return request({
    url: '/shipping/delivery_order/cancel/' + id,
    method: 'get'
  })
}

// 确认送货单送达
export function confirmDelivery(id) {
  return request({
    url: '/shipping/delivery_order/deliver/' + id,
    method: 'get'
  })
}
