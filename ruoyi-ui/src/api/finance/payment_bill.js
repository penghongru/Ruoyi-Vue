import request from '@/utils/request'

// 查询付款单列表
export function listPayment_bill(query) {
  return request({
    url: '/finance/payment_bill/list',
    method: 'get',
    params: query
  })
}

// 查询付款单详细
export function getPayment_bill(id) {
  return request({
    url: '/finance/payment_bill/' + id,
    method: 'get'
  })
}

// 新增付款单
export function addPayment_bill(data) {
  return request({
    url: '/finance/payment_bill',
    method: 'post',
    data: data
  })
}

// 修改付款单
export function updatePayment_bill(data) {
  return request({
    url: '/finance/payment_bill',
    method: 'put',
    data: data
  })
}

// 删除付款单
export function delPayment_bill(id) {
  return request({
    url: '/finance/payment_bill/' + id,
    method: 'delete'
  })
}
