import request from '@/utils/request'

// 查询产品型号列表
export function listProduct_model(query) {
  return request({
    url: '/business/product_model/list',
    method: 'get',
    params: query
  })
}

// 查询产品型号详细
export function getProduct_model(id) {
  return request({
    url: '/business/product_model/' + id,
    method: 'get'
  })
}

// 新增产品型号
export function addProduct_model(data) {
  return request({
    url: '/business/product_model',
    method: 'post',
    data: data
  })
}

// 批量新增产品型号
export function addProduct_modelBatch(data) {
  return request({
    url: '/business/product_model/batch',
    method: 'post',
    data: data
  })
}

// 修改产品型号
export function updateProduct_model(data) {
  return request({
    url: '/business/product_model',
    method: 'put',
    data: data
  })
}

// 批量修改产品型号
export function updateProduct_modelBatch(data) {
  return request({
    url: '/business/product_model/batch',
    method: 'put',
    data: data
  })
}

// 删除产品型号
export function delProduct_model(id) {
  return request({
    url: '/business/product_model/' + id,
    method: 'delete'
  })
}
