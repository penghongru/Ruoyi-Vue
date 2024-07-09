import request from '@/utils/request'

// 查询商品分类列表
export function listProduct_category(query) {
  return request({
    url: '/doc/product_category/list',
    method: 'get',
    params: query
  })
}

// 查询商品分类详细
export function getProduct_category(id) {
  return request({
    url: '/doc/product_category/' + id,
    method: 'get'
  })
}

// 新增商品分类
export function addProduct_category(data) {
  return request({
    url: '/doc/product_category',
    method: 'post',
    data: data
  })
}

// 批量新增商品分类
export function addProduct_categoryBatch(data) {
  return request({
    url: '/doc/product_category/batch',
    method: 'post',
    data: data
  })
}

// 修改商品分类
export function updateProduct_category(data) {
  return request({
    url: '/doc/product_category',
    method: 'put',
    data: data
  })
}

// 批量修改商品分类
export function updateProduct_categoryBatch(data) {
  return request({
    url: '/doc/product_category/batch',
    method: 'put',
    data: data
  })
}

// 删除商品分类
export function delProduct_category(id) {
  return request({
    url: '/doc/product_category/' + id,
    method: 'delete'
  })
}
