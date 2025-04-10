import request from '@/utils/request'

// 查询退货列表
export function listReturned(query) {
  return request({
    url: '/storage/returned/list',
    method: 'get',
    params: query
  })
}

// 查询退货详细
export function getReturned(id) {
  return request({
    url: '/storage/returned/' + id,
    method: 'get'
  })
}

// 新增退货
export function addReturned(data) {
  return request({
    url: '/storage/returned',
    method: 'post',
    data: data
  })
}

// 批量新增退货
export function addReturnedBatch(data) {
  return request({
    url: '/storage/returned/batch',
    method: 'post',
    data: data
  })
}

// 修改退货
export function updateReturned(data) {
  return request({
    url: '/storage/returned',
    method: 'put',
    data: data
  })
}

// 批量修改退货
export function updateReturnedBatch(data) {
  return request({
    url: '/storage/returned/batch',
    method: 'put',
    data: data
  })
}

// 删除退货
export function delReturned(id) {
  return request({
    url: '/storage/returned/' + id,
    method: 'delete'
  })
}

// 删除订单
export function importReturned(filePath) {
  return request({
    url: '/storage/returned/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}

// 删除订单
export function importProductReturned(filePath) {
  return request({
    url: '/storage/returned/product/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}
