import request from '@/utils/request'

// 查询入库商品列表
export function listStorage_product(query) {
  return request({
    url: '/business/storage_product/list',
    method: 'get',
    params: query
  })
}

// 查询入库商品详细
export function getStorage_product(id) {
  return request({
    url: '/business/storage_product/' + id,
    method: 'get'
  })
}

// 新增入库商品
export function addStorage_product(data) {
  return request({
    url: '/business/storage_product',
    method: 'post',
    data: data
  })
}

// 批量新增入库商品
export function addStorage_productBatch(data) {
  return request({
    url: '/business/storage_product/batch',
    method: 'post',
    data: data
  })
}

// 修改入库商品
export function updateStorage_product(data) {
  return request({
    url: '/business/storage_product',
    method: 'put',
    data: data
  })
}

// 批量修改入库商品
export function updateStorage_productBatch(data) {
  return request({
    url: '/business/storage_product/batch',
    method: 'put',
    data: data
  })
}

// 删除入库商品
export function delStorage_product(id) {
  return request({
    url: '/business/storage_product/' + id,
    method: 'delete'
  })
}
