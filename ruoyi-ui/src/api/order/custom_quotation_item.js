import request from '@/utils/request'

// 检查定制核价单明细编码是否重复
export function checkCustom_quotation_itemCodeUnique(code) {
  return request({
    url: '/order/custom_quotation_item/code/check/' + code,
    method: 'get'
  })
}

// 查询定制核价单明细列表
export function listCustom_quotation_item(query) {
  return request({
    url: '/order/custom_quotation_item/list',
    method: 'get',
    params: query
  })
}

// 查询定制核价单明细列表 - 包含子表数据
export function listCustom_quotation_itemWrapper(query) {
  return request({
    url: '/order/custom_quotation_item/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询定制核价单明细详细
export function getCustom_quotation_item(id) {
  return request({
    url: '/order/custom_quotation_item/' + id,
    method: 'get'
  })
}

// 新增定制核价单明细
export function addCustom_quotation_item(data) {
  return request({
    url: '/order/custom_quotation_item',
    method: 'post',
    data: data
  })
}

// 批量新增定制核价单明细
export function addCustom_quotation_itemBatch(data) {
  return request({
    url: '/order/custom_quotation_item/batch',
    method: 'post',
    data: data
  })
}

// 修改定制核价单明细
export function updateCustom_quotation_item(data) {
  return request({
    url: '/order/custom_quotation_item',
    method: 'put',
    data: data
  })
}

// 修改定制核价单明细 - 不包含子表
export function updateCustom_quotation_itemOrigin(data) {
  return request({
    url: '/order/custom_quotation_item/origin',
    method: 'put',
    data: data
  })
}

// 批量修改定制核价单明细
export function updateCustom_quotation_itemBatch(data) {
  return request({
    url: '/order/custom_quotation_item/batch',
    method: 'put',
    data: data
  })
}

// 删除定制核价单明细 - (逻辑删除)
export function delCustom_quotation_item(id) {
  return request({
    url: '/order/custom_quotation_item/' + id,
    method: 'delete'
  })
}

// 删除定制核价单明细 - (物理删除)
export function delCustom_quotation_itemReal(id) {
  return request({
    url: '/order/custom_quotation_item/real/' + id,
    method: 'delete'
  })
}
