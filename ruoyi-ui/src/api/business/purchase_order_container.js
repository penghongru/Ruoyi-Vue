import request from '@/utils/request'

// 查询采购订单集装箱列表
export function listPurchase_order_container(query) {
  return request({
    url: '/business/purchase_order_container/list',
    method: 'get',
    params: query
  })
}

// 查询采购订单集装箱详细
export function getPurchase_order_container(id) {
  return request({
    url: '/business/purchase_order_container/' + id,
    method: 'get'
  })
}

// 新增采购订单集装箱
export function addPurchase_order_container(data) {
  return request({
    url: '/business/purchase_order_container',
    method: 'post',
    data: data
  })
}

// 批量新增采购订单集装箱
export function addPurchase_order_containerBatch(data) {
  return request({
    url: '/business/purchase_order_container/batch',
    method: 'post',
    data: data
  })
}

// 修改采购订单集装箱
export function updatePurchase_order_container(data) {
  return request({
    url: '/business/purchase_order_container',
    method: 'put',
    data: data
  })
}

// 批量修改采购订单集装箱
export function updatePurchase_order_containerBatch(data) {
  return request({
    url: '/business/purchase_order_container/batch',
    method: 'put',
    data: data
  })
}

// 删除采购订单集装箱
export function delPurchase_order_container(id) {
  return request({
    url: '/business/purchase_order_container/' + id,
    method: 'delete'
  })
}
