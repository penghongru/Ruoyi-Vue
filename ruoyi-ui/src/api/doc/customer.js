import request from '@/utils/request'

// 查询客户列表
export function listCustomer(query) {
  return request({
    url: '/doc/customer/list',
    method: 'get',
    params: query
  })
}

// 查询客户详细
export function getCustomer(id) {
  return request({
    url: '/doc/customer/' + id,
    method: 'get'
  })
}

// 新增客户
export function addCustomer(data) {
  return request({
    url: '/doc/customer',
    method: 'post',
    data: data
  })
}

// 批量新增客户
export function addCustomerBatch(data) {
  return request({
    url: '/doc/customer/batch',
    method: 'post',
    data: data
  })
}

// 修改客户
export function updateCustomer(data) {
  return request({
    url: '/doc/customer',
    method: 'put',
    data: data
  })
}

// 批量修改客户
export function updateCustomerBatch(data) {
  return request({
    url: '/doc/customer/batch',
    method: 'put',
    data: data
  })
}

// 删除客户
export function delCustomer(id) {
  return request({
    url: '/doc/customer/' + id,
    method: 'delete'
  })
}
