import request from '@/utils/request'

// 查询收款单列表
export function listReceive_bill(query) {
  return request({
    url: '/business/receive_bill/list',
    method: 'get',
    params: query
  })
}

// 查询收款单详细
export function getReceive_bill(receiveBillId) {
  return request({
    url: '/business/receive_bill/' + receiveBillId,
    method: 'get'
  })
}

// 新增收款单
export function addReceive_bill(data) {
  return request({
    url: '/business/receive_bill',
    method: 'post',
    data: data
  })
}

// 批量新增收款单
export function addReceive_billBatch(data) {
  return request({
    url: '/business/receive_bill/batch',
    method: 'post',
    data: data
  })
}

// 修改收款单
export function updateReceive_bill(data) {
  return request({
    url: '/business/receive_bill',
    method: 'put',
    data: data
  })
}

// 批量修改收款单
export function updateReceive_billBatch(data) {
  return request({
    url: '/business/receive_bill/batch',
    method: 'put',
    data: data
  })
}

// 删除收款单
export function delReceive_bill(receiveBillId) {
  return request({
    url: '/business/receive_bill/' + receiveBillId,
    method: 'delete'
  })
}

// 根据单创建付款单
export function addReceiptOriginId(originId) {

  return request({
    url: '/business/receive_bill/from/order/' + originId,
    method: 'post'
  })
}
