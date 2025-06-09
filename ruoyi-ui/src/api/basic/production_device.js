import request from '@/utils/request'

// 查询生产设备列表
export function listProduction_device(query) {
  return request({
    url: '/basic/production_device/list',
    method: 'get',
    params: query
  })
}

// 查询生产设备详细
export function getProduction_device(id) {
  return request({
    url: '/basic/production_device/' + id,
    method: 'get'
  })
}

// 新增生产设备
export function addProduction_device(data) {
  return request({
    url: '/basic/production_device',
    method: 'post',
    data: data
  })
}

// 批量新增生产设备
export function addProduction_deviceBatch(data) {
  return request({
    url: '/basic/production_device/batch',
    method: 'post',
    data: data
  })
}

// 修改生产设备
export function updateProduction_device(data) {
  return request({
    url: '/basic/production_device',
    method: 'put',
    data: data
  })
}

// 批量修改生产设备
export function updateProduction_deviceBatch(data) {
  return request({
    url: '/basic/production_device/batch',
    method: 'put',
    data: data
  })
}

// 删除生产设备
export function delProduction_device(id) {
  return request({
    url: '/basic/production_device/' + id,
    method: 'delete'
  })
}
