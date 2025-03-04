import request from '@/utils/request'

// 查询仓库管理列表
export function listStorehouse(query) {
  return request({
    url: '/storage/storehouse/list',
    method: 'get',
    params: query
  })
}

// 查询仓库管理详细
export function getStorehouse(id) {
  return request({
    url: '/storage/storehouse/' + id,
    method: 'get'
  })
}

// 新增仓库管理
export function addStorehouse(data) {
  return request({
    url: '/storage/storehouse',
    method: 'post',
    data: data
  })
}

// 批量新增仓库管理
export function addStorehouseBatch(data) {
  return request({
    url: '/storage/storehouse/batch',
    method: 'post',
    data: data
  })
}

// 修改仓库管理
export function updateStorehouse(data) {
  return request({
    url: '/storage/storehouse',
    method: 'put',
    data: data
  })
}

// 批量修改仓库管理
export function updateStorehouseBatch(data) {
  return request({
    url: '/storage/storehouse/batch',
    method: 'put',
    data: data
  })
}

// 删除仓库管理
export function delStorehouse(id) {
  return request({
    url: '/storage/storehouse/' + id,
    method: 'delete'
  })
}
