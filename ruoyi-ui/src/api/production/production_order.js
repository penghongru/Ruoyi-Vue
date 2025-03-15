import request from '@/utils/request'

// 检查生产单编码是否重复
export function checkProduction_orderCodeUnique(code) {
  return request({
    url: '/production/production_order/code/check/' + code,
    method: 'get'
  })
}

// 查询生产单列表
export function listProduction_order(query) {
  return request({
    url: '/production/production_order/list',
    method: 'get',
    params: query
  })
}

// 查询生产单列表 - 包含子表数据
export function listProduction_orderWrapper(query) {
  return request({
    url: '/production/production_order/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询生产单详细
export function getProduction_order(id) {
  return request({
    url: '/production/production_order/' + id,
    method: 'get'
  })
}

// 新增生产单
export function addProduction_order(data) {
  return request({
    url: '/production/production_order',
    method: 'post',
    data: data
  })
}

// 批量新增生产单
export function addProduction_orderBatch(data) {
  return request({
    url: '/production/production_order/batch',
    method: 'post',
    data: data
  })
}

// 修改生产单
export function updateProduction_order(data) {
  return request({
    url: '/production/production_order',
    method: 'put',
    data: data
  })
}

// 修改生产单 - 不包含子表
export function updateProduction_orderOrigin(data) {
  return request({
    url: '/production/production_order/origin',
    method: 'put',
    data: data
  })
}

// 批量修改生产单
export function updateProduction_orderBatch(data) {
  return request({
    url: '/production/production_order/batch',
    method: 'put',
    data: data
  })
}

// 删除生产单 - (逻辑删除)
export function delProduction_order(id) {
  return request({
    url: '/production/production_order/' + id,
    method: 'delete'
  })
}

// 删除生产单 - (物理删除)
export function delProduction_orderReal(id) {
  return request({
    url: '/production/production_order/real/' + id,
    method: 'delete'
  })
}
