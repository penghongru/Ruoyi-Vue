import request from '@/utils/request'

// 查询客户跟进列表
export function listCustomer_follow(query) {
  return request({
    url: '/doc/customer_follow/list',
    method: 'get',
    params: query
  })
}

// 查询客户跟进详细
export function getCustomer_follow(id) {
  return request({
    url: '/doc/customer_follow/' + id,
    method: 'get'
  })
}

// 新增客户跟进
export function addCustomer_follow(data) {
  return request({
    url: '/doc/customer_follow',
    method: 'post',
    data: data
  })
}

// 批量新增客户跟进
export function addCustomer_followBatch(data) {
  return request({
    url: '/doc/customer_follow/batch',
    method: 'post',
    data: data
  })
}

// 修改客户跟进
export function updateCustomer_follow(data) {
  return request({
    url: '/doc/customer_follow',
    method: 'put',
    data: data
  })
}

// 批量修改客户跟进
export function updateCustomer_followBatch(data) {
  return request({
    url: '/doc/customer_follow/batch',
    method: 'put',
    data: data
  })
}

// 删除客户跟进
export function delCustomer_follow(id) {
  return request({
    url: '/doc/customer_follow/' + id,
    method: 'delete'
  })
}
