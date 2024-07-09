import request from '@/utils/request'

// 查询采购冲销列表
export function listPurchase_write_off(query) {
  return request({
    url: '/order/purchase_write_off/list',
    method: 'get',
    params: query
  })
}

// 查询采购冲销详细
export function getPurchase_write_off(id) {
  return request({
    url: '/order/purchase_write_off/' + id,
    method: 'get'
  })
}

// 新增采购冲销
export function addPurchase_write_off(data) {
  return request({
    url: '/order/purchase_write_off',
    method: 'post',
    data: data
  })
}

// 批量新增采购冲销
export function addPurchase_write_offBatch(data) {
  return request({
    url: '/order/purchase_write_off/batch',
    method: 'post',
    data: data
  })
}

// 修改采购冲销
export function updatePurchase_write_off(data) {
  return request({
    url: '/order/purchase_write_off',
    method: 'put',
    data: data
  })
}

// 批量修改采购冲销
export function updatePurchase_write_offBatch(data) {
  return request({
    url: '/order/purchase_write_off/batch',
    method: 'put',
    data: data
  })
}

// 删除采购冲销
export function delPurchase_write_off(id) {
  return request({
    url: '/order/purchase_write_off/' + id,
    method: 'delete'
  })
}
