import request from '@/utils/request'

// 查询收付流水列表
export function listPayment_flow(query) {
  return request({
    url: '/finance/payment_flow/list',
    method: 'get',
    params: query
  })
}

// 查询收付流水详细
export function getPayment_flow(id) {
  return request({
    url: '/finance/payment_flow/' + id,
    method: 'get'
  })
}

// 新增收付流水
export function addPayment_flow(data) {
  return request({
    url: '/finance/payment_flow',
    method: 'post',
    data: data
  })
}

// 批量新增收付流水
export function addPayment_flowBatch(data) {
  return request({
    url: '/finance/payment_flow/batch',
    method: 'post',
    data: data
  })
}

// 修改收付流水
export function updatePayment_flow(data) {
  return request({
    url: '/finance/payment_flow',
    method: 'put',
    data: data
  })
}

// 批量修改收付流水
export function updatePayment_flowBatch(data) {
  return request({
    url: '/finance/payment_flow/batch',
    method: 'put',
    data: data
  })
}

// 删除收付流水
export function delPayment_flow(id) {
  return request({
    url: '/finance/payment_flow/' + id,
    method: 'delete'
  })
}
