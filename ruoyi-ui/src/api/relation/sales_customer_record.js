import request from '@/utils/request'

// 查询销售客户拜访记录列表
export function listSales_customer_record(query) {
  return request({
    url: '/relation/sales_customer_record/list',
    method: 'get',
    params: query
  })
}

// 查询销售客户拜访记录详细
export function getSales_customer_record(id) {
  return request({
    url: '/relation/sales_customer_record/' + id,
    method: 'get'
  })
}

// 新增销售客户拜访记录
export function addSales_customer_record(data) {
  return request({
    url: '/relation/sales_customer_record',
    method: 'post',
    data: data
  })
}

// 修改销售客户拜访记录
export function updateSales_customer_record(data) {
  return request({
    url: '/relation/sales_customer_record',
    method: 'put',
    data: data
  })
}

// 删除销售客户拜访记录
export function delSales_customer_record(id) {
  return request({
    url: '/relation/sales_customer_record/' + id,
    method: 'delete'
  })
}
