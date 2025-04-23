import request from '@/utils/request'

// 查询水费配置列表
export function listWater_fee(query) {
  return request({
    url: '/basic/water_fee/list',
    method: 'get',
    params: query
  })
}

// 查询水费配置详细
export function getWater_fee(id) {
  return request({
    url: '/basic/water_fee/' + id,
    method: 'get'
  })
}

// 新增水费配置
export function addWater_fee(data) {
  return request({
    url: '/basic/water_fee',
    method: 'post',
    data: data
  })
}

// 批量新增水费配置
export function addWater_feeBatch(data) {
  return request({
    url: '/basic/water_fee/batch',
    method: 'post',
    data: data
  })
}

// 修改水费配置
export function updateWater_fee(data) {
  return request({
    url: '/basic/water_fee',
    method: 'put',
    data: data
  })
}

// 批量修改水费配置
export function updateWater_feeBatch(data) {
  return request({
    url: '/basic/water_fee/batch',
    method: 'put',
    data: data
  })
}

// 删除水费配置
export function delWater_fee(id) {
  return request({
    url: '/basic/water_fee/' + id,
    method: 'delete'
  })
}
