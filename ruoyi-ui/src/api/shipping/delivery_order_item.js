import request from '@/utils/request'

// 检查送货单子编码是否重复
export function checkDelivery_order_itemCodeUnique(code) {
  return request({
    url: '/shipping/delivery_order_item/code/check/' + code,
    method: 'get'
  })
}

// 查询送货单子列表
export function listDelivery_order_item(query) {
  return request({
    url: '/shipping/delivery_order_item/list',
    method: 'get',
    params: query
  })
}

// 查询送货单子列表 - 包含子表数据
export function listDelivery_order_itemWrapper(query) {
  return request({
    url: '/shipping/delivery_order_item/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询送货单子详细
export function getDelivery_order_item(id) {
  return request({
    url: '/shipping/delivery_order_item/' + id,
    method: 'get'
  })
}

// 新增送货单子
export function addDelivery_order_item(data) {
  return request({
    url: '/shipping/delivery_order_item',
    method: 'post',
    data: data
  })
}

// 批量新增送货单子
export function addDelivery_order_itemBatch(data) {
  return request({
    url: '/shipping/delivery_order_item/batch',
    method: 'post',
    data: data
  })
}

// 修改送货单子
export function updateDelivery_order_item(data) {
  return request({
    url: '/shipping/delivery_order_item',
    method: 'put',
    data: data
  })
}

// 修改送货单子 - 不包含子表
export function updateDelivery_order_itemOrigin(data) {
  return request({
    url: '/shipping/delivery_order_item/origin',
    method: 'put',
    data: data
  })
}

// 批量修改送货单子
export function updateDelivery_order_itemBatch(data) {
  return request({
    url: '/shipping/delivery_order_item/batch',
    method: 'put',
    data: data
  })
}

// 删除送货单子 - (逻辑删除)
export function delDelivery_order_item(id) {
  return request({
    url: '/shipping/delivery_order_item/' + id,
    method: 'delete'
  })
}

// 删除送货单子 - (物理删除)
export function delDelivery_order_itemReal(id) {
  return request({
    url: '/shipping/delivery_order_item/real/' + id,
    method: 'delete'
  })
}
