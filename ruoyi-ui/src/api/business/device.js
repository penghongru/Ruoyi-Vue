import request from '@/utils/request'

// 查询设备管理列表
export function listDevice(query) {
  return request({
    url: '/business/device/list',
    method: 'get',
    params: query
  })
}

// 查询设备监控列表
export function listMonitorDevice(query) {
  return request({
    url: '/business/device/monitor/list',
    method: 'get',
    params: query
  })
}

// 查询设备管理详细
export function getDeviceRealtime(id) {
  return request({
    url: '/business/device_data/realtime/' + id,
    method: 'get'
  })
}

// /realtime/read/{gatewayCode}
export function getDeviceRealtimeByGatewayCode(gatewayCode) {
  return request({
    url: '/business/device/realtime/read/' + gatewayCode,
    method: 'get'
  })
}

export function getDeviceHistory(id) {
  return request({
    url: '/business/device_data/total/history/' + id,
    method: 'get'
  })
}

export function getDeviceHistoryByPropertyId(deviceId, propertyId, query) {
  return request({
    url: '/business/device_data/history/' + deviceId + '/' + propertyId,
    method: 'get',
    params: query
  })
}

// 查询设备管理详细
export function getDevice(id) {
  return request({
    url: '/business/device/' + id,
    method: 'get'
  })
}

// 新增设备管理
export function addDevice(data) {
  return request({
    url: '/business/device',
    method: 'post',
    data: data
  })
}

// 批量新增设备管理
export function addDeviceBatch(data) {
  return request({
    url: '/business/device/batch',
    method: 'post',
    data: data
  })
}

// 修改设备管理
export function updateDevice(data) {
  return request({
    url: '/business/device',
    method: 'put',
    data: data
  })
}

// 批量修改设备管理
export function updateDeviceBatch(data) {
  return request({
    url: '/business/device/batch',
    method: 'put',
    data: data
  })
}

// 删除设备管理
export function delDevice(id) {
  return request({
    url: '/business/device/' + id,
    method: 'delete'
  })
}
