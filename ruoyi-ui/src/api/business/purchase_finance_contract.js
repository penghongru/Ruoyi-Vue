import request from '@/utils/request'

// 查询采购订单融资协议列表
export function listPurchase_finance_contract(query) {
  return request({
    url: '/business/purchase_finance_contract/list',
    method: 'get',
    params: query
  })
}

// 查询采购订单融资协议详细
export function getPurchase_finance_contract(id) {
  return request({
    url: '/business/purchase_finance_contract/' + id,
    method: 'get'
  })
}

// 新增采购订单融资协议
export function addPurchase_finance_contract(data) {
  return request({
    url: '/business/purchase_finance_contract',
    method: 'post',
    data: data
  })
}

// 批量新增采购订单融资协议
export function addPurchase_finance_contractBatch(data) {
  return request({
    url: '/business/purchase_finance_contract/batch',
    method: 'post',
    data: data
  })
}

// 修改采购订单融资协议
export function updatePurchase_finance_contract(data) {
  return request({
    url: '/business/purchase_finance_contract',
    method: 'put',
    data: data
  })
}

// 批量修改采购订单融资协议
export function updatePurchase_finance_contractBatch(data) {
  return request({
    url: '/business/purchase_finance_contract/batch',
    method: 'put',
    data: data
  })
}

// 删除采购订单融资协议
export function delPurchase_finance_contract(id) {
  return request({
    url: '/business/purchase_finance_contract/' + id,
    method: 'delete'
  })
}
