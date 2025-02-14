import request from '@/utils/request'

// 查询销售人员列表
export function listSales(query) {
  return request({
    url: '/business/sales/list',
    method: 'get',
    params: query
  })
}

// 查询销售人员详细
export function getSales(id) {
  return request({
    url: '/business/sales/' + id,
    method: 'get'
  })
}

// 新增销售人员
export function addSales(data) {
  return request({
    url: '/business/sales',
    method: 'post',
    data: data
  })
}

// 批量新增销售人员
export function addSalesBatch(data) {
  return request({
    url: '/business/sales/batch',
    method: 'post',
    data: data
  })
}

// 修改销售人员
export function updateSales(data) {
  return request({
    url: '/business/sales',
    method: 'put',
    data: data
  })
}

// 批量修改销售人员
export function updateSalesBatch(data) {
  return request({
    url: '/business/sales/batch',
    method: 'put',
    data: data
  })
}

// 删除销售人员
export function delSales(id) {
  return request({
    url: '/business/sales/' + id,
    method: 'delete'
  })
}
