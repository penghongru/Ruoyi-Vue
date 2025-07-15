import request from '@/utils/request'

// 查询配货列表
export function indexStatistics() {
  return request({
    url: '/index/statistics',
    method: 'get',
  })
}

// 分页查询库存统计
export function stockStatistics(query) {
  return request({
    url: '/index/stock/statistics',
    method: 'post',
    data: query
  })
}

// 查询业务统计数据
export function businessStatistics(query) {
  return request({
    url: '/index/business/statistics',
    method: 'post',
    data: query || {}
  })
}

// 查询配货列表
export function orderStatistics(query) {
  return request({
    url: '/index/order/statistics',
    method: 'post',
    data: query
  })
}

// 查询配货列表
export function purchaseStatistics(query) {
  return request({
    url: '/index/purchase/statistics',
    method: 'post',
    data: query
  })
}

// 查询配货列表
export function storageStatistics(query) {
  return request({
    url: '/index/storage/statistics',
    method: 'post',
    data: query
  })
}

// 查询配货列表
export function outboundStatistics(query) {
  return request({
    url: '/index/outbound/statistics',
    method: 'post',
    data: query
  })
}

// 查询配货列表
export function packingStatistics(query) {
  return request({
    url: '/index/packing/statistics',
    method: 'post',
    data: query
  })
}

// 查询配货列表
export function returnedStatistics(query) {
  return request({
    url: '/index/returned/statistics',
    method: 'post',
    data: query
  })
}

// 查询店铺待出库商品明细
export function storePendingOutbound(data) {
  return request({
    url: '/index/store/pending-outbound',
    method: 'post',
    data: data
  })
}

// 查询供应商待入库商品明细
export function supplierPendingInbound(data) {
  return request({
    url: '/index/supplier/pending-inbound',
    method: 'post',
    data: data
  })
}

// 查询配货列表
export function orderAnalyze(query) {
  return request({
    url: '/index/order/analyze',
    method: 'post',
    data: query
  })
}

// 查询配货列表
export function purchaseAnalyze(query) {
  return request({
    url: '/index/purchase/analyze',
    method: 'post',
    data: query
  })
}

// 查询配货列表
export function distributionStatistic(query) {
  return request({
    url: '/index/distribution/statistics',
    method: 'post',
    data: query
  })
}
