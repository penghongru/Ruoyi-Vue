import request from '@/utils/request'

// 查询产品属性列表
export function listProduct_property(query) {
  return request({
    url: '/business/product_property/list',
    method: 'get',
    params: query
  })
}

// 查询产品属性详细
export function getProduct_property(id) {
  return request({
    url: '/business/product_property/' + id,
    method: 'get'
  })
}

// 新增产品属性
export function addProduct_property(data) {
  return request({
    url: '/business/product_property',
    method: 'post',
    data: data
  })
}

// 批量新增产品属性
export function addProduct_propertyBatch(data) {
  return request({
    url: '/business/product_property/batch',
    method: 'post',
    data: data
  })
}

// 修改产品属性
export function updateProduct_property(data) {
  return request({
    url: '/business/product_property',
    method: 'put',
    data: data
  })
}

// 批量修改产品属性
export function updateProduct_propertyBatch(data) {
  return request({
    url: '/business/product_property/batch',
    method: 'put',
    data: data
  })
}

// 删除产品属性
export function delProduct_property(id) {
  return request({
    url: '/business/product_property/' + id,
    method: 'delete'
  })
}
