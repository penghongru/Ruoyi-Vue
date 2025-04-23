import request from '@/utils/request'

// 查询碳排放配置列表
export function listCarbon_emission(query) {
  return request({
    url: '/basic/carbon_emission/list',
    method: 'get',
    params: query
  })
}

// 查询碳排放配置详细
export function getCarbon_emission(id) {
  return request({
    url: '/basic/carbon_emission/' + id,
    method: 'get'
  })
}

// 新增碳排放配置
export function addCarbon_emission(data) {
  return request({
    url: '/basic/carbon_emission',
    method: 'post',
    data: data
  })
}

// 批量新增碳排放配置
export function addCarbon_emissionBatch(data) {
  return request({
    url: '/basic/carbon_emission/batch',
    method: 'post',
    data: data
  })
}

// 修改碳排放配置
export function updateCarbon_emission(data) {
  return request({
    url: '/basic/carbon_emission',
    method: 'put',
    data: data
  })
}

// 批量修改碳排放配置
export function updateCarbon_emissionBatch(data) {
  return request({
    url: '/basic/carbon_emission/batch',
    method: 'put',
    data: data
  })
}

// 删除碳排放配置
export function delCarbon_emission(id) {
  return request({
    url: '/basic/carbon_emission/' + id,
    method: 'delete'
  })
}
