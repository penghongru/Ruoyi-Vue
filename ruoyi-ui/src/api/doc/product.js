import request from '@/utils/request'

// 查询商品列表
export function listProduct(query) {
  return request({
    url: '/doc/product/list',
    method: 'get',
    params: query
  })
}

// 查询商品详细
export function getProduct(id) {
  return request({
    url: '/doc/product/' + id,
    method: 'get'
  })
}

// 新增商品
export function addProduct(data) {
  return request({
    url: '/doc/product',
    method: 'post',
    data: data
  })
}

// 批量新增商品
export function addProductBatch(data) {
  return request({
    url: '/doc/product/batch',
    method: 'post',
    data: data
  })
}

// 修改商品
export function updateProduct(data) {
  return request({
    url: '/doc/product',
    method: 'put',
    data: data
  })
}

// 批量修改商品
export function updateProductBatch(data) {
  return request({
    url: '/doc/product/batch',
    method: 'put',
    data: data
  })
}

// 删除商品
export function delProduct(id) {
  return request({
    url: '/doc/product/' + id,
    method: 'delete'
  })
}

// 删除商品
export function importProduct(filePath) {
  return request({
    url: '/doc/product/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000 // 设置导入接口超时时间为30秒
  })
}
