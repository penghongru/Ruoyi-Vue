import request from '@/utils/request'

// 查询客户回访列表
export function listCustomer_refund(query) {
  return request({
    url: '/doc/customer_refund/list',
    method: 'get',
    params: query
  })
}

// 查询客户回访详细
export function getCustomer_refund(id) {
  return request({
    url: '/doc/customer_refund/' + id,
    method: 'get'
  })
}

// 新增客户回访
export function addCustomer_refund(data) {
  return request({
    url: '/doc/customer_refund',
    method: 'post',
    data: data
  })
}

// 批量新增客户回访
export function addCustomer_refundBatch(data) {
  return request({
    url: '/doc/customer_refund/batch',
    method: 'post',
    data: data
  })
}

// 修改客户回访
export function updateCustomer_refund(data) {
  return request({
    url: '/doc/customer_refund',
    method: 'put',
    data: data
  })
}

// 批量修改客户回访
export function updateCustomer_refundBatch(data) {
  return request({
    url: '/doc/customer_refund/batch',
    method: 'put',
    data: data
  })
}

// 删除客户回访
export function delCustomer_refund(id) {
  return request({
    url: '/doc/customer_refund/' + id,
    method: 'delete'
  })
}
