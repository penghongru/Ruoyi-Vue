import request from '@/utils/request'

// 检查出货单明细编码是否重复
export function checkShipping_order_itemCodeUnique(code) {
  return request({
    url: '/shipping/shipping_order_item/code/check/' + code,
    method: 'get'
  })
}

// 查询出货单明细列表
export function listShipping_order_item(query) {
  return request({
    url: '/shipping/shipping_order_item/list',
    method: 'get',
    params: query
  })
}

// 查询出货单明细列表 - 包含子表数据
export function listShipping_order_itemWrapper(query) {
  return request({
    url: '/shipping/shipping_order_item/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询出货单明细详细
export function getShipping_order_item(id) {
  return request({
    url: '/shipping/shipping_order_item/' + id,
    method: 'get'
  })
}

// 新增出货单明细
export function addShipping_order_item(data) {
  return request({
    url: '/shipping/shipping_order_item',
    method: 'post',
    data: data
  })
}

// 批量新增出货单明细
export function addShipping_order_itemBatch(data) {
  return request({
    url: '/shipping/shipping_order_item/batch',
    method: 'post',
    data: data
  })
}

// 修改出货单明细
export function updateShipping_order_item(data) {
  return request({
    url: '/shipping/shipping_order_item',
    method: 'put',
    data: data
  })
}

// 修改出货单明细 - 不包含子表
export function updateShipping_order_itemOrigin(data) {
  return request({
    url: '/shipping/shipping_order_item/origin',
    method: 'put',
    data: data
  })
}

// 批量修改出货单明细
export function updateShipping_order_itemBatch(data) {
  return request({
    url: '/shipping/shipping_order_item/batch',
    method: 'put',
    data: data
  })
}

// 删除出货单明细 - (逻辑删除)
export function delShipping_order_item(id) {
  return request({
    url: '/shipping/shipping_order_item/' + id,
    method: 'delete'
  })
}

// 删除出货单明细 - (物理删除)
export function delShipping_order_itemReal(id) {
  return request({
    url: '/shipping/shipping_order_item/real/' + id,
    method: 'delete'
  })
}
