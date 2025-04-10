import request from '@/utils/request'

// 查询入库列表
export function listStorage(query) {
  return request({
    url: '/storage/storage/list',
    method: 'get',
    params: query
  })
}

// 查询入库详细
export function getStorage(id) {
  return request({
    url: '/storage/storage/' + id,
    method: 'get'
  })
}

// 新增入库
export function addStorage(data) {
  return request({
    url: '/storage/storage',
    method: 'post',
    data: data
  })
}

// 批量新增入库
export function addStorageBatch(data) {
  return request({
    url: '/storage/storage/batch',
    method: 'post',
    data: data
  })
}

// 修改入库
export function updateStorage(data) {
  return request({
    url: '/storage/storage',
    method: 'put',
    data: data
  })
}

// 批量修改入库
export function updateStorageBatch(data) {
  return request({
    url: '/storage/storage/batch',
    method: 'put',
    data: data
  })
}

// 删除入库
export function delStorage(id) {
  return request({
    url: '/storage/storage/' + id,
    method: 'delete'
  })
}

// 删除入库
export function importStorage(filePath) {
  return request({
    url: '/storage/storage/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}

// 删除入库
export function importProductStorage(filePath) {
  return request({
    url: '/storage/storage/product/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}
