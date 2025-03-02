import request from '@/utils/request'

// 查询仓库列表
export function listStorehouse(query) {
  return request({
    url: '/business/storehouse/list',
    method: 'get',
    params: query
  })
}

// 查询仓库详细
export function getStorehouse(id) {
  return request({
    url: '/business/storehouse/' + id,
    method: 'get'
  })
}

// 新增仓库
export function addStorehouse(data) {
  return request({
    url: '/business/storehouse',
    method: 'post',
    data: data
  })
}

// 批量新增仓库
export function addStorehouseBatch(data) {
  return request({
    url: '/business/storehouse/batch',
    method: 'post',
    data: data
  })
}

// 修改仓库
export function updateStorehouse(data) {
  return request({
    url: '/business/storehouse',
    method: 'put',
    data: data
  })
}

// 批量修改仓库
export function updateStorehouseBatch(data) {
  return request({
    url: '/business/storehouse/batch',
    method: 'put',
    data: data
  })
}

// 删除仓库
export function delStorehouse(id) {
  return request({
    url: '/business/storehouse/' + id,
    method: 'delete'
  })
}
