import request from '@/utils/request'

// 查询装箱列表
export function listPacking(query) {
  return request({
    url: '/storage/packing/list',
    method: 'get',
    params: query
  })
}

// 查询装箱详细
export function getPacking(id) {
  return request({
    url: '/storage/packing/' + id,
    method: 'get'
  })
}

// 新增装箱
export function addPacking(data) {
  return request({
    url: '/storage/packing',
    method: 'post',
    data: data
  })
}

// 批量新增装箱
export function addPackingBatch(data) {
  return request({
    url: '/storage/packing/batch',
    method: 'post',
    data: data
  })
}

// 修改装箱
export function updatePacking(data) {
  return request({
    url: '/storage/packing',
    method: 'put',
    data: data
  })
}

// 批量修改装箱
export function updatePackingBatch(data) {
  return request({
    url: '/storage/packing/batch',
    method: 'put',
    data: data
  })
}

// 删除装箱
export function delPacking(id) {
  return request({
    url: '/storage/packing/' + id,
    method: 'delete'
  })
}

// 删除订单
export function importPacking(filePath) {
  return request({
    url: '/storage/packing/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}

// 删除订单
export function importProductPacking(filePath) {
  return request({
    url: '/storage/packing/product/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}

// 装箱出库
export function tran2Outbound(packingId) {
  return request({
    url: '/storage/packing/trans/outbound/' + packingId,
    method: 'post'
  })
}
