import request from '@/utils/request'

// 查询出入库列表
export function listStorage(query) {
  return request({
    url: '/business/storage/list',
    method: 'get',
    params: query
  })
}

// 查询出入库详细
export function getStorage(storageId) {
  return request({
    url: '/business/storage/' + storageId,
    method: 'get'
  })
}

// 新增出入库
export function addStorage(data) {
  return request({
    url: '/business/storage',
    method: 'post',
    data: data
  })
}

// 批量新增出入库
export function addStorageBatch(data) {
  return request({
    url: '/business/storage/batch',
    method: 'post',
    data: data
  })
}

// 修改出入库
export function updateStorage(data) {
  return request({
    url: '/business/storage',
    method: 'put',
    data: data
  })
}

// 批量修改出入库
export function updateStorageBatch(data) {
  return request({
    url: '/business/storage/batch',
    method: 'put',
    data: data
  })
}

// 删除出入库
export function delStorage(storageId) {
  return request({
    url: '/business/storage/' + storageId,
    method: 'delete'
  })
}
