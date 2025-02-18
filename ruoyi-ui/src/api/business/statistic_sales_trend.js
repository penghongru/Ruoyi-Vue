import request from '@/utils/request'

// 查询销售趋势统计报表列表
export function listStatistic_sales_trend(query) {
  return request({
    url: '/business/statistic_sales_trend/list',
    method: 'get',
    params: query
  })
}

// 查询销售趋势统计报表详细
export function getStatistic_sales_trend(id) {
  return request({
    url: '/business/statistic_sales_trend/' + id,
    method: 'get'
  })
}

// 新增销售趋势统计报表
export function addStatistic_sales_trend(data) {
  return request({
    url: '/business/statistic_sales_trend',
    method: 'post',
    data: data
  })
}

// 批量新增销售趋势统计报表
export function addStatistic_sales_trendBatch(data) {
  return request({
    url: '/business/statistic_sales_trend/batch',
    method: 'post',
    data: data
  })
}

// 修改销售趋势统计报表
export function updateStatistic_sales_trend(data) {
  return request({
    url: '/business/statistic_sales_trend',
    method: 'put',
    data: data
  })
}

// 批量修改销售趋势统计报表
export function updateStatistic_sales_trendBatch(data) {
  return request({
    url: '/business/statistic_sales_trend/batch',
    method: 'put',
    data: data
  })
}

// 删除销售趋势统计报表
export function delStatistic_sales_trend(id) {
  return request({
    url: '/business/statistic_sales_trend/' + id,
    method: 'delete'
  })
}
