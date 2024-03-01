import request from '@/utils/request'

// 查询销售区域列表
export function listSales_area(query) {
  return request({
    url: '/business/sales_area/list',
    method: 'get',
    params: query
  })
}

// 查询销售区域详细
export function getSales_area(saleAreaId) {
  return request({
    url: '/business/sales_area/' + saleAreaId,
    method: 'get'
  })
}

// 新增销售区域
export function addSales_area(data) {
  return request({
    url: '/business/sales_area',
    method: 'post',
    data: data
  })
}

// 批量新增销售区域
export function addSales_areaBatch(data) {
  return request({
    url: '/business/sales_area/batch',
    method: 'post',
    data: data
  })
}

// 修改销售区域
export function updateSales_area(data) {
  return request({
    url: '/business/sales_area',
    method: 'put',
    data: data
  })
}

// 批量修改销售区域
export function updateSales_areaBatch(data) {
  return request({
    url: '/business/sales_area/batch',
    method: 'put',
    data: data
  })
}

// 删除销售区域
export function delSales_area(saleAreaId) {
  return request({
    url: '/business/sales_area/' + saleAreaId,
    method: 'delete'
  })
}
