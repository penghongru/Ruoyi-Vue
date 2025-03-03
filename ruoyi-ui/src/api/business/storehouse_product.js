import request from '@/utils/request'

// 查询库存管理列表
export function listStorehouse_product(query) {
  return request({
    url: '/business/storehouse_product/list',
    method: 'get',
    params: query
  })
}

// 查询库存管理详细
export function getStorehouse_product(id) {
  return request({
    url: '/business/storehouse_product/' + id,
    method: 'get'
  })
}

// 新增库存管理
export function addStorehouse_product(data) {
  return request({
    url: '/business/storehouse_product',
    method: 'post',
    data: data
  })
}

// 批量新增库存管理
export function addStorehouse_productBatch(data) {
  return request({
    url: '/business/storehouse_product/batch',
    method: 'post',
    data: data
  })
}

// 修改库存管理
export function updateStorehouse_product(data) {
  return request({
    url: '/business/storehouse_product',
    method: 'put',
    data: data
  })
}

// 批量修改库存管理
export function updateStorehouse_productBatch(data) {
  return request({
    url: '/business/storehouse_product/batch',
    method: 'put',
    data: data
  })
}

// 删除库存管理
export function delStorehouse_product(id) {
  return request({
    url: '/business/storehouse_product/' + id,
    method: 'delete'
  })
}
