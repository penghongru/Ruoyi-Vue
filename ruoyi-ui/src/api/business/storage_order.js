import request from '@/utils/request'

// 查询入库单列表
export function listStorage_order(query) {
  return request({
    url: '/business/storage_order/list',
    method: 'get',
    params: query
  })
}

// 查询入库单详细
export function getStorage_order(storageOrderId) {
  return request({
    url: '/business/storage_order/' + storageOrderId,
    method: 'get'
  })
}

export function getRecommended(data) {

  return request({
    url: '/business/outbound_order/suggest/storage/' + data.companyId + '/' + data.suggestType + '/' + data.productId + '/' + data.productTotal,
    method: 'get'
  })
}

// 新增入库单
export function addStorage_order(data) {
  return request({
    url: '/business/storage_order',
    method: 'post',
    data: data
  })
}

// 批量新增入库单
export function addStorage_orderBatch(data) {
  return request({
    url: '/business/storage_order/batch',
    method: 'post',
    data: data
  })
}

// 修改入库单
export function updateStorage_order(data) {
  return request({
    url: '/business/storage_order',
    method: 'put',
    data: data
  })
}

// 批量修改入库单
export function updateStorage_orderBatch(data) {
  return request({
    url: '/business/storage_order/batch',
    method: 'put',
    data: data
  })
}

// 删除入库单
export function delStorage_order(storageOrderId) {
  return request({
    url: '/business/storage_order/' + storageOrderId,
    method: 'delete'
  })
}

//获取入库单费用模版
export function getStorageOrderTemplate() {
  return request({
    url: '/business/storage_order/feeInfo/template',
    method: 'get',
  })
}
