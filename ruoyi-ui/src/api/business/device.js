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

export function getDeviceHistory(id, params) {
  return request({
    url: '/business/device_data/total/history/' + id,
    method: 'get',
    params: params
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

// 获取当前用户归属下的员工列表
export function getEmployeeList() {
  return request({
    url: '/business/device/employees',
    method: 'get'
  })
}

// 获取指定部门下的员工列表（业务专用，无数据权限过滤）
export function getEmployeeListByDept(deptId) {
  return request({
    url: '/business/device/employees/dept/' + deptId,
    method: 'get'
  })
}

// 获取指定客户下的员工列表（业务专用，无数据权限过滤）
export function getEmployeeListByCustomer(customerId) {
  return request({
    url: '/business/device/employees/customer/' + customerId,
    method: 'get'
  })
}

// 获取设备的授权用户列表
export function getDeviceAuthorizedUsers(deviceId) {
  return request({
    url: '/business/device/authorization/users/' + deviceId,
    method: 'get'
  })
}

// 设备授权
export function grantDeviceAuthorization(userId, deviceId) {
  return request({
    url: '/business/device/grant/authorization/' + userId + '/' + deviceId,
    method: 'post'
  })
}

// 取消设备授权
export function cancelDeviceAuthorization(userId, deviceId) {
  return request({
    url: '/business/device/cancel/authorization/' + userId + '/' + deviceId,
    method: 'post'
  })
}

// 批量设备授权
export function batchGrantDeviceAuthorization(userId, deviceIds) {
  return request({
    url: '/business/device/batch/grant/authorization',
    method: 'post',
    data: {
      userId: userId,
      deviceIds: deviceIds
    }
  })
}

// 批量取消设备授权
export function batchCancelDeviceAuthorization(userId, deviceIds) {
  return request({
    url: '/business/device/batch/cancel/authorization',
    method: 'post',
    data: {
      userId: userId,
      deviceIds: deviceIds
    }
  })
}

// GET ​/dev-api​/business​/device​/run​/start​/{deviceId} 设备启动
export function startDevice(deviceId) {
  return request({
    url: '/business/device/run/start/' + deviceId,
    method: 'get'
  })
}

// GET ​/dev-api​/business​/device​/run​/stop​/{deviceId} 设备停止
export function stopDevice(deviceId) {
  return request({
    url: '/business/device/run/stop/' + deviceId,
    method: 'get'
  })
}

// GET /dev-api/business/device/run/status/{deviceId} 读取设备启停状态
export function getDeviceRunStatus(deviceId) {
  return request({
    url: '/business/device/run/status/' + deviceId,
    method: 'get'
  })
}

export function getDeviceProduct(deviceId) {
  return request({
    url: '/business/device/product/' + deviceId,
    method: 'get'
  })
}

// ​/dev-api​/business​/device​/property​/set​/{deviceId}​/{propertyId}​/{value} 设置参数值
export function setDeviceProperty(deviceId, propertyId, value) {
  return request({
    url: '/business/device/property/set/' + deviceId + '/' + propertyId + '/' + value,
    method: 'post'
  })
}
