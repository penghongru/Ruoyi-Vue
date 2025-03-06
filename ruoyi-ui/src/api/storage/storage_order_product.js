import request from '@/utils/request'

// 查询入库单商品列表
export function listStorage_order_product(query) {
  return request({
    url: '/storage/storage_order_product/list',
    method: 'get',
    params: query
  })
}

// 查询入库单商品详细
export function getStorage_order_product(id) {
  return request({
    url: '/storage/storage_order_product/' + id,
    method: 'get'
  })
}

// 新增入库单商品
export function addStorage_order_product(data) {
  return request({
    url: '/storage/storage_order_product',
    method: 'post',
    data: data
  })
}

// 批量新增入库单商品
export function addStorage_order_productBatch(data) {
  return request({
    url: '/storage/storage_order_product/batch',
    method: 'post',
    data: data
  })
}

// 修改入库单商品
export function updateStorage_order_product(data) {
  return request({
    url: '/storage/storage_order_product',
    method: 'put',
    data: data
  })
}

// 批量修改入库单商品
export function updateStorage_order_productBatch(data) {
  return request({
    url: '/storage/storage_order_product/batch',
    method: 'put',
    data: data
  })
}

// 删除入库单商品
export function delStorage_order_product(id) {
  return request({
    url: '/storage/storage_order_product/' + id,
    method: 'delete'
  })
}
