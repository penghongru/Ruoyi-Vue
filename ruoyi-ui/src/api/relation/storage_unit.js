import request from '@/utils/request'

// 查询仓储单位列表
export function listStorage_unit(query) {
  return request({
    url: '/relation/storage_unit/list',
    method: 'get',
    params: query
  })
}

// 查询仓储单位详细
export function getStorage_unit(id) {
  return request({
    url: '/relation/storage_unit/' + id,
    method: 'get'
  })
}

// 新增仓储单位
export function addStorage_unit(data) {
  return request({
    url: '/relation/storage_unit',
    method: 'post',
    data: data
  })
}

// 修改仓储单位
export function updateStorage_unit(data) {
  return request({
    url: '/relation/storage_unit',
    method: 'put',
    data: data
  })
}

// 删除仓储单位
export function delStorage_unit(id) {
  return request({
    url: '/relation/storage_unit/' + id,
    method: 'delete'
  })
}
