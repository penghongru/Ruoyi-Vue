import request from '@/utils/request'

// 查询压缩空气能耗及质量统计报表列表
export function listStatistic_air_compress(query) {
  return request({
    url: '/business/statistic_air_compress/list',
    method: 'get',
    params: query
  })
}

// 查询压缩空气能耗及质量统计报表详细
export function getStatistic_air_compress(id) {
  return request({
    url: '/business/statistic_air_compress/' + id,
    method: 'get'
  })
}

// 新增压缩空气能耗及质量统计报表
export function addStatistic_air_compress(data) {
  return request({
    url: '/business/statistic_air_compress',
    method: 'post',
    data: data
  })
}

// 批量新增压缩空气能耗及质量统计报表
export function addStatistic_air_compressBatch(data) {
  return request({
    url: '/business/statistic_air_compress/batch',
    method: 'post',
    data: data
  })
}

// 修改压缩空气能耗及质量统计报表
export function updateStatistic_air_compress(data) {
  return request({
    url: '/business/statistic_air_compress',
    method: 'put',
    data: data
  })
}

// 批量修改压缩空气能耗及质量统计报表
export function updateStatistic_air_compressBatch(data) {
  return request({
    url: '/business/statistic_air_compress/batch',
    method: 'put',
    data: data
  })
}

// 删除压缩空气能耗及质量统计报表
export function delStatistic_air_compress(id) {
  return request({
    url: '/business/statistic_air_compress/' + id,
    method: 'delete'
  })
}
