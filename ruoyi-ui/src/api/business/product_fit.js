import request from '@/utils/request'

// 查询产品配件列表
export function listProduct_fit(query) {
  return request({
    url: '/business/product_fit/list',
    method: 'get',
    params: query
  })
}

// 查询产品配件详细
export function getProduct_fit(id) {
  return request({
    url: '/business/product_fit/' + id,
    method: 'get'
  })
}

// 新增产品配件
export function addProduct_fit(data) {
  return request({
    url: '/business/product_fit',
    method: 'post',
    data: data
  })
}

// 批量新增产品配件
export function addProduct_fitBatch(data) {
  return request({
    url: '/business/product_fit/batch',
    method: 'post',
    data: data
  })
}

// 修改产品配件
export function updateProduct_fit(data) {
  return request({
    url: '/business/product_fit',
    method: 'put',
    data: data
  })
}

// 批量修改产品配件
export function updateProduct_fitBatch(data) {
  return request({
    url: '/business/product_fit/batch',
    method: 'put',
    data: data
  })
}

// 删除产品配件
export function delProduct_fit(id) {
  return request({
    url: '/business/product_fit/' + id,
    method: 'delete'
  })
}
