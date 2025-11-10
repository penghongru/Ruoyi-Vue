import request from '@/utils/request'

// 查询维保耗材列表
export function listMaintenance_consume(query) {
  return request({
    url: '/after/maintenance_consume/list',
    method: 'get',
    params: query
  })
}

// 根据设备ID获取可选产品配件列表
export function getAvailablePartsByDeviceId(deviceId) {
  return request({
    url: '/after/maintenance_consume/available-parts/' + deviceId,
    method: 'get'
  })
}

// 查询维保耗材详细
export function getMaintenance_consume(id) {
  return request({
    url: '/after/maintenance_consume/' + id,
    method: 'get'
  })
}

// 新增维保耗材
export function addMaintenance_consume(data) {
  return request({
    url: '/after/maintenance_consume',
    method: 'post',
    data: data
  })
}

// 批量新增维保耗材
export function addMaintenance_consumeBatch(data) {
  return request({
    url: '/after/maintenance_consume/batch',
    method: 'post',
    data: data
  })
}

// 修改维保耗材
export function updateMaintenance_consume(data) {
  return request({
    url: '/after/maintenance_consume',
    method: 'put',
    data: data
  })
}

// 批量修改维保耗材
export function updateMaintenance_consumeBatch(data) {
  return request({
    url: '/after/maintenance_consume/batch',
    method: 'put',
    data: data
  })
}

// 删除维保耗材
export function delMaintenance_consume(id) {
  return request({
    url: '/after/maintenance_consume/' + id,
    method: 'delete'
  })
}
