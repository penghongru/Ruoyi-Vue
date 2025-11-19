import request from '@/utils/request'

// 查询采购单列表
export function listPurchase(query) {
  return request({
    url: '/order/purchase/list',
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

// 批量修改采购单
export function updatePurchaseBatch(data) {
  return request({
    url: '/order/purchase/batch',
    method: 'put',
    data: data
  })
}

// 删除采购单
export function delPurchase(id) {
  return request({
    url: '/order/purchase/' + id,
    method: 'delete'
  })
}

// 删除订单
export function importPurchase(filePath) {
  return request({
    url: '/order/purchase/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}

// 删除订单
export function importProductPurchase(filePath) {
  return request({
    url: '/order/purchase/product/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}

// 清空采购单待入库
export function clearPurchasePreIn(purchaseId) {
  return request({
    url: '/order/purchase/clear/pre/in/' + purchaseId,
    method: 'post'
  })
}

// 完成采购单
export function completePurchase(id) {
  return request({
    url: '/order/purchase/complete/' + id,
    method: 'put'
  })
}

// 取消完成采购单
export function uncompletePurchase(id) {
  return request({
    url: '/order/purchase/uncomplete/' + id,
    method: 'put'
  })
}

// 根据采购单统计条件查询采购单列表
export function listPurchaseByStatisticsCondition(data) {
  return request({
    url: '/order/purchase/listByStatisticsCondition',
    method: 'post',
    data: data
  })
}

// 根据采购单分析条件查询采购单列表
export function listPurchaseByAnalyzeCondition(data) {
  return request({
    url: '/order/purchase/listByAnalyzeCondition',
    method: 'post',
    data: data
  })
}
