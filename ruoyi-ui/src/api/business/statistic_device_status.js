import request from '@/utils/request'

// 查询设备状态统计报表列表
export function listStatistic_device_status(query) {
  return request({
    url: '/business/statistic_device_status/list',
    method: 'get',
    params: query
  })
}

// 查询设备状态统计报表详细
export function getStatistic_device_status(id) {
  return request({
    url: '/business/statistic_device_status/' + id,
    method: 'get'
  })
}

// 新增设备状态统计报表
export function addStatistic_device_status(data) {
  return request({
    url: '/business/statistic_device_status',
    method: 'post',
    data: data
  })
}

// 批量新增设备状态统计报表
export function addStatistic_device_statusBatch(data) {
  return request({
    url: '/business/statistic_device_status/batch',
    method: 'post',
    data: data
  })
}

// 修改设备状态统计报表
export function updateStatistic_device_status(data) {
  return request({
    url: '/business/statistic_device_status',
    method: 'put',
    data: data
  })
}

// 批量修改设备状态统计报表
export function updateStatistic_device_statusBatch(data) {
  return request({
    url: '/business/statistic_device_status/batch',
    method: 'put',
    data: data
  })
}

// 删除设备状态统计报表
export function delStatistic_device_status(id) {
  return request({
    url: '/business/statistic_device_status/' + id,
    method: 'delete'
  })
}
