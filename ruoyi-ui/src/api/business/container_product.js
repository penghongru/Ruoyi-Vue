import request from '@/utils/request'

// 查询集装箱商品列表
export function listContainer_product(query) {
  return request({
    url: '/business/container_product/list',
    method: 'get',
    params: query
  })
}

// 查询集装箱商品详细
export function getContainer_product(id) {
  return request({
    url: '/business/container_product/' + id,
    method: 'get'
  })
}

// 新增集装箱商品
export function addContainer_product(data) {
  return request({
    url: '/business/container_product',
    method: 'post',
    data: data
  })
}

// 批量新增集装箱商品
export function addContainer_productBatch(data) {
  return request({
    url: '/business/container_product/batch',
    method: 'post',
    data: data
  })
}

// 修改集装箱商品
export function updateContainer_product(data) {
  return request({
    url: '/business/container_product',
    method: 'put',
    data: data
  })
}

// 批量修改集装箱商品
export function updateContainer_productBatch(data) {
  return request({
    url: '/business/container_product/batch',
    method: 'put',
    data: data
  })
}

// 删除集装箱商品
export function delContainer_product(id) {
  return request({
    url: '/business/container_product/' + id,
    method: 'delete'
  })
}
