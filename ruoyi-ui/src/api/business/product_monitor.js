import request from '@/utils/request'

// 查询生产管理列表
export function listProduct_monitor(query) {
  return request({
    url: '/business/product_monitor/list',
    method: 'get',
    params: query
  })
}

// 查询生产管理详细
export function getProduct_monitor(id) {
  return request({
    url: '/business/product_monitor/' + id,
    method: 'get'
  })
}

// 新增生产管理
export function addProduct_monitor(data) {
  return request({
    url: '/business/product_monitor',
    method: 'post',
    data: data
  })
}

// 批量新增生产管理
export function addProduct_monitorBatch(data) {
  return request({
    url: '/business/product_monitor/batch',
    method: 'post',
    data: data
  })
}

// 修改生产管理
export function updateProduct_monitor(data) {
  return request({
    url: '/business/product_monitor',
    method: 'put',
    data: data
  })
}

// 批量修改生产管理
export function updateProduct_monitorBatch(data) {
  return request({
    url: '/business/product_monitor/batch',
    method: 'put',
    data: data
  })
}

// 删除生产管理
export function delProduct_monitor(id) {
  return request({
    url: '/business/product_monitor/' + id,
    method: 'delete'
  })
}
