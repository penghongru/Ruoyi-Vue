import request from '@/utils/request'

// 查询销售客户列表
export function listSales_customer(query) {
  return request({
    url: '/relation/sales_customer/list',
    method: 'get',
    params: query
  })
}

// 查询销售客户详细
export function getSales_customer(id) {
  return request({
    url: '/relation/sales_customer/' + id,
    method: 'get'
  })
}

// 新增销售客户
export function addSales_customer(data) {
  return request({
    url: '/relation/sales_customer',
    method: 'post',
    data: data
  })
}

// 修改销售客户
export function updateSales_customer(data) {
  return request({
    url: '/relation/sales_customer',
    method: 'put',
    data: data
  })
}

// 删除销售客户
export function delSales_customer(id) {
  return request({
    url: '/relation/sales_customer/' + id,
    method: 'delete'
  })
}
