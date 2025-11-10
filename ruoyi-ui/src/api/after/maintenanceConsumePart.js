import request from '@/utils/request'

// 查询维保耗材配件明细列表
export function listMaintenanceConsumePart(query) {
  return request({
    url: '/after/maintenance_consume_part/list',
    method: 'get',
    params: query
  })
}

// 根据维保耗材ID查询配件明细列表
export function listByMaintenanceConsumeId(maintenanceConsumeId) {
  return request({
    url: '/after/maintenance_consume_part/listByMaintenanceConsumeId/' + maintenanceConsumeId,
    method: 'get'
  })
}

// 根据设备ID获取可选产品配件列表
export function getAvailablePartsByDeviceId(deviceId) {
  return request({
    url: '/after/maintenance_consume_part/available-parts/' + deviceId,
    method: 'get'
  })
}

// 查询维保耗材配件明细详细
export function getMaintenanceConsumePart(id) {
  return request({
    url: '/after/maintenance_consume_part/' + id,
    method: 'get'
  })
}

// 新增维保耗材配件明细
export function addMaintenanceConsumePart(data) {
  return request({
    url: '/after/maintenance_consume_part',
    method: 'post',
    data: data
  })
}

// 批量新增维保耗材配件明细
export function addMaintenanceConsumePartBatch(data) {
  return request({
    url: '/after/maintenance_consume_part/batch',
    method: 'post',
    data: data
  })
}

// 修改维保耗材配件明细
export function updateMaintenanceConsumePart(data) {
  return request({
    url: '/after/maintenance_consume_part',
    method: 'put',
    data: data
  })
}

// 批量修改维保耗材配件明细
export function updateMaintenanceConsumePartBatch(data) {
  return request({
    url: '/after/maintenance_consume_part/batch',
    method: 'put',
    data: data
  })
}

// 删除维保耗材配件明细
export function delMaintenanceConsumePart(id) {
  return request({
    url: '/after/maintenance_consume_part/' + id,
    method: 'delete'
  })
}

// 根据维保耗材ID删除所有配件明细
export function delByMaintenanceConsumeId(maintenanceConsumeId) {
  return request({
    url: '/after/maintenance_consume_part/byMaintenanceConsumeId/' + maintenanceConsumeId,
    method: 'delete'
  })
}

