import request from '@/utils/request'

// 查询网关管理列表
export function listGateway(query) {
  return request({
    url: '/business/gateway/list',
    method: 'get',
    params: query
  })
}

// 查询网关管理详细
export function getGateway(id) {
  return request({
    url: '/business/gateway/' + id,
    method: 'get'
  })
}

// 新增网关管理
export function addGateway(data) {
  return request({
    url: '/business/gateway',
    method: 'post',
    data: data
  })
}

// 批量新增网关管理
export function addGatewayBatch(data) {
  return request({
    url: '/business/gateway/batch',
    method: 'post',
    data: data
  })
}

// 修改网关管理
export function updateGateway(data) {
  return request({
    url: '/business/gateway',
    method: 'put',
    data: data
  })
}

// 批量修改网关管理
export function updateGatewayBatch(data) {
  return request({
    url: '/business/gateway/batch',
    method: 'put',
    data: data
  })
}

// 删除网关管理
export function delGateway(id) {
  return request({
    url: '/business/gateway/' + id,
    method: 'delete'
  })
}

// 根据网关编码获取设备列表
export function getGatewayDevices(gatewayCode) {
  return request({
    url: '/business/gateway/devices/code/' + gatewayCode,
    method: 'get'
  })
}
