import request from '@/utils/request'

// 查询采购融资协议列表
export function listPurchase_financing_agreement(query) {
  return request({
    url: '/purchase/purchase_financing_agreement/list',
    method: 'get',
    params: query
  })
}

// 查询采购融资协议详细
export function getPurchase_financing_agreement(id) {
  return request({
    url: '/purchase/purchase_financing_agreement/' + id,
    method: 'get'
  })
}

// 新增采购融资协议
export function addPurchase_financing_agreement(data) {
  return request({
    url: '/purchase/purchase_financing_agreement',
    method: 'post',
    data: data
  })
}

// 修改采购融资协议
export function updatePurchase_financing_agreement(data) {
  return request({
    url: '/purchase/purchase_financing_agreement',
    method: 'put',
    data: data
  })
}

// 删除采购融资协议
export function delPurchase_financing_agreement(id) {
  return request({
    url: '/purchase/purchase_financing_agreement/' + id,
    method: 'delete'
  })
}
