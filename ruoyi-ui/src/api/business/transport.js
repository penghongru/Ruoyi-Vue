import request from '@/utils/request'

// 查询运输列表
export function listTransport(query) {
  return request({
    url: '/business/transport/list',
    method: 'get',
    params: query
  })
}

// 查询运输详细
export function getTransport(transportId) {
  return request({
    url: '/business/transport/' + transportId,
    method: 'get'
  })
}

// 新增运输
export function addTransport(data) {
  return request({
    url: '/business/transport',
    method: 'post',
    data: data
  })
}

// 批量新增运输
export function addTransportBatch(data) {
  return request({
    url: '/business/transport/batch',
    method: 'post',
    data: data
  })
}

// 修改运输
export function updateTransport(data) {
  return request({
    url: '/business/transport',
    method: 'put',
    data: data
  })
}

// 批量修改运输
export function updateTransportBatch(data) {
  return request({
    url: '/business/transport/batch',
    method: 'put',
    data: data
  })
}

// 删除运输
export function delTransport(transportId) {
  return request({
    url: '/business/transport/' + transportId,
    method: 'delete'
  })
}

//获取运输费用模版
export function getTransportTemplate() {
  return request({
    url: '/business/transport/feeInfo/template',
    method: 'get',
  })
}
