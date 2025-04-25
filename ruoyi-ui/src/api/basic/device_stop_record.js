import request from '@/utils/request'

// 查询设备停机记录列表
export function listDevice_stop_record(query) {
  return request({
    url: '/basic/device_stop_record/list',
    method: 'get',
    params: query
  })
}

// 查询设备停机记录详细
export function getDevice_stop_record(id) {
  return request({
    url: '/basic/device_stop_record/' + id,
    method: 'get'
  })
}

// 新增设备停机记录
export function addDevice_stop_record(data) {
  return request({
    url: '/basic/device_stop_record',
    method: 'post',
    data: data
  })
}

// 批量新增设备停机记录
export function addDevice_stop_recordBatch(data) {
  return request({
    url: '/basic/device_stop_record/batch',
    method: 'post',
    data: data
  })
}

// 修改设备停机记录
export function updateDevice_stop_record(data) {
  return request({
    url: '/basic/device_stop_record',
    method: 'put',
    data: data
  })
}

// 批量修改设备停机记录
export function updateDevice_stop_recordBatch(data) {
  return request({
    url: '/basic/device_stop_record/batch',
    method: 'put',
    data: data
  })
}

// 删除设备停机记录
export function delDevice_stop_record(id) {
  return request({
    url: '/basic/device_stop_record/' + id,
    method: 'delete'
  })
}
