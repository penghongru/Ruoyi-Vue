import request from '@/utils/request'

// 查询水耗列表
export function listWater_cost(query) {
  return request({
    url: '/basic/water_cost/list',
    method: 'get',
    params: query
  })
}

// 查询水耗详细
export function getWater_cost(id) {
  return request({
    url: '/basic/water_cost/' + id,
    method: 'get'
  })
}

// 新增水耗
export function addWater_cost(data) {
  return request({
    url: '/basic/water_cost',
    method: 'post',
    data: data
  })
}

// 批量新增水耗
export function addWater_costBatch(data) {
  return request({
    url: '/basic/water_cost/batch',
    method: 'post',
    data: data
  })
}

// 修改水耗
export function updateWater_cost(data) {
  return request({
    url: '/basic/water_cost',
    method: 'put',
    data: data
  })
}

// 批量修改水耗
export function updateWater_costBatch(data) {
  return request({
    url: '/basic/water_cost/batch',
    method: 'put',
    data: data
  })
}

// 删除水耗
export function delWater_cost(id) {
  return request({
    url: '/basic/water_cost/' + id,
    method: 'delete'
  })
}
