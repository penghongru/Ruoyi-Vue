import request from '@/utils/request'

// 查询销售客户列表
export function listCustomer(query) {
  return request({
    url: '/business/customer/list',
    method: 'get',
    params: query
  })
}

// 查询销售客户详细
export function getCustomer(id) {
  return request({
    url: '/business/customer/' + id,
    method: 'get'
  })
}

// 新增销售客户
export function addCustomer(data) {
  return request({
    url: '/business/customer',
    method: 'post',
    data: data
  })
}

// 批量新增销售客户
export function addCustomerBatch(data) {
  return request({
    url: '/business/customer/batch',
    method: 'post',
    data: data
  })
}

// 修改销售客户
export function updateCustomer(data) {
  return request({
    url: '/business/customer',
    method: 'put',
    data: data
  })
}

// 批量修改销售客户
export function updateCustomerBatch(data) {
  return request({
    url: '/business/customer/batch',
    method: 'put',
    data: data
  })
}

// 删除销售客户
export function delCustomer(id) {
  return request({
    url: '/business/customer/' + id,
    method: 'delete'
  })
}
