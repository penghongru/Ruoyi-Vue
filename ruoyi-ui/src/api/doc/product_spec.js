import request from '@/utils/request'

// 查询产品规格列表
export function listProduct_spec(query) {
  return request({
    url: '/doc/product_spec/list',
    method: 'get',
    params: query
  })
}

// 查询产品规格详细
export function getProduct_spec(id) {
  return request({
    url: '/doc/product_spec/' + id,
    method: 'get'
  })
}

// 新增产品规格
export function addProduct_spec(data) {
  return request({
    url: '/doc/product_spec',
    method: 'post',
    data: data
  })
}

// 批量新增产品规格
export function addProduct_specBatch(data) {
  return request({
    url: '/doc/product_spec/batch',
    method: 'post',
    data: data
  })
}

// 修改产品规格
export function updateProduct_spec(data) {
  return request({
    url: '/doc/product_spec',
    method: 'put',
    data: data
  })
}

// 批量修改产品规格
export function updateProduct_specBatch(data) {
  return request({
    url: '/doc/product_spec/batch',
    method: 'put',
    data: data
  })
}

// 删除产品规格
export function delProduct_spec(id) {
  return request({
    url: '/doc/product_spec/' + id,
    method: 'delete'
  })
}
