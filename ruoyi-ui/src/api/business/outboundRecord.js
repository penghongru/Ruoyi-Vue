import request from '@/utils/request'

// 查询平台配置列表
export function listOutboundRecord(query) {
  return request({
    url: '/business/outbound_record/list',
    method: 'get',
    params: query
  })
}

// 查询平台配置详细
export function getOutboundRecord(id) {
  return request({
    url: '/business/outbound_record/' + id,
    method: 'get'
  })
}

// 新增平台配置
export function addOutboundRecord(data) {
  return request({
    url: '/business/outbound_record',
    method: 'post',
    data: data
  })
}

// 批量新增平台配置
export function addOutboundRecordBatch(data) {
  return request({
    url: '/business/outbound_record/batch',
    method: 'post',
    data: data
  })
}

// 修改平台配置
export function updateOutboundRecord(data) {
  return request({
    url: '/business/outbound_record',
    method: 'put',
    data: data
  })
}

// 批量修改平台配置
export function updateOutboundRecordBatch(data) {
  return request({
    url: '/business/outbound_record/batch',
    method: 'put',
    data: data
  })
}

// 删除平台配置
export function delOutboundRecord(id) {
  return request({
    url: '/business/outbound_record/' + id,
    method: 'delete'
  })
}
