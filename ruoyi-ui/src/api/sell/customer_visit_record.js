import request from '@/utils/request'

// 查询销售客户拜访记录列表
export function listCustomer_visit_record(query) {
  return request({
    url: '/sell/customer_visit_record/list',
    method: 'get',
    params: query
  })
}

// 查询销售客户拜访记录详细
export function getCustomer_visit_record(id) {
  return request({
    url: '/sell/customer_visit_record/' + id,
    method: 'get'
  })
}

// 新增销售客户拜访记录
export function addCustomer_visit_record(data) {
  return request({
    url: '/sell/customer_visit_record',
    method: 'post',
    data: data
  })
}

// 修改销售客户拜访记录
export function updateCustomer_visit_record(data) {
  return request({
    url: '/sell/customer_visit_record',
    method: 'put',
    data: data
  })
}

// 删除销售客户拜访记录
export function delCustomer_visit_record(id) {
  return request({
    url: '/sell/customer_visit_record/' + id,
    method: 'delete'
  })
}
