import request from '@/utils/request'

// 检查设计单编码是否重复
export function checkDesign_orderCodeUnique(code) {
  return request({
    url: '/production/design_order/code/check/' + code,
    method: 'get'
  })
}

// 查询设计单列表
export function listDesign_order(query) {
  return request({
    url: '/production/design_order/list',
    method: 'get',
    params: query
  })
}

// 查询设计单列表 - 包含子表数据
export function listDesign_orderWrapper(query) {
  return request({
    url: '/production/design_order/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询设计单详细
export function getDesign_order(id) {
  return request({
    url: '/production/design_order/' + id,
    method: 'get'
  })
}

// 新增设计单
export function addDesign_order(data) {
  return request({
    url: '/production/design_order',
    method: 'post',
    data: data
  })
}

// 批量新增设计单
export function addDesign_orderBatch(data) {
  return request({
    url: '/production/design_order/batch',
    method: 'post',
    data: data
  })
}

// 修改设计单
export function updateDesign_order(data) {
  return request({
    url: '/production/design_order',
    method: 'put',
    data: data
  })
}

// 修改设计单 - 不包含子表
export function updateDesign_orderOrigin(data) {
  return request({
    url: '/production/design_order/origin',
    method: 'put',
    data: data
  })
}

// 批量修改设计单
export function updateDesign_orderBatch(data) {
  return request({
    url: '/production/design_order/batch',
    method: 'put',
    data: data
  })
}

// 删除设计单 - (逻辑删除)
export function delDesign_order(id) {
  return request({
    url: '/production/design_order/' + id,
    method: 'delete'
  })
}

// 删除设计单 - (物理删除)
export function delDesign_orderReal(id) {
  return request({
    url: '/production/design_order/real/' + id,
    method: 'delete'
  })
}

// 从定制核价单创建设计单
export function createDesignOrderFromQuotation(quotationId) {
  return request({
    url: '/production/design_order/createFromQuotation/' + quotationId,
    method: 'post'
  })
}

// 创建设计单 从定制核价单
export function createFromQuotation(quotationId) {
  return request({
    url: '/production/design_order/createFromQuotation/' + quotationId,
    method: 'post'
  })
}

// 从设计单创建生产单
export function createProductionFromDesign(designOrderId) {
  return request({
    url: '/production/design_order/createProductionOrder/' + designOrderId,
    method: 'post'
  })
}
