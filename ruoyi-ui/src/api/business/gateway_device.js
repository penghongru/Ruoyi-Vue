import request from '@/utils/request'

// 查询网关设备列表
export function listGateway_device(query) {
  return request({
    url: '/business/gateway_device/list',
    method: 'get',
    params: query
  })
}

// 查询网关设备详细
export function getGateway_device(id) {
  return request({
    url: '/business/gateway_device/' + id,
    method: 'get'
  })
}

// 新增网关设备
export function addGateway_device(data) {
  return request({
    url: '/business/gateway_device',
    method: 'post',
    data: data
  })
}

// 批量新增网关设备
export function addGateway_deviceBatch(data) {
  return request({
    url: '/business/gateway_device/batch',
    method: 'post',
    data: data
  })
}

// 修改网关设备
export function updateGateway_device(data) {
  return request({
    url: '/business/gateway_device',
    method: 'put',
    data: data
  })
}

// 批量修改网关设备
export function updateGateway_deviceBatch(data) {
  return request({
    url: '/business/gateway_device/batch',
    method: 'put',
    data: data
  })
}

// 删除网关设备
export function delGateway_device(id) {
  return request({
    url: '/business/gateway_device/' + id,
    method: 'delete'
  })
}
