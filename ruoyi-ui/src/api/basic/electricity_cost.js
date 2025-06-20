import request from '@/utils/request'

// 查询电耗列表
export function listElectricity_cost(query) {
  return request({
    url: '/basic/electricity_cost/list',
    method: 'get',
    params: query
  })
}

// 查询电耗详细
export function getElectricity_cost(id) {
  return request({
    url: '/basic/electricity_cost/' + id,
    method: 'get'
  })
}

// 新增电耗
export function addElectricity_cost(data) {
  return request({
    url: '/basic/electricity_cost',
    method: 'post',
    data: data
  })
}

// 批量新增电耗
export function addElectricity_costBatch(data) {
  return request({
    url: '/basic/electricity_cost/batch',
    method: 'post',
    data: data
  })
}

// 修改电耗
export function updateElectricity_cost(data) {
  return request({
    url: '/basic/electricity_cost',
    method: 'put',
    data: data
  })
}

// 批量修改电耗
export function updateElectricity_costBatch(data) {
  return request({
    url: '/basic/electricity_cost/batch',
    method: 'put',
    data: data
  })
}

// 删除电耗
export function delElectricity_cost(id) {
  return request({
    url: '/basic/electricity_cost/' + id,
    method: 'delete'
  })
}
