import request from '@/utils/request'

// 查询设备报警记录列表
export function listAlert(query) {
  return request({
    url: '/device/alert/list',
    method: 'get',
    params: query
  })
}

// 查询设备报警记录详细
export function getAlert(id) {
  return request({
    url: '/device/alert/' + id,
    method: 'get'
  })
}

// 新增设备报警记录
export function addAlert(data) {
  return request({
    url: '/device/alert',
    method: 'post',
    data: data
  })
}

// 批量新增设备报警记录
export function addAlertBatch(data) {
  return request({
    url: '/device/alert/batch',
    method: 'post',
    data: data
  })
}

// 修改设备报警记录
export function updateAlert(data) {
  return request({
    url: '/device/alert',
    method: 'put',
    data: data
  })
}

// 批量修改设备报警记录
export function updateAlertBatch(data) {
  return request({
    url: '/device/alert/batch',
    method: 'put',
    data: data
  })
}

// 删除设备报警记录
export function delAlert(id) {
  return request({
    url: '/device/alert/' + id,
    method: 'delete'
  })
}

// 删除设备报警记录
export function sendCommand(id, command) {
  return request({
    url: '/test/user/sendCommand/' + id + '/' + command,
    method: 'GET'
  })
}
