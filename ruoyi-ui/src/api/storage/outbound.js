import request from '@/utils/request'

// 查询出库列表
export function listOutbound(query) {
  return request({
    url: '/storage/outbound/list',
    method: 'get',
    params: query
  })
}

// 查询出库详细
export function getOutbound(id) {
  return request({
    url: '/storage/outbound/' + id,
    method: 'get'
  })
}

// 新增出库
export function addOutbound(data) {
  return request({
    url: '/storage/outbound',
    method: 'post',
    data: data
  })
}

// 批量新增出库
export function addOutboundBatch(data) {
  return request({
    url: '/storage/outbound/batch',
    method: 'post',
    data: data
  })
}

// 修改出库
export function updateOutbound(data) {
  return request({
    url: '/storage/outbound',
    method: 'put',
    data: data
  })
}

// 批量修改出库
export function updateOutboundBatch(data) {
  return request({
    url: '/storage/outbound/batch',
    method: 'put',
    data: data
  })
}

// 删除出库
export function delOutbound(id) {
  return request({
    url: '/storage/outbound/' + id,
    method: 'delete'
  })
}

// 删除订单
export function importOutbound(filePath) {
  return request({
    url: '/storage/outbound/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}

// 删除订单
export function importProductOutbound(filePath) {
  return request({
    url: '/storage/outbound/product/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}
