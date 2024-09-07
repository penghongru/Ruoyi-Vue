import request from '@/utils/request'

// 查询客户售后列表
export function listCustomer_after(query) {
  return request({
    url: '/doc/customer_after/list',
    method: 'get',
    params: query
  })
}

// 查询客户售后详细
export function getCustomer_after(id) {
  return request({
    url: '/doc/customer_after/' + id,
    method: 'get'
  })
}

// 新增客户售后
export function addCustomer_after(data) {
  return request({
    url: '/doc/customer_after',
    method: 'post',
    data: data
  })
}

// 批量新增客户售后
export function addCustomer_afterBatch(data) {
  return request({
    url: '/doc/customer_after/batch',
    method: 'post',
    data: data
  })
}

// 修改客户售后
export function updateCustomer_after(data) {
  return request({
    url: '/doc/customer_after',
    method: 'put',
    data: data
  })
}

// 批量修改客户售后
export function updateCustomer_afterBatch(data) {
  return request({
    url: '/doc/customer_after/batch',
    method: 'put',
    data: data
  })
}

// 删除客户售后
export function delCustomer_after(id) {
  return request({
    url: '/doc/customer_after/' + id,
    method: 'delete'
  })
}
