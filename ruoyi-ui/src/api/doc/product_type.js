import request from '@/utils/request'

// 查询商品类别列表
export function listProduct_type(query) {
  return request({
    url: '/doc/product_type/list',
    method: 'get',
    params: query
  })
}

// 查询商品类别详细
export function getProduct_type(id) {
  return request({
    url: '/doc/product_type/' + id,
    method: 'get'
  })
}

// 新增商品类别
export function addProduct_type(data) {
  return request({
    url: '/doc/product_type',
    method: 'post',
    data: data
  })
}

// 批量新增商品类别
export function addProduct_typeBatch(data) {
  return request({
    url: '/doc/product_type/batch',
    method: 'post',
    data: data
  })
}

// 修改商品类别
export function updateProduct_type(data) {
  return request({
    url: '/doc/product_type',
    method: 'put',
    data: data
  })
}

// 批量修改商品类别
export function updateProduct_typeBatch(data) {
  return request({
    url: '/doc/product_type/batch',
    method: 'put',
    data: data
  })
}

// 删除商品类别
export function delProduct_type(id) {
  return request({
    url: '/doc/product_type/' + id,
    method: 'delete'
  })
}
