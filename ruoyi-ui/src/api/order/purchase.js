import request from '@/utils/request'

// 采购完成
export function finishPurchase(id) {
  return request({
    url: '/order/purchase/finish/' + id,
    method: 'get'
  })
}

// 驳回采购
export function rejectPurchase(id) {
  return request({
    url: '/order/purchase/reject/' + id,
    method: 'get'
  })
}

// 同意采购
export function agreePurchase(id) {
  return request({
    url: '/order/purchase/agree/' + id,
    method: 'get'
  })
}

// 制单完成
export function billFinish(id) {
  return request({
    url: '/order/purchase/bill/finish/' + id,
    method: 'get'
  })
}
// 检查采购单编码是否重复
export function checkPurchaseCodeUnique(code) {
  return request({
    url: '/order/purchase/code/check/' + code,
    method: 'get'
  })
}

// 查询采购单列表
export function listPurchase(query) {
  return request({
    url: '/order/purchase/list',
    method: 'get',
    params: query
  })
}

// 查询采购单列表 - 包含子表数据
export function listPurchaseWrapper(query) {
  return request({
    url: '/order/purchase/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询采购单详细
export function getPurchase(id) {
  return request({
    url: '/order/purchase/' + id,
    method: 'get'
  })
}

// 新增采购单
export function addPurchase(data) {
  return request({
    url: '/order/purchase',
    method: 'post',
    data: data
  })
}

// 批量新增采购单
export function addPurchaseBatch(data) {
  return request({
    url: '/order/purchase/batch',
    method: 'post',
    data: data
  })
}

// 修改采购单
export function updatePurchase(data) {
  return request({
    url: '/order/purchase',
    method: 'put',
    data: data
  })
}

// 修改采购单 - 不包含子表
export function updatePurchaseOrigin(data) {
  return request({
    url: '/order/purchase/origin',
    method: 'put',
    data: data
  })
}

// 批量修改采购单
export function updatePurchaseBatch(data) {
  return request({
    url: '/order/purchase/batch',
    method: 'put',
    data: data
  })
}

// 删除采购单 - (逻辑删除)
export function delPurchase(id) {
  return request({
    url: '/order/purchase/' + id,
    method: 'delete'
  })
}

// 删除采购单 - (物理删除)
export function delPurchaseReal(id) {
  return request({
    url: '/order/purchase/real/' + id,
    method: 'delete'
  })
}
