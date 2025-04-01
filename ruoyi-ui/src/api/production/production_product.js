import request from '@/utils/request'

// 检查生产单产品编码是否重复
export function checkProduction_productCodeUnique(code) {
  return request({
    url: '/production/production_product/code/check/' + code,
    method: 'get'
  })
}

// 查询生产单产品列表
export function listProduction_product(query) {
  return request({
    url: '/production/production_product/list',
    method: 'get',
    params: query
  })
}

// 查询生产单产品列表 - 包含子表数据
export function listProduction_productWrapper(query) {
  return request({
    url: '/production/production_product/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询生产单产品详细
export function getProduction_product(id) {
  return request({
    url: '/production/production_product/' + id,
    method: 'get'
  })
}

// 新增生产单产品
export function addProduction_product(data) {
  return request({
    url: '/production/production_product',
    method: 'post',
    data: data
  })
}

// 批量新增生产单产品
export function addProduction_productBatch(data) {
  return request({
    url: '/production/production_product/batch',
    method: 'post',
    data: data
  })
}

// 修改生产单产品
export function updateProduction_product(data) {
  return request({
    url: '/production/production_product',
    method: 'put',
    data: data
  })
}

// 修改生产单产品 - 不包含子表
export function updateProduction_productOrigin(data) {
  return request({
    url: '/production/production_product/origin',
    method: 'put',
    data: data
  })
}

// 批量修改生产单产品
export function updateProduction_productBatch(data) {
  return request({
    url: '/production/production_product/batch',
    method: 'put',
    data: data
  })
}

// 删除生产单产品 - (逻辑删除)
export function delProduction_product(id) {
  return request({
    url: '/production/production_product/' + id,
    method: 'delete'
  })
}

// 删除生产单产品 - (物理删除)
export function delProduction_productReal(id) {
  return request({
    url: '/production/production_product/real/' + id,
    method: 'delete'
  })
}
