import request from '@/utils/request'

// 查询电费配置列表
export function listElectricity_tariff(query) {
  return request({
    url: '/basic/electricity_tariff/list',
    method: 'get',
    params: query
  })
}

// 查询电费配置详细
export function getElectricity_tariff(id) {
  return request({
    url: '/basic/electricity_tariff/' + id,
    method: 'get'
  })
}

// 新增电费配置
export function addElectricity_tariff(data) {
  return request({
    url: '/basic/electricity_tariff',
    method: 'post',
    data: data
  })
}

// 批量新增电费配置
export function addElectricity_tariffBatch(data) {
  return request({
    url: '/basic/electricity_tariff/batch',
    method: 'post',
    data: data
  })
}

// 修改电费配置
export function updateElectricity_tariff(data) {
  return request({
    url: '/basic/electricity_tariff',
    method: 'put',
    data: data
  })
}

// 批量修改电费配置
export function updateElectricity_tariffBatch(data) {
  return request({
    url: '/basic/electricity_tariff/batch',
    method: 'put',
    data: data
  })
}

// 删除电费配置
export function delElectricity_tariff(id) {
  return request({
    url: '/basic/electricity_tariff/' + id,
    method: 'delete'
  })
}
