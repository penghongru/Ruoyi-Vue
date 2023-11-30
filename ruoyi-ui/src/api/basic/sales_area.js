import request from '@/utils/request'

// 查询销售区域列表
export function listSales_area(query) {
  return request({
    url: '/basic/sales_area/list',
    method: 'get',
    params: query
  })
}

// 查询销售区域详细
export function getSales_area(id) {
  return request({
    url: '/basic/sales_area/' + id,
    method: 'get'
  })
}

// 新增销售区域
export function addSales_area(data) {
  return request({
    url: '/basic/sales_area',
    method: 'post',
    data: data
  })
}

// 修改销售区域
export function updateSales_area(data) {
  return request({
    url: '/basic/sales_area',
    method: 'put',
    data: data
  })
}

// 删除销售区域
export function delSales_area(id) {
  return request({
    url: '/basic/sales_area/' + id,
    method: 'delete'
  })
}
