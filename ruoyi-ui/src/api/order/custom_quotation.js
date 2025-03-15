import request from '@/utils/request'

// 检查定制核价单明细编码是否重复
export function checkCustom_quotationCodeUnique(code) {
  return request({
    url: '/order/custom_quotation/code/check/' + code,
    method: 'get'
  })
}

// 查询定制核价单明细列表
export function listCustom_quotation(query) {
  return request({
    url: '/order/custom_quotation/list',
    method: 'get',
    params: query
  })
}

// 查询定制核价单明细列表 - 包含子表数据
export function listCustom_quotationWrapper(query) {
  return request({
    url: '/order/custom_quotation/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询定制核价单明细详细
export function getCustom_quotation(id) {
  return request({
    url: '/order/custom_quotation/' + id,
    method: 'get'
  })
}

// 新增定制核价单明细
export function addCustom_quotation(data) {
  return request({
    url: '/order/custom_quotation',
    method: 'post',
    data: data
  })
}

// 批量新增定制核价单明细
export function addCustom_quotationBatch(data) {
  return request({
    url: '/order/custom_quotation/batch',
    method: 'post',
    data: data
  })
}

// 修改定制核价单明细
export function updateCustom_quotation(data) {
  return request({
    url: '/order/custom_quotation',
    method: 'put',
    data: data
  })
}

// 修改定制核价单明细 - 不包含子表
export function updateCustom_quotationOrigin(data) {
  return request({
    url: '/order/custom_quotation/origin',
    method: 'put',
    data: data
  })
}

// 批量修改定制核价单明细
export function updateCustom_quotationBatch(data) {
  return request({
    url: '/order/custom_quotation/batch',
    method: 'put',
    data: data
  })
}

// 删除定制核价单明细 - (逻辑删除)
export function delCustom_quotation(id) {
  return request({
    url: '/order/custom_quotation/' + id,
    method: 'delete'
  })
}

// 删除定制核价单明细 - (物理删除)
export function delCustom_quotationReal(id) {
  return request({
    url: '/order/custom_quotation/real/' + id,
    method: 'delete'
  })
}
