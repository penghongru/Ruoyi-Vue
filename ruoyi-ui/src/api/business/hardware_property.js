import request from '@/utils/request'

// 查询硬件属性列表
export function listHardware_property(query) {
  return request({
    url: '/business/hardware_property/list',
    method: 'get',
    params: query
  })
}

// 查询硬件属性详细
export function getHardware_property(id) {
  return request({
    url: '/business/hardware_property/' + id,
    method: 'get'
  })
}

// 新增硬件属性
export function addHardware_property(data) {
  return request({
    url: '/business/hardware_property',
    method: 'post',
    data: data
  })
}

// 批量新增硬件属性
export function addHardware_propertyBatch(data) {
  return request({
    url: '/business/hardware_property/batch',
    method: 'post',
    data: data
  })
}

// 修改硬件属性
export function updateHardware_property(data) {
  return request({
    url: '/business/hardware_property',
    method: 'put',
    data: data
  })
}

// 批量修改硬件属性
export function updateHardware_propertyBatch(data) {
  return request({
    url: '/business/hardware_property/batch',
    method: 'put',
    data: data
  })
}

// 删除硬件属性
export function delHardware_property(id) {
  return request({
    url: '/business/hardware_property/' + id,
    method: 'delete'
  })
}
