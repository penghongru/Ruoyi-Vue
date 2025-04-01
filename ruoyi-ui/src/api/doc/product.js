import request from '@/utils/request'

// 查询产品列表
export function listProduct(query) {
  return request({
    url: '/doc/product/list',
    method: 'get',
    params: query
  })
}

// 查询产品详细
export function getProduct(id) {
  return request({
    url: '/doc/product/' + id,
    method: 'get'
  })
}

// 新增产品
export function addProduct(data) {
  return request({
    url: '/doc/product',
    method: 'post',
    data: data
  })
}

// 批量新增产品
export function addProductBatch(data) {
  return request({
    url: '/doc/product/batch',
    method: 'post',
    data: data
  })
}

// 修改产品
export function updateProduct(data) {
  return request({
    url: '/doc/product',
    method: 'put',
    data: data
  })
}

// 批量修改产品
export function updateProductBatch(data) {
  return request({
    url: '/doc/product/batch',
    method: 'put',
    data: data
  })
}

// 删除产品
export function delProduct(id) {
  return request({
    url: '/doc/product/' + id,
    method: 'delete'
  })
}
