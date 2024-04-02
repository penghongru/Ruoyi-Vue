import request from '@/utils/request'

// 查询出库单列表
export function listOutbound_order(query) {
  return request({
    url: '/business/outbound_order/list',
    method: 'get',
    params: query
  })
}

// 查询出库单详细
export function getOutbound_order(outboundOrderId) {
  return request({
    url: '/business/outbound_order/' + outboundOrderId,
    method: 'get'
  })
}

// 新增出库单
export function addOutbound_order(data) {
  return request({
    url: '/business/outbound_order',
    method: 'post',
    data: data
  })
}

// 批量新增出库单
export function addOutbound_orderBatch(data) {
  return request({
    url: '/business/outbound_order/batch',
    method: 'post',
    data: data
  })
}

// 修改出库单
export function updateOutbound_order(data) {
  return request({
    url: '/business/outbound_order',
    method: 'put',
    data: data
  })
}

// 批量修改出库单
export function updateOutbound_orderBatch(data) {
  return request({
    url: '/business/outbound_order/batch',
    method: 'put',
    data: data
  })
}

// 删除出库单
export function delOutbound_order(outboundOrderId) {
  return request({
    url: '/business/outbound_order/' + outboundOrderId,
    method: 'delete'
  })
}

//获取出库单费用模版
export function getOutboundOrderTemplate() {
  return request({
    url: '/business/outbound_order/feeInfo/template',
    method: 'get',
  })
}
