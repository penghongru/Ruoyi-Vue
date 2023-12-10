import request from '@/utils/request'

// 查询销售客户列表
export function listCustomer(query) {
  return request({
    url: '/sell/customer/list',
    method: 'get',
    params: query
  })
}

// 查询销售客户详细
export function getCustomer(id) {
  return request({
    url: '/sell/customer/' + id,
    method: 'get'
  })
}

// 新增销售客户
export function addCustomer(data) {
  return request({
    url: '/sell/customer',
    method: 'post',
    data: data
  })
}

// 修改销售客户
export function updateCustomer(data) {
  return request({
    url: '/sell/customer',
    method: 'put',
    data: data
  })
}

// 删除销售客户
export function delCustomer(id) {
  return request({
    url: '/sell/customer/' + id,
    method: 'delete'
  })
}
