import request from '@/utils/request'

// 查询硬件管理列表
export function listHardware(query) {
  return request({
    url: '/business/hardware/list',
    method: 'get',
    params: query
  })
}

// 查询硬件管理详细
export function getHardware(id) {
  return request({
    url: '/business/hardware/' + id,
    method: 'get'
  })
}

// 新增硬件管理
export function addHardware(data) {
  return request({
    url: '/business/hardware',
    method: 'post',
    data: data
  })
}

// 批量新增硬件管理
export function addHardwareBatch(data) {
  return request({
    url: '/business/hardware/batch',
    method: 'post',
    data: data
  })
}

// 修改硬件管理
export function updateHardware(data) {
  return request({
    url: '/business/hardware',
    method: 'put',
    data: data
  })
}

// 批量修改硬件管理
export function updateHardwareBatch(data) {
  return request({
    url: '/business/hardware/batch',
    method: 'put',
    data: data
  })
}

// 删除硬件管理
export function delHardware(id) {
  return request({
    url: '/business/hardware/' + id,
    method: 'delete'
  })
}
